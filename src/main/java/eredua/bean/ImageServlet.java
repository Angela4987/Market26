package eredua.bean;

import java.io.IOException;
import java.nio.file.*;
import dataAccess.HibernateDataAccess;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/imagenes/*")
public class ImageServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String info = req.getPathInfo();
        if (info == null || info.length() < 2) {
            resp.sendError(404);
            return;
        }

        Path base = Paths.get(HibernateDataAccess.basePath).toAbsolutePath().normalize();
        Path file = base.resolve(info.substring(1)).normalize();

        // seguridad: impedir ../ y salirse de la carpeta
        if (!file.startsWith(base) || !Files.isRegularFile(file)) {
            resp.sendError(404);
            return;
        }

        String mime = getServletContext().getMimeType(file.getFileName().toString());
        resp.setContentType(mime != null ? mime : "application/octet-stream");
        resp.setContentLengthLong(Files.size(file));
        Files.copy(file, resp.getOutputStream());
    }
}