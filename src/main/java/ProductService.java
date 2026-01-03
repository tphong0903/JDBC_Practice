import java.io.*;
import java.util.List;

public class ProductService {
    private ProductDAO productDAO;
    private static final String FILE_DAT = "product.dat";
    private static final String FILE_TXT= "product.txt";
    public ProductService() {
        this.productDAO = new ProductDAO();
    }

    public void addProduct(){
        System.out.println("-----Add Product-----");
        Product product = new Product();

        product.setId(Validator.checkInt("ID: "));
        product.setProductName(Validator.checkString("Product Name: "));
        product.setProductType(Validator.checkString("Product Type: "));
        product.setBrand(Validator.checkString("Brand: "));
        product.setCost(Validator.checkDouble("Cost: "));
        product.setQuantity(Validator.checkInt("Quantity: "));
        product.setImageUrl(Validator.checkString("Image Url: "));

        System.out.printf("Add Product %d successfully \n",productDAO.addProduct(product));
    }

    public void updateProduct(){
        System.out.println("-----Update Product-----");
        int id = Validator.checkInt("ID Product: ");
        Product product = productDAO.findProductByID(id);

        product.setProductName(Validator.checkString("New Product Name: "));
        product.setProductType(Validator.checkString("New Product Type: "));
        product.setBrand(Validator.checkString("New Brand: "));
        product.setCost(Validator.checkDouble("New Cost: "));
        product.setQuantity(Validator.checkInt("New Quantity: "));
        product.setImageUrl(Validator.checkString("New Image Url: "));

        productDAO.updateProduct(product);
        System.out.printf("Add Product %d successfully \n",id);
    }

    public void findAllProduct(){
        System.out.println("-----List Product-----");
        for (Product product:productDAO.getAllProduct()) {
            System.out.println(product.toString());
        }
    }

    public void findProductById(){
        System.out.println("-----Find Product By ID-----");
        int id = Validator.checkInt("ID Product: ");
        Product product = productDAO.findProductByID(id);
        System.out.println(product.toString());
    }

    public void readProductDat(){
        System.out.println("-----Read Product Dat-----");
        List<Product> listProduct;
        try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(FILE_DAT))) {
            listProduct = (List<Product>) objectInputStream.readObject();
            if(listProduct != null)
                for (Product product:listProduct) {
                    System.out.println(product.toString());
                }
            else
                System.out.println("List is null");
        }catch (IOException | ClassNotFoundException e){
            System.err.println("\n"+e.getMessage());
        }
    }

    public void writeProductDat(){
        System.out.println("-----Write Product Dat-----");
        List<Product> listProduct = productDAO.getAllProduct();
        try(ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(FILE_DAT))) {
            objectOutputStream.writeObject(listProduct);
            System.out.println("Write Done");
        }catch (IOException e){
            System.err.println("\n"+e.getMessage());
        }
    }

    public void writeProductTXT(){
        System.out.println("-----Write Product TXT-----");
        List<Product> listProduct = productDAO.getAllProduct();
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(FILE_TXT))) {
            for(Product product : listProduct){
                StringBuilder line = new StringBuilder();
                line.append(product.getId())
                        .append(",")
                        .append(product.getProductName())
                        .append(",")
                        .append(product.getProductType())
                        .append(",")
                        .append(product.getBrand())
                        .append(",")
                        .append(product.getCost())
                        .append(",")
                        .append(product.getQuantity())
                        .append(",")
                        .append(product.getImageUrl())
                        .append("\n");
                bufferedWriter.write(line.toString());
            }
            System.out.println("Write TXT Done");
        }catch (IOException e){
            System.err.println("\n"+e.getMessage());
        }
    }

    public void readProductTXT(){
        System.out.println("-----Read Product TXT-----");
        try(BufferedReader bufferedWriter = new BufferedReader(new FileReader(FILE_TXT))) {
                String line;
                while((line = bufferedWriter.readLine()) != null ){
                    String[] item = line.split(",");
                    System.out.println(new Product(Integer.parseInt(item[0]),item[1],item[2],item[3],Double.parseDouble(item[4]),Integer.parseInt(item[5]),item[6]).toString());
                }
        }catch (IOException e){
            System.err.println("\n"+e.getMessage());
        }
    }
}
