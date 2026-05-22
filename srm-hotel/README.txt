============================================
  SRM CHETTINAD HOTEL - Food Order System
============================================

HOW TO RUN:
-----------
1. Make sure Java 17+ and Maven are installed
   Check: java -version && mvn -version

2. Open terminal in the project folder

3. Run the server:
   mvn spring-boot:run

4. Server starts at http://localhost:8080

PAGES:
------
  Customer Page : http://localhost:8080/customer.html
  Hotel Admin   : http://localhost:8080/hotel-admin.html
  H2 Database   : http://localhost:8080/h2-console
    JDBC URL: jdbc:h2:file:./hotel-data
    Username: admin
    Password: hotel123

API ENDPOINTS (for reference):
-------------------------------
  GET  /api/menu/available         → Get today's menu (customer)
  GET  /api/menu/all               → Get all menu items (admin)
  POST /api/menu/add               → Add new item
  PUT  /api/menu/update/{id}       → Update item
  PATCH /api/menu/toggle/{id}      → Toggle available ON/OFF
  DELETE /api/menu/delete/{id}     → Delete item

  POST /api/orders/place           → Customer places order
  GET  /api/orders/all             → All orders (admin)
  GET  /api/orders/summary         → Count by status
  PATCH /api/orders/update-status/{id}?status=ACCEPTED → Update status
  GET  /api/orders/track/{id}      → Customer tracks order

HOW TO UPDATE DAILY MENU:
--------------------------
  Login to Hotel Admin page → Menu Manager
  - Click ✅/❌ to toggle items ON or OFF for today
  - Click Edit to change price, add offer
  - Click "+ Add Item" to add new dish

DATA PERSISTENCE:
-----------------
  Data is saved in hotel-data.mv.db file.
  It WILL survive server restarts (not reset).
  To reset: delete hotel-data.mv.db file.

============================================
