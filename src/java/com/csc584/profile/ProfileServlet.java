package com.csc584.profile;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = param(request, "action");

        if ("edit".equals(action)) {
            showEditForm(request, response);
        } else {
            showList(request, response);
        }
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = param(request, "action");

        if ("update".equals(action)) {
            updateProfile(request, response);
        } else if ("delete".equals(action)) {
            deleteProfile(request, response);
        } else {
            addProfile(request, response);
        }
    }

    
    private void showList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = param(request, "keyword");

        try {
            List<ProfileBean> profiles;
            if (keyword.isEmpty()) {
                profiles = dao.getAll();
            } else {
                profiles = dao.search(keyword);
            }
            request.setAttribute("profiles", profiles);
        } catch (SQLException | ClassNotFoundException e) {
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.setAttribute("profiles", new ArrayList<ProfileBean>());
        }

        request.setAttribute("keyword", keyword);
        request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            ProfileBean profile = dao.getById(param(request, "studentID"));

            if (profile == null) {
                response.sendRedirect("ProfileServlet?msg=notfound");
                return;
            }

            request.setAttribute("profile", profile);
            request.getRequestDispatcher("editProfile.jsp").forward(request, response);

        } catch (SQLException | ClassNotFoundException e) {
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.setAttribute("profiles", new ArrayList<ProfileBean>());
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
        }
    }

   
    private void addProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ProfileBean profile = readBean(request);
        String error = validate(profile);

        if (error == null) {
            try {
                dao.insert(profile);
            } catch (SQLException e) {
                if ("23505".equals(e.getSQLState())) {   // Student ID sudah wujud
                    error = "Student ID " + profile.getStudentID() + " already exists.";
                } else {
                    error = "Database error: " + e.getMessage();
                }
            } catch (ClassNotFoundException e) {
                error = "JDBC driver not found: " + e.getMessage();
            }
        }

        request.setAttribute("error", error);
        request.setAttribute("profile", profile);
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }

    private void updateProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ProfileBean profile = readBean(request);
        String error = validate(profile);

        if (error == null) {
            try {
                dao.update(profile);
                response.sendRedirect("ProfileServlet?msg=updated");
                return;
            } catch (SQLException e) {
                error = "Database error: " + e.getMessage();
            } catch (ClassNotFoundException e) {
                error = "JDBC driver not found: " + e.getMessage();
            }
        }

        
        request.setAttribute("error", error);
        request.setAttribute("profile", profile);
        request.getRequestDispatcher("editProfile.jsp").forward(request, response);
    }

    private void deleteProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            dao.delete(param(request, "studentID"));
            response.sendRedirect("ProfileServlet?msg=deleted");
        } catch (SQLException | ClassNotFoundException e) {
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.setAttribute("profiles", new ArrayList<ProfileBean>());
            request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
        }
    }

    private ProfileBean readBean(HttpServletRequest request) {
        ProfileBean p = new ProfileBean();
        p.setStudentID(param(request, "studentID"));
        p.setName(param(request, "name"));
        p.setProgramme(param(request, "programme"));
        p.setEmail(param(request, "email"));
        p.setHobbies(param(request, "hobbies"));
        p.setIntroduction(param(request, "introduction"));
        return p;
    }

    
    private String validate(ProfileBean p) {
        if (p.getStudentID().isEmpty() || p.getName().isEmpty()
                || p.getProgramme().isEmpty() || p.getEmail().isEmpty()) {
            return "Student ID, Name, Programme and Email are required.";
        }
        return null;
    }

    
    private String param(HttpServletRequest request, String name) {
        String value = request.getParameter(name);
        return value == null ? "" : value.trim();
    }
}