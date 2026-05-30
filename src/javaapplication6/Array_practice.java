/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication6;

import javax.swing.JFrame;
public class Array_practice 
{

    public static void main(String[] args) 
    {
Test_status frame = new Test_status();
frame.setVisible(true);
        String[] arr={"hello,","how","are","you?"};
        int size=arr.length;
        for(int i=0;i<size;i++)
        {
            System.out.print(" "+arr[i]);
            
           // System.out.print("\nsize of array "+ i +" ");
        }
        
        System.out.println("\n");
            }
    
}
    