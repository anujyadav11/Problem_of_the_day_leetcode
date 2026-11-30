/*********************************************** JAVA **************************************************/

// Optimal Solution - Implemented a stateful cashier system using HashMap-based price lookup and periodic discount application.
/* "I use a HashMap for constant-time average price lookup and maintain a customer counter as instance state. Every nth customer receives the configured discount, after which the counter resets." */

class Cashier {
    int n;
    int discount;
    Map<Integer, Integer> map;
    int customerCnt = 0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        map = new HashMap<>();
        // Store product ID -> product price.
        for (int i = 0; i < products.length; i++) {
            int id = products[i];
            int price = prices[i];
            map.put(id, price);
        }
    }
    public double getBill(int[] product, int[] amount) {
        // Track the current customer number.
        customerCnt++;
        double bill = 0;
        // Calculate the total bill for all purchased products.
        for (int i = 0; i < product.length; i++) {
            int id = product[i];
            int count = amount[i];
            bill += map.get(id) * count;
        }
        // Apply the discount to every nth customer.
        if (customerCnt == n) {
            // Reset the counter for the next billing cycle.
            customerCnt = 0;
            // Calculate the discounted bill.
            bill = bill * ((100 - discount) / 100.0);
        }
        return bill;
    }
}

// Time Complexity :- O(n). for one pass for both functions.
// Space Complexity :- O(n). using hadhmap for product and prices.
