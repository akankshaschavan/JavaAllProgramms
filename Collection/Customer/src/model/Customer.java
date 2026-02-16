package model;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Customer {

		// TODO Auto-generated method stub
		private Integer id;
		private String name;
		private String mob;
		private String address;
		private String email;
		private ArrayList<Product>product;
		private Float total;
		
		
}