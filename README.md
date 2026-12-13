# Foodies

**Foodies** (`FoodStore`) is a Java Dynamic Web Project built in Eclipse for browsing food items, managing orders, and handling checkout using Servlets, JavaScript, and a relational database.

## Tech Stack

- **Backend:** Java, Servlets (JDBC / DAO pattern)
- **Frontend:** JSP / HTML, CSS, JavaScript (`checkout.js`)
- **IDE:** Eclipse IDE for Enterprise Java and Web Developers
- **Server:** Apache Tomcat (or compatible Servlet container)
- **Database:** Relational database via JDBC (update with your specific engine, e.g., MySQL)

## Key Files Seen in Project

- `CheckoutServlet` (`CheckoutSer...`) — Handles order checkout requests
- `OrderTable.java` — Model representing an order record
- `OrderTableDAO` — Data Access Object interface/implementation for order persistence
- `OrderItem.java` — Model representing individual items inside an order
- `checkout.js` — Client-side checkout interactions

## Prerequisites

- JDK (matching your Eclipse project's configured Java facet)
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat configured in Eclipse's **Servers** view
- Database server running locally with your JDBC driver JAR added to `WEB-INF/lib` (or build path)

## Local Setup in Eclipse

1. Clone the repository:
   ```bash
   git clone https://github.com/Anil3947/Foodies.git
   ```
2. In Eclipse, go to **File** > **Import...** > **Git** > **Projects from Git** (or **General** > **Existing Projects into Workspace**) and select the cloned `Foodies` folder.
3. Configure your database connection URL, username, and password in your JDBC utility/DAO class, and create the tables matching `OrderTable` and `OrderItem`.
4. Add your Apache Tomcat runtime in the **Servers** view if it is not already configured.
5. Right-click the project > **Run As** > **Run on Server**.

## Contributing

1. Make your changes in Eclipse.
2. Right-click the project > **Team** > **Commit...**
3. Stage your changes, write a clear commit message, and click **Commit and Push...** (pushes to `master` on `origin`).
