package algorithms;

/**
 * This class can be used to build simple arithmetic expression
 * with binary operator +,-,* and involving one variable 'x'.
 *
 * The expression can be
 * 1) evaluated by replacing the variable x with a specific value
 * 2) derivated to obtain a new expression
 *
 * You must modify this class to make it work
 * You can/should extend this class with inner classes the way you want.
 * You can also modify it but you are not allowed to modify the signature
 * of existing methods
 * 
 * Here is an example: (x + 2) * (x + 3) could be represented as 
 * 
 *               MUL
 *              /   \
 *             /     \
 *           PLUS     PLUS
 *          /  |      |  \
 *         /   |      |   \ 
 *        X    2      X    3
 * 
 * Evaluating this tree with xValue = 5 returns 56 and derivating it gives you 1*(x + 3) + (x + 2)*1, repesented as
 * 
 *               PLUS
 *              /   \
 *             /     \
 *           MUL      MUL
 *          /  |      |  \
 *         /   |      |   \ 
 *        1   PLUS   PLUS  1
 *           /  |    |  \
 *          /   |    |   \
 *         X    3    X    2
 * 
 * As a reminder, the formulas for the derivations as are followed
 *  - (f + g)' = f' + g'
 *  - (f*g)' = f'g + fg'
 *  - (x)' = 1
 *  - (C)' = 0 with C a constant
 */
public abstract class Expression {
    /**
     * Creates the basic variable expression 'x'
     * @return the expression 'x'
     */
    public static Expression x() {
         return new Expression() {
             public double evaluate(double xValue) {
                 return xValue;
             }
             public Expression derivate() {
                 return value(1);
             }
         };
    }
    /**
     * Creates the basic constant expression 'v'
     * @return the expression 'v'
     */
    public static Expression value(double v) {
        double newValue = v;
        return new Expression() {
            public double evaluate(double xValue) {
                return newValue;
            }
            public Expression derivate() {
                return value(0);
            }
        };
    }
    /**
     * Creates the binary expression 'this + r'
     * @param r the right operator
     * @return the binary expression 'this + r'
     */
    public Expression plus(Expression r) {
        Expression left = this;
        return new Expression() {

            public double evaluate(double xValue) {
                return left.evaluate(xValue) + r.evaluate(xValue);
            }

            public Expression derivate() {
                return left.derivate().plus(r.derivate());
            }
        };
    }
    /**
     * Creates the binary expression 'this - r'
     * @param r the right operator
     * @return the binary expression 'this - r'
     */
    public Expression minus(Expression r) {
        Expression left = this;
        return new Expression() {

            public double evaluate(double xValue) {
                return left.evaluate(xValue) -  r.evaluate(xValue);
            }

            public Expression derivate() {
                return left.derivate().minus(r.derivate());
            }
        };
    }
    /**
     * Creates the binary expression 'this * r'
     * @param r the right operator
     * @return the binary expression 'this * r'
     */
    public Expression mul(Expression r) {
        Expression left = this;
        return new Expression() {

            public double evaluate(double xValue) {
                return left.evaluate(xValue) *  r.evaluate(xValue);
            }

            public Expression derivate() {
                return left.derivate().mul(r).plus(r.derivate().mul(left));
            }
        };
    }
    /**
     * Evaluate the expression with fixed value for x
     * @param xValue the value taken by x for the evaluation
     * @return the evaluation of the expression considering x=xValue
     */
    public abstract double evaluate(double xValue);
    /**
     * Derivate the expression wrt to 'x'
     * @return the derivative of the expression with respect to 'x'
     */
    public abstract Expression derivate();



}
