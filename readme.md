# 🚀 Java + JavaScript Code Runner (GraalVM)

A simple **Java-based JavaScript Code Runner** built using **GraalVM**.  
This project allows users to write and execute JavaScript code directly from the terminal.

---

## 📌 Features

- ✅ Run JavaScript inside Java  
- ✅ Supports multiple test cases  
- ✅ Custom input support  
- ✅ Clean output display  
- ✅ Beginner-friendly project  

---

## 🛠️ Tech Stack

- Java  
- GraalVM (JavaScript Engine)  
- ICU4J (Required Dependency)  

---

## 📂 Project Structure


project/
│── JsCompiler.java
│── lib/
│ └── icu4j-67.1.jar


---

## ⚙️ Setup Instructions

### 1️⃣ Install GraalVM
Download: https://www.graalvm.org/

---

### 2️⃣ Set JAVA_HOME


setx JAVA_HOME "C:\Path\To\GraalVM"


---

### 3️⃣ Add to PATH


setx PATH "%JAVA_HOME%\bin;%PATH%"


---

### 4️⃣ Compile Code


javac -cp ".;lib/*" JsCompiler.java


---

### 5️⃣ Run Project


java -cp ".;lib/*" JsCompiler


---

## ▶️ How to Use

1. Run the program  
2. Enter JavaScript code  
3. Type `exit` to execute  

---

## 🧪 Test Cases

---

### ✅ TC-1: Odd / Even

```javascript
let num = 10;
if(num % 2 == 0){
    "Even";
} else {
    "Odd";
}
✅ TC-2: Triangle Pattern
let n = 5;
for(let i=1; i<=n; i++){
    let str = "";
    for(let j=1; j<=i; j++){
        str += "*";
    }
    console.log(str);
}
✅ TC-3: Armstrong Number
let num = 153;
let sum = 0;
let temp = num;

while(temp > 0){
    let rem = temp % 10;
    sum += rem * rem * rem;
    temp = Math.floor(temp / 10);
}

if(sum == num){
    "Armstrong";
} else {
    "Not Armstrong";
}
✅ TC-4: Array Reverse
let arr = [1,2,3,4];
JSON.stringify(arr.reverse());
✅ TC-5: Palindrome
let str = "madam";
let rev = str.split("").reverse().join("");

if(str == rev){
    "Palindrome";
} else {
    "Not Palindrome";
}