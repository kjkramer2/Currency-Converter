User Manual
Run the file. Enter a number when you open it to see that it converts.
Choose currency types to convert whatever currency you want to what other currency you want it to change to
I realized too late that I did not demonstrate that when you enter text into the input line that no error will be produced from NetBeans so please confirm that.
Press convert button when you are ready to convert your selected currency. 
press the show history button if you want to see all previous conversions that you did.

 Implementation Manual
 This is a currency converter it is meant to convert your used currency to a currency you are going to need to use.

 requirements to run the project are 
 - JDK 21
- Apache Maven
- NetBeans IDE
- JavaFX 21.0.9

  This project has a lot of classes including
  App - runs the project
  currencypane - sets the interface for the project and allows the user to convert the currency and show history
  Converter - the logic used in the currencypane to convert your currency into another one and to show history
  Currency - abstract class that has the retrievers for a few different currencies that inherit it
  Yen, USD, CAD, Euros - all classes that are under currency and inherit its methods

  I used quite a few different concepts inside of this project including
  inheritance to get the currencies to have the class methods of Currency
  polymorphism to give those child classes their own values so it differs from parent class
  Array List this was the most important one I used it allowed a bunch of different currencies to be called on with their rates so that the For loop can easily convert the currency with that rate
  if statements were used inside of my loops to retrieve the right currency from the user and get the right rate. Also used to change the Yen currency to int so there are no decimals
  for loops to get the right currency from the user
  I did a try catch loop which we did not learn this semester to give the output please enter a number if you typed a string not an int
 
