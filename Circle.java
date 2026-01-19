public class Circle extends Shape
{   
    private double radius;
    Circle(String shapeName , double radius){
        super(shapeName);
        this.radius=radius;
    }
    
    public void setRadius(double newRadius){
        this.radius=newRadius;
    }
    public double getRadius(){
        return this.radius;
    }
    
    @Override
    double calculateArea(){
        return 3.14*this.radius*this.radius; 
    }
    double calculatePerimeter(){
        return 2*3.14*this.radius;
    }
    
    public void displayShapeInfo(){
        super.displayShapeInfo();
        System.out.println("Radius Of Circle Is : "+this.radius);
    }
    
    
}