
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

class CalculatorWebApp {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", 8081), 0
        );

        server.createContext("/", exchange -> {

            String result = "";

            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {

                String body = new String(
                    exchange.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8
                );

                Map<String, String> data = new HashMap<>();

                for (String pair : body.split("&")) {
                    String[] parts = pair.split("=", 2);

                    if (parts.length == 2) {
                        data.put(
                            URLDecoder.decode(parts[0], StandardCharsets.UTF_8),
                            URLDecoder.decode(parts[1], StandardCharsets.UTF_8)
                        );
                    }
                }

                try {
                    int a = Integer.parseInt(data.get("a"));
                    int b = Integer.parseInt(data.get("b"));
                    int c = Integer.parseInt(data.get("c"));
                    int d = Integer.parseInt(data.get("d"));
                    int e = Integer.parseInt(data.get("e"));

                    char operator = data.get("operator").charAt(0);

                    int answer = calculatorApp.calculate(
                        a, b, c, d, e, operator
                    );

                    result = "Result: " + answer;

                } catch (Exception ex) {
                    result = "Error: " + ex.getMessage();
                }
            }

            String html = """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Modern Java Calculator</title>

                    <meta name="viewport" content="width=device-width, initial-scale=1.0">

                    <style>

                        * {
                            box-sizing: border-box;
                        }

                        body {
                            margin: 0;
                            min-height: 100vh;
                            font-family: 'Segoe UI', Arial, sans-serif;
                            background: linear-gradient(135deg, #0f172a, #1e1b4b, #312e81);
                            display: flex;
                            justify-content: center;
                            align-items: center;
                            padding: 25px;
                            color: white;
                        }

                        .calculator {
                            width: 100%;
                            max-width: 460px;
                            padding: 35px;
                            border-radius: 22px;
                            background: rgba(255,255,255,0.09);
                            border: 1px solid rgba(255,255,255,0.18);
                            box-shadow: 0 25px 60px rgba(0,0,0,0.35);
                            backdrop-filter: blur(15px);
                        }

                        .icon {
                            font-size: 42px;
                            text-align: center;
                            margin-bottom: 10px;
                        }

                        h1 {
                            text-align: center;
                            font-size: 29px;
                            margin: 0;
                            letter-spacing: 1px;
                        }

                        .subtitle {
                            text-align: center;
                            color: #cbd5e1;
                            margin: 10px 0 28px;
                            font-size: 14px;
                        }

                        .field-label {
                            display: block;
                            margin: 13px 0 7px;
                            color: #e2e8f0;
                            font-size: 13px;
                            font-weight: 600;
                        }

                        input, select {
                            width: 100%;
                            padding: 13px 15px;
                            border: 1px solid rgba(255,255,255,0.15);
                            border-radius: 10px;
                            background: rgba(15,23,42,0.75);
                            color: white;
                            font-size: 15px;
                            outline: none;
                            transition: 0.2s;
                        }

                        input:focus, select:focus {
                            border-color: #818cf8;
                            box-shadow: 0 0 0 3px rgba(129,140,248,0.2);
                        }

                        input::placeholder {
                            color: #94a3b8;
                        }

                        select option {
                            background: #1e293b;
                            color: white;
                        }

                        button {
                            width: 100%;
                            margin-top: 25px;
                            padding: 15px;
                            border: none;
                            border-radius: 11px;
                            background: linear-gradient(90deg, #6366f1, #8b5cf6);
                            color: white;
                            font-size: 16px;
                            font-weight: bold;
                            cursor: pointer;
                            transition: 0.25s;
                        }

                        button:hover {
                            transform: translateY(-2px);
                            box-shadow: 0 8px 25px rgba(99,102,241,0.4);
                        }

                        .result {
                            margin-top: 25px;
                            padding: 18px;
                            border-radius: 12px;
                            text-align: center;
                            background: rgba(16,185,129,0.12);
                            border: 1px solid rgba(52,211,153,0.35);
                            color: #6ee7b7;
                            font-size: 21px;
                            font-weight: bold;
                            overflow-wrap: anywhere;
                        }

                        .footer {
                            margin-top: 25px;
                            text-align: center;
                            color: #94a3b8;
                            font-size: 12px;
                        }

                        @media (max-width: 480px) {
                            .calculator {
                                padding: 25px 20px;
                            }

                            h1 {
                                font-size: 25px;
                            }
                        }

                    </style>
                </head>

                <body>

                    <div class="calculator">

                        <div class="icon">🧮</div>

                        <h1>Java Calculator</h1>

                        <p class="subtitle">
                            A simple and powerful five-number calculator
                        </p>

                        <form method="POST">

                            <label class="field-label">NUMBER 01</label>
                            <input name="a" type="number" placeholder="Enter first number" required>

                            <label class="field-label">NUMBER 02</label>
                            <input name="b" type="number" placeholder="Enter second number" required>

                            <label class="field-label">NUMBER 03</label>
                            <input name="c" type="number" placeholder="Enter third number" required>

                            <label class="field-label">NUMBER 04</label>
                            <input name="d" type="number" placeholder="Enter fourth number" required>

                            <label class="field-label">NUMBER 05</label>
                            <input name="e" type="number" placeholder="Enter fifth number" required>

                            <label class="field-label">SELECT OPERATION</label>

                            <select name="operator">
                                <option value="+">Addition (+)</option>
                                <option value="-">Subtraction (-)</option>
                                <option value="*">Multiplication (*)</option>
                                <option value="/">Division (/)</option>
                            </select>

                            <button type="submit">
                                Calculate Now →
                            </button>

                        </form>

                        <div class="result">
                            RESULT_PLACEHOLDER
                        </div>

                        <div class="footer">
                            Powered by Java | Built with Docker & DevOps
                        </div>

                    </div>

                </body>
                </html>
                """.replace("RESULT_PLACEHOLDER",
                    result.isEmpty() ? "Your result will appear here" : result);

            byte[] response = html.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set(
                "Content-Type", "text/html; charset=UTF-8"
            );

            exchange.sendResponseHeaders(200, response.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        });

        server.start();

        System.out.println("Calculator web app running on port 8081");
    }
}
