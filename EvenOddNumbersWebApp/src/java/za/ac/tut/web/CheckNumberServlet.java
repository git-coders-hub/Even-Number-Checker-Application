/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package za.ac.tut.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import za.ac.tut.ejb.bl.EvenNumberManagerLocal;

/**
 *
 * @author Lenovo
 */
public class CheckNumberServlet extends HttpServlet {
@EJB EvenNumberManagerLocal em;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        int num = Integer.parseInt(request.getParameter("num"));
        String url = "outcome.jsp";
        
        if(Integer.toString(num).length() != 3){
            url = "invalid_input.jsp";
        }
        
        
        int num2 = em.reverseNumber(num);
        String msg = em.isEvenMsg(num);
        
        request.setAttribute("num2", num2);
        request.setAttribute("msg", msg);
        request.setAttribute("num", num);
        
        updateSession(session,num,num2);
        
        RequestDispatcher dp = request.getRequestDispatcher(url);
        dp.forward(request, response);
    }

    private void updateSession(HttpSession session, int num, int num2) {
        int count = (Integer)session.getAttribute("count");
        count++;
        List<Integer> evenList = (List<Integer>)session.getAttribute("evenList");
        List<Integer> oddList = (List<Integer>)session.getAttribute("evenList");
        
        if(num%2 == 0){
            evenList.add(num);
        } else {
            oddList.add(num);
        }
        
        session.setAttribute("count", count);
        session.setAttribute("evenList", evenList);
        session.setAttribute("oddList", oddList);
    }

    

}
