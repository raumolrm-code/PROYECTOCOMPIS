// Generated from Proyecto1RJR.g4 by ANTLR 4.13.2
 package compiladores.antlr; 
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link Proyecto1RJRParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface Proyecto1RJRVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProg(Proyecto1RJRParser.ProgContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#importStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStmt(Proyecto1RJRParser.ImportStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#importName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportName(Proyecto1RJRParser.ImportNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#funcDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncDecl(Proyecto1RJRParser.FuncDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#returnType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnType(Proyecto1RJRParser.ReturnTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#paramList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamList(Proyecto1RJRParser.ParamListContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#params}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParams(Proyecto1RJRParser.ParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#param}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParam(Proyecto1RJRParser.ParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(Proyecto1RJRParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(Proyecto1RJRParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#varDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(Proyecto1RJRParser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#assignStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignStmt(Proyecto1RJRParser.AssignStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(Proyecto1RJRParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(Proyecto1RJRParser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#boolValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBoolValue(Proyecto1RJRParser.BoolValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#ifStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStmt(Proyecto1RJRParser.IfStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#whileStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStmt(Proyecto1RJRParser.WhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#forStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStmt(Proyecto1RJRParser.ForStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInit(Proyecto1RJRParser.ForInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#forVarDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForVarDecl(Proyecto1RJRParser.ForVarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#forUpdate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForUpdate(Proyecto1RJRParser.ForUpdateContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#assignExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignExpr(Proyecto1RJRParser.AssignExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#breakStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStmt(Proyecto1RJRParser.BreakStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#continueStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStmt(Proyecto1RJRParser.ContinueStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#returnStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStmt(Proyecto1RJRParser.ReturnStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#ioStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIoStmt(Proyecto1RJRParser.IoStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#printable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintable(Proyecto1RJRParser.PrintableContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#callStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallStmt(Proyecto1RJRParser.CallStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#argList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgList(Proyecto1RJRParser.ArgListContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument(Proyecto1RJRParser.ArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition(Proyecto1RJRParser.ConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#logicExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicExpr(Proyecto1RJRParser.LogicExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#comparison}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparison(Proyecto1RJRParser.ComparisonContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(Proyecto1RJRParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(Proyecto1RJRParser.TermContext ctx);
	/**
	 * Visit a parse tree produced by {@link Proyecto1RJRParser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFactor(Proyecto1RJRParser.FactorContext ctx);
}