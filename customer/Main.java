import java.util.*;

public class Main {
    static public User user1 = new User("4831456", "Doe", "doe@gmail.com");
    static public User user2 = new User("7814589", "David", "david@gmail.com");
    static public User user3 = new User("4897531", "Billa", "billa@gmail.com");

    static Map<String, List<Product>> data = new HashMap<>(Map.of(
        "Electronics", new ArrayList<>(List.of(
            new Product("101", "Earphone", "Electronics", 1500, "A small hardware device worn over or inside the ear to listen to audio privately."),
            new Product("102", "SmartPhone", "Electronics", 15000, "A handheld personal computer with a mobile operating system and an integrated screen."),
            new Product("103", "Smartwatches", "Electronics", 5000, "Wearable computing devices that closely resemble wristwatches and provide features like fitness tracking."),
            new Product("104", "Monitors", "Electronics", 13000, "Output devices that display information in pictorial or textual form on a screen.")
        )),
        
        "Kitchen", new ArrayList<>(List.of(
            new Product("105", "Fryers", "Kitchen", 4700, "Kitchen appliances used for deep-frying foods by immersing them in hot oil or using rapid air circulation."),
            new Product("106", "Blenders", "Kitchen", 3000, "Electric tools used to mix, puree, or emulsify food and other substances."),
            new Product("107", "Toasters", "Kitchen", 3000, "Small electric appliances designed to brown slices of bread by exposing them to radiant heat."),
            new Product("108", "Kettles", "Kitchen", 1500, "Containers used for boiling water, typically featuring a lid, spout, and handle.")
        )),
        
        "Beauty", new ArrayList<>(List.of(
            new Product("109", "Sunscreen", "Beauty", 500, "A topical product that helps protect the skin from the suns's ultraviolet (UV) radiation."),
            new Product("110", "Moisturizer", "Beauty", 400, "A cosmetic preparation used for protecting, moisturizing, and lubricating the skin."),
            new Product("111", "Perfume", "Beauty", 1500, "A liquid mixture used to give the human body a pleasant scent."),
            new Product("112", "Lipstick", "Beauty", 650, "A cosmetic product containing pigments and oils applied to the lips to provide color and protection.")
        ))
    ));

    static List<User> users = new ArrayList<>();
    public static void main(String[] args) {
        // Use your customer Id which can get by login or register page.
        Main.users.add(user1);
        Main.users.add(user2);
        Main.users.add(user3);

        // Transfer to Authentication Class and based on that, navigate to either customer or admin home page.
        while(true){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter role: ");
            String role = sc.nextLine();
            if(role.equals("admin")){
                AdminHomePage adminHomePage = new AdminHomePage();
                adminHomePage.health();
                adminHomePage.initializeApp(data);
            }
            else{
                HomePage homePage = new HomePage();
                homePage.health();
                homePage.initializeApp(data);
            }
        }
    }
}

class HomePage{
    static public User user = new User("1238469", "John", "john@gmail.com");
    static Map<String, List<Product>> data;
    public void health(){
        System.out.println("Customer Home Page is working");
    }
    
    public void initializeApp(Map<String, List<Product>> data){
        Main.users.add(user);
        this.data = data;
        Scanner sc = new Scanner(System.in);
        String username = user.getCustomerName();
        System.out.println("Welcome, " + username + "\n");
        System.out.println("-------------------------***************************-------------------------");
        System.out.println("Home Page");
        System.out.println("-------------------------***************************-------------------------\n");
        while(true){
            System.out.println("1. View Products \n2. Payment \n3. Previous Orders \n4. View Profile \n5. Logout \n");
            System.out.println("Enter your choice (1/2/3/4/5): ");
            try {
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        ViewProductsPage viewProductsPage = new ViewProductsPage();
                        viewProductsPage.viewProducts(username);
                        break;
                    case 2:
                        break;
                    case 3:
                        ViewOrdersPage viewOrdersPage = new ViewOrdersPage();
                        viewOrdersPage.viewOrders(HomePage.user);
                        break;
                    case 4:
                        break;
                    case 5:
                        System.out.println("Thank you for visiting our portal. Visit Again");
                        System.out.println("-------------------------***************************-------------------------\n");
                        return;
                    default:
                        System.out.println("Invalid Input");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Invalid Input");
                System.out.println("-------------------------***************************-------------------------\n");
                return;
            }
        }
    }
}

