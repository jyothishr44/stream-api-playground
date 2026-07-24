# 🚀 Java Stream API Practice Collection

A comprehensive collection of Java Stream API programs that demonstrate the power of functional programming introduced in Java 8. This repository contains beginner to intermediate Stream API examples covering filtering, mapping, sorting, grouping, partitioning, collectors, flatMap, frequency counting, Optional, numeric streams, and many interview-oriented coding problems.

The primary goal of this project is to understand how Stream API works internally and to solve common programming problems using functional programming instead of traditional loops.

---

## 📌 About Stream API

Java Stream API provides a functional approach to processing collections of data. It allows developers to perform complex data manipulation operations in a concise, readable, and efficient manner.

Unlike collections, Streams do not store data. Instead, they process data through a sequence of operations called a **pipeline**.

A Stream pipeline generally consists of:

- Source
- Intermediate Operations
- Terminal Operation

Example:

```java
numbers.stream()
       .filter(n -> n % 2 == 0)
       .map(n -> n * 2)
       .collect(Collectors.toList());
```

---

# ✨ Features Covered

This repository includes examples of:

- Stream Creation
- Filtering Elements
- Mapping Objects
- Sorting Data
- Removing Duplicates
- Finding Maximum & Minimum
- Finding Sum
- Frequency Counting
- Word Frequency
- Character Frequency
- Collectors
- Joining Strings
- FlatMap
- List to Map Conversion
- Grouping Data
- Partitioning
- Lazy Evaluation
- Numeric Streams
- Optional Handling
- Top K Frequent Elements
- First Non-Repeating Character
- Longest String
- StartsWith Operations
- Employee Stream Problems
- String Stream Problems
- Interview Coding Questions using Streams

---

# 📂 Project Structure

```
src/

├── LaunchStream.java
├── LaunchStream2.java
├── LaunchStream3.java
├── LaunchStream4.java
├── LaunchStream5.java
│
├── FilterEvenNumbers.java
├── EvenNumbers.java
├── RemoveDuplicates.java
├── SortInDescendingOrder.java
├── MaxElement.java
├── SumOfElements.java
├── LongestString.java
│
├── CountFrequency.java
├── CountWordFrequency.java
├── FrequencyCount.java
├── TopKFrequent.java
├── TopKFrequentWords.java
│
├── StartsWithS.java
├── AnyStringStartsWithA.java
├── ConvertToUppercase.java
├── CommaSeparated.java
├── WordsGreaterThan3.java
├── FirstNonRepeatingCharStream.java
│
├── FlatMap.java
├── ListToMap.java
├── CollectorsJoiningDemo.java
├── SummaryStatisticsDemo.java
├── LazyExecutionExample.java
│
├── GroupBySalary.java
├── GroupByFirstLetter.java
├── GroupNamesByLength.java
├── GroupStudentsByGender.java
├── PartitioningExample.java
│
├── EmployeesStartingWith.java
├── FilterEmployees.java
│
└── IntStreams
```

---

# 📚 Topics Practiced

### ✅ Stream Creation

- stream()
- Stream.of()
- Arrays.stream()
- IntStream

---

### ✅ Intermediate Operations

- filter()
- map()
- flatMap()
- sorted()
- distinct()
- limit()
- skip()
- peek()

---

### ✅ Terminal Operations

- collect()
- forEach()
- count()
- findFirst()
- findAny()
- anyMatch()
- allMatch()
- noneMatch()
- max()
- min()
- reduce()
- toList()

---

### ✅ Collectors Used

- Collectors.toList()
- Collectors.toSet()
- Collectors.toMap()
- Collectors.groupingBy()
- Collectors.partitioningBy()
- Collectors.joining()
- Collectors.counting()
- Collectors.summingInt()

---

# 💻 Sample Problems Included

✔ Filter even numbers

✔ Convert strings to uppercase

✔ Remove duplicate elements

✔ Sort in descending order

✔ Find maximum element

✔ Find longest string

✔ Sum all numbers

✔ Count frequency of characters

✔ Count frequency of words

✔ Find first non-repeating character

✔ Convert List into Map

✔ Join strings using Collectors

✔ FlatMap nested collections

✔ Group employees by salary

✔ Group names by length

✔ Group students by gender

✔ Partition numbers into even and odd

✔ Top K frequent elements

✔ Top K frequent words

✔ Find strings starting with a specific character

✔ Words greater than a given length

✔ Lazy Evaluation demonstration

✔ Summary Statistics

---

# 🎯 Learning Objectives

This repository helps in understanding:

- Functional Programming in Java
- Stream Pipelines
- Lambda Expressions
- Method References
- Collectors
- Reduction Operations
- Immutable Data Processing
- Stream Performance
- Interview Coding Techniques
- Real-world Stream API Usage

---

# 🛠 Technologies Used

- Java
- Java 8+ Stream API
- IntelliJ IDEA
- Collections Framework

---

# ▶️ How to Run

1. Clone the repository

```bash
git clone https://github.com/jyothishr44/stream-api-playground.git
```

2. Open the project in IntelliJ IDEA (or any Java IDE).

3. Navigate to the `src` folder.

4. Run any Java file individually to understand the corresponding Stream API concept.

---

# 🎓 Who is this Repository For?

- Java Beginners
- Students learning Java 8+
- Placement Preparation
- Coding Interview Practice
- Stream API Revision
- College Lab Practice
- Developers transitioning from loops to functional programming

---

# 📈 Key Concepts Demonstrated

- Functional Programming
- Lambda Expressions
- Method References
- Predicate
- Function
- Consumer
- Supplier
- Stream Pipelines
- Lazy Evaluation
- Immutable Operations
- Reduction
- Collectors
- Parallel Stream Basics

---

# ⭐ Benefits of Stream API

- Cleaner code
- Less boilerplate
- Better readability
- Declarative programming
- Easy data manipulation
- Supports parallel processing
- Powerful Collectors
- Improves productivity

---

# 🤝 Contributions

Contributions, suggestions, and improvements are welcome. Feel free to fork the repository, add more Stream API examples, and create a pull request.

---

# 📜 License

This project is intended for educational and learning purposes.

---

## 🌟 If you found this repository helpful, don't forget to give it a ⭐ on GitHub!
