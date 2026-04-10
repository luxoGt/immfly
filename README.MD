# Running the application

1. Start docker container image. If you don t have docker installed you can use colima:
    * `colima start && docker-compose up -d`
    * `docker-compose down && colima stop` to stop services
  
2. Run the following command to make the script executable (only one time):
    `chmod +x start_wiremock.sh`.

3. Generate jar:
  * `mvn clean install`
  
4. Run the application:
  * `docker compose-up --build`

# API
* `See file requests.http`

# Assumptions
* If there is an opened Order for a seat, it is not possible to open a new one.
* If payment fails, the Order remains in Open Status and the payment can be retried.
* An Order can be finished and edited if it is in Open status.
* When an Order is successfully Payed the stock is decreased from the products.


# Manual QA
* Product with 1 stock: d177b038-9393-4a7d-b304-e98f3c9d87f5
* Product with 0 stock: b56b40be-6721-4fe6-9451-2bdb43b8de1f
* Only cardToken 2222 will return a success payment response

1. Customer creates the order and finishes it:
   * Customer creates the order.
   * Customer finishes the Order with cardToken 2222.
   * Result: The order must be in FINISHED status and the payment must be PAID.The stock from the prodcut is decerased.

2. Customer creates the order, updates the products and finishes it:
   * Customer creates the order.
   * Customer modifies the products from the order.
   * Customer finishes the Order with cardToken 2222.
   * Result: The order must be in FINISHED status and the payment must be PAID. The stock from the prodcut is decerased.

3. Customer creates 2 orders:
   * Customer creates an order.
   * Customer creates a new order.
   * Result: The system must throw an error saying that there is an on going order for the given seat (letter + number)

3. Customer wants to update an order that is not in OPENED status:
   * Customer creates the order.
   * Customer cancels the order.
   * Customer finishes the order.
   * Result: the system throws an error indicating the the order is not OPENED.

4. Customer wants to update an order but there is not enough stock for a given product:
   * Customer creates the order with product1 and product2.
   * Customer adds the product3 to the order but there is not enough stock.
   * Result: The system must throw an error saying that there is not enough stock for the given product.


5. Customer wants to finish an order but there is not enough stock for one product:
   * Customer creates an order.
   * Customer finishes the order with cardToken 2222.
   * Result: Order cannot be finished because there is insufficient stock for a product.

6. Customer wants to finish an order the was canceled:
   * Customer creates an order.
   * Customer cancels the order.
   * The order status must be Dropped
   * Customer finishes the order with cardToken 2222.
   * Result: Order cannot be finished because it is in DROPPED stauts.The stock from the product is not modified

5. Customer1 wants to finish an order but customer2 buyed the last product before:
   * Customer1 creates an order with product d177b038-9393-4a7d-b304-e98f3c9d87f5
   * Customer2 creates an order with product d177b038-9393-4a7d-b304-e98f3c9d87f5.
   * Customer2 finishes the order with cardToken 2222.
   * Customer1 finishes the order with cardToken 2222.
   * Result: the system will throw an error for customer2 saying that there is not enough stock

6. Payment failed and customer retries with a new cardToken:
   * Customer creates the order.
   * Customer finishes the Order with a cardToken different than 2222.
   * The payment status must be FAILED and the order status must be OPENED.
   * Customer finishes the Order with cardToken 2222.
   * Result: The order must be in FINISHED status and the payment must be PAID.The stock from the product is decreased.

# Improvements
1. Add more tests to cover all the code
2. Add an S3 to store the images.



