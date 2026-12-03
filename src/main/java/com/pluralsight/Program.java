package com.pluralsight;

import com.pluralsight.ui.UserInterface;

/*
Starting point of the application.
Creates a UserInterface object and displays the home screen.
*/
public class Program {
    public static void main(String[] args) {

        // Creates a UserInterface object to handle the menus and customer input.
        UserInterface userInterface = new UserInterface();

        // Starts the application by displaying the home screen.
        userInterface.displayHomeScreen();
    }
}
