# Bank Account Management System (State Pattern)

## 📐 UML Class Diagram

![Bank Account State Pattern UML](./STATE%20UML.JPG)

> This UML diagram illustrates the implementation of the **State Design Pattern**, showing the relationship between the `Account` class, the `AccountState` interface, and the concrete state classes: `ActiveState`, `SuspendedState`, and `ClosedState`.

---

## 📌 Overview
This project implements the **State Design Pattern** to manage different states of a bank account:
* **Active**: Full access to transactions.
* **Suspended**: Access restricted until reactivated.
* **Closed**: Account is terminated; no further actions allowed.

The State Pattern eliminates the need for complex conditional logic (`if-else` or `switch`) inside the `Account` class, making the system more maintainable and extensible.

---

## 🎯 Problem with Traditional Approach
Previously, the system relied on conditional checks inside the `Account` class to determine allowed actions based on account state.

❌ **Problems:**
* **Hard to maintain:** Adding one new state requires changing every method in the `Account` class.
* **Error-prone:** High risk of missing a check in one of the many conditional branches.
* **Violates Open/Closed Principle:** The class must be modified every time a new state is introduced.

✅ **Solution:**
Use the **State Pattern** to encapsulate state-specific behavior into separate classes.

---

## 🧠 Design Pattern Used
**State Pattern**

> Allows an object to alter its behavior when its internal state changes. The object will appear to change its class.

---

## 🧩 System Components

### 1️⃣ Account (Context Class)
**Attributes:**
* `accountNumber : String`
* `balance : Double`
* `accountState : AccountState`

**Responsibilities:**
* Holds the current state instance.
* Delegates actions to the current state.
* Provides a method to transition to a new state.

---

### 2️⃣ AccountState (State Interface)
Defines the contract for all concrete states:
* `deposit(Double amount)`
* `withdraw(Double amount)`
* `activate()`, `suspend()`, `close()`

---

### 3️⃣ Concrete States

#### 🟢 ActiveState
* **Allowed:** Deposit, Withdraw, Suspend, Close.
* **Restricted:** Cannot be "activated" again.

#### 🟡 SuspendedState
* **Allowed:** Activate, Close.
* **Restricted:** Deposits and Withdrawals are blocked.

#### 🔴 ClosedState
* **Restricted:** **ALL** operations are blocked. Once closed, the state is terminal.

---

## 🔁 State Transitions Logic

| Current State | Action: Activate | Action: Suspend | Action: Close |
| :--- | :--- | :--- | :--- |
| **Active** | No Change | ➡️ **Suspended** | ➡️ **Closed** |
| **Suspended** | ➡️ **Active** | No Change | ➡️ **Closed** |
| **Closed** | Blocked ❌ | Blocked ❌ | No Change |

---

## 🧪 Testing (AccountTest)

```java
public class AccountTest {
    public static void main(String[] args) {

        Account myAccount = new Account("1234", 10000.0);

        myAccount.activate(); 
        // Output: Account is already activated!

        myAccount.suspend(); 
        // Output: Account is suspended!

        myAccount.activate(); 
        // Output: Account is activated!

        myAccount.deposit(1000.0); 
        // Output: Account Number: 1234 | Balance: 11000.0

        myAccount.withdraw(100.0); 
        // Output: Account Number: 1234 | Balance: 10900.0

        myAccount.close(); 
        // Output: Account is closed!

        myAccount.activate(); 
        // Output: You cannot activate a closed account!
    }
}
