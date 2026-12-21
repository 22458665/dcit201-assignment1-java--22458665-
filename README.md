# dcit201-assignment1-java--22458665-
 Object-Oriented Programming Assignment

Name: Nana Kwame Owusu-Forfie
Student ID: 22458665
Repository: https://github.com/22458665/dcit201-assignment1-java--22458665

 How to run

Each question is in its own folder and compiles on its own. 

| Question          | Folder             | Commands                                                     |
|-------------------|--------------------|--------------------------------------------------------------|
| Q1 Encapsulation  | `q1-encapsulation` | `cd q1-encapsulation`, `javac *.java`, `java WalletTest`     |
| Q2 Inheritance    | `q2-inheritance`   | `cd q2-inheritance`, `javac *.java`, `java VehicleTest`      |
| Q3 Polymorphism   |  `q3-polymorphism` | `cd q3-polymorphism`, `javac *.java`, `java PayrollTest`     |
| Q4 Abstraction    | `q4-abstraction`   | `cd q4-abstraction`, `javac *.java`, `java NotificationTest` |

---

Question 1: Encapsulation (Mobile Money Wallet)

### Output

```
--- Deposits ---
PASS | deposit 6000 (valid) -> true (expected true)
PASS | deposit -50 (invalid) -> false (expected false)
PASS | deposit 0 (invalid) -> false (expected false)

--- Withdrawals ---
PASS | withdraw 100 with wrong PIN -> false (expected false)
PASS | withdraw 200 with correct PIN -> true (expected true)

--- Transfers ---
PASS | Ama -> Kofi 300 -> true (expected true)
PASS | transfer to null receiver -> false (expected false)
PASS | transfer to self -> false (expected false)
PASS | transfer with wrong PIN -> false (expected false)

--- Balance and daily limit ---
PASS | Kofi withdraws 400 (balance is 300) -> false (expected false)
PASS | Ama withdraws 4000 (total today 4500) -> true (expected true)
PASS | Ama withdraws 600 (would reach 5100, over limit) -> false (expected false)
PASS | Ama withdraws 500 (total exactly 5000) -> true (expected true)
PASS | Ama withdraws 1 more (over limit) -> false (expected false)

--- PIN change ---
PASS | changePin with wrong old PIN -> false (expected false)
PASS | changePin with 2-digit new PIN -> false (expected false)
PASS | changePin 4321 -> 8765 -> true (expected true)
PASS | withdraw 50 with old PIN -> false (expected false)
PASS | withdraw 50 with new PIN -> true (expected true)

--- Invalid wallets ---
PASS | caught: Phone number must be 10 digits starting with 0
PASS | caught: Phone number must be 10 digits starting with 0
PASS | caught: PIN must be exactly 4 digits

--- Final state ---
Ama Mensah (024****567): GHS 1000.00 | transactions: 5
Kofi Owusu (020****567): GHS 250.00 | transactions: 2
```


Why there is no `setBalance()`:
A setter would let any code set the balance to any value, which skips every rule in the class. In `MoMoWallet` the balance can only change through `deposit`, `withdraw` and `transfer`. Each of these checks the amount, `withdraw` and `transfer` also check the PIN, the balance and the daily limit, and each keeps `transactionCount` up to date. Without a setter, the balance cannot be changed in a way that breaks these rules.

Why there is no `getPin()`:
The PIN is a secret. If the class had a getter, any other class could read it, which would defeat the point of having a PIN. The class never needs to give the PIN out, it only needs to compare it with what the caller supplies. `withdraw`, `transfer` and `changePin` do that comparison inside the class, so the PIN never leaves it.

What could go wrong if `balance` were public:
Any code could write `wallet.balance = 1000000;` and create money from nothing, or set a negative balance. It could also reduce the balance without a PIN, ignore the daily limit, or change the balance without `transactionCount` being updated. The data could no longer be trusted, and a bug anywhere in the program could corrupt it. Because `balance` is private, only the methods that validate every change can modify it.

How transactions are counted:
`transfer` calls the sender's `withdraw()` and the receiver's `deposit()`. This counts as one transaction for the sender and one for the receiver, so neither wallet counts it twice.

---

 Question 2: Inheritance (Transport Fares)

 Output

```
Trotro
  Reg: GR-1234-24 | Capacity: 15 | Route: Circle-Madina
  Fare for 20 km: GHS 21.00

Taxi
  Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 48.00

Taxi
  Reg: GT-9999-24 | Capacity: 4 | A/C: No
  Fare for 20 km: GHS 40.00

IntercityBus
  Reg: AS-9012-24 | Capacity: 60 | Company: STC
  Fare for 20 km: GHS 80.00

VipBus
  Reg: AS-3456-24 | Capacity: 45 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 120.00
```

Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

 Overriding `getRegistrationNumber()` in `Taxi`

I temporarily added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "FAKE";
}
```

The compiler gave this error:

```
Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

