```markdown
# 🔁 Rearrange Array Elements by Sign

## 📌 Problem Statement

Given an array containing **positive and negative integers**, rearrange the array such that:

- Positive and negative numbers appear **alternately**
- **Relative order is preserved**

### 🔹 Variants
1. Equal number of positives & negatives  
2. Equal count but optimized placement  
3. Unequal count (leftovers allowed)  

---

## 1️⃣ Brute Force Approach

### 🔹 Intuition
- Separate positive and negative elements into two lists
- Pick one positive, then one negative, repeatedly
- Since order matters, extra space is required

---

### 🔹 Pseudocode
```

create pos list
create neg list

for each element in array:
if element > 0:
add to pos
else:
add to neg

create result list

for i from 0 to size(pos)-1:
add pos[i] to result
add neg[i] to result

return result

```

---

### 🔹 Code Idea
- Uses **three lists**: pos, neg, result

---

### 🔹 Time & Space Complexity

| Type  | Complexity |
|-------|------------|
| Time  | O(n)       |
| Space | O(n)       |

---

### 🔹 Drawback
- Uses extra lists  
- Not the most optimal in terms of space usage

---

## 2️⃣ Optimal Approach (Equal Positives & Negatives)

### 🔹 Intuition
- Since count is equal, final positions are fixed:  
  - Positive → even indices (0, 2, 4, …)  
  - Negative → odd indices (1, 3, 5, …)  
- Use two pointers to place directly

---

### 🔹 Pseudocode
```

create result array of size n
posIndex = 0
negIndex = 1

for each element in array:
if element > 0:
result[posIndex] = element
posIndex += 2
else:
result[negIndex] = element
negIndex += 2

return result

```

---

### 🔹 Key Insight
- No shifting  
- Direct placement  
- Order preserved

---

### 🔹 Time & Space Complexity

| Type  | Complexity |
|-------|------------|
| Time  | O(n)       |
| Space | O(n)       |

---

### 🔹 Why Space is O(n)
- A new array is required to maintain order  
- True O(1) in-place is **not possible**

---

## 3️⃣ Optimal Approach (Unequal Positives & Negatives)

### 🔹 Intuition
- Alternation possible only until one list ends  
- Remaining elements are appended at the end  
- Start with positive as per problem statement

---

### 🔹 Pseudocode
```

create pos list
create neg list

for each element in array:
if element > 0:
add to pos
else:
add to neg

create result array
i = 0, p = 0, q = 0

while p < pos.size and q < neg.size:
result[i++] = pos[p++]
result[i++] = neg[q++]

while p < pos.size:
result[i++] = pos[p++]

while q < neg.size:
result[i++] = neg[q++]

return result

```

---

### 🔹 Key Insight
- Merging two ordered lists  
- Leftovers are appended

---

### 🔹 Time & Space Complexity

| Type  | Complexity |
|-------|------------|
| Time  | O(n)       |
| Space | O(n)       |
```
