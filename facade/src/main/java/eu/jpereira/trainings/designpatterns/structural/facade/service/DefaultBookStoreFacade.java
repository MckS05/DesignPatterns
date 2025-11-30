package eu.jpereira.trainings.designpatterns.structural.facade.service;

import eu.jpereira.trainings.designpatterns.structural.facade.BookstoreFacade;
import eu.jpereira.trainings.designpatterns.structural.facade.model.Book;
import eu.jpereira.trainings.designpatterns.structural.facade.model.Customer;
import eu.jpereira.trainings.designpatterns.structural.facade.model.DispatchReceipt;
import eu.jpereira.trainings.designpatterns.structural.facade.model.Order;

/**
 * Default implementation of BookstoreFacade - Facade pattern
 */

 //Dodajemy facade
public class DefaultBookStoreFacade implements BookstoreFacade {

    private BookDBService bookService;
    private CustomerDBService customerService;
    private OrderingService orderingService;
    private WharehouseService warehouseService;
    private CustomerNotificationService customerNotificationService;

    @Override
    public void placeOrder(String customerId, String isbn) {
        Book book = bookService.findBookByISBN(isbn);
        
        Customer customer = customerService.findCustomerById(customerId);
        
        Order order = orderingService.createOrder(customer, book);
        
        DispatchReceipt receipt = warehouseService.dispatch(order);
        
        customerNotificationService.notifyClient(receipt);
    }


    public void setBookService(BookDBService bookService) {
        this.bookService = bookService;
    }

    public void setCustomerService(CustomerDBService customerService) {
        this.customerService = customerService;
    }

    public void setOrderingService(OrderingService orderingService) {
        this.orderingService = orderingService;
    }

    public void setWarehouseService(WharehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    public void setCustomerNotificationService(CustomerNotificationService customerNotificationService) {
        this.customerNotificationService = customerNotificationService;
    }
}