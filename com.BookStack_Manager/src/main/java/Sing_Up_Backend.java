//import java.io.IOException;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/Sing_Up_Backend")
//public class Sing_Up_Backend extends HttpServlet 
//{
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
//            throws ServletException, IOException 
//    {
//        // 📥 Get data from form
//        String fullName       = request.getParameter("full_name");
//        String email          = request.getParameter("email");
//        String phoneNumber    = request.getParameter("phone_number");
//        String password       = request.getParameter("password");
//        String confirmPassword = request.getParameter("confirm_password");
//        String membership     = request.getParameter("membership");
//        String rollNumber     = request.getParameter("roll_number");
//        String address        = request.getParameter("address");
//        String gender         = request.getParameter("gender");
//
//        // 📦 Set data into Model object
//        Model.Data_SingUp user = new Model.Data_SingUp();
//        user.setFullName(fullName);
//        user.setEmail(email);
//        user.setPhoneNumber(phoneNumber);
//        user.setPassword(password);
//        user.setConfirmPassword(confirmPassword);
//        user.setMembership(membership);
//        user.setRollNumber(rollNumber);
//        user.setAddress(address);
//        user.setGender(gender);
//
//        // ⚙️ Call Service/DAO method
//        Model.Service service = new Model.Service();
//
//        // 🔁 Response handling
//        response.setContentType("text/plain");
//        response.setCharacterEncoding("UTF-8");
//
//        try {
//
//            // ── 1. BASIC VALIDATION (ADD THIS) ──
//            if (fullName == null || fullName.trim().isEmpty() ||
//                email == null || email.trim().isEmpty() ||
//                phoneNumber == null || phoneNumber.trim().isEmpty() ||
//                password == null || password.trim().isEmpty() ||
//                confirmPassword == null || confirmPassword.trim().isEmpty() ||
//                membership == null || membership.trim().isEmpty()) {
//
//                response.getWriter().print("missing_fields");
//                return;
//            }
//
//            // ── 2. PASSWORD MATCH CHECK (ADD THIS) ──
//            if (!password.equals(confirmPassword)) {
//                response.getWriter().print("password_mismatch");
//                return;
//            }
//
//            // ── 3. EMAIL ALREADY EXISTS ──
//            if (service.isEmailAlreadyRegistered(email)) {
//                response.getWriter().print("already_exists");
//                return;
//            }
//
//            // ── 4. INSERT INTO DB ──
//            int result = service.Sing_up(user);
//
//            if (result > 0) {
//                response.getWriter().print("success");
//            } else {
//                response.getWriter().print("fail");
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
//            response.getWriter().print("error");
//        }
//    }
//}


//-------------------------------------------------------------------------------------------------------------------------------
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Sing_Up_Backend")
public class Sing_Up_Backend extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            // ── SAFE PARAM READING ──
            String fullName        = getParam(request, "full_name");
            String email           = getParam(request, "email");
            String phone           = getParam(request, "phone_number");
            String password        = getParam(request, "password");
            String confirmPassword = getParam(request, "confirm_password");
            String membership      = getParam(request, "membership");
            String roll            = getParam(request, "roll_number");
            String address         = getParam(request, "address");
            String gender          = getParam(request, "gender");

            // ── REQUIRED FIELD VALIDATION ──
            if (isEmpty(fullName) || isEmpty(email) || isEmpty(phone)
                    || isEmpty(password) || isEmpty(confirmPassword) || isEmpty(membership)) {
                out.print("missing_fields");
                return;
            }

            // ── EMAIL FORMAT CHECK ──
            if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                out.print("invalid_email");
                return;
            }

            // ── PASSWORD MATCH CHECK ──
            if (!password.equals(confirmPassword)) {
                out.print("password_mismatch");
                return;
            }

            // ── PASSWORD LENGTH CHECK ──
            if (password.length() < 8) {
                out.print("weak_password");
                return;
            }

            // ── BUILD MODEL OBJECT ──
            Model.Data_SingUp user = new Model.Data_SingUp();
            user.setFullName(fullName);
            user.setEmail(email);
            user.setPhoneNumber(phone);
            user.setPassword(password);
            user.setMembership(membership);
            user.setRollNumber(roll);
            user.setAddress(address);
            user.setGender(gender);

            // ── CALL DAO VIA SERVICE ──
            Model.Service service = new Model.Service();

            // ✅ FIX 3: Sing_up() returns int — compare with int values, not Strings
            int result = service.Sing_up(user);

            // ✅ FIX 4: Correct int-based response mapping
            //   1  = inserted successfully
            //  -1  = email already exists
            //  -2  = missing fields / db error
            //   0  = unknown failure
            if (result == 1) {
                out.print("success");
            } else if (result == -1) {
                out.print("already_exists");
            } else if (result == -2) {
                out.print("missing_fields");
            } else {
                out.print("fail");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("error");
        }
    }

    // ── HELPER: safely read and trim a request parameter ──
    private String getParam(HttpServletRequest req, String name) {
        String val = req.getParameter(name);
        return (val != null) ? val.trim() : "";
    }

    // ── HELPER: null/empty check ──
    private boolean isEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }
}