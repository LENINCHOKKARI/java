import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Web Server version - serves HTML pages and handles HTTP requests
 */
public class StudentWebServer {
    private StudentManager studentManager;
    private HttpServer server;
    
    public StudentWebServer() throws IOException {
        studentManager = new StudentManager();
        server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // Set up routes
        server.createContext("/", new HomeHandler());
        server.createContext("/students", new StudentsHandler());
        server.createContext("/add", new AddStudentHandler());
        server.createContext("/update", new UpdateStudentHandler());
        server.createContext("/delete", new DeleteStudentHandler());
        server.createContext("/search", new SearchHandler());
        server.createContext("/stats", new StatsHandler());
        server.createContext("/api/students", new ApiHandler());
        
        server.setExecutor(null);
    }
    
    public void start() {
        server.start();
        System.out.println("🌐 Student Management Web Server started!");
        System.out.println("📱 Open your browser and go to: http://localhost:8080");
        System.out.println("🛑 Press Ctrl+C to stop the server");
    }
    
    // Home page handler
    class HomeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateHomePage();
            sendResponse(exchange, response);
        }
    }
    
    // Students list handler
    class StudentsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateStudentsPage();
            sendResponse(exchange, response);
        }
    }
    
    // Add student handler
    class AddStudentHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("POST".equals(exchange.getRequestMethod())) {
                // Handle form submission
                String formData = readRequestBody(exchange);
                Map<String, String> params = parseFormData(formData);
                
                try {
                    String name = params.get("name");
                    int age = Integer.parseInt(params.get("age"));
                    String course = params.get("course");
                    double grade = Double.parseDouble(params.get("grade"));
                    String email = params.get("email");
                    
                    boolean success = studentManager.addStudent(name, age, course, grade, email);
                    String response = generateAddResultPage(success, "Student added successfully!");
                    sendResponse(exchange, response);
                } catch (Exception e) {
                    String response = generateAddResultPage(false, "Error: " + e.getMessage());
                    sendResponse(exchange, response);
                }
            } else {
                // Show add form
                String response = generateAddStudentPage();
                sendResponse(exchange, response);
            }
        }
    }
    
    // Update student handler
    class UpdateStudentHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String query = exchange.getRequestURI().getQuery();
            
            if ("POST".equals(exchange.getRequestMethod())) {
                // Handle update submission
                String formData = readRequestBody(exchange);
                Map<String, String> params = parseFormData(formData);
                
                try {
                    int id = Integer.parseInt(params.get("id"));
                    String name = params.get("name");
                    int age = Integer.parseInt(params.get("age"));
                    String course = params.get("course");
                    double grade = Double.parseDouble(params.get("grade"));
                    String email = params.get("email");
                    
                    boolean success = studentManager.updateStudent(id, name, age, course, grade, email);
                    String response = generateAddResultPage(success, "Student updated successfully!");
                    sendResponse(exchange, response);
                } catch (Exception e) {
                    String response = generateAddResultPage(false, "Error: " + e.getMessage());
                    sendResponse(exchange, response);
                }
            } else if (query != null && query.startsWith("id=")) {
                // Show update form for specific student
                int id = Integer.parseInt(query.substring(3));
                Student student = studentManager.findStudentById(id);
                String response = generateUpdateStudentPage(student);
                sendResponse(exchange, response);
            } else {
                // Redirect to students list
                sendRedirect(exchange, "/students");
            }
        }
    }
    
    // Delete student handler
    class DeleteStudentHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String query = exchange.getRequestURI().getQuery();
            if (query != null && query.startsWith("id=")) {
                int id = Integer.parseInt(query.substring(3));
                boolean success = studentManager.deleteStudent(id);
                String response = generateAddResultPage(success, "Student deleted successfully!");
                sendResponse(exchange, response);
            } else {
                sendRedirect(exchange, "/students");
            }
        }
    }
    
    // Search handler
    class SearchHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String query = exchange.getRequestURI().getQuery();
            if (query != null && query.startsWith("q=")) {
                String keyword = URLDecoder.decode(query.substring(2), "UTF-8");
                List<Student> results = studentManager.searchStudents(keyword);
                String response = generateSearchResultsPage(keyword, results);
                sendResponse(exchange, response);
            } else {
                sendRedirect(exchange, "/students");
            }
        }
    }
    
    // Statistics handler
    class StatsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateStatsPage();
            sendResponse(exchange, response);
        }
    }
    
    // API handler for JSON responses
    class ApiHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            List<Student> students = studentManager.getAllStudents();
            StringBuilder json = new StringBuilder();
            json.append("[");
            for (int i = 0; i < students.size(); i++) {
                if (i > 0) json.append(",");
                Student s = students.get(i);
                json.append(String.format(
                    "{\"id\":%d,\"name\":\"%s\",\"age\":%d,\"course\":\"%s\",\"grade\":%.1f,\"email\":\"%s\"}",
                    s.getId(), s.getName(), s.getAge(), s.getCourse(), s.getGrade(), s.getEmail()));
            }
            json.append("]");
            
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            sendResponse(exchange, json.toString());
        }
    }
    
    // HTML page generators
    private String generateHomePage() {
        Map<String, Object> stats = studentManager.getStatistics();
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>🎓 Student Management System</title>
                <meta charset="UTF-8">
                <style>
                    body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; }
                    .container { max-width: 1200px; margin: 0 auto; }
                    .header { text-align: center; margin-bottom: 30px; }
                    .card { background: rgba(255,255,255,0.1); padding: 20px; margin: 10px; border-radius: 10px; backdrop-filter: blur(10px); }
                    .stats { display: flex; justify-content: space-around; flex-wrap: wrap; }
                    .stat-item { text-align: center; margin: 10px; }
                    .stat-number { font-size: 2em; font-weight: bold; }
                    .nav { text-align: center; margin: 20px 0; }
                    .nav a { color: white; text-decoration: none; margin: 0 15px; padding: 10px 20px; background: rgba(255,255,255,0.2); border-radius: 5px; }
                    .nav a:hover { background: rgba(255,255,255,0.3); }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="header">
                        <h1>🎓 Student Management System</h1>
                        <h2>Web Version</h2>
                    </div>
                    
                    <div class="nav">
                        <a href="/students">👥 View Students</a>
                        <a href="/add">➕ Add Student</a>
                        <a href="/stats">📊 Statistics</a>
                    </div>
                    
                    <div class="card">
                        <h3>📊 Quick Statistics</h3>
                        <div class="stats">
                            <div class="stat-item">
                                <div class="stat-number">""" + stats.get("totalStudents") + """</div>
                                <div>Total Students</div>
                            </div>
                            <div class="stat-item">
                                <div class="stat-number">""" + String.format("%.1f", stats.get("averageGrade")) + """</div>
                                <div>Average Grade</div>
                            </div>
                            <div class="stat-item">
                                <div class="stat-number">""" + stats.get("passingStudents") + """</div>
                                <div>Passing Students</div>
                            </div>
                        </div>
                    </div>
                    
                    <div class="card">
                        <h3>🚀 Features</h3>
                        <ul>
                            <li>✅ Add, Update, Delete Students</li>
                            <li>✅ Search and Filter</li>
                            <li>✅ Real-time Statistics</li>
                            <li>✅ Responsive Design</li>
                            <li>✅ Data Persistence</li>
                        </ul>
                    </div>
                </div>
            </body>
            </html>
            """;
    }
    
    private String generateStudentsPage() {
        List<Student> students = studentManager.getAllStudents();
        StringBuilder html = new StringBuilder();
        
        html.append("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Students List</title>
                <meta charset="UTF-8">
                <style>
                    body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }
                    .container { max-width: 1200px; margin: 0 auto; }
                    .header { background: #4CAF50; color: white; padding: 20px; border-radius: 10px; margin-bottom: 20px; }
                    .search-bar { margin: 20px 0; text-align: center; }
                    .search-bar input { padding: 10px; width: 300px; border: 1px solid #ddd; border-radius: 5px; }
                    .search-bar button { padding: 10px 20px; background: #2196F3; color: white; border: none; border-radius: 5px; cursor: pointer; }
                    table { width: 100%; border-collapse: collapse; background: white; border-radius: 10px; overflow: hidden; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
                    th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
                    th { background: #f8f9fa; font-weight: bold; }
                    .passing { background-color: #e8f5e8; }
                    .failing { background-color: #ffeaea; }
                    .actions a { margin: 0 5px; padding: 5px 10px; text-decoration: none; border-radius: 3px; }
                    .edit { background: #FFC107; color: black; }
                    .delete { background: #f44336; color: white; }
                    .nav { margin: 20px 0; }
                    .nav a { color: #2196F3; text-decoration: none; margin: 0 10px; }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="header">
                        <h1>👥 Students List</h1>
                        <div class="nav">
                            <a href="/">🏠 Home</a>
                            <a href="/add">➕ Add Student</a>
                            <a href="/stats">📊 Statistics</a>
                        </div>
                    </div>
                    
                    <div class="search-bar">
                        <form action="/search" method="get">
                            <input type="text" name="q" placeholder="Search students..." />
                            <button type="submit">🔍 Search</button>
                        </form>
                    </div>
                    
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Age</th>
                                <th>Course</th>
                                <th>Grade</th>
                                <th>Letter</th>
                                <th>Status</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
            """);
        
        for (Student student : students) {
            String rowClass = student.getGrade() >= 60 ? "passing" : "failing";
            html.append(String.format("""
                <tr class="%s">
                    <td>%d</td>
                    <td>%s</td>
                    <td>%d</td>
                    <td>%s</td>
                    <td>%.1f</td>
                    <td>%s</td>
                    <td>%s</td>
                    <td class="actions">
                        <a href="/update?id=%d" class="edit">✏️ Edit</a>
                        <a href="/delete?id=%d" class="delete" onclick="return confirm('Delete %s?')">🗑️ Delete</a>
                    </td>
                </tr>
                """, rowClass, student.getId(), student.getName(), student.getAge(), 
                student.getCourse(), student.getGrade(), student.getLetterGrade(), 
                student.getStatus(), student.getId(), student.getId(), student.getName()));
        }
        
        html.append("""
                        </tbody>
                    </table>
                </div>
            </body>
            </html>
            """);
        
        return html.toString();
    }
    
    private String generateAddStudentPage() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Add Student</title>
                <meta charset="UTF-8">
                <style>
                    body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }
                    .container { max-width: 600px; margin: 0 auto; }
                    .form-card { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
                    .form-group { margin-bottom: 20px; }
                    label { display: block; margin-bottom: 5px; font-weight: bold; }
                    input, select { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; }
                    button { background: #4CAF50; color: white; padding: 12px 30px; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; }
                    button:hover { background: #45a049; }
                    .nav { margin-bottom: 20px; }
                    .nav a { color: #2196F3; text-decoration: none; margin: 0 10px; }
                    h1 { color: #333; text-align: center; }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="nav">
                        <a href="/">🏠 Home</a>
                        <a href="/students">👥 Students</a>
                        <a href="/stats">📊 Statistics</a>
                    </div>
                    
                    <div class="form-card">
                        <h1>➕ Add New Student</h1>
                        <form action="/add" method="post">
                            <div class="form-group">
                                <label for="name">Name:</label>
                                <input type="text" id="name" name="name" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="age">Age:</label>
                                <input type="number" id="age" name="age" min="16" max="100" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="course">Course:</label>
                                <input type="text" id="course" name="course" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="grade">Grade (0-100):</label>
                                <input type="number" id="grade" name="grade" min="0" max="100" step="0.1" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="email">Email:</label>
                                <input type="email" id="email" name="email" required>
                            </div>
                            
                            <button type="submit">Add Student</button>
                        </form>
                    </div>
                </div>
            </body>
            </html>
            """;
    }
    
    private String generateUpdateStudentPage(Student student) {
        if (student == null) {
            return generateAddResultPage(false, "Student not found!");
        }
        
        return String.format("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Update Student</title>
                <meta charset="UTF-8">
                <style>
                    body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }
                    .container { max-width: 600px; margin: 0 auto; }
                    .form-card { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
                    .form-group { margin-bottom: 20px; }
                    label { display: block; margin-bottom: 5px; font-weight: bold; }
                    input { width: 100%%; padding: 10px; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; }
                    button { background: #FF9800; color: white; padding: 12px 30px; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; }
                    button:hover { background: #e68900; }
                    .nav { margin-bottom: 20px; }
                    .nav a { color: #2196F3; text-decoration: none; margin: 0 10px; }
                    h1 { color: #333; text-align: center; }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="nav">
                        <a href="/">🏠 Home</a>
                        <a href="/students">👥 Students</a>
                        <a href="/stats">📊 Statistics</a>
                    </div>
                    
                    <div class="form-card">
                        <h1>✏️ Update Student</h1>
                        <form action="/update" method="post">
                            <input type="hidden" name="id" value="%d">
                            
                            <div class="form-group">
                                <label for="name">Name:</label>
                                <input type="text" id="name" name="name" value="%s" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="age">Age:</label>
                                <input type="number" id="age" name="age" value="%d" min="16" max="100" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="course">Course:</label>
                                <input type="text" id="course" name="course" value="%s" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="grade">Grade (0-100):</label>
                                <input type="number" id="grade" name="grade" value="%.1f" min="0" max="100" step="0.1" required>
                            </div>
                            
                            <div class="form-group">
                                <label for="email">Email:</label>
                                <input type="email" id="email" name="email" value="%s" required>
                            </div>
                            
                            <button type="submit">Update Student</button>
                        </form>
                    </div>
                </div>
            </body>
            </html>
            """, student.getId(), student.getName(), student.getAge(), 
            student.getCourse(), student.getGrade(), student.getEmail());
    }
    
    private String generateAddResultPage(boolean success, String message) {
        String color = success ? "#4CAF50" : "#f44336";
        String icon = success ? "✅" : "❌";
        
        return String.format("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Result</title>
                <meta charset="UTF-8">
                <style>
                    body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }
                    .container { max-width: 600px; margin: 0 auto; text-align: center; }
                    .result-card { background: white; padding: 40px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
                    .icon { font-size: 4em; margin-bottom: 20px; }
                    .message { font-size: 1.2em; color: %s; margin-bottom: 30px; }
                    .nav a { color: #2196F3; text-decoration: none; margin: 0 15px; padding: 10px 20px; border: 1px solid #2196F3; border-radius: 5px; }
                    .nav a:hover { background: #2196F3; color: white; }
                </style>
                <script>
                    setTimeout(function() {
                        window.location.href = '/students';
                    }, 3000);
                </script>
            </head>
            <body>
                <div class="container">
                    <div class="result-card">
                        <div class="icon">%s</div>
                        <div class="message">%s</div>
                        <div class="nav">
                            <a href="/">🏠 Home</a>
                            <a href="/students">👥 Students</a>
                            <a href="/add">➕ Add Another</a>
                        </div>
                        <p><small>Redirecting to students list in 3 seconds...</small></p>
                    </div>
                </div>
            </body>
            </html>
            """, color, icon, message);
    }
    
    private String generateSearchResultsPage(String keyword, List<Student> results) {
        StringBuilder html = new StringBuilder();
        
        html.append(String.format("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Search Results</title>
                <meta charset="UTF-8">
                <style>
                    body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }
                    .container { max-width: 1200px; margin: 0 auto; }
                    .header { background: #2196F3; color: white; padding: 20px; border-radius: 10px; margin-bottom: 20px; }
                    table { width: 100%%; border-collapse: collapse; background: white; border-radius: 10px; overflow: hidden; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
                    th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
                    th { background: #f8f9fa; font-weight: bold; }
                    .passing { background-color: #e8f5e8; }
                    .failing { background-color: #ffeaea; }
                    .nav { margin: 20px 0; }
                    .nav a { color: #2196F3; text-decoration: none; margin: 0 10px; }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="header">
                        <h1>🔍 Search Results for "%s"</h1>
                        <p>Found %d students</p>
                        <div class="nav">
                            <a href="/">🏠 Home</a>
                            <a href="/students">👥 All Students</a>
                            <a href="/add">➕ Add Student</a>
                        </div>
                    </div>
            """, keyword, results.size()));
        
        if (results.isEmpty()) {
            html.append("<p>No students found matching your search.</p>");
        } else {
            html.append("""
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Age</th>
                            <th>Course</th>
                            <th>Grade</th>
                            <th>Letter</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
                """);
            
            for (Student student : results) {
                String rowClass = student.getGrade() >= 60 ? "passing" : "failing";
                html.append(String.format("""
                    <tr class="%s">
                        <td>%d</td>
                        <td>%s</td>
                        <td>%d</td>
                        <td>%s</td>
                        <td>%.1f</td>
                        <td>%s</td>
                        <td>%s</td>
                    </tr>
                    """, rowClass, student.getId(), student.getName(), student.getAge(), 
                    student.getCourse(), student.getGrade(), student.getLetterGrade(), student.getStatus()));
            }
            
            html.append("</tbody></table>");
        }
        
        html.append("""
                </div>
            </body>
            </html>
            """);
        
        return html.toString();
    }
    
    private String generateStatsPage() {
        Map<String, Object> stats = studentManager.getStatistics();
        
        @SuppressWarnings("unchecked")
        Map<String, Long> gradeDistribution = (Map<String, Long>) stats.get("gradeDistribution");
        @SuppressWarnings("unchecked")
        Map<String, Long> courseDistribution = (Map<String, Long>) stats.get("courseDistribution");
        
        StringBuilder html = new StringBuilder();
        html.append("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>Statistics</title>
                <meta charset="UTF-8">
                <style>
                    body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; }
                    .container { max-width: 1200px; margin: 0 auto; }
                    .header { text-align: center; margin-bottom: 30px; }
                    .stats-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(300px, 1fr)); gap: 20px; }
                    .stat-card { background: rgba(255,255,255,0.1); padding: 20px; border-radius: 10px; backdrop-filter: blur(10px); }
                    .stat-number { font-size: 2.5em; font-weight: bold; text-align: center; margin-bottom: 10px; }
                    .stat-label { text-align: center; font-size: 1.1em; }
                    .distribution { margin-top: 20px; }
                    .distribution-item { display: flex; justify-content: space-between; margin: 10px 0; padding: 5px 0; border-bottom: 1px solid rgba(255,255,255,0.2); }
                    .nav { text-align: center; margin: 20px 0; }
                    .nav a { color: white; text-decoration: none; margin: 0 15px; padding: 10px 20px; background: rgba(255,255,255,0.2); border-radius: 5px; }
                    .nav a:hover { background: rgba(255,255,255,0.3); }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="header">
                        <h1>📊 Student Statistics</h1>
                        <div class="nav">
                            <a href="/">🏠 Home</a>
                            <a href="/students">👥 Students</a>
                            <a href="/add">➕ Add Student</a>
                        </div>
                    </div>
                    
                    <div class="stats-grid">
                        <div class="stat-card">
                            <div class="stat-number">""" + stats.get("totalStudents") + """</div>
                            <div class="stat-label">Total Students</div>
                        </div>
                        
                        <div class="stat-card">
                            <div class="stat-number">""" + String.format("%.1f", stats.get("averageGrade")) + """</div>
                            <div class="stat-label">Average Grade</div>
                        </div>
                        
                        <div class="stat-card">
                            <div class="stat-number">""" + stats.get("passingStudents") + """</div>
                            <div class="stat-label">Passing Students</div>
                        </div>
                        
                        <div class="stat-card">
                            <div class="stat-number">""" + stats.get("failingStudents") + """</div>
                            <div class="stat-label">Failing Students</div>
                        </div>
                    </div>
                    
                    <div class="stats-grid">
                        <div class="stat-card">
                            <h3>📈 Grade Distribution</h3>
                            <div class="distribution">
            """);
        
        gradeDistribution.forEach((grade, count) -> 
            html.append(String.format("""
                <div class="distribution-item">
                    <span>Grade %s</span>
                    <span>%d students</span>
                </div>
                """, grade, count)));
        
        html.append("""
                            </div>
                        </div>
                        
                        <div class="stat-card">
                            <h3>🎓 Course Distribution</h3>
                            <div class="distribution">
            """);
        
        courseDistribution.forEach((course, count) -> 
            html.append(String.format("""
                <div class="distribution-item">
                    <span>%s</span>
                    <span>%d students</span>
                </div>
                """, course, count)));
        
        html.append("""
                            </div>
                        </div>
                    </div>
                </div>
            </body>
            </html>
            """);
        
        return html.toString();
    }
    
    // Utility methods
    private void sendResponse(HttpExchange exchange, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, response.getBytes("UTF-8").length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes("UTF-8"));
        }
    }
    
    private void sendRedirect(HttpExchange exchange, String location) throws IOException {
        exchange.getResponseHeaders().set("Location", location);
        exchange.sendResponseHeaders(302, -1);
    }
    
    private String readRequestBody(HttpExchange exchange) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(exchange.getRequestBody()))) {
            StringBuilder body = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                body.append(line);
            }
            return body.toString();
        }
    }
    
    private Map<String, String> parseFormData(String formData) throws IOException {
        Map<String, String> params = new HashMap<>();
        String[] pairs = formData.split("&");
        for (String pair : pairs) {
            String[] keyValue = pair.split("=");
            if (keyValue.length == 2) {
                params.put(URLDecoder.decode(keyValue[0], "UTF-8"), 
                          URLDecoder.decode(keyValue[1], "UTF-8"));
            }
        }
        return params;
    }
    
    public static void main(String[] args) {
        try {
            StudentWebServer server = new StudentWebServer();
            server.start();
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
        }
    }
}