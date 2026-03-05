package br.com.lojaautomotiva.servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/api/loja")
public class LojaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        String json = """
        {
            "empresa": "Loja Automotiva",
            "servico": "Venda de Veículos",
            "cidade": "São Paulo",
            "status": "API funcionando"
        }
        """;

        out.print(json);
        out.flush();
    }
}