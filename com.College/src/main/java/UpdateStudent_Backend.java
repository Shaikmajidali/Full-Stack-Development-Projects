//import java.io.IOException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//
//@WebServlet("/UpdateStudent_Backend")
//public class UpdateStudent_Backend extends HttpServlet {
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws IOException {
//
//        String email = request.getParameter("email");
//        String roll = request.getParameter("roll");
//        String fee = request.getParameter("fee");
//        String due = request.getParameter("due");
//        String paid = request.getParameter("paid");
//        String att = request.getParameter("att");
//
//        String s1 = request.getParameter("s1");
//        String s2 = request.getParameter("s2");
//        String s3 = request.getParameter("s3");
//        String s4 = request.getParameter("s4");
//        String s5 = request.getParameter("s5");
//        String s6 = request.getParameter("s6");
//
//        String notes = request.getParameter("notes"); // ✅ IMPORTANT
//
//        Model.Service dao = new Model.Service();
//
//        // 1️⃣ update main data (your existing method)
//        boolean updated = dao.updateStudentFinance(
//                new Model.Data()
//        );
//
//        // 2️⃣ update notes separately using YOUR method
//        boolean notesUpdated = dao.addNotes(email, notes);
//
//        response.setContentType("text/plain");
//
//        if (updated || notesUpdated) {
//            response.getWriter().print("Updated Successfully");
//        } else {
//            response.getWriter().print("Update Failed");
//        }
//    }
//}
//
//-------------------------------------------------------------------------------------------------------------------

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/UpdateStudent_Backend")
public class UpdateStudent_Backend extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String email = request.getParameter("email");
        String name = request.getParameter("name"); // 🔥 MUST ADD
        String college = request.getParameter("college"); // optional

        String roll = request.getParameter("roll");
        String fee = request.getParameter("fee");
        String due = request.getParameter("due");
        String paid = request.getParameter("paid");
        String att = request.getParameter("att");

        String s1 = request.getParameter("s1");
        String s2 = request.getParameter("s2");
        String s3 = request.getParameter("s3");
        String s4 = request.getParameter("s4");
        String s5 = request.getParameter("s5");
        String s6 = request.getParameter("s6");

        String notes = request.getParameter("notes");

        Model.Data d = new Model.Data();

        // 🔥 SET ALL VALUES
        d.setEMAIL(email);
        d.setSTUDENT_NAME(name);
        d.setCOLLEGE(college);

        d.setROLL_NO(roll);
        d.setFEE(fee);
        d.setDUE(due);
        d.setPADEFEE(paid);
        d.setATTENDANCE(att);

        d.setSEM1(s1);
        d.setSEM2(s2);
        d.setSEM3(s3);
        d.setSEM4(s4);
        d.setSEM5(s5);
        d.setSEM6(s6);

        d.setNOTES(notes);

        Model.Service dao = new Model.Service();

        boolean updated = dao.updateStudentFinance(d);

        boolean notesUpdated = dao.addNotes(email, notes);

        response.setContentType("text/plain");

        if (updated || notesUpdated) {
            response.getWriter().print("Updated Successfully");
        } else {
            response.getWriter().print("Update Failed");
        }
    }
}