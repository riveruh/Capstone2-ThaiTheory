# Thai Theory - Capstone 2

## Project Overview

For my second capstone, I decided to create a POS application for a Thai restaurant called Thai Theory. The restaurant specializes in customizable noodle and rice bowls.

Customers will be able to choose their dish, size, proteins, toppings, sauces, and spice level. They can also add drinks and spring rolls to their order.

The goal is to replace paper orders with an application that keeps track of what customers order, calculates their total, and saves a receipt after checkout.

## Requirements

- Start a new order or exit the application.
- Offer four different dishes in three sizes.
- Let customers customize their bowls and request extra toppings.
- Calculate prices based on size, proteins, and premium toppings.
- Allow customers to choose their sauces and spice level.
- Offer drinks and spring rolls.
- Allow multiple items in an order.
- Allow customers to purchase drinks or sides without a bowl.
- Display the order details and total before checkout.
- Prevent customers from checking out with an empty order.
- Allow customers to confirm or cancel their order.
- Save receipts for confirmed orders.
- Return to the home screen after checkout or cancellation.

## Menu and Pricing

### Bowls

- Pad Thai
- Pad See Ew
- Thai Fried Rice
- Drunken Noodles

| Size | Base Price |
|---|---:|
| Small | $3.50 |
| Medium | $7.50 |
| Large | $9.50 |

### Proteins

- Chicken
- Beef
- Pork
- Shrimp
- Tofu
- Duck

| Size | Protein | Extra Protein |
|---|---:|---:|
| Small | $1.00 | $0.50 |
| Medium | $2.00 | $1.00 |
| Large | $3.00 | $1.50 |

### Premium Toppings

- Fried egg
- Cashews
- Crispy wontons
- Bamboo shoots

| Size | Premium | Extra Premium |
|---|---:|---:|
| Small | $0.75 | $0.30 |
| Medium | $1.50 | $0.60 |
| Large | $2.25 | $0.90 |

### Regular Toppings

- Bean sprouts
- Green onions
- Carrots
- Thai basil
- Broccoli
- Bell peppers
- Cabbage
- Mushrooms
- Cilantro

Regular toppings are free, including extra portions.

### Sauces

- Peanut sauce
- Sweet chili sauce
- Tamarind sauce
- Soy sauce
- Fish sauce
- Sriracha

All sauces are included in the bowl price.

### Included Sides

- Lime wedges
- Crushed peanuts

### Spice Levels

I chose spice levels as my special customization option because I thought it fit the restaurant well.

- No spice
- Mild
- Medium
- Hot
- Thai hot

There is no additional charge for changing the spice level.

### Drinks

- Thai iced tea
- Thai iced coffee
- Coconut water
- Jasmine tea

| Size | Price |
|---|---:|
| Small | $2.00 |
| Medium | $2.50 |
| Large | $3.00 |

### Main Sides

- Vegetable spring rolls
- Chicken spring rolls

Both options cost $1.50.

## How the Application Will Work

When the application starts, the customer will see a home screen where they can start a new order or exit.

Once they start an order, they can add a bowl, drink, or side. If they choose a bowl, they will go through the different customization options, starting with the dish and size and ending with their preferred spice level.

After adding an item, they will return to the order screen, where they can see what they have ordered so far and continue adding items. The newest items will appear at the bottom of the order.

When they are ready to check out, the application will display their full order and total price. They can either confirm or cancel.

If they confirm, a receipt will be saved. If they cancel, the order will be cleared without creating a receipt. Both options will take them back to the home screen.

## Things I Want to Test

### Small Pad Thai with regular toppings

- Small Pad Thai
- Bean sprouts
- Green onions
- Tamarind sauce
- Mild spice

$3.50 + $0.00 = $3.50

The total should stay at $3.50 since none of the customizations cost extra.

### Medium Pad See Ew with chicken

- Medium Pad See Ew
- Chicken
- Broccoli
- Soy sauce

$7.50 + $2.00 = $9.50

The total should be $9.50 since chicken is the only additional charge.