class Product{
    private String id, name, category, description;
    private double price;
    
    public Product(String id, String name, String category, double price, String description){
        setId(id);
        setName(name);
        setCategory(category);
        setPrice(price);
        setDescription(description);
    }

    public void setId(String id){ this.id = id; }

    public void setName(String name){ this.name = name; }
    
    public void setCategory(String category){ this.category = category; }

    public void setPrice(double price){ this.price = price; }

    public void setDescription(String description){ this.description = description; }

    public String getId(){ return this.id; }
    
    public String getName(){ return this.name; }
    
    public String getCategory(){ return this.category; }
    
    public double getPrice(){ return this.price; }

    public String getDescription(){ return this.description; }
}

class ViewProductsPage{
    // Map<String, List<Product>> data = Map.of(
    //     "Electronics", List.of(
    //         new Product("101", "Earphone", "Electronics", 1500),
    //         new Product("102", "SmartPhone", "Electronics", 15000),
    //         new Product("103", "Smartwatches", "Electronics", 5000),
    //         new Product("104", "Monitors", "Electronics", 13000)
    //     ),
        
    //     "Kitchen", List.of(
    //         new Product("105", "Fryers", "Kitchen", 4700),
    //         new Product("106", "Blenders", "Kitchen", 3000),
    //         new Product("107", "Toasters", "Kitchen", 3000),
    //         new Product("108", "Kettles", "Kitchen", 1500)
    //     ),
        
    //     "Beauty", List.of(
    //         new Product("109", "Sunscreen", "Beauty", 500),
    //         new Product("110", "Moisturizer", "Beauty", 400),
    //         new Product("111", "Perfume", "Beauty", 1500),
    //         new Product("112", "Lipstick", "Beauty", 650)
    //     )
    // );

    String[] category = HomePage.data.keySet().toArray(new String[0]);;
    
    Scanner sc = new Scanner(System.in);
    
    public void viewProducts(String username){

        System.out.println("-------------------------***************************-------------------------\n");
        System.out.println("View Products Page");
        System.out.println("-------------------------***************************-------------------------\n");
        
        while(true){
            int id = 1;
            for(String categories : HomePage.data.keySet()){
                System.out.println(id + ". " + categories);
                id++;
            }

            System.out.println("Choose category: (1 to " + (id-1) + ")");
            try{
                int choice = sc.nextInt();
                sc.nextLine();
                if(choice >= id){
                    System.out.println("Invalid Input");
                    continue;
                }

                String selectedCategory = category[choice-1];
                displayProducts(selectedCategory);
                System.out.println("Enter the Product Id: ");
                String orderId = sc.nextLine();

                Product selectedProduct = findProduct(selectedCategory, orderId);

                if(selectedProduct == null){
                    System.out.println("Product not found");
                    continue;
                }
                System.out.println("-------------------------***************************-------------------------\n");
                System.out.println("Payment page is in developing stage");

                // After payment Successful
                createOrder(HomePage.user, selectedProduct);
            }
            catch(Exception e){
                System.out.println("Invalid Input");
                return;
            }
        }
    }
    
    private void displayProducts(String category){
        List<Product> products = HomePage.data.get(category);
        System.out.println("-------------------------***************************-------------------------\n");
        for(Product product : products){
            System.out.println("Product Id: " + product.getId() + "\nProduct Name: " + product.getName() + "\nProduct Category: " + product.getCategory() + "\nProduct Price: " + product.getPrice() + "\nProduct Description: " + product.getDescription());
            System.out.println("-------------------------***************************-------------------------\n");
        }
    }
    
    private Product findProduct(String category, String orderId){
        for(Product product : HomePage.data.get(category)){
            if(product.getId().equals(orderId)) return product;
        }
        return null;
    }
    
