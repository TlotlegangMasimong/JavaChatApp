/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poe3;

/**
 *
 * @author RC_Student_Lab
 */
public class POE3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {//Start of a main method
        //Object created for non-static methods under Authentication aub class
        Authentication obj = new Authentication();
        
        //Called out methods from the Authentication sub class
        obj.register();
        obj.login();
        obj.sentMessage();
        obj.printMessages();
        obj.messageManagement();
        obj.searchById();
        obj.deleteByHash();
        obj.longestMessages();
        
    }// End of a main method
}//end of main class
