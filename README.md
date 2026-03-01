# smart-discount-engine-testing
ISTQB-based Unit &amp; Database Testing project. Features Boundary Value Analysis (BVA) in Java and data validation using SQL.
This repository demonstrates the application of **Black-Box Testing** techniques and **Unit Testing** within a Java/Maven environment, following the **ISTQB** (International Software Testing Qualifications Board) standards.

## 📌 Business Requirements
The system calculates subscription pricing based on the user's age and subscription type:

| Category | Rule | Discount |
| :--- | :--- | :--- |
| **Junior** | Age < 18 | 20% |
| **Adult** | 18 <= Age < 65 | 0% (Full Price) |
| **Senior** | Age >= 65 | 40% |

- **Annual Base Price**: 100.0€
- **Monthly Base Price**: 10.0€

## 🛠 Testing Strategy: Boundary Value Analysis (BVA)
To ensure the logic is robust, I applied **Boundary Value Analysis** to the age limits (18 and 65). This technique focuses on the "edges" where defects are most likely to occur.

### Test Cases Matrix:
- **Test Case 1 (Age 17)**: Boundary (Inside Junior) -> **Expected: 20% Discount**
- **Test Case 2 (Age 18)**: Boundary (Limit Adult) -> **Expected: Full Price**
- **Test Case 3 (Age 64)**: Boundary (Limit Adult) -> **Expected: Full Price**
- **Test Case 4 (Age 65)**: Boundary (Inside Senior) -> **Expected: 40% Discount**



## 🐞 The "Intentional" Defect
For demonstration purposes, the initial code was released with a **logic defect** in the Senior boundary (`age > 650` instead of `age >= 65`).

1. **Failure Identification**: The test case `testAge65_ShouldApplySeniorDiscount` failed, identifying the bug.
2. **Defect Correction**: The code was fixed to meet the requirements.
3. **Regression Testing**: All tests were re-run to ensure the fix worked and no new bugs were introduced.

## 🚀 How to Run
1. Clone the repository.
2. Open in IntelliJ IDEA (ensure Maven is synced).
3. Run `mvn test` or right-click the `src/test/java` folder -> **Run 'All Tests'**.
