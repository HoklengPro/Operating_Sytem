# Deadlock Simulation - Fix Report

---

**Name:** CHHEANG HOKLENG 
** ID:** e2020695 
**Group:** I4_GIC_C
---

## Report Details


## Problem Summary

The `deadlock.py` file contained multiple syntax errors that prevented it from running:

### Issues Found

1. **Missing double underscores in magic methods:**
   - `def init()` → Should be `def __init__()`
   - `def str()` → Should be `def __str__()`

2. **Missing double underscores in main guard:**
   - `if name == "main":` → Should be `if __name__ == "__main__":`

3. **Duplicate code:**
   - The file had duplicate imports and class definitions that were removed

---

## Fixes Applied

| Line | Original Code | Fixed Code |
|------|--------------|------------|
| 5 | `def init(self, ...)` | `def __init__(self, ...)` |
| 10 | `def str(self):` | `def __str__(self):` |
| 298 | `if name == "main":` | `if __name__ == "__main__":` |

---

## Verification

The program was tested and now runs successfully, demonstrating:

### Screenshots

![Screenshot 1](Screenshot%202026-01-14%20at%2010.49.08%20in%20the%20morning.png)
*Figure 1: Initial code with syntax errors*

![Screenshot 2](Screenshot%202026-01-14%20at%2010.50.25%20in%20the%20morning.png)
*Figure 2: Code execution showing deadlock detection*

![Screenshot 3](Screenshot%202026-01-14%20at%2010.53.13%20in%20the%20morning.png)
*Figure 3: Fixed code running successfully - Version 1 (Deadlock)*

![Screenshot 4](Screenshot%202026-01-14%20at%2010.54.55%20in%20the%20morning.png)
*Figure 4: Fixed code running successfully - Version 2 (No Deadlock)*

### Version 1: Deadlock Problem
- Two threads transfer money between accounts in **opposite order**
- Results in a **circular wait condition** (deadlock)
- Output: `💀 DEADLOCK DETECTED!`

### Version 2: Deadlock Solution  
- Implements **fixed lock ordering** strategy
- Both threads acquire locks in the **same order** (by account ID)
- Results: `✓ ALL TRANSFERS COMPLETED SUCCESSFULLY!`

---

## Key Concepts Demonstrated

1. **Deadlock Conditions:**
   - Mutual Exclusion
   - Hold and Wait
   - No Preemption
   - **Circular Wait** ← The code breaks this condition

2. **Solution: Fixed Lock Ordering**
   ```python
   # Always lock accounts in order of ID (smallest first)
   first_lock = min(from_account, to_account, key=lambda acc: acc.account_id)
   second_lock = max(from_account, to_account, key=lambda acc: acc.account_id)
   ```

3. **Benefits:**
   - Prevents circular dependencies
   - Guarantees deadlock-free execution
   - No performance overhead

---

## Conclusion

All syntax errors have been corrected. The program now successfully demonstrates both:
- How deadlocks occur (naive locking approach)
- How to prevent them (fixed lock ordering)

The code is ready for educational use and demonstrates proper deadlock prevention techniques in concurrent programming.
