/**
 * Evaluates the input that the user provides
 * 
 * @author Besart Hasangjekaj
 * @version March 20th 2025
 */
public class Calculator {
    public static double evaluate(final String str) {
        return new Object() {
            int pos = -1, characterValue;

            void nextChar() {
                if (++pos < str.length()) {
                    characterValue = str.charAt(pos);
                } else {
                    characterValue = -1;
                }
            }

            boolean eat(int charToEat) {
                while (characterValue == ' ') {
                    nextChar();
                }
                if (characterValue == charToEat) {
                    nextChar();
                    return true;
                }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < str.length()) {
                    throw new IllegalArgumentException("Unexpected syntax at position " + pos + ": '" + (char) characterValue + "'");
                }
                return Math.round(x * 100.0) / 100.0;
            }

            double parseExpression() {
                double x = parseTerm();
                while (true) {
                    if (eat('+')) {
                        x += parseTerm();
                    } else if (eat('-')) {
                        x -= parseTerm();
                    } else {
                        return x;
                    }
                }
            }

            double parseTerm() {
                double x = parseFactor();
                while (true) {
                    if (eat('*')) {
                        x *= parseFactor();
                    } else if (eat('/')) {
                        double divisor = parseFactor();
                        if (divisor == 0) {
                            throw new IllegalArgumentException("Division by zero");
                        }
                        x /= divisor;
                    } else {
                        return x;
                    }
                }
            }

            double parseFactor() {
                if (eat('+')) {
                    return parseFactor(); // unary plus
                }
                if (eat('-')) {
                    return -parseFactor(); // unary minus
                }

                double x;
                int startPos = this.pos;

                if (eat('(')) {
                    x = parseExpression();
                    if (!eat(')')) {
                        throw new IllegalArgumentException("Missing closing parenthesis at position " + pos);
                    }
                } else if ((characterValue >= '0' && characterValue <= '9') || characterValue == '.') {
                    while ((characterValue >= '0' && characterValue <= '9') || characterValue == '.') {
                        nextChar();
                    }
                    String number = str.substring(startPos, this.pos);
                    try {
                        x = Double.parseDouble(number);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number: " + number);
                    }
                } else if (characterValue >= 'a' && characterValue <= 'z') {
                    while (characterValue >= 'a' && characterValue <= 'z') {
                        nextChar();
                    }
                    String func = str.substring(startPos, this.pos);
                    x = parseFactor();

                    switch (func) {
                        case "sqrt": {
                            x = Math.sqrt(x);
                            break; 
                        }
                        case "sin": {
                            x = Math.sin(Math.toRadians(x));
                            break;
                        }
                        case "cos": {
                            x = Math.cos(Math.toRadians(x));
                            break;
                        }
                        case "tan": {
                            x = Math.tan(Math.toRadians(x));
                            break;
                        }
                        default: {
                            throw new IllegalArgumentException("Unknown function: " + func);
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Unexpected character at position " + pos + ": '" + (char) characterValue + "'");
                }

                if (eat('^')) {
                    x = Math.pow(x, parseFactor());
                }

                return x;
            }
        }.parse();
    }
}