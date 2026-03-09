public class filesimulation {
    public static void main(String[] args) {
        try{
            System.out.println("Resource Opened");
        }
        catch(Exception e){
            System.out.println("Error occurred: " + e);
        }
        finally{
            System.out.println("Resource Closed");
        }
    }
    
}
