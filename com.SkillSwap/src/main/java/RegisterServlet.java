import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Model.UserData;
import Model.Service;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("fullName");
        String username = request.getParameter("username");
        String email    = request.getParameter("email");
        String password = request.getParameter("password");
        String confirm  = request.getParameter("confirmPassword");
        String location = request.getParameter("location");
        String bio      = request.getParameter("bio");

        // 🔴 Validation
        if (fullName == null || username == null || email == null || password == null) {
            response.sendRedirect("register.html?error=required");
            return;
        }

        if (!password.equals(confirm)) {
            response.sendRedirect("register.html?error=password_mismatch");
            return;
        }

        if (password.length() < 6) {
            response.sendRedirect("register.html?error=weak_password");
            return;
        }

        // ✅ Create object
        UserData data = new UserData();
        data.setFullName(fullName);
        data.setUsername(username);
        data.setEmail(email);
        data.setPassword(password);
        data.setLocation(location);
        data.setBio(bio);

        // ✅ CALL SERVICE CLASS (IMPORTANT FIX)
        Service s = new Service();
        int result = s.registerUser(data);

        // ✅ RESULT CHECK
        if (result > 0) {
            response.sendRedirect("login.html?success=registered");
        } else {
            response.sendRedirect("register.html?error=server");
        }
    }
}