package Controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

@WebServlet("/tam123")
public class tam123 extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public tam123() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	response.setContentType("text/html; charset=utf-8");
        // Nếu lần đầu chưa có dữ liệu, forward về upfile.jsp
        if (request.getContentLength() <= 0) {
            RequestDispatcher rd = request.getRequestDispatcher("testupload.jsp");
            rd.forward(request, response);
            return;
        }
        

        // Thư mục lưu file
        String dirUrl = request.getServletContext().getRealPath("") + File.separator + "files";
        System.out.println(dirUrl);
        File dir = new File(dirUrl);
        if (!dir.exists()) {
            dir.mkdir();
        }
        response.getWriter().println("Thư mục lưu file: " + dirUrl);

        DiskFileItemFactory factory = new DiskFileItemFactory();
        ServletFileUpload upload = new ServletFileUpload(factory);

        try {
            List<FileItem> fileItems = upload.parseRequest(request);

            for (FileItem item : fileItems) {
                if (!item.isFormField()) {
                    // Nếu là file
                    String fileName = new File(item.getName()).getName(); // Lấy tên file
                    if (!fileName.isEmpty()) {
                        File uploadedFile = new File(dir, fileName);
                        item.write(uploadedFile);
                        System.out.println("UPLOAD THÀNH CÔNG: " + uploadedFile.getAbsolutePath());
                    }
                } else {
                    // Nếu là control (form field)
                    String fieldName = item.getFieldName();
                    String value = item.getString("UTF-8"); // tránh lỗi encoding
                    response.getWriter().println(fieldName + ": " + value);
                }
            }

        } catch (FileUploadException e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi upload: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi ghi file: " + e.getMessage());
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
