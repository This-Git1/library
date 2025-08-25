package com.rs.library.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rs.library.controller.LibraryController;
import com.rs.library.dto.BookRequestDTO;
import com.rs.library.repository.LibraryRepository;
import com.rs.library.service.LibraryService;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.InputStream;

/**
 * GET /library/books → получить список всех книг
 * GET /library/books/{id} → получить книгу по id
 * POST /library/books → добавить книгу
 * DELETE /library/books/{id} → удалить книгу
 */

@WebServlet(urlPatterns = {"/library/books/*"})
public class BookServlet extends HttpServlet {
    private LibraryController controller;
    private ObjectMapper mapper;


    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        LibraryService service = new LibraryService(LibraryRepository.getInstance());
        mapper = new ObjectMapper();
        controller = new LibraryController(service, mapper);
    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {
            String pathInfo = req.getPathInfo(); // / или /{id}
            String responseJson = controller.handleGet(pathInfo);

            resp.setContentType("application/json; charset=UTF-8");
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.getWriter().write(responseJson);
        }
        catch (IllegalArgumentException ex) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, ex.getMessage());
        }
        catch (Exception ex) {
            ex.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unexpected error");
        }

    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {
            BookRequestDTO requestDTO = mapper.readValue(req.getInputStream(), BookRequestDTO.class);
            String responseJson = controller.handlePost(requestDTO);

            resp.setContentType("application/json; charset=UTF-8");
            resp.setStatus(HttpServletResponse.SC_CREATED);
            resp.getWriter().write(responseJson);
        }
        catch (IllegalArgumentException ex) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, ex.getMessage());
        }
        catch (Exception ex) {
            ex.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unexpected error");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {
            String pathInfo = req.getPathInfo();
            String responseJson = controller.handleDelete(pathInfo);

            resp.setContentType("application/json; charset=UTF-8");
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.getWriter().write(responseJson);
        }
        catch (IllegalArgumentException ex) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, ex.getMessage());
        }
        catch (Exception ex) {
            ex.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unexpected error");
        }
    }
}
