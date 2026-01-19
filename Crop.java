public abstract class  Crop implements Transportable
{
    private String cropName;
    private String season;
    private double landArea;//in acres
    
    Crop(String cropName , String season , double landArea){
        this.cropName=cropName;
        this.season=season;
        this.landArea=landArea;
    }
    
    public void setCropName(String newCropName){
        this.cropName=newCropName;
    }
    public void setSeason(String newSeason){
        this.season=newSeason;
    }
    public void setLandArea(double newLandArea){
        this.landArea=newLandArea;
    }
    
    public String getCropName(){
        return this.cropName;
    }
    public String getSeason(){
        return this.season;
    }
    public double getLandArea(){
        return this.landArea;
    }
    
    abstract double calculateYield();
    abstract String calculateWaterRequirement();
    
    @Override
    public double calculateTransportCost(){
        return  15000; // base cost for transportation in village area
    }
    public String getTransportMethod(){
        return "By "; // means of transportation finilized in specific child classes
    }
   
    
    void displayCropInfo(){
        System.out.println("Name of the crop is : "+this.cropName);
        System.out.println("Season during which the crop is cultivated is : "+this.season);
        System.out.println("Land Area for the crop is : "+this.landArea);
    }
}