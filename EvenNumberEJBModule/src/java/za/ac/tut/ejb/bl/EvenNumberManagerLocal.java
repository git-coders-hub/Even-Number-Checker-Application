/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/SessionLocal.java to edit this template
 */
package za.ac.tut.ejb.bl;

import javax.ejb.Local;

/**
 *
 * @author Lenovo
 */
@Local
public interface EvenNumberManagerLocal {
    int reverseNumber(int num);
    String isEvenMsg(int num);
}
