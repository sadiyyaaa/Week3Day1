public class multipleCatch {
    public static void main(String[] args) {
        try{
            int a=10/0;
        int[] arr= {1,2,3};
        System.out.println(arr[5]);

        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic Exception occured");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index out of bounds Exception occured");
        }

    }
    
}
