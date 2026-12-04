# Pizza Crisp

- A Java-based pizza ordering system that allows customers to customize their pizzas, manage their orders, and complete checkout.

## Description of the Project

- Pizza Crisp is a Java application that simulates a pizza restaurants ordering system. 
  Customers can customize their pizzas by selecting different crusts, sizes, toppings, sauces, and stuffed crust options. 
  Customers can also add drinks and garlic knots to their orders. 
  The application automatically calculates the total price, allows customers to review their orders, and generates a receipt on checkout. 
  This application provides a simple and convenient way for customers to customize and manage their orders. 

## Class Diagram

![Class Diagram](images/the-pizza-class-diagram.png)

[Download Class Diagram](images/the-pizza-class-diagram.drawio)

## Features

- Start a new order.
- Customize pizzas with four crust types and three pizza sizes.
- Select multiple meat and cheese toppings with the option to add extra portions.
- Choose regular toppings, sauces, and stuffed crust at no additional cost.
- Add drinks with different sizes and flavors.
- Add garlic knots as a side item.
- View current order details and automatically calculated prices.
- Review and confirm orders at checkout.
- Automatically generate and save receipt files.
- Cancel an order and return to the home screen.
- User input and display error messages for invalid selections.
- Calculate prices and organize order details.

## User Stories

- As a customer, I want to start a new order so that I can order food and drinks.
- As a customer, I want to select my pizza size and crust so that I can customize my pizza.
- As a customer, I want to select meat and cheese toppings with the option to add extra portions so that I can customize my pizza.
- As a customer, I want to select regular toppings, sauces, and stuffed crust so that I can customize my pizza.
- As a customer, I want to select a drink size and flavor so that I can have a drink with my order.
- As a customer, I want to add garlic knots to my order so that I can have a side item with my order.
- As a customer, I want to view my order details and total price so that I can know my selections and how much my order costs before checking out.
- As a customer, I want to confirm my order so that I can receive a receipt of my order.
- As a customer, I want to be able to cancel my current order so that I can start over if I change my mind.
- As a user, I want an Informational README so that I can understand the application's purpose, features, and how to run it.

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/Program.java`.
5. Right-click inside the file and choose Run 'Program.main()'.

### Data and configuration

- The receipts folder is automatically created at the project root if it does not already exist.
- No additional data files or manual configuration are required.

## Technologies Used

- Java 17
- IntelliJ IDEA

## Demo

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](images/pizza-crisp-main-menu-demo.png)

![Add Pizza](images/pizza-crisp-add-pizza-demo.gif)

![Add Drink](images/pizza-crisp-add-drink-demo.gif)

![Add Garlic Knot](images/pizza-crisp-add-garlic-knot-demo.gif)

![Checkout](images/pizza-crisp-checkout-demo.gif)

![Cancel Order](images/pizza-crisp-cancel-order-demo.gif)

![Receipt](images/pizza-crisp-receipt-demo.png)

## A piece of code I am proud of

- This code performs the same process four times but stores different types of toppings in separate String variables. 
  It uses .filter with instanceof to separate the toppings by their type 
  and .map to convert each topping into a String using toString. 
  Finally, it uses .collect with Collectors.Joining to join the topping names together, separating them with commas.


- I chose this piece of code because I liked how Streams worked and wanted to become more comfortable using them. 
  Throughout my project, I implemented streams wherever I could to gain more practice in understanding of how they work.

```
String meats = toppings.stream()
        .filter(topping -> topping instanceof Meat)
        .map(topping -> topping.toString())
        .collect(Collectors.joining(", "));

String cheese = toppings.stream()
        .filter(topping -> topping instanceof Cheese)
        .map(topping -> topping.toString())
        .collect(Collectors.joining(", "));

String regularTopping = toppings.stream()
        .filter(topping -> topping instanceof RegularTopping)
        .map(topping -> topping.toString())
        .collect(Collectors.joining(", "));

String sauce = toppings.stream()
        .filter(topping -> topping instanceof Sauce)
        .map(topping -> topping.toString())
        .collect(Collectors.joining(", "));
```

## Future Work

- If I had more time I would love to do the bonus because I feel it would serve as a good challenge
- I would do more unit testing to make sure the code is working as expected 
- Add a back bottom if user didn't mean to select a bottom

## Resources

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- https://www.geeksforgeeks.org/java/stream-in-java/
- https://www.geeksforgeeks.org/java/java-8-streams-collectors-joining-method-with-examples/
- https://www.geeksforgeeks.org/java/java-collectors/
- https://www.geeksforgeeks.org/java/create-unique-files-with-timestamp-in-java/
- https://www.geeksforgeeks.org/java/file-createnewfile-method-in-java-with-examples/
- https://raymaroun.github.io/yearup-java-fall2026/week-08/reference/requirements-checklist.html

## Author

- **Maalik McCutchen**

## Thanks

- Thank you to Raymond for providing so much feedback to me in my first capstone I have taken the steps even further
  in this project due to your feedback, thank you!

- Thank you to Adrian for asking so many questions about your code. It has helped me test my own logic and think about situations I might not have thought about.

- Thank you to Zion for asking for help when you're stuck. It helps me test my logic and work through problems together.

- Thank you to Jamison for also asking questions and venting whenever you needed. It helped us find ways to 
  encourage each other to keep going during this whole coding academy.