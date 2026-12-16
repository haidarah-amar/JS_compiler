
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import org.antlr.v4.runtime.tree.TerminalNode;

public class AsyncAwaitSemanticListener extends JavaScriptParserBaseListener {

    // Stores the async context of the current function and its parents.
    private final Deque<Boolean> asyncContextStack = new ArrayDeque<>();

    // Stores all semantic errors found during tree traversal.
    private final List<String> errors = new ArrayList<>();

    /*
     * Entering a normal or async function declaration:
     * - ASYNC is present -> async context = true
     * - ASYNC is absent -> async context = false
     *
     * A nested function gets its own context.
     */
    @Override
    public void enterFunctionDeclaration(
            JavaScriptParser.FunctionDeclarationContext ctx) {

        asyncContextStack.push(ctx.ASYNC() != null);
    }

    @Override
    public void exitFunctionDeclaration(
            JavaScriptParser.FunctionDeclarationContext ctx) {

        asyncContextStack.pop();
    }

    /*
     * Function expressions also create a new function context.
     */
    @Override
    public void enterFunctionExpression(
            JavaScriptParser.FunctionExpressionContext ctx) {

        asyncContextStack.push(ctx.ASYNC() != null);
    }

    @Override
    public void exitFunctionExpression(
            JavaScriptParser.FunctionExpressionContext ctx) {

        asyncContextStack.pop();
    }

    /*
     * Arrow functions create their own function context too.
     */
    @Override
    public void enterArrowFunction(
            JavaScriptParser.ArrowFunctionContext ctx) {

        asyncContextStack.push(ctx.ASYNC() != null);
    }

    @Override
    public void exitArrowFunction(
            JavaScriptParser.ArrowFunctionContext ctx) {

        asyncContextStack.pop();
    }

    /*
     * Every AWAIT token belongs to an expression context.
     * Check whether the current function is async.
     */
    @Override
    public void enterExpression(JavaScriptParser.ExpressionContext ctx) {

        TerminalNode awaitNode = ctx.AWAIT();

        if (awaitNode == null) {
            return;
        }

        boolean isInsideAsyncFunction = !asyncContextStack.isEmpty()
                && asyncContextStack.peek();

        if (!isInsideAsyncFunction) {

            int line = awaitNode.getSymbol().getLine();

            int column = awaitNode.getSymbol().getCharPositionInLine() + 1;

            errors.add(
                    "Invalid use of 'await' at line "
                            + line
                            + ", column "
                            + column
                            + ": await can only be used inside an async function.");
        }
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public List<String> getErrors() {
        return errors;
    }

    public void printErrors() {
        for (String error : errors) {
            System.out.println("Semantic Error: " + error);
        }
    }
}
