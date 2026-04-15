Below is the final **README.md**—ready to copy-paste into your repository.

# Scientific Calculator

A lightweight **Java 17 / Swing** desktop app that gives you a real scientific calculator on any machine – history pane, memory keys, full keyboard support, the lot.

---

## ✨ Features

| Area             | Buttons & Tricks                                                                                               |
|------------------|----------------------------------------------------------------------------------------------------------------|
| Everyday math    | +  −  ×  ÷  %                                                                                                  |
| Scientific stuff | sin / cos / tan (+ inverses) · x<sup>y</sup> · √ · x² · e<sup>x</sup> · 10<sup>x</sup> · ln · log₁₀ · n!       |
| Angles           | One-tap **deg ↔ rad** toggle                                                                                   |
| Memory           | Classic **MS  MR  MC  M+  M-** keys                                                                            |
| Quality-of-life  | Unlimited input length, live editing & display, scrollable history with a *Clear* button                        |
| Look & feel      | Fixed window, turquoise-on-black theme, custom scroll-bars, complete keyboard map                               |

---

## 🏗️ How to build & run

### You’ll need
* **JDK 17** (no external libraries)

### Command-line quick start
```bash
# compile everything under src/ into ./out
javac -d out $(find src -name '*.java')

# run the app
java -cp out Main
````

---

## 🛠️ Under the hood

* **Modular OOP** – GUI panels talk to a single `CalculationEngine`.
* **Pluggable functions** – scientific keys are just entries in a `Map<String, UnaryOp>`; adding a new one is a one-liner.
* **Fail-safe maths** – friendly messages instead of crashes on 1/0, domain errors, or numbers that blow the display.
* **Custom skin** – dark palette, tweaked scroll-bars, same fonts on every OS.

---

## 🚀 Handy keyboard shortcuts

```
0-9  .          → type digits / decimal
Backspace       → erase last character
Enter or =      → evaluate
+ − * / % ^     → operators
c  or  C        → clear all
```

---

## 👥 Who did what

| Name                 | Matriculation Number |
| -------------------- |----------------------|
| Azra Özdaş           | 47786847             |
| Dilay Tarhan         | 63750626             |
| Müslüm Selim Akşahin | 28841832             |
| Mert Umarusman       | 55632239             |

