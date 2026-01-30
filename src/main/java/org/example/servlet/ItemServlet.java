package org.example.servlet;

import com.google.gson.Gson;
import org.example.model.Item;
import org.example.service.ItemService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/items/*")
public class ItemServlet extends HttpServlet {

    private ItemService itemService;

    @Override
    public void init() throws ServletException {
        super.init();
        itemService = new ItemService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();
        Gson gson = new Gson();

        if (path != null && path.equals("/getAll")) {
            out.println(gson.toJson(itemService.getAllItems()));
            response.setStatus(HttpServletResponse.SC_OK);

        } else if (path != null && path.equals("/getById")) {
            String idStr = request.getParameter("id");
            if (idStr != null) {
                Long id = Long.parseLong(idStr);
                Item item = itemService.getItemById(id);

                if (item != null) {
                    out.println(gson.toJson(item));
                    response.setStatus(HttpServletResponse.SC_OK);
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    out.println("{\"message\":\"Item not found\"}");
                }
            }
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String itemIdStr = request.getParameter("id");
        if (itemIdStr != null) {
            Long itemId = Long.parseLong(itemIdStr);
            boolean isDeleted = itemService.deleteItemById(itemId);

            response.setContentType("application/json;charset=UTF-8");
            PrintWriter out = response.getWriter();
            if (isDeleted) {
                response.setStatus(HttpServletResponse.SC_OK);
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();

        if (path != null && path.equals("/create")) {
            Gson gson = new Gson();
            Item item = gson.fromJson(request.getReader(), Item.class);

            Item createdItem = itemService.createItem(item);

            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_CREATED);
            response.getWriter().println(gson.toJson(createdItem));
        }
    }

}
