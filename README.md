QuickSort Worst-Case Time and Space Complexity (Java)

Name: Nathan Mike
Reg No: SCT222-0159/2024

Why This Gives the Worst Case
The input array [10, 15, 20, 30, 40] is already sorted in ascending order, and the code always picks the first element (low) as the pivot. Since the pivot is the smallest element in every pass, each partition splits the array into 0 elements on the left and n - 1 elements on the right.

Time Complexity: O(n^2)
Each partition checks n elements and leaves a subarray of size n - 1:
T(n) = T(0) + T(n - 1) + cn

Expanding this step by step:
T(n) = T(n - 1) + cn
T(n) = T(n - 2) + c(n - 1) + cn
...
T(n) = c * n(n + 1) / 2

Dropping the constants gives a worst-case time complexity of O(n^2).

Space Complexity: O(n)
The sorting happens in-place using swaps, so extra array memory is O(1). However, because the subarray only shrinks by 1 element per call, the recursion call stack goes n - 1 levels deep, giving a worst-case space complexity of O(n).
