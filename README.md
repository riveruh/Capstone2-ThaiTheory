# Thai Theory 🍜

Thai Theory is a Java console application that simulates an ordering system for a Thai restaurant. I created this project for my second capstone during my Application Development training at Year Up United.

I chose a Thai restaurant because I wanted to create something different while still meeting the requirements of the original food shop assignment.

## Features

- Build customizable Thai bowls in three different sizes.
- Choose from four different Thai dishes.
- Add proteins, premium toppings, regular toppings, and extra portions.
- Customize sauces, included sides, and spice levels.
- Order drinks and spring rolls.
- Choose from two customizable signature bowls.
- Add multiple items to an order.
- View order details and automatically calculated prices.
- Confirm or cancel an order.
- Save completed orders as timestamped text receipts.
- Handle invalid menu selections.

## Menu

### Thai Bowls

- Pad Thai
- Pad See Ew
- Thai Fried Rice
- Drunken Noodles

| Size | Base Price |
| --- | --- |
| Small | $3.50 |
| Medium | $7.50 |
| Large | $9.50 |

### Signature Bowls

- Signature Chicken Pad Thai — $9.50
- Bangkok Fire Bowl — $12.50

Both signature bowls come with predefined ingredients that customers can add to or remove before placing their order.

### Drinks and Sides

- Thai iced tea
- Thai iced coffee
- Coconut water
- Jasmine tea
- Vegetable spring rolls
- Chicken spring rolls

## Project Structure

| Class | Responsibility |
| --- | --- |
| Program | Starts the application |
| UserInterface | Handles menus and customer input |
| MenuItem | Abstract parent class for orderable items |
| ThaiBowl | Manages bowl ingredients and pricing |
| Topping | Represents toppings and extra portion prices |
| Drink | Handles drink sizes and pricing |
| Side | Represents separately ordered sides |
| Order | Stores menu items and calculates order totals |
| ReceiptManager | Saves completed orders to text files |
| SignatureBowlFactory | Creates predefined signature bowls |

## Object-Oriented Design

I used an abstract MenuItem class because bowls, drinks, and sides all need to provide a price and description, even though they calculate and display that information differently.

Inheritance allows these classes to share a common parent type, while polymorphism allows the Order class to store different menu items in the same list.

I also used composition because an order contains menu items, and a Thai bowl contains toppings. These relationships made more sense than creating additional inheritance hierarchies.

For the signature bowls, I decided to use a factory class instead of creating separate subclasses. Both signature bowls use the same pricing and customization logic as regular bowls, so their main difference is their starting ingredients.

## UML Diagrams

### Initial Design

![Initial UML](docs/initial-uml.png)

### Final Design

![Final UML](docs/final-uml.png)

The final diagram reflects changes made throughout development, including the signature bowl factory and additional customization methods.

## Technologies Used

- Java 24
- Maven
- JUnit 5
- IntelliJ IDEA
- Git and GitHub
- Mermaid

## How to Run

1. Clone this repository:

   ```bash
   git clone https://github.com/riveruh/Capstone2-ThaiTheory.git
   ```

2. Open the project in IntelliJ IDEA.
3. Make sure Java 24 is configured as the project SDK.
4. Allow Maven to load the project dependencies.
5. Open `Program.java` in `src/main/java/org/example`.
6. Run the main method.

## Testing

The project currently has 46 passing JUnit tests covering:

- Bowl pricing
- Topping and extra portion pricing
- Drink and side pricing
- Order totals
- Signature bowl customization
- Receipt creation and storage

I also manually tested the ordering process, invalid inputs, duplicate selections, order cancellation, and checkout.

To run the tests, use the Maven tool window in IntelliJ and run the `clean test` goal.

## Receipts

When an order is confirmed, the application saves a receipt in the `receipts` folder using the following filename format:

`yyyyMMdd-HHmmss.txt`

Each receipt includes the date, ordered items, selected ingredients, individual prices, and final order total.

## Future Improvements

- Allow customers to edit items already added to an order.
- Add more signature recipes.
- Create a graphical user interface.
- Store menu items and order history in a database.

## Author

Nicole Rivera

Year Up United — Application Development

Capstone 2 | December 2026
