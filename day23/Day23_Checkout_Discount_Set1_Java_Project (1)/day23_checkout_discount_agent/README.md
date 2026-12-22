# Day 23 – Java Checkout Discount Rule (Set 1)

## Business requirement
Apply a 10% discount to eligible products when the cart contains at least two eligible units.

**Implementation assumption:** the threshold counts eligible units across the cart. Once the threshold is met, the 10% discount applies to the eligible subtotal only. Ineligible products are not discounted. Confirm this interpretation with the product owner before production use.

## Project structure
```text
checkout-discount-agent/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/naveentutorial/checkout/
    │   ├── CartItem.java
    │   ├── CheckoutResult.java
    │   ├── CheckoutService.java
    │   └── Main.java
    └── test/java/com/naveentutorial/checkout/
        └── CheckoutServiceTest.java
```

## Run
Requires JDK 17+ and Maven.

```bash
mvn clean test
mvn exec:java -Dexec.mainClass="com.naveentutorial.checkout.Main"
```

If the exec plugin is not configured, run `Main` from your IDE, or compile and run it using your IDE's Java application runner.

## Expected demo output
```text
Subtotal          : 220.00
Eligible quantity : 2
Discount applied  : true
Discount amount   : 20.00
Final total       : 200.00
```

## Agentic SDLC flow
```text
Requirement received
        |
        v
Agent reads issue and repository (read-only)
        |
        v
Plan change and identify affected checkout classes
        |
        v
Human confirms discount interpretation and acceptance criteria
        |
        v
Agent edits an isolated branch
        |
        v
Agent runs unit tests and reviews the diff
        |
        v
Human code review and approval
        |
        v
Merge through normal protected-branch process
        |
        v
Update README / change documentation
```

## Tools and permissions
| Tool | Read-only actions | Actions requiring approval |
|---|---|---|
| Repository | Read files, inspect history and diffs | Create branch, write files, commit, merge |
| Test runner | Inspect test configuration and results | Execute tests in an approved isolated environment |
| Issue tracker | Read issue and acceptance criteria | Add comments, change status, close issue |
| Documentation | Read existing guidance | Publish or modify shared documentation |

## Human-in-the-loop checkpoints
1. **Product owner:** approves what “buy two” means, eligible products and discount scope.
2. **Developer/technical lead:** approves the implementation plan and reviews the code diff.
3. **QA engineer:** reviews test coverage and confirms acceptance criteria.
4. **Repository maintainer/release owner:** approves merge and release.

## Three guardrails
1. No direct commits or merges to `main`; use a feature branch and pull request.
2. No production data or production credentials; use synthetic test data and least-privilege access.
3. Mandatory automated tests and human review must pass before merge.

## Why an agent is different from a chatbot
A chatbot mainly responds with suggestions or code snippets. An agent can work toward a goal across multiple steps: inspect the issue, read repository files, plan a change, edit code, run tests, examine failures and prepare a review request. Its tool access must be permission-limited, actions must be logged, and consequential actions require human approval.

## Test coverage
- Two eligible units: 10% discount is applied.
- One eligible unit: no discount.
- Eligible and ineligible products: only eligible subtotal is discounted.
- Invalid zero quantity and negative price are rejected.
