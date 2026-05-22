
public class Plane {

	private String model;
	private String type;


	public Plane(String model,String type) { // Initializes a plane with a specified model and type
		this.model=model;
		this.type=type;
	}
	
	
	// Provides a readable representation of the plane in the format "Model (Type)"
	 public String toString() {
		 return   model + " and type:" + type ; 
	 } 
	

}
