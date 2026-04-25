// Generated from c:/Users/herre/OneDrive/Escritorio/Personal/Universidad/2026/Primer Ciclo/Compiladores/Repo Compiladores/Compiladores/Proyecto1RJR/src/main/antlr4/Proyecto1RJR.g4 by ANTLR 4.13.1
 package compiladores.antlr; 
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link Proyecto1RJRParser}.
 */
public interface Proyecto1RJRListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(Proyecto1RJRParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(Proyecto1RJRParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#importStmt}.
	 * @param ctx the parse tree
	 */
	void enterImportStmt(Proyecto1RJRParser.ImportStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#importStmt}.
	 * @param ctx the parse tree
	 */
	void exitImportStmt(Proyecto1RJRParser.ImportStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#importName}.
	 * @param ctx the parse tree
	 */
	void enterImportName(Proyecto1RJRParser.ImportNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#importName}.
	 * @param ctx the parse tree
	 */
	void exitImportName(Proyecto1RJRParser.ImportNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#funcDecl}.
	 * @param ctx the parse tree
	 */
	void enterFuncDecl(Proyecto1RJRParser.FuncDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#funcDecl}.
	 * @param ctx the parse tree
	 */
	void exitFuncDecl(Proyecto1RJRParser.FuncDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#returnType}.
	 * @param ctx the parse tree
	 */
	void enterReturnType(Proyecto1RJRParser.ReturnTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#returnType}.
	 * @param ctx the parse tree
	 */
	void exitReturnType(Proyecto1RJRParser.ReturnTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#paramList}.
	 * @param ctx the parse tree
	 */
	void enterParamList(Proyecto1RJRParser.ParamListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#paramList}.
	 * @param ctx the parse tree
	 */
	void exitParamList(Proyecto1RJRParser.ParamListContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#params}.
	 * @param ctx the parse tree
	 */
	void enterParams(Proyecto1RJRParser.ParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#params}.
	 * @param ctx the parse tree
	 */
	void exitParams(Proyecto1RJRParser.ParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#param}.
	 * @param ctx the parse tree
	 */
	void enterParam(Proyecto1RJRParser.ParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#param}.
	 * @param ctx the parse tree
	 */
	void exitParam(Proyecto1RJRParser.ParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(Proyecto1RJRParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(Proyecto1RJRParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(Proyecto1RJRParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(Proyecto1RJRParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void enterVarDecl(Proyecto1RJRParser.VarDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void exitVarDecl(Proyecto1RJRParser.VarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#assignStmt}.
	 * @param ctx the parse tree
	 */
	void enterAssignStmt(Proyecto1RJRParser.AssignStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#assignStmt}.
	 * @param ctx the parse tree
	 */
	void exitAssignStmt(Proyecto1RJRParser.AssignStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(Proyecto1RJRParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(Proyecto1RJRParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(Proyecto1RJRParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(Proyecto1RJRParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#boolValue}.
	 * @param ctx the parse tree
	 */
	void enterBoolValue(Proyecto1RJRParser.BoolValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#boolValue}.
	 * @param ctx the parse tree
	 */
	void exitBoolValue(Proyecto1RJRParser.BoolValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfStmt(Proyecto1RJRParser.IfStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfStmt(Proyecto1RJRParser.IfStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#whileStmt}.
	 * @param ctx the parse tree
	 */
	void enterWhileStmt(Proyecto1RJRParser.WhileStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#whileStmt}.
	 * @param ctx the parse tree
	 */
	void exitWhileStmt(Proyecto1RJRParser.WhileStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#forStmt}.
	 * @param ctx the parse tree
	 */
	void enterForStmt(Proyecto1RJRParser.ForStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#forStmt}.
	 * @param ctx the parse tree
	 */
	void exitForStmt(Proyecto1RJRParser.ForStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInit(Proyecto1RJRParser.ForInitContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInit(Proyecto1RJRParser.ForInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#forVarDecl}.
	 * @param ctx the parse tree
	 */
	void enterForVarDecl(Proyecto1RJRParser.ForVarDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#forVarDecl}.
	 * @param ctx the parse tree
	 */
	void exitForVarDecl(Proyecto1RJRParser.ForVarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#forUpdate}.
	 * @param ctx the parse tree
	 */
	void enterForUpdate(Proyecto1RJRParser.ForUpdateContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#forUpdate}.
	 * @param ctx the parse tree
	 */
	void exitForUpdate(Proyecto1RJRParser.ForUpdateContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#assignExpr}.
	 * @param ctx the parse tree
	 */
	void enterAssignExpr(Proyecto1RJRParser.AssignExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#assignExpr}.
	 * @param ctx the parse tree
	 */
	void exitAssignExpr(Proyecto1RJRParser.AssignExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#breakStmt}.
	 * @param ctx the parse tree
	 */
	void enterBreakStmt(Proyecto1RJRParser.BreakStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#breakStmt}.
	 * @param ctx the parse tree
	 */
	void exitBreakStmt(Proyecto1RJRParser.BreakStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#continueStmt}.
	 * @param ctx the parse tree
	 */
	void enterContinueStmt(Proyecto1RJRParser.ContinueStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#continueStmt}.
	 * @param ctx the parse tree
	 */
	void exitContinueStmt(Proyecto1RJRParser.ContinueStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#returnStmt}.
	 * @param ctx the parse tree
	 */
	void enterReturnStmt(Proyecto1RJRParser.ReturnStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#returnStmt}.
	 * @param ctx the parse tree
	 */
	void exitReturnStmt(Proyecto1RJRParser.ReturnStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#ioStmt}.
	 * @param ctx the parse tree
	 */
	void enterIoStmt(Proyecto1RJRParser.IoStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#ioStmt}.
	 * @param ctx the parse tree
	 */
	void exitIoStmt(Proyecto1RJRParser.IoStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#printable}.
	 * @param ctx the parse tree
	 */
	void enterPrintable(Proyecto1RJRParser.PrintableContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#printable}.
	 * @param ctx the parse tree
	 */
	void exitPrintable(Proyecto1RJRParser.PrintableContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#callStmt}.
	 * @param ctx the parse tree
	 */
	void enterCallStmt(Proyecto1RJRParser.CallStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#callStmt}.
	 * @param ctx the parse tree
	 */
	void exitCallStmt(Proyecto1RJRParser.CallStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#argList}.
	 * @param ctx the parse tree
	 */
	void enterArgList(Proyecto1RJRParser.ArgListContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#argList}.
	 * @param ctx the parse tree
	 */
	void exitArgList(Proyecto1RJRParser.ArgListContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterArgument(Proyecto1RJRParser.ArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitArgument(Proyecto1RJRParser.ArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#condition}.
	 * @param ctx the parse tree
	 */
	void enterCondition(Proyecto1RJRParser.ConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#condition}.
	 * @param ctx the parse tree
	 */
	void exitCondition(Proyecto1RJRParser.ConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#logicExpr}.
	 * @param ctx the parse tree
	 */
	void enterLogicExpr(Proyecto1RJRParser.LogicExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#logicExpr}.
	 * @param ctx the parse tree
	 */
	void exitLogicExpr(Proyecto1RJRParser.LogicExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#comparison}.
	 * @param ctx the parse tree
	 */
	void enterComparison(Proyecto1RJRParser.ComparisonContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#comparison}.
	 * @param ctx the parse tree
	 */
	void exitComparison(Proyecto1RJRParser.ComparisonContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(Proyecto1RJRParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(Proyecto1RJRParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(Proyecto1RJRParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(Proyecto1RJRParser.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link Proyecto1RJRParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterFactor(Proyecto1RJRParser.FactorContext ctx);
	/**
	 * Exit a parse tree produced by {@link Proyecto1RJRParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitFactor(Proyecto1RJRParser.FactorContext ctx);
}