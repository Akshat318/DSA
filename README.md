class Solution {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }

        boolean[] isPrime = new boolean[n];
        for (int i = 2; i < n; i++) {
            isPrime[i] = true;
        }

       for (int i = 2; i * i < n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int count = 0;
        for (int i = 2; i < n; i++) {
            if (isPrime[i]) {
                count++;
            }
        }

        return count;
    }
}

<!---LeetCode Topics Start-->
# LeetCode Topics
## Array
|  |
| ------- |
| [0001-two-sum](https://github.com/Akshat318/DSA/tree/master/0001-two-sum) |
| [0078-subsets](https://github.com/Akshat318/DSA/tree/master/0078-subsets) |
| [0128-longest-consecutive-sequence](https://github.com/Akshat318/DSA/tree/master/0128-longest-consecutive-sequence) |
| [0204-count-primes](https://github.com/Akshat318/DSA/tree/master/0204-count-primes) |
| [0268-missing-number](https://github.com/Akshat318/DSA/tree/master/0268-missing-number) |
| [0347-top-k-frequent-elements](https://github.com/Akshat318/DSA/tree/master/0347-top-k-frequent-elements) |
| [0496-next-greater-element-i](https://github.com/Akshat318/DSA/tree/master/0496-next-greater-element-i) |
| [0560-subarray-sum-equals-k](https://github.com/Akshat318/DSA/tree/master/0560-subarray-sum-equals-k) |
| [0930-binary-subarrays-with-sum](https://github.com/Akshat318/DSA/tree/master/0930-binary-subarrays-with-sum) |
| [1202-smallest-string-with-swaps](https://github.com/Akshat318/DSA/tree/master/1202-smallest-string-with-swaps) |
| [1357-apply-discount-every-n-orders](https://github.com/Akshat318/DSA/tree/master/1357-apply-discount-every-n-orders) |
| [1385-find-the-distance-value-between-two-arrays](https://github.com/Akshat318/DSA/tree/master/1385-find-the-distance-value-between-two-arrays) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/Akshat318/DSA/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [1992-find-all-groups-of-farmland](https://github.com/Akshat318/DSA/tree/master/1992-find-all-groups-of-farmland) |
| [2097-valid-arrangement-of-pairs](https://github.com/Akshat318/DSA/tree/master/2097-valid-arrangement-of-pairs) |
| [2104-sum-of-subarray-ranges](https://github.com/Akshat318/DSA/tree/master/2104-sum-of-subarray-ranges) |
| [2256-minimum-average-difference](https://github.com/Akshat318/DSA/tree/master/2256-minimum-average-difference) |
| [2295-replace-elements-in-an-array](https://github.com/Akshat318/DSA/tree/master/2295-replace-elements-in-an-array) |
| [2567-minimum-score-by-changing-two-elements](https://github.com/Akshat318/DSA/tree/master/2567-minimum-score-by-changing-two-elements) |
| [3331-find-subtree-sizes-after-changes](https://github.com/Akshat318/DSA/tree/master/3331-find-subtree-sizes-after-changes) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Akshat318/DSA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
| [3505-minimum-operations-to-make-elements-within-k-subarrays-equal](https://github.com/Akshat318/DSA/tree/master/3505-minimum-operations-to-make-elements-within-k-subarrays-equal) |
| [3693-climbing-stairs-ii](https://github.com/Akshat318/DSA/tree/master/3693-climbing-stairs-ii) |
## Hash Table
|  |
| ------- |
| [0001-two-sum](https://github.com/Akshat318/DSA/tree/master/0001-two-sum) |
| [0003-longest-substring-without-repeating-characters](https://github.com/Akshat318/DSA/tree/master/0003-longest-substring-without-repeating-characters) |
| [0128-longest-consecutive-sequence](https://github.com/Akshat318/DSA/tree/master/0128-longest-consecutive-sequence) |
| [0268-missing-number](https://github.com/Akshat318/DSA/tree/master/0268-missing-number) |
| [0347-top-k-frequent-elements](https://github.com/Akshat318/DSA/tree/master/0347-top-k-frequent-elements) |
| [0496-next-greater-element-i](https://github.com/Akshat318/DSA/tree/master/0496-next-greater-element-i) |
| [0560-subarray-sum-equals-k](https://github.com/Akshat318/DSA/tree/master/0560-subarray-sum-equals-k) |
| [0930-binary-subarrays-with-sum](https://github.com/Akshat318/DSA/tree/master/0930-binary-subarrays-with-sum) |
| [1202-smallest-string-with-swaps](https://github.com/Akshat318/DSA/tree/master/1202-smallest-string-with-swaps) |
| [1357-apply-discount-every-n-orders](https://github.com/Akshat318/DSA/tree/master/1357-apply-discount-every-n-orders) |
| [2295-replace-elements-in-an-array](https://github.com/Akshat318/DSA/tree/master/2295-replace-elements-in-an-array) |
| [3331-find-subtree-sizes-after-changes](https://github.com/Akshat318/DSA/tree/master/3331-find-subtree-sizes-after-changes) |
| [3505-minimum-operations-to-make-elements-within-k-subarrays-equal](https://github.com/Akshat318/DSA/tree/master/3505-minimum-operations-to-make-elements-within-k-subarrays-equal) |
## Math
|  |
| ------- |
| [0204-count-primes](https://github.com/Akshat318/DSA/tree/master/0204-count-primes) |
| [0268-missing-number](https://github.com/Akshat318/DSA/tree/master/0268-missing-number) |
| [0319-bulb-switcher](https://github.com/Akshat318/DSA/tree/master/0319-bulb-switcher) |
| [0672-bulb-switcher-ii](https://github.com/Akshat318/DSA/tree/master/0672-bulb-switcher-ii) |
| [1201-ugly-number-iii](https://github.com/Akshat318/DSA/tree/master/1201-ugly-number-iii) |
| [1922-count-good-numbers](https://github.com/Akshat318/DSA/tree/master/1922-count-good-numbers) |
| [2520-count-the-digits-that-divide-a-number](https://github.com/Akshat318/DSA/tree/master/2520-count-the-digits-that-divide-a-number) |
| [3505-minimum-operations-to-make-elements-within-k-subarrays-equal](https://github.com/Akshat318/DSA/tree/master/3505-minimum-operations-to-make-elements-within-k-subarrays-equal) |
| [3789-minimum-cost-to-acquire-required-items](https://github.com/Akshat318/DSA/tree/master/3789-minimum-cost-to-acquire-required-items) |
## Dynamic Programming
|  |
| ------- |
| [2060-check-if-an-original-string-exists-given-two-encoded-strings](https://github.com/Akshat318/DSA/tree/master/2060-check-if-an-original-string-exists-given-two-encoded-strings) |
| [3505-minimum-operations-to-make-elements-within-k-subarrays-equal](https://github.com/Akshat318/DSA/tree/master/3505-minimum-operations-to-make-elements-within-k-subarrays-equal) |
| [3693-climbing-stairs-ii](https://github.com/Akshat318/DSA/tree/master/3693-climbing-stairs-ii) |
## Sliding Window
|  |
| ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Akshat318/DSA/tree/master/0003-longest-substring-without-repeating-characters) |
| [0930-binary-subarrays-with-sum](https://github.com/Akshat318/DSA/tree/master/0930-binary-subarrays-with-sum) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Akshat318/DSA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
| [3505-minimum-operations-to-make-elements-within-k-subarrays-equal](https://github.com/Akshat318/DSA/tree/master/3505-minimum-operations-to-make-elements-within-k-subarrays-equal) |
## Heap (Priority Queue)
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Akshat318/DSA/tree/master/0347-top-k-frequent-elements) |
| [3505-minimum-operations-to-make-elements-within-k-subarrays-equal](https://github.com/Akshat318/DSA/tree/master/3505-minimum-operations-to-make-elements-within-k-subarrays-equal) |
## Two Pointers
|  |
| ------- |
| [1385-find-the-distance-value-between-two-arrays](https://github.com/Akshat318/DSA/tree/master/1385-find-the-distance-value-between-two-arrays) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/Akshat318/DSA/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [3983-subsequence-after-one-replacement](https://github.com/Akshat318/DSA/tree/master/3983-subsequence-after-one-replacement) |
## Binary Search
|  |
| ------- |
| [0268-missing-number](https://github.com/Akshat318/DSA/tree/master/0268-missing-number) |
| [0278-first-bad-version](https://github.com/Akshat318/DSA/tree/master/0278-first-bad-version) |
| [1201-ugly-number-iii](https://github.com/Akshat318/DSA/tree/master/1201-ugly-number-iii) |
| [1385-find-the-distance-value-between-two-arrays](https://github.com/Akshat318/DSA/tree/master/1385-find-the-distance-value-between-two-arrays) |
## Sorting
|  |
| ------- |
| [0268-missing-number](https://github.com/Akshat318/DSA/tree/master/0268-missing-number) |
| [0347-top-k-frequent-elements](https://github.com/Akshat318/DSA/tree/master/0347-top-k-frequent-elements) |
| [1202-smallest-string-with-swaps](https://github.com/Akshat318/DSA/tree/master/1202-smallest-string-with-swaps) |
| [1385-find-the-distance-value-between-two-arrays](https://github.com/Akshat318/DSA/tree/master/1385-find-the-distance-value-between-two-arrays) |
| [2567-minimum-score-by-changing-two-elements](https://github.com/Akshat318/DSA/tree/master/2567-minimum-score-by-changing-two-elements) |
## Backtracking
|  |
| ------- |
| [0078-subsets](https://github.com/Akshat318/DSA/tree/master/0078-subsets) |
## Bit Manipulation
|  |
| ------- |
| [0078-subsets](https://github.com/Akshat318/DSA/tree/master/0078-subsets) |
| [0268-missing-number](https://github.com/Akshat318/DSA/tree/master/0268-missing-number) |
| [0672-bulb-switcher-ii](https://github.com/Akshat318/DSA/tree/master/0672-bulb-switcher-ii) |
## Greedy
|  |
| ------- |
| [2567-minimum-score-by-changing-two-elements](https://github.com/Akshat318/DSA/tree/master/2567-minimum-score-by-changing-two-elements) |
| [3789-minimum-cost-to-acquire-required-items](https://github.com/Akshat318/DSA/tree/master/3789-minimum-cost-to-acquire-required-items) |
## Recursion
|  |
| ------- |
| [1922-count-good-numbers](https://github.com/Akshat318/DSA/tree/master/1922-count-good-numbers) |
## Stack
|  |
| ------- |
| [0496-next-greater-element-i](https://github.com/Akshat318/DSA/tree/master/0496-next-greater-element-i) |
| [2104-sum-of-subarray-ranges](https://github.com/Akshat318/DSA/tree/master/2104-sum-of-subarray-ranges) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Akshat318/DSA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Segment Tree
|  |
| ------- |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Akshat318/DSA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Queue
|  |
| ------- |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Akshat318/DSA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Monotonic Stack
|  |
| ------- |
| [0496-next-greater-element-i](https://github.com/Akshat318/DSA/tree/master/0496-next-greater-element-i) |
| [2104-sum-of-subarray-ranges](https://github.com/Akshat318/DSA/tree/master/2104-sum-of-subarray-ranges) |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Akshat318/DSA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## Monotonic Queue
|  |
| ------- |
| [3420-count-non-decreasing-subarrays-after-k-operations](https://github.com/Akshat318/DSA/tree/master/3420-count-non-decreasing-subarrays-after-k-operations) |
## String
|  |
| ------- |
| [0003-longest-substring-without-repeating-characters](https://github.com/Akshat318/DSA/tree/master/0003-longest-substring-without-repeating-characters) |
| [1202-smallest-string-with-swaps](https://github.com/Akshat318/DSA/tree/master/1202-smallest-string-with-swaps) |
| [1961-check-if-string-is-a-prefix-of-array](https://github.com/Akshat318/DSA/tree/master/1961-check-if-string-is-a-prefix-of-array) |
| [2060-check-if-an-original-string-exists-given-two-encoded-strings](https://github.com/Akshat318/DSA/tree/master/2060-check-if-an-original-string-exists-given-two-encoded-strings) |
| [2243-calculate-digit-sum-of-a-string](https://github.com/Akshat318/DSA/tree/master/2243-calculate-digit-sum-of-a-string) |
| [2914-minimum-number-of-changes-to-make-binary-string-beautiful](https://github.com/Akshat318/DSA/tree/master/2914-minimum-number-of-changes-to-make-binary-string-beautiful) |
| [3331-find-subtree-sizes-after-changes](https://github.com/Akshat318/DSA/tree/master/3331-find-subtree-sizes-after-changes) |
| [3983-subsequence-after-one-replacement](https://github.com/Akshat318/DSA/tree/master/3983-subsequence-after-one-replacement) |
## Simulation
|  |
| ------- |
| [2243-calculate-digit-sum-of-a-string](https://github.com/Akshat318/DSA/tree/master/2243-calculate-digit-sum-of-a-string) |
| [2295-replace-elements-in-an-array](https://github.com/Akshat318/DSA/tree/master/2295-replace-elements-in-an-array) |
## Union-Find
|  |
| ------- |
| [0128-longest-consecutive-sequence](https://github.com/Akshat318/DSA/tree/master/0128-longest-consecutive-sequence) |
| [1202-smallest-string-with-swaps](https://github.com/Akshat318/DSA/tree/master/1202-smallest-string-with-swaps) |
| [2076-process-restricted-friend-requests](https://github.com/Akshat318/DSA/tree/master/2076-process-restricted-friend-requests) |
## Tree
|  |
| ------- |
| [3331-find-subtree-sizes-after-changes](https://github.com/Akshat318/DSA/tree/master/3331-find-subtree-sizes-after-changes) |
## Depth-First Search
|  |
| ------- |
| [0672-bulb-switcher-ii](https://github.com/Akshat318/DSA/tree/master/0672-bulb-switcher-ii) |
| [1202-smallest-string-with-swaps](https://github.com/Akshat318/DSA/tree/master/1202-smallest-string-with-swaps) |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/Akshat318/DSA/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1992-find-all-groups-of-farmland](https://github.com/Akshat318/DSA/tree/master/1992-find-all-groups-of-farmland) |
| [2097-valid-arrangement-of-pairs](https://github.com/Akshat318/DSA/tree/master/2097-valid-arrangement-of-pairs) |
| [3331-find-subtree-sizes-after-changes](https://github.com/Akshat318/DSA/tree/master/3331-find-subtree-sizes-after-changes) |
## Prefix Sum
|  |
| ------- |
| [0560-subarray-sum-equals-k](https://github.com/Akshat318/DSA/tree/master/0560-subarray-sum-equals-k) |
| [0930-binary-subarrays-with-sum](https://github.com/Akshat318/DSA/tree/master/0930-binary-subarrays-with-sum) |
| [2256-minimum-average-difference](https://github.com/Akshat318/DSA/tree/master/2256-minimum-average-difference) |
## Divide and Conquer
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Akshat318/DSA/tree/master/0347-top-k-frequent-elements) |
## Bucket Sort
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Akshat318/DSA/tree/master/0347-top-k-frequent-elements) |
## Counting
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Akshat318/DSA/tree/master/0347-top-k-frequent-elements) |
## Quickselect
|  |
| ------- |
| [0347-top-k-frequent-elements](https://github.com/Akshat318/DSA/tree/master/0347-top-k-frequent-elements) |
## Graph Theory
|  |
| ------- |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/Akshat318/DSA/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1791-find-center-of-star-graph](https://github.com/Akshat318/DSA/tree/master/1791-find-center-of-star-graph) |
| [2076-process-restricted-friend-requests](https://github.com/Akshat318/DSA/tree/master/2076-process-restricted-friend-requests) |
| [2097-valid-arrangement-of-pairs](https://github.com/Akshat318/DSA/tree/master/2097-valid-arrangement-of-pairs) |
## Design
|  |
| ------- |
| [1357-apply-discount-every-n-orders](https://github.com/Akshat318/DSA/tree/master/1357-apply-discount-every-n-orders) |
## Combinatorics
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/Akshat318/DSA/tree/master/1201-ugly-number-iii) |
## Number Theory
|  |
| ------- |
| [0204-count-primes](https://github.com/Akshat318/DSA/tree/master/0204-count-primes) |
| [1201-ugly-number-iii](https://github.com/Akshat318/DSA/tree/master/1201-ugly-number-iii) |
## Least Common Multiple
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/Akshat318/DSA/tree/master/1201-ugly-number-iii) |
## Euclidean Algorithm
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/Akshat318/DSA/tree/master/1201-ugly-number-iii) |
## Greatest Common Divisor
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/Akshat318/DSA/tree/master/1201-ugly-number-iii) |
## Inclusion-Exclusion Principle
|  |
| ------- |
| [1201-ugly-number-iii](https://github.com/Akshat318/DSA/tree/master/1201-ugly-number-iii) |
## Breadth-First Search
|  |
| ------- |
| [0672-bulb-switcher-ii](https://github.com/Akshat318/DSA/tree/master/0672-bulb-switcher-ii) |
| [1202-smallest-string-with-swaps](https://github.com/Akshat318/DSA/tree/master/1202-smallest-string-with-swaps) |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/Akshat318/DSA/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
| [1992-find-all-groups-of-farmland](https://github.com/Akshat318/DSA/tree/master/1992-find-all-groups-of-farmland) |
## Topological Sort
|  |
| ------- |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/Akshat318/DSA/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
## Directed Acyclic Graph
|  |
| ------- |
| [1203-sort-items-by-groups-respecting-dependencies](https://github.com/Akshat318/DSA/tree/master/1203-sort-items-by-groups-respecting-dependencies) |
## Enumeration
|  |
| ------- |
| [0204-count-primes](https://github.com/Akshat318/DSA/tree/master/0204-count-primes) |
## Primality Test
|  |
| ------- |
| [0204-count-primes](https://github.com/Akshat318/DSA/tree/master/0204-count-primes) |
## Sieve Theory
|  |
| ------- |
| [0204-count-primes](https://github.com/Akshat318/DSA/tree/master/0204-count-primes) |
## Prime Number Sieve
|  |
| ------- |
| [0204-count-primes](https://github.com/Akshat318/DSA/tree/master/0204-count-primes) |
## Eulerian Circuit
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/Akshat318/DSA/tree/master/2097-valid-arrangement-of-pairs) |
## Eulerian Path
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/Akshat318/DSA/tree/master/2097-valid-arrangement-of-pairs) |
## Semi-Eulerian Graph
|  |
| ------- |
| [2097-valid-arrangement-of-pairs](https://github.com/Akshat318/DSA/tree/master/2097-valid-arrangement-of-pairs) |
## Matrix
|  |
| ------- |
| [1992-find-all-groups-of-farmland](https://github.com/Akshat318/DSA/tree/master/1992-find-all-groups-of-farmland) |
## Brainteaser
|  |
| ------- |
| [0319-bulb-switcher](https://github.com/Akshat318/DSA/tree/master/0319-bulb-switcher) |
## Interactive
|  |
| ------- |
| [0278-first-bad-version](https://github.com/Akshat318/DSA/tree/master/0278-first-bad-version) |
<!---LeetCode Topics End-->