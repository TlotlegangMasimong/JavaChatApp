/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package poe3;

import java.util.ArrayList;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_Lab
 */
public class AuthenticationNGTest {

    /**
     * Test of userNameCheck method, of class Authentication.
     */
    @Test
    public void testUserNameCheck() {
        System.out.println("userNameCheck");
        String username = "Tlo_t";
        Authentication instance = new Authentication();
        boolean expResult = true;
        boolean result = instance.userNameCheck(username);
        assertEquals(result, expResult);
    }

    /**
     * Test of passwordComplexitiyCheck method, of class Authentication.
     */
    @Test
    public void testPasswordComplexitiyCheck() {
        System.out.println("passwordComplexitiyCheck");
        String password = "Rosebank@123";
        Authentication instance = new Authentication();
        boolean expResult = true;
        boolean result = instance.passwordComplexitiyCheck(password);
        assertEquals(result, expResult);
    }

    /**
     * Test of cellphoneNumberCheck method, of class Authentication.
     */
    @Test
    public void testCellphoneNumberCheck() {
        System.out.println("cellphoneNumberCheck");
        String cellnumber = "0725189261";
        Authentication instance = new Authentication();
        boolean expResult = true;
        boolean result = instance.cellphoneNumberCheck(cellnumber);
        assertEquals(result, expResult);
    }

    /**
     * Test of register method, of class Authentication.
     */
    @Test
    public void testRegister() {
        System.out.println("register");
        Authentication instance = new Authentication();
        instance.register();
    }

    /**
     * Test of login method, of class Authentication.
     */
    @Test
    public void testLogin() {
        System.out.println("login");
        Authentication instance = new Authentication();
        instance.login();
    }

    /**
     * Test of sentMessage method, of class Authentication.
     */
    @Test
    public void testSentMessage() {
        System.out.println("sentMessage");
        Authentication instance = new Authentication();
        instance.sentMessage();
    }

    /**
     * Test of checkMessageId method, of class Authentication.
     */
    @Test
    public void testCheckMessageId() {
        System.out.println("checkMessageId");
        Authentication instance = new Authentication();
        String expResult = "";
        String result = instance.checkMessageId();
        assertEquals(result, expResult);
    }

    /**
     * Test of createMessageHash method, of class Authentication.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String messageId = "";
        int messageNum = 0;
        String messageText = "";
        Authentication instance = new Authentication();
        String expResult = "";
        String result = instance.createMessageHash(messageId, messageNum, messageText);
        assertEquals(result, expResult);
    }

    /**
     * Test of returnTotalMessages method, of class Authentication.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        Authentication instance = new Authentication();
        int expResult = 0;
        int result = instance.returnTotalMessages();
        assertEquals(result, expResult);
    }

    /**
     * Test of printMessages method, of class Authentication.
     */
    @Test
    public void testPrintMessages() {
        System.out.println("printMessages");
        Authentication instance = new Authentication();
        instance.printMessages();
    }

    /**
     * Test of messageManagement method, of class Authentication.
     */
    @Test
    public void testMessageManagement() {
        System.out.println("messageManagement");
        Authentication instance = new Authentication();
        instance.messageManagement();
    }

    /**
     * Test of searchById method, of class Authentication.
     */
    @Test
    public void testSearchById() {
        System.out.println("searchById");
        Authentication instance = new Authentication();
        instance.searchById();
    }

    /**
     * Test of deleteByHash method, of class Authentication.
     */
    @Test
    public void testDeleteByHash() {
        System.out.println("deleteByHash");
        Authentication instance = new Authentication();
        instance.deleteByHash();
    }

    /**
     * Test of getLongestMessage method, of class Authentication.
     */
    @Test
    public void testGetLongestMessage() {
        System.out.println("getLongestMessage");
        ArrayList<String> messages = null;
        String expResult = "";
        String result = Authentication.getLongestMessage(messages);
        assertEquals(result, expResult);
    }

    /**
     * Test of longestMessages method, of class Authentication.
     */
    @Test
    public void testLongestMessages() {
        System.out.println("longestMessages");
        Authentication instance = new Authentication();
        instance.longestMessages();
    }
    
}
