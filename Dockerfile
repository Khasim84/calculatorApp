
FROM eclipse-temurin:21

WORKDIR /app

COPY calculatorApp.java .
COPY CalculatorTest.java .
COPY CalculatorWebApp.java .

RUN javac calculatorApp.java CalculatorTest.java CalculatorWebApp.java

RUN java CalculatorTest

EXPOSE 8081

CMD ["java", "CalculatorWebApp"]
