<div align="center">

# 🎯 Java Quiz Game

**10 questions. Instant feedback. One final grade.**

![Java](https://img.shields.io/badge/Java-Console-orange)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)
![Project](https://img.shields.io/badge/Project-01-blue)

</div>

---

## ✨ Features
- 👤 Player name is required to enter
- 📋 Menu to start the quiz, view the previous result or exit
- ❓ 10 Java questions with options A to D
- 🛡️ Invalid or empty answers ask again for the same question
- ✅ Instant feedback with an explanation after every answer
- 🏆 Final score, percentage and grade

## 🖥️ Sample Run
```text
==============================

1. What is the output of System.out.println(10 + 20 + "30");?
A) 102030
B) 3030
C) 60
D) Compilation error

Choose the option: b
Correct answer!
Explanation: Evaluation runs left-to-right: 10 + 20 adds to 30, then 30 + "30" concatenates into "3030".
```

## 📊 Grading
| Percentage | Grade |
|:---:|:---:|
| 90 and above | **A** |
| 80–89 | **B** |
| 70–79 | **C** |
| 60–69 | **D** |
| Below 60 | **F** |

## 🧩 Class Structure
| Class | Responsibility |
|---|---|
| `Main` | Name input and menu |
| `Question` | Question text, options, answer and explanation |
| `Quiz` | Questions, answer checking, scoring and results |

## 🚀 How to Run
Requires a JDK. From the `01-quiz-game` folder, with the `.java` files in `src/`:

```bash
javac -d out src/*.java
java -cp out Main
```

## 📚 Concepts Practised
`Classes` `Constructors` `Encapsulation` `Arrays` `Methods` `Loops` `Conditionals` `Strings` `Input Validation`

## 🔧 Possible Improvements
- [ ] Share one `Scanner` between `Main` and `Quiz`
- [ ] Use `questions.length` in results instead of `10`
- [ ] Reset scores inside `startQuiz`
- [ ] Accept only Y or N at confirmation prompts