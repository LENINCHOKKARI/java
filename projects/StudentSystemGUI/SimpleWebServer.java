import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.util.List;

/**
 * Simple Web Server version - basic but working
 */
public class SimpleWebServer {
    private StudentManager studentManager;
    private HttpServer server;
    
    public SimpleWebServer() throws IOException {
        studentManager = new StudentManager();
        server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        server.createContext("/", new HomeHandler());
        server.createContext("/students", new StudentsHandler());
        
        server.setExecutor(null);
    }
    
    public void start() {
        server.start();
        System.out.println("🌐 Student Management Web Server started!");
        System.out.println("📱 Open your browser and go to: http://localhost:8080");
        System.out.println("🛑 Press Ctrl+C to stop the server");
    }
    
    class HomeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateHomePage();
            sendResponse(exchange, response);
        }
    }
    
    class StudentsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = generateStudentsPage();
            sendResponse(exchange, response);
        }
    }
    
    private String generateHomePage() {
        return "<html><head><title>Student Management System</title>" +
               "<style>body{font-family:Arial;margin:40px;background:#f0f8ff;}" +
               ".header{text-align:center;color:#4682b4;margin-bottom:30px;}" +
               ".card{background:white;padding:20px;border-radius:10px;margin:20px 0;box-shadow:0 2px 5px rgba(0,0,0,0.1);}" +
               ".nav a{color:#2196f3;text-decoration:none;margin:0 15px;padding:10px 20px;background:#e3f2fd;border-radius:5px;}" +
               ".nav a:hover{background:#bbdefb;}" +
               "</style></head><body>" +
               "<div class='header'><h1>🎓 Student Management System</h1><h2>Web Version</h2></div>" +
               "<div class='nav'><a href='/students'>👥 View Students</a><a href='/'>🏠 Home</a></div>" +
               "<div class='card'><h3>🚀 Features</h3>" +
               "<ul><li>✅ View all students</li><li>✅ Real-time data</li><li>✅ Clean interface</li><li>✅ Fast and responsive</li></ul></div>" +
               "<div class='card'><h3>📊 Quick Stats</h3>" +
               "<p>Total Students: " + studentManager.getAllStudents().size() + "</p>" +
               "<p>Ready to manage your students!</p></div>" +
               "</body></html>";
    }
    
    private String generateStudentsPage() {
        List<Student> students = studentManager.getAllStudents();
        StringBuilder html = new StringBuilder();
        
        html.append("<html><head><title>Students List</title>");
        html.append("<style>");
        html.append("body{font-family:Arial;margin:20px;background:#f5f5f5;}");
        html.append(".header{background:#4caf50;color:white;padding:20px;border-radius:10px;margin-bottom:20px;}");
        html.append("table{width:100%;border-collapse:collapse;background:white;border-radius:10px;overflow:hidden;box-shadow:0 2px 10px rgba(0,0,0,0.1);}");
        html.append("th,td{padding:12px;text-align:left;border-bottom:1px solid #ddd;}");
        html.append("th{background:#f8f9fa;font-weight:bold;}");
        html.append(".passing{background-color:#e8f5e8;}");
        html.append(".failing{background-color:#ffeaea;}");
        html.append(".nav a{color:#2196f3;text-decoration:none;margin:0 10px;padding:8px 16px;background:#e3f2fd;border-radius:5px;}");
        html.append("</style></head><body>");
        
        html.append("<div class='header'>");
        html.append("<h1>👥 Students List</h1>");
        html.append("<div class='nav'><a href='/'>🏠 Home</a><a href='/students'>🔄 Refresh</a></div>");
        html.append("</div>");
        
        html.append("<table>");
        html.append("<thead><tr><th>ID</th><th>Name</th><th>Age</th><th>Course</th><th>Grade</th><th>Letter</th><th>Status</th></tr></thead>");
        html.append("<tbody>");
        
        for (Student student : students) {
            String rowClass = student.getGrade() >= 60 ? "passing" : "failing";
            html.append("<tr class='").append(rowClass).append("'>");
            html.append("<td>").append(student.getId()).append("</td>");
            html.append("<td>").append(student.getName()).append("</td>");
            html.append("<td>").append(student.getAge()).append("</td>");
            html.append("<td>").append(student.getCourse()).append("</td>");
            html.append("<td>").append(String.format("%.1f", student.getGrade())).append("</td>");
            html.append("<td>").append(student.getLetterGrade()).append("</td>");
            html.append("<td>").append(student.getStatus()).append("</td>");
            html.append("</tr>");
        }
        
        html.append("</tbody></table>");
        html.append("<p style='text-align:center;margin-top:20px;'>Total: ").append(students.size()).append(" students</p>");
        html.append("</body></html>");
        
        return html.toString();
    }
    
    private void sendResponse(HttpExchange exchange, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, response.getBytes("UTF-8").length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes("UTF-8"));
        }
    }
    
    public static void main(String[] args) {
        try {
            SimpleWebServer server = new SimpleWebServer();
            server.start();
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
        }
    }
}