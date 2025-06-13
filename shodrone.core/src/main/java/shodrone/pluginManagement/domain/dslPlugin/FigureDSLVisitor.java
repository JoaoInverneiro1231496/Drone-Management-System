package shodrone.pluginManagement.domain.dslPlugin;// Generated from shodrone.core\\src\\main\\resources\\plugin\\dslPlugin\\FigureDSL.g4 by ANTLR 4.13.0
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link FigureDSLParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface FigureDSLVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#start}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStart(FigureDSLParser.StartContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#versionDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVersionDecl(FigureDSLParser.VersionDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#statements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatements(FigureDSLParser.StatementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(FigureDSLParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#droneTypeDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneTypeDecl(FigureDSLParser.DroneTypeDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#positionDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPositionDecl(FigureDSLParser.PositionDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#velocityDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVelocityDecl(FigureDSLParser.VelocityDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#distanceDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDistanceDecl(FigureDSLParser.DistanceDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#rectangleDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRectangleDecl(FigureDSLParser.RectangleDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#generalShape}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGeneralShape(FigureDSLParser.GeneralShapeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#generalShapeType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGeneralShapeType(FigureDSLParser.GeneralShapeTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#actions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActions(FigureDSLParser.ActionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#action}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAction(FigureDSLParser.ActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(FigureDSLParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#command}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCommand(FigureDSLParser.CommandContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(FigureDSLParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#position}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPosition(FigureDSLParser.PositionContext ctx);
	/**
	 * Visit a parse tree produced by {@link FigureDSLParser#vector3}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVector3(FigureDSLParser.Vector3Context ctx);
}