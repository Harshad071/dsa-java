import java.util.*;

class Solution {

    // Function to calculate stock span
    public static void stockspan(int[] stocks) {

        // Stack stores INDICES of stocks array
        Stack<Integer> s = new Stack<>();

        // Array to store final spans
        int[] span = new int[stocks.length];

        // First day's span is always 1
        span[0] = 1;

        // Push index of first element
        // We push INDEX, not value

        s.push(0);

        // Traverse remaining stock prices
        for (int i = 1; i < stocks.length; i++) {

            // Current stock price
            int currprice = stocks[i];

            /*
             Remove all smaller or equal previous prices
             because they cannot act as previous greater element
            */
            while (!s.isEmpty() && currprice >= stocks[s.peek()]) {
                s.pop();
            }

            /*
             If stack becomes empty,
             it means current price is greater than all previous prices

             So span = all days till current index
             = i + 1
            */
            if (s.isEmpty()) {

                span[i] = i + 1;

            } else {

                /*
                 Top of stack contains index of previous greater element
                */
                int prevHigh = s.peek();

                /*
                 Span = distance between current index
                 and previous greater element
                */
                span[i] = i - prevHigh;
            }

            /*
             Push current index into stack
             so it can help future elements
            */
            s.push(i);
        }

        // Print final span array
        for (int x : span) {
            System.out.print(x + " ");
        }
    }

    public static void main(String args[]) {

        // Stock prices
        int[] stocks = {100, 80, 60, 70, 60, 85, 100};

        // Function call
        stockspan(stocks);
    }
}