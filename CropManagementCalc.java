public class CropManagementCalc
{   
    public static void main(String[] args){
        Crop[] crops=new Crop[3];
        
        //RUN-TIME POLYMORPHISM
        crops[0]=new Rice("Rice" , "Monsoon" , 124.34 , 428);
        crops[1]=new Wheat("Wheat" , "Winter" , 100.76 , 345);   
        crops[2]=new Maize("Maize" , "Hill-Friendly" , 72.32 , 233);
        
        for(Crop  i : crops){
            i.displayCropInfo();
            System.out.println("Total Yield For " +i.getCropName()+ " Is : "+i.calculateYield());
            System.out.println("Water Requirement For " +i.getCropName()+ " Is : "+i.calculateWaterRequirement());
            System.out.println("Transportation Cost For " +i.getCropName()+ " Is : Rs."+i.calculateTransportCost());
             System.out.println("Transportation Method For " +i.getCropName()+ " Is : "+i.getTransportMethod()+"\n\n");
            
            
        }
    }
}