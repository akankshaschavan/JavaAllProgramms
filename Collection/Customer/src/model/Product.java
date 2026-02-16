package model;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class Product {
	private Integer id;
	private String pname;
	private Float price;
	private Integer qty;
	private Float discount;
	private Float total;


	
	

}
