package com.rs.library.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rs.library.controller.LibraryController;
import com.rs.library.repository.LibraryRepository;
import com.rs.library.service.LibraryService;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * GET /library/books → получить список всех книг
 * GET /library/books/{id} → получить книгу по id
 * POST /library/books → добавить книгу
 * DELETE /library/books/{id} → удалить книгу
 */

@WebServlet(urlPatterns = {"/library/books/*"})
public class BookServlet extends HttpServlet {
    LibraryController controller;
    ObjectMapper mapper;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        LibraryService service = new LibraryService(LibraryRepository.getInstance());
        mapper = new ObjectMapper();
        controller = new LibraryController(service, mapper);
    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo(); // / или /{id}
        String responseJson = controller.handleGet(pathInfo);
        resp.setContentType("application/json; charset=UTF-8");
        resp.getWriter().write(responseJson);
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json; charset=UTF-8");


    }
}
