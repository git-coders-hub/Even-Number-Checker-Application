<%-- 
    Document   : outcome
    Created on : 08 Mar 2026, 17:39:06
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Outcome Page</title>
    </head>
    <body>
        <h1>Outcome</h1>
        
        <%
            String comp = (String)pageContext.getServletContext().getInitParameter("comp");
            int num = (Integer)request.getAttribute("num");
            int num2 = (Integer)request.getAttribute("num2");
            String msg = (String)request.getAttribute("msg");
        %>
        
        <table>
            <tr>
                <td>Number:</td>
                <td><%=num%></td>
            </tr>
            <tr>
                <td>Reversed Number</td>
                <td><%=num2%></td>
            </tr>
            <tr>
                <td>Type:</td>
                <td><%=msg%></td>
            </tr>
        </table>
            
            <ol>
                <li>Click <a href="menu.html">here </a>to enter new number.</li>
                <li>Click <a href="summary.jsp">here </a>to get the final summary.</li>
            </ol>
    </body>
</html>
