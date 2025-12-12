1️⃣ Brute Force Approach (O(N²))
✔ Idea

Check every pair of (buy day, sell day) and calculate profit.

✔ Algorithm

Loop i from 0 to n–1 (buy day)

Loop j from i+1 to n–1 (sell day)

Compute: profit = prices[j] – prices[i]

Track the maximum profit

✔ Time Complexity: O(N²)
✔ Space Complexity: O(1)
✔ When to use:

Only for understanding; not recommended in interviews because it is too slow.

2️⃣ Optimal Approach (Single Pass) — O(N)
✔ Idea

Keep track of:

the minimum price so far (best buy day)

the maximum profit so far

✔ Algorithm

Initialize:

minPrice = prices[0]

maxProfit = 0

Loop from 1 to n–1:

profit = prices[i] – minPrice

update maxProfit

update minPrice if a new lower price is found

✔ Time Complexity: O(N)
✔ Space Complexity: O(1)
✔ Why this works?

Because you only need:

the cheapest price to buy

the best price to sell after that day