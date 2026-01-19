public class Main_Shapes
{   
    public static void main(String[] args){
        Shape[] arr=new Shape[2];
        arr[0]=new Circle("Circle" , 12.34);
        arr[1]=new Rectangle("Rectangle" , 20.56 , 15.98);
        
        for(Shape i : arr){
            i.displayShapeInfo();
            System.out.println("Area of " +i.getShapeName()+ " is : "+i.calculateArea());
            System.out.println("Perimeter of " +i.getShapeName()+ " is : "+i.calculatePerimeter()+"\n");
            
        }
        
    }
}