<%-- 
    Document   : summary
    Created on : 08 Mar 2026, 18:03:19
    Author     : Lenovo
--%>

<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Summary Page</title>
    </head>
    <body>
        <h1>Summary</h1>

        <%
            String comp = (String) pageContext.getServletContext().getInitParameter("comp");
        %>
        <p><%=comp%>: Below is an overall summary of all numbers entered.</p>

        <%
            List<Integer> evenList = (List<Integer>) session.getAttribute("evenList");
            List<Integer> oddList = (List<Integer>) session.getAttribute("evenList");

        %>
        <table>
            <%for (int x = 0; x < evenList.size(); x++) {
                    int num = evenList.get(x);
            %>
            <tr>
                <td>Even Numbers</td>
                <td><%=num%></td>
            </tr>
        </table>
        <%}%>


        <table>
            <%
                for (int x = 0; x < evenList.size(); x++) {
                    int num = oddList.get(x);
            %>
            <tr>
                <td>Even Numbers</td>
                <td><%=num%></td>
            </tr>
        </table>
        <%}%>

        <ol>
            Click<a href="EndSessionServlet.do">here</a> to logout.
        </ol>


    </body>
</html>
