# 🍔 Foodies – Java Full Stack Food Delivery Web Application

Foodies is a Java-based food delivery web application that allows customers to explore restaurants, browse food menus, manage their shopping cart, and place food orders. It is developed using Java, Servlets, JSP, JDBC, and MySQL, with an interactive frontend built using HTML, CSS, and JavaScript.

## 🚀 Project Overview

The application provides a customer-facing food ordering experience with a simple and user-friendly interface. It follows a layered architecture to separate request handling, business logic, database operations, and data models.

## 🛠️ Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | HTML, CSS, JavaScript |
| Backend | Core Java, Java Servlets, JSP |
| Database | MySQL |
| Database Connectivity | JDBC |
| Architecture | DAO Pattern |
| Application Server | Apache Tomcat 11 |
| IDE | Eclipse IDE |
| Java Version | Java 21 |

## ✨ Key Features

- **User Registration and Login:** Customer account creation and authentication.
- **Restaurant Browsing:** Explore available restaurants and their details.
- **Dynamic Menu Display:** View food items and prices associated with restaurants.
- **Shopping Cart:** Add items, update quantities, and remove items.
- **Cart Validation:** Prevent adding items from different restaurants to the same cart.
- **Checkout:** Review order details and provide delivery information.
- **Order Placement:** Persist orders and their associated items in MySQL.
- **Delivery Address Management:** Save and update customer delivery details.
- **Order Address Snapshot:** Preserve delivery details with the order so later profile changes do not overwrite historical order information.

## 🏗️ Project Architecture

The project follows a layered structure:

1. **Controller Layer:** Java Servlets handle incoming HTTP requests and coordinate application operations.
2. **DAO Layer:** Defines interfaces for database operations.
3. **DAO Implementation Layer:** Implements database operations using JDBC.
4. **Model Layer:** Contains Java classes representing application entities.
5. **Utility Layer:** Provides database connectivity and supporting utilities.
6. **View Layer:** JSP, HTML, CSS, and JavaScript provide the user interface.

## 🗂️ Project Structure

```text
Foodies/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/tap/
│       │       ├── controller/
│       │       ├── dao/
│       │       ├── daoImpl/
│       │       ├── model/
│       │       └── utility/
│       │
│       └── webapp/
│           ├── css/
│           ├── js/
│           ├── images/
│           ├── WEB-INF/
│           └── *.html / *.jsp
│
├── .gitignore
└── README.md
```

*Note: The structure above illustrates the intended package organization. Adjust folder names to match the actual repository.*

## 🗄️ Database Design

The application uses MySQL to store customer, restaurant, menu, order, and order-item information.

Main database tables:

- `user`
- `restaurant`
- `menu`
- `ordertable`
- `orderitem`

The database uses primary keys and foreign keys to maintain relationships between customers, restaurants, menus, orders, and order items.

## 🔄 Transaction Management

JDBC transactions are used during order placement to maintain consistency between the order record and its associated order items.

The transaction uses commit and rollback operations so that incomplete order operations can be rolled back in case of failure.

## ⚙️ Prerequisites

Before running the project, install and configure:

- Java Development Kit (JDK 21)
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 11
- MySQL Server
- MySQL JDBC Driver
- JBCrypt library

## ▶️ Setup and Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/Anil3947/Foodies.git
   ```

2. Import the project into Eclipse.

3. Configure Apache Tomcat 11 in Eclipse.

4. Create the MySQL database and required tables using the project's database schema.

5. Configure the JDBC connection URL and username in the database connection utility.

6. Set the database password using the `FOODSTORE_DB_PASSWORD` environment variable.

7. Ensure the required JDBC and JBCrypt JAR files are available in the project build path and deployment libraries.

8. Run the project on Apache Tomcat.

## 🔮 Future Enhancements

- Integration with an online payment gateway.
- Live order tracking.
- Customer ratings and reviews.
- Improved order status notifications.

## 👨‍💻 Developer

**Anil Kumar**

Java Full Stack Development Project

GitHub: [Anil3947](https://github.com/Anil3947)

---

*Foodies – Bringing restaurant food ordering into one simple web application.*
