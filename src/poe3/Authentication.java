/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe3;

import java.util.ArrayList;
import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author RC_Student_Lab
 */
class Authentication {//Start of sub class
    //Storage and a placeholder for user information
    String registeredUser;
    String registeredPassword;
    String registeredPhone;
    ArrayList<String> disregardMessage = new ArrayList<>();
    ArrayList<String> storeMessage = new ArrayList<>();
    ArrayList<String> sentMessage = new ArrayList<>();
    ArrayList<String> reciepientPhone = new ArrayList<>();
    ArrayList<String> hashID = new ArrayList<>();
    ArrayList<String> uniqueMessageID = new ArrayList<>();
    Random random = new Random();
    
    public boolean userNameCheck(String username){//Start of method for name validation
        if(username.contains("_") && username.length()<= 5 ){
            return true; 
        }else{
            //JOptionPane.showMessageDialog(null, "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.", "Registration", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }//end of method for name validation
    
    public boolean passwordComplexitiyCheck(String password){//Start of method for password validation
        if(password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.\\S+$)(?=.*[0-9])(?=.*[@$!%?&]).{8,}$")){
            return true;
        }else{
            //JOptionPane.showMessageDialog(null,"Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character"); 
            return false;
        }
    }//end of method for password validation
    
    public boolean cellphoneNumberCheck(String cellnumber){//Start of method for cellphone validation
        if(cellnumber.matches("(\\+27|0)[6-8][0-9]{8}$")){
            return true;
        }else{
           //JOptionPane.showMessageDialog(null,"Cellphone number incorrectly formatted or does not contain international code");
           return false;
        }
    }//end of method for cellphone validation
   
    public void register (){//Sart of register method
        //User input to register
        String firstName = JOptionPane.showInputDialog(null, "Enter your name to register:", "Registration", JOptionPane.INFORMATION_MESSAGE);
        String lastName = JOptionPane.showInputDialog(null, "Enter your surname to register:", "Registration", JOptionPane.INFORMATION_MESSAGE);
        String userName;
        String userPassword;
        String userCellNumber;
          
          //a WHILE LOOP for Username
          do{
              userName = JOptionPane.showInputDialog(null, "Enter your username to register: Username must contain an underscore('_') and is no more than 5 characters in length","Registration", JOptionPane.INFORMATION_MESSAGE);
              if (userName == null){
                  return;
              }
              if (!userNameCheck(userName)) {
                  JOptionPane.showMessageDialog(null, "Invalid username","Registration", JOptionPane.ERROR_MESSAGE);
              }
          } while (!userNameCheck(userName));
          registeredUser = userName;
          
          //a WHILE LOOP for Password
          do{
              userPassword = JOptionPane.showInputDialog(null, "Enter your password to register: Password must contain at least eight characters", "Registration", JOptionPane.INFORMATION_MESSAGE);
              if (userPassword == null){
                  return;
              }
              if (!passwordComplexitiyCheck(userPassword)) {
                  JOptionPane.showMessageDialog(null, "Weak password","Registration", JOptionPane.ERROR_MESSAGE);
              }
          } while (!passwordComplexitiyCheck(userPassword));
          registeredPassword = userPassword;
          
          //a WHILE LOOP for cellphone number
          do{
              userCellNumber = JOptionPane.showInputDialog(null, "Enter your SA cellphone number to register: (+27/0XXXXXXXX)", "Registration", JOptionPane.INFORMATION_MESSAGE);
              if (userCellNumber == null){
                  return;
              }
              if (!cellphoneNumberCheck(userCellNumber)) {
                  JOptionPane.showMessageDialog(null, "Invalid cellphone","Registration", JOptionPane.ERROR_MESSAGE);
                  userCellNumber = JOptionPane.showInputDialog(null, "Re-enter cellphone", "Registration", JOptionPane.INFORMATION_MESSAGE);
              }
          }while (!cellphoneNumberCheck(userCellNumber));
           registeredPhone = userCellNumber;
           JOptionPane.showMessageDialog(null, "Name: " + firstName + "\nSurname: " + lastName + " \nUsername: " + userName);
          }//end of registering method
   
         
    
    public void login (){//Start of login method
        //Login condition if the user doesn't put anything
        if(registeredUser == null && registeredPassword == null){
             //JOptionPane.showMessageDialog(null, "Type in your username,please ensure that your username contains an underscore and is no more than 5 characters in length", "Registration", JOptionPane.ERROR_MESSAGE);
             return;
       }//End of condition if user doesn't put anything 
        
        //User input to login
        String userName = JOptionPane.showInputDialog(null, "Enter your username to login", "Login", JOptionPane.INFORMATION_MESSAGE);
        String userPassword = JOptionPane.showInputDialog(null, "Enter your password to login:", "Login", JOptionPane.INFORMATION_MESSAGE);
        
        //Condition to login so the user can go through
        if(userName.equals(registeredUser) && userPassword.equals(registeredPassword) ){
            String[] options = {"Send message", "Message Management", "Quit"};
            int choices = JOptionPane.showOptionDialog(null, "Welcome to QuickChat: \n Choose an option", "Options", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[2]);
            
            switch (choices) {
                case 0 ->
                    sentMessage();
                case 1 ->
                    JOptionPane.showMessageDialog(null, "Coming soon");
                case 2 ->
                    System.exit(0);
            }
        }else {
            JOptionPane.showMessageDialog(null, "Username or password is incorrect, please try again","Login", JOptionPane.ERROR_MESSAGE);
        }//end of condition to login
        }//end of login method
    
    public void sentMessage () {//Start of method
        String recipientNumber;
        do {
            recipientNumber = JOptionPane.showInputDialog(null,"Enter recipient number", "Login", JOptionPane.INFORMATION_MESSAGE);
            if (recipientNumber == null) {
                return;
            }
            
            if (!cellphoneNumberCheck(recipientNumber)){
                JOptionPane.showMessageDialog(null, "Invalid recipient number", "Login", JOptionPane.ERROR_MESSAGE);
            }
        } while (!cellphoneNumberCheck(recipientNumber));
        
        reciepientPhone.add(recipientNumber);
        
        String messageNumber = JOptionPane.showInputDialog(null, "How many messages do you want to send?", "Messages", JOptionPane.QUESTION_MESSAGE);
        if(messageNumber == null){
            return;
        }
        
        try{
            int messageCount = Integer.parseInt(messageNumber);
            for(int z = 0; z < messageCount; z++ ){
                String message;
                do{
                    message = JOptionPane.showInputDialog(null, String.format("Enter your message: %d of %d: [It must not exceed 250 characters]", z + 1, messageCount,"Messages", JOptionPane.INFORMATION_MESSAGE)).toUpperCase();
                    if(message == null) return;
                    if(message.length() >= 250){
                       JOptionPane.showMessageDialog(null, "Message exceeds 250 characters. Please shorten it.", "Error", JOptionPane.ERROR_MESSAGE);                      
                    }
                    
                }while (message.length() >= 250);
                
                String[] options = {"Send", "Store", "Disregard"};
                int actions = JOptionPane.showOptionDialog(null,"What do you want to do with  this mesaage?", "Message action", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
                
                String id = checkMessageId();
                JOptionPane.showMessageDialog(null, id);
                
                switch(actions){
                    case 0 -> {
                        sentMessage.add(message);
                        uniqueMessageID.add(id);
                        reciepientPhone.add(recipientNumber);
                        String hash = createMessageHash(id, messageCount, message);
                        hashID.add(hash);
                        
                        JOptionPane.showMessageDialog(null, "Message sent successfully ! \n Message ID: " + id + "\n Hash ID: " + hash);
                    }
                    case 1 -> {
                        storeMessage.add(message);
                        JOptionPane.showMessageDialog(null, "Message stored successfully !");
                    }
                    case 2 -> {
                        disregardMessage.add(message);
                        JOptionPane.showMessageDialog(null, "Message disregard succesfully !");
                    } 
                    default ->{
                        return;
                    }
                }
                
            }
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, "Please enter the valid number", "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        printMessages();
        JOptionPane.showMessageDialog(null, "Total Message sent: " + returnTotalMessages());
    }//end of method
    
    public String checkMessageId(){//Start of method
        String Id;
        
        do{
           int firstNum = 1 + random.nextInt(9);
           int remainingNum = random.nextInt(1_000_000_000);
           
           Id = firstNum + String.format("%09d", remainingNum);
        }while(uniqueMessageID.contains(Id));
        return Id;
    }//end of method
    
    public String createMessageHash(String messageId, int messageNum, String messageText){//Start of method
        String[]words = messageText.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord = words.length > 1 ? words[words.length - 1] : words[0];
        return messageId.substring(0, 2) + ":" + messageNum + ":" + (firstWord + lastWord);

    }//end of method
    
    public int returnTotalMessages(){//Start of method
        return sentMessage.size();
    }//end of method
    
    public void printMessages(){//Start of method
        if(sentMessage.isEmpty()){
           JOptionPane.showMessageDialog(null, "No message was entered");
           return;
        }
        
        StringBuilder display = new StringBuilder("\n*** SENT MESSAGES ***\n");
        for(int i = 0; i < sentMessage.size(); i++){
            display.append("Messgae: ").append(i + 1).append(":\n")
                   .append("Message HASH ID: ").append(hashID.get(i)).append("\n")
                   .append("Message ID: ").append(uniqueMessageID.get(i)).append("\n")
                   .append("Message content: ").append(sentMessage.get(i)).append("\n")
                   .append("Reciepient: ").append(reciepientPhone.get(0)).append("\n")
                   .append("------------------------------\n");            
        }
        
        JOptionPane.showMessageDialog(null, display.toString());
    }//end of method
    
    //Part 3
    public void messageManagement(){//Start of method
        String[] options = {"Search ID", "Delete by Hash", "Longest Message", "Show all sent messages"};
        int action = JOptionPane.showOptionDialog(null,"Message Management", "Management", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
        
        switch (action) {
             case 0 ->
                    searchById();
             case 1 ->
                    deleteByHash();
             case 2 ->
                    printMessages();
             case 3 ->
                    longestMessages();
        }
    }//end of method
    
    public void searchById () {//Start of method
        
        if(uniqueMessageID.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No unique ID to search");
        }
        
        String uniqueId = JOptionPane.showInputDialog(null, "Enter unique number you want to search");
        if (uniqueId == null) {
            return;
        }
        
        int id = uniqueMessageID.indexOf(uniqueId);
        
        if (id == -1) {
            JOptionPane.showMessageDialog(null, "The position is not define");
        }
        
        StringBuilder display = new StringBuilder("\n*** SENT MESSAGES ***\n");
        
        display.append("Messgae: ").append(id).append(":\n")
                .append("Message HASH ID: ").append(hashID.get(id)).append("\n")
                .append("Message ID: ").append(uniqueMessageID.get(id)).append("\n")
                .append("Message content: ").append(sentMessage.get(id)).append("\n")
                .append("Reciepient: ").append(reciepientPhone.get(id)).append("\n")
                .append("------------------------------\n");            
        
        JOptionPane.showMessageDialog(null, display.toString());
    }//end of method
    
    public void deleteByHash () {//Start of method
        if(hashID.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hashId to usee to delete message details");
        }
        
        String hash = JOptionPane.showInputDialog(null, "Enter hashID to delete a message");
        if (hash == null) {
            return;
        }
        
        int index = hashID.indexOf(hash);
        if (index != -1) {
            disregardMessage.add (sentMessage.get(index));
            sentMessage.remove(index);
            reciepientPhone.remove(index);
            uniqueMessageID.remove(index);
            hashID.remove(index);
            
            JOptionPane.showMessageDialog(null, "Message successfully deleted", null, JOptionPane.DEFAULT_OPTION);
        } else {
            JOptionPane.showMessageDialog(null, "Message does not exist with this hash!", null, JOptionPane.ERROR_MESSAGE);
        } 
    }//end of method
    
    //Displaying longest Message
    public static String getLongestMessage (ArrayList<String> messages) {//Start of method
        String longest = " ";
        for (String message : messages){
            if (message.length() > longest.length()){
                longest = message;
            }
        }
        return longest;
    }//end of method
    
    public void longestMessages(){//Start of method
        sentMessage.add("Hello");
        sentMessage.add("This is a longer message");
        sentMessage.add("Hi");
        
        JOptionPane.showMessageDialog(null, "Longest message: " + getLongestMessage(sentMessage));
    }//end of method
}//End of class

