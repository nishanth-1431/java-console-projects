# Banking System v2: Checklist

Work top to bottom. After each step: compile (`javac -d out src/*.java`), test, commit.

## 1. User.java (done)
- [x] `private final` username and phone number
- [x] Constructor and getters, no setters

## 2. Account.java
- [ ] Fields, all private: account number (final), PIN, balance, wrong attempts, user (final)
- [ ] Constructor takes account number, PIN and user
- [ ] Balance and wrong attempts start at 0 inside the class
- [ ] Getters only where needed. No getter for the PIN
- [ ] `verifyPin`: refuse if locked, count wrong tries, reset the count on success
- [ ] `isLocked`: true after 3 wrong tries
- [ ] `deposit`: reject 0 and negative amounts
- [ ] `withdraw`: reject 0, negative and amounts the account type doesn't allow
- [ ] `changePin`: check old PIN, 4 digits, different from the old one
- [ ] Methods return a result (such as true/false); they don't read input

Commit: `feat: add Account operations`

## 3. SavingsAccount.java and CurrentAccount.java
- [ ] Both extend `Account` and call the parent constructor
- [ ] Savings: cannot go below a minimum balance (you choose it)
- [ ] Current: can go below 0 up to an overdraft limit (you choose it)
- [ ] Each one overrides the withdrawal rule (polymorphism)
- [ ] Decide: should `Account` be `abstract`? Can a plain account exist?

Commit: `feat: add savings and current accounts`

## 4. Interface
- [ ] Create one small interface for transactions (deposit, withdraw, get balance)
- [ ] `Account` implements it
- [ ] Be ready to explain: interface vs abstract class

Commit: `feat: add transaction interface`

## 5. Bank.java
- [ ] `ArrayList` of accounts
- [ ] Generate unique account numbers
- [ ] Create an account (savings or current)
- [ ] Find an account by number, and handle "not found"

Commit: `feat: add Bank class`

## 6. Menu.java (new file, keeps main small)
- [ ] Receives the `Scanner` and the `Bank`
- [ ] Start menu: create account, log in, exit
- [ ] Logged-in menu: deposit, withdraw, balance, change PIN, log out
- [ ] Read everything with `nextLine()`
- [ ] Letters where a number is expected show a message, no crash
- [ ] Validate phone number and 4-digit PIN
- [ ] Ask for the PIN again before withdrawal
- [ ] New PIN typed twice
- [ ] Log out if the account gets locked

Commit: `feat: add menus and input validation`

## 7. Main.java
- [ ] Create one `Scanner`, one `Bank`, one `Menu`, then start

## 8. Test before you message me
- [ ] Letters and empty input at every prompt
- [ ] Negative and zero amounts
- [ ] 3 wrong PINs, at login and at change PIN
- [ ] Wrong account number
- [ ] `0042` as a PIN
- [ ] Both account types at their withdrawal limit

## 9. Finish
- [ ] README: features, class table, structure, real sample run, status
- [ ] Root README: status to Completed
