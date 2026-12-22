package com.kodewala.ecommerce.main;

import java.util.List;

import java.util.Scanner;


import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidOrderException;

import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CartRepository;
import com.kodewala.ecommerce.repository.CustomerRepository;
import com.kodewala.ecommerce.repository.OrderRepository;
import com.kodewala.ecommerce.repository.ProductRepository;

import com.kodewala.ecommerce.service.CartService;
import com.kodewala.ecommerce.service.CustomerService;
import com.kodewala.ecommerce.service.OrderService;
import com.kodewala.ecommerce.service.ProductService;

public class EcommerceApplication {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		ProductRepository productRepo = new ProductRepository();
		CustomerRepository customerRepo = new CustomerRepository();
		CartRepository cartRepo = new CartRepository();
		OrderRepository orderRepo = new OrderRepository();
		
		ProductService productService = new ProductService(productRepo);
		
		CustomerService customerService = new CustomerService(customerRepo);
		
		CartService cartService = new CartService(cartRepo, customerService, productService);
		
		OrderService orderService = new OrderService(orderRepo, customerService, cartService, productService);
		
		
		int choice;
		
		do
		{
			System.out.println("\n======MAIN MENU=====");
			System.out.println("1. Admin");
			System.out.println("2. Customer");
			System.out.println("3. Exit");
			
			System.out.println("Enter Your Choice: ");
			choice = Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
			case 1: 
				adminMenu(sc, productService, customerService, orderService);
				break;
			
			case 2:
				customerMenu(sc, productService, customerService, cartService, orderService);
			break;
			
			case 3:
	            System.out.println("Thank You for Using E-Commerec Application");
	            break;
	            
			default:
			System.out.println("Invalid choice");
			
			}
			
		} while(choice != 3);
		
		sc.close();
	}
	
	public static void adminMenu(Scanner sc, ProductService productService, CustomerService customerService, OrderService orderService)
	{
		int choice;
		do {
		System.out.println("\n========== ADMIN MENU ==========");
        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Search Product");
        System.out.println("4. Update Product");
        System.out.println("5. Delete Product");
        System.out.println("6. View Customers");
        System.out.println("7. View All Orders");
        System.out.println("8. Exit");
        
        System.out.println("Enter Your Choice: ");
		choice = Integer.parseInt(sc.nextLine());
		
		try 
		{
		switch(choice)
		{
		case 1: {
		       System.out.print("Enter Product ID: ");
		       int productId = Integer.parseInt(sc.nextLine());
		       
		       System.out.print("Enter Product Name: ");
		       String productName = sc.nextLine();
		       
		       System.out.print("Enter Category: ");
		       String category = sc.nextLine();

		       System.out.print("Enter Brand: ");
		       String brand = sc.nextLine();

		       System.out.print("Enter Price: ");
		       double price = Double.parseDouble(sc.nextLine());

		       System.out.print("Enter Quantity: ");
		       int quantity = Integer.parseInt(sc.nextLine());

		       Product product = new Product( productId, productName, category, brand, price, quantity);

		       productService.addProduct(product);

		       System.out.println("Product added successfully!");
		       break;
		}
		       
		case 2: {
			List<Product> products = productService.getAllProducts();
			
			if(products.isEmpty())
			{
				System.out.println("No products available");
			} else {
				for(Product pds: products)
				{
					System.out.println(pds);
				}
			}
			break;
		}
			
		case 3:{
			System.out.print("Enter Product ID to search: ");
			
			int searchProductId = Integer.parseInt(sc.nextLine());
			
			Product products = productService.getProductById(searchProductId);

		    System.out.println("Product found:");
		    System.out.println(products);
		    break;
		}
	        

	    case 4:{
	    	System.out.print("Enter Product ID: ");
	        int updateProductId = Integer.parseInt(sc.nextLine());

	        System.out.print("Enter new Product Price: ");
	        double newPrice = Double.parseDouble(sc.nextLine());

	        productService.updateProductPrice(updateProductId, newPrice);

	        System.out.println("Product price updated successfully!");
	        break;
	    }

	    case 5:{
	    	System.out.print("Enter Product ID to delete: ");
	        int deleteProductId = Integer.parseInt(sc.nextLine());

	        productService.deleteProduct(deleteProductId);

	        System.out.println("Product deleted successfully!");
	        break;
	    }

	    case 6:{
	        List<Customer> customers = customerService.getAllCustomers();
	        
	        if(customers.isEmpty())
	        {
	        	System.out.println("No customers registered yet");
	        } else {
	        	for(Customer customer: customers)
	        	{
	        		System.out.println(customer);
	        	}
	        }
	        break;
	    }

	    case 7: {
	          List<Order> orders = orderService.getAllOrders();
	          
	          if(orders.isEmpty())
	          {
	        	 System.out.println("No orders available"); 
	          } else {
	        	  for(Order order: orders)
	        	  {
	        		  System.out.println(order);
	        	  }
	          }
	        break;
	    }

	    case 8: {
	        System.out.println("Exiting Admin Menu...");
            break;
	    }
		       
		default:
		System.out.println("Invalid choice");
		
		}
		
		} catch (ProductNotFoundException | IllegalArgumentException e) 
		{
			System.out.println("Error: " + e.getMessage());
		}
		
	} while(choice != 8);
	
		
         
	}
      
	
	public static void customerMenu(Scanner sc, ProductService productService, CustomerService customerService, CartService cartService ,OrderService orderService) 
	{
		int choice;
		
		int loggedInCustomerId = -1;
		do 
		{
		System.out.println("\n========== CUSTOMER MENU ==========");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. View Products");
        System.out.println("4. Search Product");
        System.out.println("5. Add Product to Cart");
        System.out.println("6. View Cart");
        System.out.println("7. Remove Product from Cart");
        System.out.println("8. Place Order");
        System.out.println("9. View My Orders");
        System.out.println("10. Cancel Order");
        System.out.println("11. Logout");
        
        System.out.println("Enter Your choice: ");
        choice = Integer.parseInt(sc.nextLine());
        
        try 
        {
        switch(choice)
        {
        case 1: {
        	System.out.println("Enter Customer ID: ");
        	int customerId = Integer.parseInt(sc.nextLine());
        	
        	System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Mobile: ");
            String mobile = sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            Customer customer = new Customer(
                    customerId, name, email, mobile, address);

            customerService.addCustomer(customer);

            System.out.println("Customer registered successfully!");
        	break;
        }
        	
        case 2: {
        	System.out.println("Enter Customer ID to login");
        	
        	int customerId = Integer.parseInt(sc.nextLine());

            Customer customer =
                    customerService.getCustomerById(customerId);

            loggedInCustomerId = customer.getCustomerId();

            System.out.println("Login successful. Welcome " + customer.getName());
        	break;
        }
        	
        case 3: {
        	List<Product> products = productService.getAllProducts();
        	
        	if(products.isEmpty())
        	{
        		System.out.println("No products available");
        	} else {
        		for(Product product: products)
        		{
        			System.out.println(product);
        		}
        	}
        	break;
        }
        	
        case 4: {
        	System.out.println("1. Search by Name");
            System.out.println("2. Search by Category");
            System.out.println("3. Search by Brand");
            System.out.println("4. Search by Price Range");

            System.out.print("Enter search choice: ");
            int searchChoice = Integer.parseInt(sc.nextLine());

            switch (searchChoice) {

            case 1:
                System.out.print("Enter Product Name: ");
                String productName = sc.nextLine();

                List<Product> nameProducts =
                        productService.getProductByName(productName);

                for (Product product : nameProducts) {
                    System.out.println(product);
                }
                break;

            case 2:
                System.out.print("Enter Category: ");
                String category = sc.nextLine();

                List<Product> categoryProducts =
                        productService.getProductsByCategory(category);

                for (Product product : categoryProducts) {
                    System.out.println(product);
                }
                break;

            case 3:
                System.out.print("Enter Brand: ");
                String brand = sc.nextLine();

                List<Product> brandProducts =
                        productService.getProductsByBrand(brand);

                for (Product product : brandProducts) {
                    System.out.println(product);
                }
                break;

            case 4:
                System.out.print("Enter Minimum Price: ");
                double minPrice = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Maximum Price: ");
                double maxPrice = Double.parseDouble(sc.nextLine());

                List<Product> priceProducts =
                        productService.getProductsByPriceRange(
                                minPrice, maxPrice);

                for (Product product : priceProducts) {
                    System.out.println(product);
                }
                break;

            default:
                System.out.println("Invalid search choice.");
            }

        	break;
        }
        	
        case 5: {
        	if(loggedInCustomerId == -1)
        	{
        		System.out.println("Please login first.");
        		break;
        	}
        	 System.out.print("Enter Product ID: ");
             int productId = Integer.parseInt(sc.nextLine());

             System.out.print("Enter Quantity: ");
             int quantity = Integer.parseInt(sc.nextLine());

             Product product = productService.getProductById(productId);

             CartItem cartItem = new CartItem( product.getProductId(), product.getProductName(), product.getPrice(), quantity);

             cartService.addItem(loggedInCustomerId, cartItem);

             System.out.println("Product added to cart successfully!");
        	break;
        }
        	
        case 6: {
        	if (loggedInCustomerId == -1) {
                System.out.println("Please login first.");
                break;
            }

            List<CartItem> cartItems =
                    cartService.getCart(loggedInCustomerId);

            if (cartItems.isEmpty()) {
                System.out.println("Your cart is empty.");
            } else {
                for (CartItem item : cartItems) {
                    System.out.println(item);
                }

                System.out.println("Cart Total: "
                        + cartService.calculateTotal(loggedInCustomerId));
            }
        	break;
        }
        	
        case 7: {
        	if (loggedInCustomerId == -1) {
                System.out.println("Please login first.");
                break;
            }

            System.out.print("Enter Product ID to remove: ");
            int productId = Integer.parseInt(sc.nextLine());

            boolean removed =
                    cartService.removeItem(loggedInCustomerId, productId);

            if (removed) {
                System.out.println("Product removed from cart.");
            } else {
                System.out.println("Product not found in cart.");
            }
        	break;
        }
        	
        case 8: {
        	 if (loggedInCustomerId == -1) {
                 System.out.println("Please login first.");
                 break;
             }

             Order order = orderService.placeOrder(loggedInCustomerId);

             System.out.println("Order placed successfully!");
             System.out.println(order);
        	break;
        }
        	
        case 9: {
        	if (loggedInCustomerId == -1) {
                System.out.println("Please login first.");
                break;
            }

            List<Order> orders =
                    orderService.getOrdersByCustomerId(loggedInCustomerId);

            if (orders.isEmpty()) {
                System.out.println("You have not placed any orders.");
            } else {
                for (Order order : orders) {
                    System.out.println(order);
                }
            }
        	break;
        }
        	
        case 10: {
        	 if (loggedInCustomerId == -1) {
                 System.out.println("Please login first.");
                 break;
             }

             System.out.print("Enter Order ID to cancel: ");
             int orderId = Integer.parseInt(sc.nextLine());

             Order order = orderService.getOrderById(orderId);

             if (order == null
                     || order.getCustomerId() != loggedInCustomerId) {
                 System.out.println("Order not found for this customer.");
                 break;
             }

             boolean cancelled = orderService.cancelOrder(orderId);

             if (cancelled) {
                 System.out.println("Order cancelled successfully.");
             } else {
                 System.out.println("Order cannot be cancelled.");
             }
        	break;
        }
        	
        case 11: {
        	loggedInCustomerId = -1;
        	System.out.println("Logging Out");
        	break;
        }
        	
        	default:
        		System.out.println("Invalid choice");
        }
        
        } catch (ProductNotFoundException | CustomerNotFoundException | InsufficientStockException | InvalidOrderException | IllegalArgumentException  e) 
		{
		System.out.println("Error: " + e.getMessage());
		}
        
	} while(choice != 11);
	
		
	
}
}
	
	
	



