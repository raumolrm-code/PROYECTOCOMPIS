package compiladores;

import java.util.ArrayList;
import java.util.List;

import compiladores.antlr.Proyecto1RJRBaseVisitor;
import compiladores.antlr.Proyecto1RJRParser;

public class VisitorFaseIIIRJR extends Proyecto1RJRBaseVisitor<Void> {

    private int nivel = 0;
    private final List<Boolean> ramas = new ArrayList<>();

    public void iniciarReporte() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    RECORRIDO DE VISITAS - FASE III                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");
    }

    public void finalizarReporte() {
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private String prefijo() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ramas.size(); i++) {
            if (i == ramas.size() - 1) {
                sb.append(ramas.get(i) ? "├── " : "└── ");
            } else {
                sb.append(ramas.get(i) ? "│   " : "    ");
            }
        }
        return sb.toString();
    }

    private void imprimirNodo(String nombre) {
        System.out.println(prefijo() + nombre);
    }

    private void imprimirAccion(String accion) {
        ramas.add(false);
        System.out.println(prefijo() + "Acción: " + accion);
        ramas.remove(ramas.size() - 1);
    }

    private Void visitarConEstructura(String nodo, String accion, org.antlr.v4.runtime.tree.ParseTree ctx) {
        imprimirNodo(nodo);
        imprimirAccion(accion);

        nivel++;
        ramas.add(true);
        visitChildren((org.antlr.v4.runtime.tree.RuleNode) ctx);
        ramas.remove(ramas.size() - 1);
        nivel--;

        return null;
    }

    @Override
    public Void visitProg(Proyecto1RJRParser.ProgContext ctx) {
        return visitarConEstructura(
            "prog",
            "iniciar recorrido global del programa",
            ctx
        );
    }

    @Override
    public Void visitImportStmt(Proyecto1RJRParser.ImportStmtContext ctx) {
        return visitarConEstructura(
            "importStmt",
            "registrar importación de utensilios o módulos",
            ctx
        );
    }

    @Override
    public Void visitFuncDecl(Proyecto1RJRParser.FuncDeclContext ctx) {
        return visitarConEstructura(
            "funcDecl -> " + ctx.ID().getText(),
            "registrar función y preparar traducción",
            ctx
        );
    }

    @Override
    public Void visitBlock(Proyecto1RJRParser.BlockContext ctx) {
        return visitarConEstructura(
            "block",
            "abrir y recorrer bloque de instrucciones",
            ctx
        );
    }

    @Override
    public Void visitStatement(Proyecto1RJRParser.StatementContext ctx) {
        return visitarConEstructura(
            "statement",
            "identificar el tipo de sentencia actual",
            ctx
        );
    }

    @Override
    public Void visitVarDecl(Proyecto1RJRParser.VarDeclContext ctx) {
        return visitarConEstructura(
            "varDecl -> " + ctx.ID().getText(),
            "declarar variable y asignar valor inicial",
            ctx
        );
    }

    @Override
    public Void visitAssignStmt(Proyecto1RJRParser.AssignStmtContext ctx) {
        return visitarConEstructura(
            "assignStmt -> " + ctx.ID().getText(),
            "actualizar valor de variable",
            ctx
        );
    }

    @Override
    public Void visitIfStmt(Proyecto1RJRParser.IfStmtContext ctx) {
        return visitarConEstructura(
            "ifStmt",
            "evaluar condición y decidir bloque a ejecutar",
            ctx
        );
    }

    @Override
    public Void visitWhileStmt(Proyecto1RJRParser.WhileStmtContext ctx) {
        return visitarConEstructura(
            "whileStmt",
            "construir ciclo condicional",
            ctx
        );
    }

    @Override
    public Void visitForStmt(Proyecto1RJRParser.ForStmtContext ctx) {
        return visitarConEstructura(
            "forStmt",
            "construir ciclo con inicialización, condición y actualización",
            ctx
        );
    }

    @Override
    public Void visitForInit(Proyecto1RJRParser.ForInitContext ctx) {
        return visitarConEstructura(
            "forInit",
            "procesar inicialización del ciclo",
            ctx
        );
    }

    @Override
    public Void visitForVarDecl(Proyecto1RJRParser.ForVarDeclContext ctx) {
        return visitarConEstructura(
            "forVarDecl -> " + ctx.ID().getText(),
            "declarar variable de control del ciclo",
            ctx
        );
    }

    @Override
    public Void visitForUpdate(Proyecto1RJRParser.ForUpdateContext ctx) {
        return visitarConEstructura(
            "forUpdate",
            "actualizar variable de control del ciclo",
            ctx
        );
    }

    @Override
    public Void visitAssignExpr(Proyecto1RJRParser.AssignExprContext ctx) {
        return visitarConEstructura(
            "assignExpr -> " + ctx.ID().getText(),
            "procesar asignación usada dentro de expresión o ciclo",
            ctx
        );
    }

    @Override
    public Void visitBreakStmt(Proyecto1RJRParser.BreakStmtContext ctx) {
        return visitarConEstructura(
            "breakStmt",
            "interrumpir ciclo actual",
            ctx
        );
    }

    @Override
    public Void visitContinueStmt(Proyecto1RJRParser.ContinueStmtContext ctx) {
        return visitarConEstructura(
            "continueStmt",
            "continuar a la siguiente iteración",
            ctx
        );
    }

    @Override
    public Void visitReturnStmt(Proyecto1RJRParser.ReturnStmtContext ctx) {
        return visitarConEstructura(
            "returnStmt",
            "finalizar función y devolver resultado si existe",
            ctx
        );
    }

    @Override
    public Void visitIoStmt(Proyecto1RJRParser.IoStmtContext ctx) {
        return visitarConEstructura(
            "ioStmt",
            "procesar operación de entrada o salida",
            ctx
        );
    }

    @Override
    public Void visitPrintable(Proyecto1RJRParser.PrintableContext ctx) {
        return visitarConEstructura(
            "printable",
            "preparar contenido a mostrar en salida",
            ctx
        );
    }

    @Override
    public Void visitCallStmt(Proyecto1RJRParser.CallStmtContext ctx) {
        return visitarConEstructura(
            "callStmt -> " + ctx.ID().getText(),
            "ejecutar llamada a función",
            ctx
        );
    }

    @Override
    public Void visitArgList(Proyecto1RJRParser.ArgListContext ctx) {
        return visitarConEstructura(
            "argList",
            "recorrer lista de argumentos",
            ctx
        );
    }

    @Override
    public Void visitArgument(Proyecto1RJRParser.ArgumentContext ctx) {
        return visitarConEstructura(
            "argument",
            "procesar argumento individual",
            ctx
        );
    }

    @Override
    public Void visitCondition(Proyecto1RJRParser.ConditionContext ctx) {
        return visitarConEstructura(
            "condition",
            "evaluar condición lógica general",
            ctx
        );
    }

    @Override
    public Void visitLogicExpr(Proyecto1RJRParser.LogicExprContext ctx) {
        return visitarConEstructura(
            "logicExpr",
            "combinar comparaciones con operador lógico",
            ctx
        );
    }

    @Override
    public Void visitComparison(Proyecto1RJRParser.ComparisonContext ctx) {
        return visitarConEstructura(
            "comparison",
            "comparar expresiones",
            ctx
        );
    }

    @Override
    public Void visitExpression(Proyecto1RJRParser.ExpressionContext ctx) {
        return visitarConEstructura(
            "expression -> " + ctx.getText(),
            "evaluar expresión aritmética de suma o resta",
            ctx
        );
    }

    @Override
    public Void visitTerm(Proyecto1RJRParser.TermContext ctx) {
        return visitarConEstructura(
            "term -> " + ctx.getText(),
            "evaluar término aritmético de multiplicación o división",
            ctx
        );
    }

    @Override
    public Void visitFactor(Proyecto1RJRParser.FactorContext ctx) {
        return visitarConEstructura(
            "factor -> " + ctx.getText(),
            "resolver literal, identificador, negación, agrupación o llamada",
            ctx
        );
    }

    @Override
    public Void visitValue(Proyecto1RJRParser.ValueContext ctx) {
        return visitarConEstructura(
            "value -> " + ctx.getText(),
            "reconocer literal del lenguaje",
            ctx
        );
    }

    @Override
    public Void visitBoolValue(Proyecto1RJRParser.BoolValueContext ctx) {
        return visitarConEstructura(
            "boolValue -> " + ctx.getText(),
            "reconocer valor booleano",
            ctx
        );
    }

    @Override
    public Void visitType(Proyecto1RJRParser.TypeContext ctx) {
        return visitarConEstructura(
            "type -> " + ctx.getText(),
            "reconocer tipo de dato",
            ctx
        );
    }

    @Override
    public Void visitReturnType(Proyecto1RJRParser.ReturnTypeContext ctx) {
        return visitarConEstructura(
            "returnType -> " + ctx.getText(),
            "reconocer tipo de retorno de función",
            ctx
        );
    }
}