public class Rectangle extends Shape
{   
    private double length;
    private double breadth;
    
    public Rectangle(String shapeName , double length , double breadth){
        super(shapeName);
        this.length=length;
        this.breadth=breadth;
    }
    
    public void setLength(double newLength){
        this.length=newLength;
    }
    public void setBreadth(double newBreadth){
        this.breadth=newBreadth;
    }
    
    public double getLength(){
        return this.length;
    }
    public double getBreadth(){
        return this.breadth;
    }
    
    @Override
    double calculateArea(){
        return this.length*this.breadth; 
    }
    double calculatePerimeter(){
        return 2*(this.length+this.breadth);
    }
    
    public void displayShapeInfo(){
        super.displayShapeInfo();
        System.out.println("Length of the Rectangle is : "+this.length);
        System.out.println("Breadth of the Rectangle is : "+this.breadth);     
    }
    
    
}