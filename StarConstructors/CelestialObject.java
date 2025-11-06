public class CelestialObject{
    public  double x;
    public  double y;
    public  double z;
    public  String name;
    
   public CelestialObject() {
    this.x = 0.0;
    this.y = 0.0;
    this.z = 0.0;
    this.name = "Soleil";
   }

   public CelestialObject(String name,double y, double x, double z ){
    this.name = name;
    this.y = y;
    this.x = x;
    this.z = z;
   }

   
}