    private void createOrder(User user, Product selectedProduct){
        List<Order> orders = user.getOrders();
        String[] orderStatus = new String[]{"Confirmed", "In Transit", "Delivered", "Cancelled"};
        Random rand = new Random();
        Order newOrder = new Order(generateOrderId(), selectedProduct, orderStatus[rand.nextInt(4)]);
        orders.add(newOrder);
    }
    
    private String generateOrderId(){
        Random rand = new Random();
        return String.valueOf(1000000 + rand.nextInt(8999999));
    }
}

class User{
    private String customerId;
    private String customerName;
    private String email;
    private String contact;
    private String password;
    private String address;
    private Cart cart;
    private List<Order> orders;    

    public User(String customerId, String customerName, String email) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.contact = "1234567890";
        this.address = "TN";
        this.cart = new Cart(null);
        this.orders = new ArrayList<>();
    }

    public String getCustomerId() {
        return customerId;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getContact() {
        return contact;
    }
    
    public String getPassword() {
        return password;
    }

    public String getAddress() {
        return address;
    }

    public Cart getCart() {
        return cart;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
    
}

class Cart{
    Product product;
    
    public Cart(Product product){
        this.product = product;
    }
}

class Order{
    private String orderId;
    private Product product;
    private String status;
    
    public Order(String orderId, Product product, String status){
        setOrderId(orderId);
        setProduct(product);
        setStatus(status);
    }
    
    public void setOrderId(String orderId){ this.orderId = orderId; }

    public void setProduct(Product product){ this.product = product; }

    public void setStatus(String status){ this.status = status; }

    public String getOrderId(){ return this.orderId; }
    
    public Product getProduct(){ return this.product; }

    public String getStatus(){ return this.status; }
}

class ViewOrdersPage{
    Scanner sc = new Scanner(System.in);
    public void viewOrders(User user){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("View Orders Page");
        System.out.println("-------------------------***************************-------------------------\n");
        
        while(true){
            System.out.println("1. Confirmed \n2. In Transit \n3. Delivered \n4. Cancelled \n5. Exit");
            try {
                int choice = sc.nextInt();
                sc.nextLine();
                switch(choice){
                    case 1:
                        viewConfirmedOrders(user);
                        break;
                        case 2:
                        viewInTransitOrders(user);
                        break;
                    case 3:
                        viewDeliveredOrders(user);
                        break;
                    case 4:
                        viewCancelledOrders(user);
                        break;
                    case 5:
                        System.out.println("Navigating to previous page...");
                        return;
                    default:
                    System.out.println("Invalid Input");
                    break;
                    }
            } 
            catch (Exception e) {
                System.out.println("Invalid Input");
            }
        }
    }
    
    private void viewConfirmedOrders(User user){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("View Confirmed Orders");
        System.out.println("-------------------------***************************-------------------------\n");

        List<Order> orders = user.getOrders();
        long count = 1;
        for(Order order : orders){
            if(order.getStatus().equals("Confirmed")){
                System.out.println(count++ + " \nOrder ID: " + order.getOrderId() + "\nProduct Name: " + order.getProduct().getName() + "\nStatus: " + order.getStatus());
                System.out.println("-------------------------***************************-------------------------\n");
            }
        }
    }
    
    private void viewInTransitOrders(User user){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("View In Transit Orders");
        System.out.println("-------------------------***************************-------------------------\n");
        
        List<Order> orders = user.getOrders();
        long count = 1;
        for(Order order : orders){
            if(order.getStatus().equals("In Transit")){
                System.out.println(count++ + " \nOrder ID: " + order.getOrderId() + "\nProduct Name: " + order.getProduct().getName() + "\nStatus: " + order.getStatus());
                System.out.println("-------------------------***************************-------------------------\n");
            }
        }
    }
    
    private void viewDeliveredOrders(User user){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("View Delivered Orders");
        System.out.println("-------------------------***************************-------------------------\n");

        List<Order> orders = user.getOrders();
        long count = 1;
        for(Order order : orders){
            if(order.getStatus().equals("Delivered")){
                System.out.println(count++ + " \nOrder ID: " + order.getOrderId() + "\nProduct Name: " + order.getProduct().getName() + "\nStatus: " + order.getStatus());
                System.out.println("-------------------------***************************-------------------------\n");
            }
        }
    }
    
    private void viewCancelledOrders(User user){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("View Cancelled Orders");
        System.out.println("-------------------------***************************-------------------------\n");
        
        List<Order> orders = user.getOrders();
        long count = 1;
        for(Order order : orders){
            if(order.getStatus().equals("Cancelled")){
                System.out.println(count++ + " \nOrder ID: " + order.getOrderId() + "\nProduct Name: " + order.getProduct().getName() + "\nStatus: " + order.getStatus());
                System.out.println("-------------------------***************************-------------------------\n");
            }
        }
    }
}

class AdminHomePage{
    public static User admin = new User("admin", "Admin", "admin@gmail.com");
    static Map<String, List<Product>> data;
    public void health(){
        System.out.println("Admin Home Page is working");
    }
    
    public void initializeApp(Map<String, List<Product>> data){
        this.data = data;
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome, Admin\n");
        System.out.println("-------------------------***************************-------------------------");
        System.out.println("Home Page");
        System.out.println("-------------------------***************************-------------------------\n");
        while(true){
            System.out.println("1. Add Product \n2. View All Products \n3. Update a Product \n4. Delete a Product \n5. Search by Product \n6. View All Customers \n7. View All Orders \n8. Search by Order \n9. Logout");
            System.out.println("Enter your choice (1/2/3/4/5): ");
            try {
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        AddProductPage addProductPage = new AddProductPage();
                        addProductPage.addProduct();
                        break;
                    case 2:
                        ViewAllProductsPage viewAllProductsPage = new ViewAllProductsPage();
                        viewAllProductsPage.viewAllProducts();
                        break;
                    case 3:
                        ProductUpdationPage productUpdationPage = new ProductUpdationPage();
                        productUpdationPage.productUpdation();
                        break;
                    case 4:
                        ProductDeletionPage productDeletionPage = new ProductDeletionPage();
                        productDeletionPage.productDeletion();
                        break;
                    case 5:
                        ProductSearchByIdPage productSearchByIdPage = new ProductSearchByIdPage();
                        productSearchByIdPage.productSearchById();
                        break;
                    case 6:
                        ViewAllCustomersPage viewAllCustomersPage = new ViewAllCustomersPage();
                        viewAllCustomersPage.viewAllCustomers();
                        break;
                    case 7:
                        ViewAllOrdersPage viewAllOrdersPage = new ViewAllOrdersPage();
                        viewAllOrdersPage.viewAllOrders();
                        break;
                    case 8:
                        OrderSearchByIdPage orderSearchByIdPage = new OrderSearchByIdPage();
                        orderSearchByIdPage.orderSearchById();
                        break;
                    case 9:
                        System.out.println("Thank you for visiting our portal. Visit Again");
                        System.out.println("-------------------------***************************-------------------------\n");
                        return;
                    default:
                        System.out.println("Invalid Input");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Invalid Input");
                System.out.println(e.toString());
                System.out.println("-------------------------***************************-------------------------\n");
                return;
            }
        }
    }
}

class AddProductPage{
    Scanner sc = new Scanner(System.in);
    public void addProduct(){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("Add Product Page");
        System.out.println("-------------------------***************************-------------------------\n");
        
        Map<String, List<Product>> data = Main.data;
        Product product = createProduct();
        if(!data.containsKey(product.getCategory())) data.put(product.getCategory(), new ArrayList<>());
        data.get(product.getCategory()).add(product);
        
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("Product added successfully...\n");
        System.out.println("Product Id: " + product.getId() + "\nProduct Name: " + product.getName() + "\nProduct Description: " + product.getDescription());
        System.out.println("-------------------------***************************-------------------------\n");
    }

    private Product createProduct(){
        String pId = generateProductId();
        System.out.println("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.println("Enter Product Price: ");
        double price = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter Product Category: ");
        String category = sc.nextLine();
        System.out.println("Enter Product Description: ");
        String description = sc.nextLine();
        Product product = new Product(pId, name, category, price, description);
        return product;
    }
    
    private String generateProductId(){
        Random rand = new Random();
        return String.valueOf(100 + rand.nextInt(899));
    }
}

class ViewAllProductsPage{
    public void viewAllProducts(){
        Map<String, List<Product>> data = Main.data;
        
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("View All Products Page");
        System.out.println("-------------------------***************************-------------------------\n");

        boolean isProductsFound = false;
        
        for (String category : data.keySet()) {
            System.out.println("Category: " + category);

            System.out.println("-------------------------------------------------------------------------------------------------------------------------");
            System.out.printf(" %-11s | %-13s | %-14s | %-17s | %s%n", 
                    "Product Id", "Product Name", "Product Price", "Product Category", "Product Description");
            System.out.println("-------------------------------------------------------------------------------------------------------------------------");
            
            for (Product product : data.get(category)) {
                isProductsFound = true;
                System.out.printf(" %-11s | %-13s | %-14.1f | %-17s | %s%n", 
                        product.getId(), product.getName(), product.getPrice(), product.getCategory(), product.getDescription());
            }
            System.out.println("-------------------------------------------------------------------------------------------------------------------------\n");
        }
        
        if(!isProductsFound){
            System.out.println("No Products found");
            System.out.println("-------------------------------------------------------------------------------------------------------------------------\n");
        }

    }
}

class ProductUpdationPage{
    Map<String, List<Product>> data = Main.data;
    Scanner sc = new Scanner(System.in);
    public void productUpdation(){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("Product Updation Page");
        System.out.println("-------------------------***************************-------------------------\n");
        
        System.out.println("Enter the Product Id: ");
        String pId =  sc.nextLine();
        Product foundProduct = findProduct(pId);
        if(foundProduct == null){
            System.out.println("Product Id not found");
            System.out.println("-------------------------***************************-------------------------\n");
            return;
        }
        System.out.println("Enter new Product name: ");
        String name = sc.nextLine();
        System.out.println("Enter new Product price: ");
        String priceString = sc.nextLine();
        double price = foundProduct.getPrice();
        if(!priceString.trim().equals("")) price = Double.valueOf(priceString);
        System.out.println("Enter new Product description: ");
        String description = sc.nextLine();

        if(!name.trim().equals("")) foundProduct.setName(name);
        if(price != 0) foundProduct.setPrice(price);
        if(!description.trim().equals("")) foundProduct.setDescription(description);
        
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("Product Updated Successfully...");
        System.out.println("Product Id: " + foundProduct.getId() + "\nProduct Name: " + foundProduct.getName() + "\nProduct Description: " + foundProduct.getDescription());
        System.out.println("-------------------------***************************-------------------------\n");
    }
    
    protected Product findProduct(String pId){
        for(List<Product> products : data.values()){
            for(Product product : products){
                if(product.getId().equals(pId)){
                    return product;
                }
            }
        }
        return null;
    }
}

class ProductDeletionPage{
    Map<String, List<Product>> data = Main.data;
    Scanner sc = new Scanner(System.in);
    public void productDeletion(){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("Product Deletion Page");
        System.out.println("-------------------------***************************-------------------------\n");
        
        System.out.println("Enter the Product Id: ");
        String pId =  sc.nextLine();
        System.out.println("Enter the Product Name: ");
        String name = sc.nextLine();

        Product foundProduct = findAndDelete(pId, name);
        if(foundProduct == null){
            System.out.println("Product Id and Name doesn't match with any product");
            System.out.println("-------------------------***************************-------------------------\n");
            return;
        }
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("Product Deleted Successfully...");
        System.out.println("Product Id: " + foundProduct.getId() + "\nProduct Name: " + foundProduct.getName() + "\nProduct Description: " + foundProduct.getDescription());
        System.out.println("-------------------------***************************-------------------------\n");
    }
    
    private Product findAndDelete(String pId, String name){
        for(List<Product> products : data.values()){
            for(int i = 0;i<products.size();i++){
                Product product = products.get(i);
                if(product.getId().equals(pId) && product.getName().equals(name)){
                    products.remove(product);
                    if(products.size() == 0) data.remove(product.getCategory());
                    return product;
                }
            }
        }
        return null;
    }
}

class ProductSearchByIdPage{
    Map<String, List<Product>> data = Main.data;
    Scanner sc = new Scanner(System.in);
    public void productSearchById(){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("Product Search By Id Page");
        System.out.println("-------------------------***************************-------------------------\n");
        
        System.out.println("Enter the Product Id: ");
        String pId =  sc.nextLine();
        
        ProductUpdationPage productUpdationPage = new ProductUpdationPage();
        Product foundProduct = productUpdationPage.findProduct(pId);
        
        if(foundProduct == null){
            System.out.println("Product Id not found");
            System.out.println("-------------------------***************************-------------------------\n");
            return;
        }
        
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        System.out.printf(" %-11s | %-13s | %-14s | %-17s | %s%n", 
                "Product Id", "Product Name", "Product Price", "Product Category", "Product Description");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        System.out.printf(" %-11s | %-13s | %-14.1f | %-17s | %s%n", 
                foundProduct.getId(), foundProduct.getName(), foundProduct.getPrice(), foundProduct.getCategory(), foundProduct.getDescription());
        System.out.println("-------------------------------------------------------------------------------------------------------------------------\n");
        
    }
}

class ViewAllCustomersPage{
    List<User> users = Main.users;
    public void viewAllCustomers(){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("View All Customers Page");
        System.out.println("-------------------------***************************-------------------------\n");

        boolean isCustomerFound = false;
        
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        System.out.printf(" %-12s | %-14s | %-16s | %-14s | %s%n", 
                "Customer Id", "Customer Name", "Email", "Mobile Number", "Address");

        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        for (User user : users) {
            isCustomerFound = true;
            System.out.printf(" %-12s | %-14s | %-16s | %-14s | %s%n", 
                    user.getCustomerId(), user.getCustomerName(), user.getEmail(), user.getContact(), user.getAddress());
        }

        if(!isCustomerFound){
            System.out.println("No Customers found");
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------------------\n");
        
    }
}

class ViewAllOrdersPage{
    List<User> users = Main.users;
    public void viewAllOrders(){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("View All Orders Page");
        System.out.println("-------------------------***************************-------------------------\n");

        boolean isOrderFound = false;
        
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf(" %-12s | %-15s | %-20s | %-14s | %s%n", 
                "Order Id", "Customer Name", "Email", "Mobile Number", "Address");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        
        for (User user : users) {
            if (user.getOrders() != null && !user.getOrders().isEmpty()) {
                for (Order order : user.getOrders()) {
                    isOrderFound = true;
                    System.out.printf(" %-12s | %-15s | %-20s | %-14s | %s%n", 
                            order.getOrderId(), user.getCustomerName(), user.getEmail(), user.getContact(), user.getAddress());
                        }
                    }
        }

        if(!isOrderFound){
            System.out.println("No Orders found");
        }
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------\n");
        
    }
}

class OrderSearchByIdPage{
    List<User> users = Main.users;
    Scanner sc = new Scanner(System.in);
    public void orderSearchById(){
        System.out.println("\n-------------------------***************************-------------------------");
        System.out.println("Order Search By Id Page");
        System.out.println("-------------------------***************************-------------------------\n");

        System.out.println("Enter the Order Id: ");
        String oId =  sc.nextLine();

        boolean isOrderFound = false;

        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf(" %-12s | %-15s | %-14s | %-22s | %s%n", 
                "Order Id", "Customer Name", "Mobile Number", "Email", "Address");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");

        for (User user : users) {
            if (user.getOrders() != null && !user.getOrders().isEmpty()) {
                for (Order order : user.getOrders()) {
                    if (order.getOrderId().equals(oId)) {
                        isOrderFound = true;
                        System.out.printf(" %-12s | %-15s | %-14s | %-22s | %s%n", 
                                order.getOrderId(), user.getCustomerName(), user.getContact(), user.getEmail(), user.getAddress());
                    }
                }
            }
        }

        if(!isOrderFound){
            System.out.println("No Orders found in this order id: " + oId);
        }
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------\n");
    }
}