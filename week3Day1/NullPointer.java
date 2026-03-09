public class NullPointer {
    public static void main(String[] args) {
        try{
            String name=null;
            int length=name.length();
            System.out.println("Length: "+length);
        }
        catch(NullPointerException e){
            System.out.println("Null Pointer Exception Occurred");
        }
    }
    
}