### Large Drunken Noodles with extra toppings

- Large Drunken Noodles
- Beef
- Extra beef
- Fried egg
- Extra fried egg

$9.50 + $3.00 + $1.50 + $2.25 + $0.90 = $17.15

I want to make sure the application charges correctly for extra protein and premium toppings.

### Ordering a full meal

- Medium Thai Fried Rice
- Shrimp
- Cashews
- Medium Thai iced tea
- Vegetable spring rolls

$7.50 + $2.00 + $1.50 + $2.50 + $1.50 = $15.00

All three items should appear in the order with a total of $15.00.

### Ordering without a bowl

- Large Thai iced coffee
- Chicken spring rolls

$3.00 + $1.50 = $4.50

The customer should still be able to check out without purchasing a bowl.

### Ordering multiple bowls

- Small Pad Thai with tofu
- Medium Pad See Ew with chicken

($3.50 + $1.00) + ($7.50 + $2.00) = $14.00

Both bowls should appear separately with a total of $14.00.

### Canceling an order

Add a few items and cancel the order. Everything should be cleared, no receipt should be created, and the application should return to the home screen.

### Saving a receipt

Place an order and confirm it at checkout. A receipt should appear in the receipts folder with the correct items, customizations, and total.

The filename should follow the format `yyyyMMdd-HHmmss.txt`.

### Checking out with an empty order

Start an order and try to check out without adding anything. The application should let the customer know that their order is empty.

## Classes

These are the classes I plan to use based on my initial UML. I might make some changes as I work through the project.

| Class | Fields | Purpose |
|---|---|---|
| Program | None | Starts the application |
| UserInterface | Scanner, current order | Handles menus and customer input |
| MenuItem | None for now | Defines common methods for items |
| ThaiBowl | Dish type, size, toppings, sauces, sides, spice level | Stores bowl customizations and calculates the price |
| Topping | Name, category, extra | Stores topping information and calculates its price |
| Drink | Flavor, size | Stores drink information and calculates its price |
| Side | Type | Stores the type of spring roll and its price |
| Order | List of menu items | Keeps track of items and calculates the total |
| ReceiptManager | None for now | Creates and saves receipts |

## Class Relationships and Design

### Inheritance

I decided to make MenuItem an abstract class that ThaiBowl, Drink, and Side will extend since they are all items that customers can purchase.

Each class will have its own version of `getPrice()` and `getDescription()` because they have different pricing rules and information.

I don't think I need a separate class for every Thai dish since they all follow the same pricing and customization rules. Instead, I can have one ThaiBowl class and store the dish type as a variable.

### Polymorphism

I want to store bowls, drinks, and sides together in a `List<MenuItem>` inside the Order class instead of creating three separate lists.

This will allow me to loop through the items and call `getPrice()` on each one to calculate the total.

### Composition

A ThaiBowl has a list of toppings, and an Order has a list of menu items. Both are examples of has-a relationships.

### Encapsulation

I'll keep my fields private and use constructors, getters, setters, and other methods where needed. I want each class to handle its own responsibilities so that I don't end up putting everything into UserInterface.

### How the Classes Work Together

Program will start UserInterface, which will handle the menus and keep track of the current order.

UserInterface will create bowls, drinks, and sides depending on what the customer selects.

Order will keep track of those items, and ReceiptManager will use the order information to save a receipt once the customer confirms.

I want to build on what we've learned over the past few weeks, especially inheritance, polymorphism, encapsulation, ArrayLists, file handling, and JUnit testing.

I also want to focus on breaking my code into smaller methods and keeping everything organized.

## Initial UML

- [Initial UML image](initial-uml.png)
- [Mermaid source](initial-uml.mmd)

## Extra Ideas

If I have enough time, I'd like to add a couple of signature bowls to the menu.

- Chicken Pad Thai
- Bangkok Fire Bowl

These would come with toppings already selected, but customers could still add or remove ingredients if they wanted to.

I'll work on this after I finish and test the main requirements.