
FROM eclipse-temurin:21

WORKDIR /app

COPY calculatorApp.java .
COPY CalculatorTest.java .

RUN javac calculatorApp.java CalculatorTest.java

RUN java CalculatorTest

CMD ["java", "calculatorApp"]