Explanation:
`getRegistrationNumber()` is declared `final` in `Vehicle`, and a `final` method cannot be overridden. The compiler therefore refuses to let `Taxi` replace it. This is useful because the registration number identifies the vehicle. If a subclass could override the getter, it could return a different value from the one that was stored, and code that uses a `Vehicle` reference could no longer trust it. I removed the method again after the test so the folder compiles.

---

## Question 3: Polymorphism (Staff Payroll)

### Output

```
--- Staff ---
E001 | Nana Owusu   | Salaried | GHS 3000.00
H001 | Serwah Akoto | Hourly | GHS 2850.00
C001 | Yaw Darko    | Commission | GHS 4500.00
I001 | Diamond Blazi | Intern | GHS 1200.00

Total payroll: GHS 11550.00

--- Bonus for Yaw Darko ---
Default (10%): GHS 450.00
Custom (15%):  GHS 675.00

--- describe() ---
Nana Owusu is on a fixed amount
Serwah Akoto worked 180.0 hours
Yaw Darko sold GHS 50000.00
Diamond Blazi is on a fixed amount

--- Hourly boundary checks ---
T001 | Test A | Hourly | GHS 2400.00
T002 | Test B | Hourly | GHS 1500.00
```


Compile-time polymorphism (method overloading):**
The two `calculateBonus` methods in `Payroll` have the same name but different parameter lists. The compiler chooses which one to call from the arguments in the call: `calculateBonus(e)` goes to the one-parameter version and `calculateBonus(e, 15)` goes to the two-parameter version. This is decided before the program runs.

Run-time polymorphism (method overriding):
`calculatePay()` and `getRole()` are overridden in the subclasses, and `Employee.toString()` calls them. In `totalPayroll` and in the printing loop, the calls are made through an `Employee` reference, but the JVM decides which version to run while the program is running, based on the actual object (dynamic dispatch).

Why each employee prints the correct role even though the array type is `Employee[]`:
The array type only decides which methods can be called, so the code can call `getRole()` on every element because `Employee` has that method. Which version runs depends on the object stored in that slot. For an `HourlyEmployee` object, `HourlyEmployee.getRole()` runs and returns `"Hourly"`. `toString()` is written once in `Employee`, and when it calls `getRole()` and `calculatePay()` it gets the object's own versions. If it read the fields directly, every employee would print "Salaried" and the wrong pay.

---

 Question 4: Abstraction (Student Notification Service)

Output

```
--- sendAll() ---
[SMS] To: 0241234567 | "Exam timetable is out. Check t..." | Cost: GHS 0.05
FAILED: invalid SMS recipient: 12345
[SMS] To: 0201234567 | "Reminder: Reminder: Reminder: ..." | Cost: GHS 0.15
[SMS] To: 0551234567 | "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA..." | Cost: GHS 0.05
[Email] To: ama@university.edu.gh | "Your fee statement is attached..." | Cost: GHS 0.00
FAILED: invalid Email recipient: kofi.university.edu.gh
[Push] To: tok_a1b2c3d4e5f6 | "Library closes at 9pm today." | Cost: GHS 0.00
FAILED: invalid Push recipient: tok_123

Total cost of valid notifications: GHS 0.25

--- scheduleAll() ---
SMS to 0241234567 scheduled for 2026-12-21 08:00
SMS to 0201234567 scheduled for 2026-12-21 08:00
SMS to 0551234567 scheduled for 2026-12-21 08:00
Email to ama@university.edu.gh scheduled for 2026-12-21 08:00

 Trying `new Notification(...)`

I temporarily added this line to `main`:

```java
Notification n = new Notification("0241234567", "Hello");
```

The compiler gave this error:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

Explanation:
`Notification` is abstract because it declares methods with no body (`getChannel()`, `isValidRecipient()` and `getCost()`). An object of `Notification` itself would have no code to run if someone called `getCost()`, so the compiler does not allow it. An object has to be created from a concrete subclass that implements all the abstract methods, such as `SmsNotification`. `Notification` can still be used as a reference type, for example `Notification n = new SmsNotification(...)`, which is how `NotificationService` handles all channels through one `List<Notification>`. I removed the line afterwards so the folder compiles.

 Why `Notification` is an abstract class and `Schedulable` is an interface

- `Notification` has things to share.** It stores the `recipient` and `message`, has a constructor and getters, and has the shared `send()` method, which is `final` so no channel can change the steps. An interface cannot hold instance fields or a constructor, but an abstract class can. SMS, email and push are also all kinds of notification, so the "is-a" relationship fits inheritance.
- `Schedulable` is a capability.** It only says "this can be scheduled", with no data and no shared code. Only some notifications have it (`PushNotification` does not), and any class could implement it, even one unrelated to notifications. A class can extend only one class but can implement many interfaces, so an interface leaves the class free to extend something else.
- Effect in the code:** `scheduleAll` has to check `n instanceof Schedulable` because not every `Notification` can be scheduled.
