//package com.tap.utility;
//
//import com.tap.daoImpl.UserDAOImpl;
//import com.tap.daoImpl.RestaurantDAOImpl;
//import com.tap.daoImpl.MenuDAOImpl;
//import com.tap.daoImpl.OrderTableDAOImpl;
//import com.tap.daoImpl.OrderItemIdDAOImpl;
//
//import com.tap.model.User;
//import com.tap.model.Restaurant;
//import com.tap.model.Menu;
//import com.tap.model.OrderTable;
//import com.tap.model.OrderItem;
//
//public class Test {
//
//    public static void main(String[] args) {
//
//        UserDAOImpl userDAO = new UserDAOImpl();
//        RestaurantDAOImpl restaurantDAO = new RestaurantDAOImpl();
//        MenuDAOImpl menuDAO = new MenuDAOImpl();
//        OrderTableDAOImpl orderDAO = new OrderTableDAOImpl();
//        OrderItemIdDAOImpl orderItemDAO = new OrderItemIdDAOImpl();
//
//        int userId = 0;
//        int restaurantId = 0;
//        int menuId = 0;
//        int orderId = 0;
//        int orderItemId = 0;
//
//        try {
//
//            // 1. TEST USER DAO
//            System.out.println("========== USER DAO TEST ==========");
//
//            User user = new User();
//            user.setName("Test User");
//            user.setEmail("testuser123@gmail.com");
//            user.setPassword("test123");
//            user.setPhone(987654321);
//            user.setAddress("Hyderabad");
//            user.setRole("Customer");
//
//            userDAO.addUser(user);
//            //System.out.println("User Added: " + userId);
//
//            System.out.println("Get User: " + userDAO.getUser(userId));
//
//            System.out.println("All Users: " + userDAO.getAllUsers());
//
//            user.setId(userId);
//            user.setName("Updated Test User");
//
//            System.out.println("User Updated: "
//                    + userDAO.updateUser(user));
//
//
//            // 2. TEST RESTAURANT DAO
//            System.out.println("\n========== RESTAURANT DAO TEST ==========");
//
//            Restaurant restaurant = new Restaurant();
//            restaurant.setName("Test Restaurant");
//            restaurant.setCuisineType("Indian");
//            restaurant.setAddress("Hyderabad");
//            restaurant.setDeliveryTime(java.sql.Time.valueOf("00:30:00"));
//            restaurant.setRating(4.5);
//            restaurant.setActive(true);
//            restaurant.setImagePath("restaurant.jpg");
//
//            restaurantDAO.addRestaurant(restaurant);
//            //System.out.println("Restaurant Added: " + restaurantId);
//
//            System.out.println("Get Restaurant: "
//                    + restaurantDAO.getRestaurant(restaurantId));
//
//            System.out.println("All Restaurants: "
//                    + restaurantDAO.getAllRestaurants());
//
//           // System.out.println("Active Restaurants: "+ restaurantDAO.getActiveRestaurants());
//
//
//            // 3. TEST MENU DAO
//            System.out.println("\n========== MENU DAO TEST ==========");
//
//            Menu menu = new Menu();
//            menu.setR_id(restaurantId);
//            menu.setItemName("Test Pizza");
//            menu.setDescription("Cheese Pizza");
//            menu.setPrice(250.00);
//            menu.setAvailable(true);
//            menu.setImagePath("pizza.jpg");
//
//            menuId = menuDAO.addMenu(menu);
//            System.out.println("Menu Added: " + menuId);
//
//            System.out.println("Get Menu: " + menuDAO.getMenu(menuId));
//
//            System.out.println("All Menus: " + menuDAO.getAllMenus());
//
//            System.out.println("Menus By Restaurant: "
//                    + menuDAO.getMenusByRestaurant(restaurantId));
//
//
//            // 4. TEST ORDER DAO
//            System.out.println("\n========== ORDER DAO TEST ==========");
//
//            OrderTable order = new OrderTable();
//            order.setR_id(restaurantId);
//            order.setUserId(userId);
//            order.setTotalAmount(250.00);
//            order.setStatus("Pending");
//            order.setPaymentMethod("Cash");
//
//            orderId = orderDAO.addOrder(order);
//            System.out.println("Order Added: " + orderId);
//
//            System.out.println("Get Order: " + orderDAO.getOrder(orderId));
//
//            System.out.println("All Orders: " + orderDAO.getAllOrders());
//
//            System.out.println("Orders By User: "
//                    + orderDAO.getOrdersByUser(userId));
//
//
//            // 5. TEST ORDER ITEM DAO
//            System.out.println("\n========== ORDER ITEM DAO TEST ==========");
//
//            OrderItem orderItem = new OrderItem();
//            orderItem.setOrderId(orderId);
//            orderItem.setQuantity(2);
//            orderItem.setItemTotal(500.00);
//            orderItem.setM_id(menuId);
//
//            orderItemId = orderItemDAO.addOrderItem(orderItem);
//            System.out.println("Order Item Added: " + orderItemId);
//
//            System.out.println("Get Order Item: "
//                    + orderItemDAO.getOrderItem(orderItemId));
//
//            System.out.println("All Order Items: "
//                    + orderItemDAO.getAllOrderItems());
//
//            System.out.println("Order Items By Order: "
//                    + orderItemDAO.getOrderItemsByOrder(orderId));
//
//
//            // 6. DELETE TEST
//            System.out.println("\n========== DELETE TEST ==========");
//
//            // Delete child records before parent records
//            System.out.println("Delete Order Item: "
//                    + orderItemDAO.deleteOrderItem(orderItemId));
//
//            System.out.println("Delete Order: "
//                    + orderDAO.deleteOrder(orderId));
//
//            System.out.println("Delete Menu: "
//                    + menuDAO.deleteMenu(menuId));
//
//            //System.out.println("Delete Restaurant: "+ restaurantDAO.deleteRestaurant(restaurantId));
//
//            //System.out.println("Delete User: "+ userDAO.deleteUser(userId));
//
//            System.out.println("\n========== ALL DAO TESTS COMPLETED ==========");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}


//package com.tap.utility;
//
//import java.sql.Connection;
//
//public class Test {
//    public static void main(String[] args) {
//
//        Connection con = DBconnection.getConnection();
//
//        if (con != null) {
//            System.out.println("Database connected successfully!");
//        } else {
//            System.out.println("Database connection failed!");
//        }
//    }
//}
