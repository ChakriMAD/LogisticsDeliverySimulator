package Model;

public abstract class Location {

    //Class Attributes
    private String id;
    private String name;
    private LocationType type;

     //Constructor
     public Location(String id,String name,LocationType type){
         this.id = id ;
         this.name = name ;
         this.type = type ;
     }



     // Getters & Setters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public LocationType getType() {
        return type;
    }


    // Display Method
    public abstract  void displayInfo();
}
