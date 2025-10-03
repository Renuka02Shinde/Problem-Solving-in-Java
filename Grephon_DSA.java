import java.util.Scanner;

public class Grephon_DSA {

    public static int parent_child_index(int arr[], int num) {
        int index = -1;
        int idxparent = -1;

        for (int i = 0; i < arr.length; i++) {
            if (num == arr[i]) {
                index = i;
                idxparent = (index - 1) / 2;
                break; 
            }
        }

        return idxparent;
    }

    public static int sibling_element(int arr[],int num)
    {
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int[] arr = {12, 43, 50, 2, 8, 45, 23, 5, 78, 3, 32};

        int idxparent = parent_child_index(arr, num); 

        if (idxparent == -1) {
            System.out.println("No parent found (either root or not in array).");
        } else {
            System.out.println("Index of parent is " + idxparent);
        }

        sc.close();
    }
}
