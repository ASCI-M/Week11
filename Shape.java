public abstract class Shape implements Drawable
{   
    private String shapeName;
    
    public Shape( String shapeName){
        this.shapeName=shapeName; 
    }
    
    public void setShapeName(String newShapeName){
        this.shapeName=newShapeName;
    }
    public String getShapeName(){
        return this.shapeName;
    }
    
    abstract double calculateArea();
    abstract double calculatePerimeter();
    public void displayShapeInfo(){
        System.out.println("Name of the shape is : "+this.shapeName);
    }
    
    public boolean draw(){
        return true;
    }
    
}