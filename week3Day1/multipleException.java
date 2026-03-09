public class multipleException {
    public static void main(String[] args) {
        try{
            int arr[]={1,2,3};
            int a=10/0;
            System.out.println(arr[5]);
    }
        catch(ArithmeticException | ArrayIndexOutOfBoundsException e){
            System.out.println("Exception occurred:" + e);
        }
    }
}
