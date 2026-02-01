public class Main {
    public static void main(String[] args){

        int bottle = 10;

        while(bottle > 0) {

            if (bottle == 1){
                System.out.println(bottle + " green bottle is standing on a table and one bottle falls.");
            } else {
                System.out.println(bottle + " green bottles are standing on a table and one bottle falls.");
            }
            bottle--;
        }


    }
}
