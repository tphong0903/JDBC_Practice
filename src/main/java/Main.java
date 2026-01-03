public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductService();
        String text = """
                1. Add Product
                2. List Product
                3. Update Product
                4. Find Product By ID
                5. Read File Product Dat
                6. Write File Product Dat  
                7. Read File Product TXT
                8. Write File Product TXT
                9. Exit Program
                """;
        outer:
        while (true){
            System.out.println(text);
            int option = Validator.checkInt("Your Option: ");
            switch (option){
                case 1-> productService.addProduct();
                case 2-> productService.findAllProduct();
                case 3-> productService.updateProduct();
                case 4-> productService.findProductById();
                case 5-> productService.readProductDat();
                case 6-> productService.writeProductDat();
                case 7-> productService.readProductTXT();
                case 8-> productService.writeProductTXT();
                case 9-> {
                    System.out.println("Exit");
                    break outer;
                }
            }
        }
    }


}
