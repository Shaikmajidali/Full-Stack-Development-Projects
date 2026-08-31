

import java.io.IOException;
import java.io.InputStream;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/StreamVideo")
public class StreamVideo extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String title = request.getParameter("title");

        Model.Service s = new Model.Service();
        InputStream videoStream = s.getVideoByTitle(title);

        response.setContentType("video/mp4");

        byte[] buffer = new byte[8192];
        int bytesRead;

        while ((bytesRead = videoStream.read(buffer)) != -1) {
            response.getOutputStream().write(buffer, 0, bytesRead);
        }

        videoStream.close();
    }//close of method doGet
}
