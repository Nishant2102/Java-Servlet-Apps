<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="org.hibernate.Session" %>
<%@ page import="org.hibernate.SessionFactory" %>
<%@ page import="com.shoppingapp.beans.Products" %>
<%@ page import="com.shoppingapp.beans.ProductId" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    String productIdParam = request.getParameter("productId");
    String categoryIdParam = request.getParameter("categoryId");

    int categoryId = 0;
    if (productIdParam != null && !productIdParam.isBlank()) {
        int productId = Integer.parseInt(productIdParam);
        if (categoryIdParam != null && !categoryIdParam.isBlank()) {
            categoryId = Integer.parseInt(categoryIdParam);
        }

        SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
        Products foundProduct = null;

        if (hibernateFactory != null) {
            try (Session hibernateSession = hibernateFactory.openSession()) {
                if (categoryId > 0) {
                    foundProduct = hibernateSession.find(Products.class, new ProductId(productId, categoryId));
                } else {
                    foundProduct = hibernateSession.createQuery(
                            "SELECT p FROM Products p WHERE p.pid.productID = :pid", Products.class)
                            .setParameter("pid", productId)
                            .setMaxResults(1)
                            .uniqueResult();
                }
            }
        }

        if (foundProduct != null) {
            @SuppressWarnings("unchecked")
            List<Products> cartItems = (List<Products>) session.getAttribute("cartItems");
            if (cartItems == null) {
                cartItems = new ArrayList<>();
                session.setAttribute("cartItems", cartItems);
            }
            cartItems.add(foundProduct);
        }
    }

    if (categoryId > 0) {
        response.sendRedirect("product.jsp?categoryId=" + categoryId);
    } else {
        response.sendRedirect("category.jsp");
    }
%>