# ALM.Banking-Utils

A Java console application that checks card number validity and prints the payment system for a valid card or a list of errors for an invalid one.

## Features

* Check that the card number is 16 characters long (spaces are ignored)
* Check that the number contains only digits
* Check that the payment system is either Visa or Mastercard
* Validate several card numbers in one run
* Type `exit` to quit the program

## Requirements

* Git
* JDK 21+
* Maven

## How to run

```bash
git clone https://github.com/ruslanapostol/ALM.Banking-Utils.git
cd ALM.Banking-Utils
mvn clean install
java -jar target/alm-banking-utils-1.0-SNAPSHOT.jar
```

## Example

A valid card, an invalid card, and the `exit` command in one run:

```
Hi! Please type in your card number for validation, or "exit" to quit:
4234 1234 1234 1234
Card is valid. Payment System is "VISA".
Hi! Please type in your card number for validation, or "exit" to quit:
1234zxq234
Card number is invalid.
Errors:
-> Length should be 16 symbols
-> Number should contain only digits
-> Payment System can't be determined
Hi! Please type in your card number for validation, or "exit" to quit:
exit
```

## Running tests

```bash
mvn test
```

