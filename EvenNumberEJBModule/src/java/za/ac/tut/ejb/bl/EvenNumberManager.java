/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatelessEjbClass.java to edit this template
 */
package za.ac.tut.ejb.bl;

import javax.ejb.Stateless;

/**
 *
 * @author Lenovo
 */
@Stateless
public class EvenNumberManager implements EvenNumberManagerLocal {

    @Override
    public int reverseNumber(int num) {
        int newNum = 0;
        
        while(num > 0){
            int digit = num%10;
            newNum = newNum *10 + digit;
            num = num/10;
        }
        return newNum;
    }

    @Override
    public String isEvenMsg(int num) {
        String msg;
        if(num%2 == 0){
            msg = "Even";
        } else {
            msg="Odd";
        }
        return msg;
    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
}
