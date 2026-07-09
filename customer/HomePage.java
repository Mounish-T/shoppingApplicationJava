package customer;
import java.util.*;

public class HomePage{
    public void health(){
        System.out.println("Customer Home Page is working");
    }

    public void initializeApp(){
        Scanner sc = new Scanner(System.in);
        String username = "John";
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
    private String id, name, category;
    private double price;
    
    public Product(String id, String name, String category, double price){
        setId(id);
        setName(name);
        setCategory(category);
        setPrice(price);
    }

    public void setId(String id){ this.id = id; }

    public void setName(String name){ this.name = name; }
    
    public void setCategory(String category){ this.category = category; }

    public void setPrice(double price){ this.price = price; }

    public String getId(){ return this.id; }
    
    public String getName(){ return this.name; }
    
    public String getCategory(){ return this.category; }
    
    public double getPrice(){ return this.price; }
}

class ViewProductsPage{
    Map<String, List<Product>> data = Map.of(
        "Electronics", List.of(
            new Product("101", "Earphone", "Electronics", 1500),
            new Product("102", "SmartPhone", "Electronics", 15000),
            new Product("103", "Smartwatches", "Electronics", 5000),
            new Product("104", "Monitors", "Electronics", 13000)
        ),
        
        "Kitchen", List.of(
            new Product("105", "Fryers", "Kitchen", 4700),
            new Product("106", "Blenders", "Kitchen", 3000),
            new Product("107", "Toasters", "Kitchen", 3000),
            new Product("108", "Kettles", "Kitchen", 1500)
        ),
        
        "Beauty", List.of(
            new Product("109", "Sunscreen", "Beauty", 500),
            new Product("110", "Moisturizer", "Beauty", 400),
            new Product("111", "Perfume", "Beauty", 1500),
            new Product("112", "Lipstick", "Beauty", 650)
        )
    );

    String[] category = {"Electronics", "Kitchen", "Beauty"};
    
    Scanner sc = new Scanner(System.in);
    
    public void viewProducts(String username){

        System.out.println("-------------------------***************************-------------------------\n");
        System.out.println("View Products Page");
        System.out.println("-------------------------***************************-------------------------\n");

        while(true){
            int id = 1;
            for(String categories : data.keySet()){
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
            }
            catch(Exception e){
                System.out.println("Invalid Input");
                return;
            }
        }
    }
    
    private void displayProducts(String category){
        List<Product> products = data.get(category);
        System.out.println("-------------------------***************************-------------------------\n");
        for(Product product : products){
            System.out.println("Product Id: " + product.getId() + "\nProduct Name: " + product.getName() + "\nProduct Category: " + product.getCategory() + "\nProduct Price: " + product.getPrice());
            System.out.println("-------------------------***************************-------------------------\n");
        }
    }
    
    private Product findProduct(String category, String orderId){
        for(Product product : data.get(category)){
            if(product.getId().equals(orderId)) return product;
        }
        return null;
    }

}