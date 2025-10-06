import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args){
        String filePath = "C:\\Users\\Nicho\\OneDrive\\Skrivebord\\programering\\arbejdsark sotering\\src\\10000_numbersworstcase.text";
        int[] list = readNumbersFromFile(filePath);

        System.out.println(Arrays.toString(list));
        long startTime = System.nanoTime();
        quickSort(list);
        for (int i = 0; i < list.length; i++){
            System.out.println(list[i] + " ");
        }
        long endTime = System.nanoTime();
        long durationInMillis = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);

        System.out.println("Det tager " + durationInMillis + " ms");


    }

    public static void insertionSort (int[] list){
        for (int i = 1; i < list.length; i++){
            int currentElement = list[i];
            int k;
            for (k = i - 1; k >= 0 && list[k] > currentElement; k--) {
                list[k + 1] = list[k];
            }
            list[k+1] = currentElement;
        }
    }

    public static void quickSort(int[] list){
        quickSort(list, 0, list.length -1);
    }

    public static void quickSort (int[] list, int first, int last){
        if (last > first){
            int pivotIndex = partition(list, first, last);
            quickSort(list, first, pivotIndex -1);
            quickSort(list, pivotIndex + 1, last);
        }
    }

    public static int partition (int[] list, int first, int last) {
        int pivot = list[first]; //Vælger den første element some pivot
        int low = first + 1; // index for at søge frem
        int high = last; //index for baglæns sægning

         while (high > low) {
            //Søger frem fra vestre side
             while (low < high && list[low] <= pivot) {
                low++;
             }
            // søger frem fra højre side
                while (low <= high && list[high] > pivot) {
                high--;
                 }

                // skifter to elemetner in listen
                    if (high > low) {
                    int temp = list[high];
                    list[high] = list[low];
                    list[low] = temp;
                 }
         }
                while (high > first && list[high] >= pivot) {
                high--;
                }

                if (pivot > list[high]) {
                    list[first] = list[high];
                    list[high] = pivot;
                    return high;
                } else {
                    return first;
                }

    }
    public static int[] readNumbersFromFile(String filepath){
        try {
            String fileContent = new String(Files.readAllBytes(Paths.get(filepath)));

            String[] stringNumbers = fileContent.split(",");

            int[] numbers = new int[stringNumbers.length];
            for (int i = 0; i < stringNumbers.length; i++) {
                numbers[i] = Integer.parseInt(stringNumbers[i]);
            }
            return numbers;
        } catch (IOException e) {
            System.out.println("Fejl under læsning af fil " + e.getMessage());
            return new int[0];
        } catch (NumberFormatException e) {
            System.out.println("Fejl under konvertering af tal:  " + e.getMessage());
            return new int[0];
        }
    }
    }
