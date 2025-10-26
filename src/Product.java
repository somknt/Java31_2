
public class Product {
	
	private String name;
	private int price;
	static int productCount = 0;
	
	{
		this.name = "未設定";
		this.price = 0;
		productCount++;
		
		System.out.println("インスタンス初期化が実行されました");
	}
	
	Product(){
		
		System.out.println("Product()が実行されました");
		
	}
	
	Product(String name){ 
        this.name = name; 
        System.out.println("Product(String)が実行されました");
    } 
 
    Product(int price){ 
        this.price = price; 
        System.out.println("Product(int)が実行されました");
    } 
 
    Product(String name, int price){ 
        this.name = name; 
        this.price = price; 
        System.out.println("Product(String,int)が実行されました");
    } 
}
