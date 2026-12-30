# Easy Shop Videogame Store App


## Description of the Project

This is a basic e-commerce app in which users can browse and purchase videogames from different platforms and genres. 
Users can create an account, add games to their shopping cart, and check out, while administrators can manage the store's products and categories.

## Features

- Browse videogames and filter them by category, price, and genre.
- Create an account and manage your personal information.
- Add products to your shopping cart, modify their quantities, or clear the cart.
- Check out and have your order saved in the database.
- Manage products and categories through an administrator account.

## User Stories

- As a customer, I want to browse and filter videogames by platform, price, and genre so that I can easily find games that match my preferences.
- As a customer, I want to add multiple videogames to my shopping cart and modify their quantities so that I can purchase everything in a single order.
- As an administrator, I want to add, update, and delete products and categories so that I can keep the store's catalog organized and up to date.
## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>
- MySQL 8.0.46 and MySQL Workbench: <https://dev.mysql.com/downloads/>
- Insomnia 13.5.0 (optional, for testing API endpoints): <https://insomnia.rest/download>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In MySQL Workbench, run the SQL script located in the database folder to create and populate the database.
3. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
4. Wait for IntelliJ to finish indexing (progress bar at the bottom).
5. Open `src/main/java/org/yearup/ECommerceApplication.java`.
6. Right-click inside the file and choose Run 'ECommerceApplication.main()'.
7. Open index.html inside the capstone-client-videogamestore folder in your browser using a local web server.

### Data and configuration

- The database folder contains the SQL script used to create the database and populate it with sample data.
- All products, categories, users, shopping carts, and orders are stored in the MySQL database.
- The application.properties file contains the backend configuration and database connection settings.
- The backend API runs on http://localhost:8080.
- The included capstone-insomnia-collection.yaml file can be imported into Insomnia to test the API endpoints.

## Technologies Used

- Java 17
- IntelliJ IDEA
- Spring Boot
- MySQL 8.0.46
- Insomnia 13.5.0
- HTML, CSS, and JavaScript



## Database Diagram

![Database diagram](images/DatabaseDiagram.png)

## Demo

![Home Screen](images/HomeScreen.png)

![Login Screen](images/LoginScreen.png)

![User Screen](images/UserScreen.png)

![Cart Screen](images/CartScreen.png)

## A piece of code I am proud of

```java
// Snippet from OrderService class
@Transactional
public Order checkout(int userId) {
    ShoppingCart cart = shoppingCartService.getByUserId(userId);

    if (cart.getItems().isEmpty()) {
        throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Shopping cart is empty");
    }

    Profile profile = profileService.getByUserId(userId);

    if (profile == null) {
        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Profile was not found");
    }

    Order order = new Order();

    order.setUserId(userId);
    order.setDate(LocalDateTime.now());
    order.setAddress(profile.getAddress());
    order.setCity(profile.getCity());
    order.setState(profile.getState());
    order.setZip(profile.getZip());
    order.setShippingAmount(BigDecimal.ZERO);

    Order savedOrder = orderRepository.save(order);

    for (ShoppingCartItem item : cart.getItems().values()) {
        OrderLineItem lineItem = new OrderLineItem();

        lineItem.setOrderId(savedOrder.getOrderId());
        lineItem.setProductId(item.getProductId());
        lineItem.setSalesPrice(item.getProduct().getPrice());
        lineItem.setQuantity(item.getQuantity());
        lineItem.setDiscount(item.getDiscountPercent());

        orderLineItemRepository.save(lineItem);
    }

    shoppingCartService.clearCart(userId);
    return savedOrder;
}
```
The piece of code I'm most proud of is the checkout() method. 
Unlike in the earlier phases, where most of the structure was already provided and I just had to implement the missing logic, 
this feature had to be built from scratch.

What I particularly liked about implementing checkout was how it brought together several features I had worked on throughout the project. 
Instead of writing new logic to retrieve the user's information or manage their shopping cart, 
I was able to reuse the services I had already implemented in previous phases.

Another interesting part was learning how to use the @Transactional annotation to make sure that creating an order, 
saving its individual items, and clearing the shopping cart all happen within a single database transaction. 
If something goes wrong during checkout, the changes can be rolled back instead of leaving incomplete data in the database.

## Future Work

- Implement inventory management to update product stock after checkout and prevent purchases of unavailable products.
- Add payment processing to allow customers to pay for their orders.
- Add an order history page where users can view their previous purchases.
- Allow customers to leave ratings and reviews on products.
- Implement a wishlist so users can save products for future purchases.
- Make the front end responsive so it can accommodate for multiple devices

## Resources


- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>

## Author


- **Fabricio Leonel Baliño @ https://github.com/FabricioB44**

## Thanks

- Thank you to Raymond Maroun for guiding me with Java and pushing me to better document my code!