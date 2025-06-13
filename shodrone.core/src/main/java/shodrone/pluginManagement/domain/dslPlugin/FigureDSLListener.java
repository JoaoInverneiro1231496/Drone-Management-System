package shodrone.pluginManagement.domain.dslPlugin;// Generated from shodrone.core\\src\\main\\resources\\plugin\\dslPlugin\\FigureDSL.g4 by ANTLR 4.13.0
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link FigureDSLParser}.
 */
public interface FigureDSLListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#start}.
	 * @param ctx the parse tree
	 */
	void enterStart(FigureDSLParser.StartContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#start}.
	 * @param ctx the parse tree
	 */
	void exitStart(FigureDSLParser.StartContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#versionDecl}.
	 * @param ctx the parse tree
	 */
	void enterVersionDecl(FigureDSLParser.VersionDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#versionDecl}.
	 * @param ctx the parse tree
	 */
	void exitVersionDecl(FigureDSLParser.VersionDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#statements}.
	 * @param ctx the parse tree
	 */
	void enterStatements(FigureDSLParser.StatementsContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#statements}.
	 * @param ctx the parse tree
	 */
	void exitStatements(FigureDSLParser.StatementsContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(FigureDSLParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(FigureDSLParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#droneTypeDecl}.
	 * @param ctx the parse tree
	 */
	void enterDroneTypeDecl(FigureDSLParser.DroneTypeDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#droneTypeDecl}.
	 * @param ctx the parse tree
	 */
	void exitDroneTypeDecl(FigureDSLParser.DroneTypeDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#positionDecl}.
	 * @param ctx the parse tree
	 */
	void enterPositionDecl(FigureDSLParser.PositionDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#positionDecl}.
	 * @param ctx the parse tree
	 */
	void exitPositionDecl(FigureDSLParser.PositionDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#velocityDecl}.
	 * @param ctx the parse tree
	 */
	void enterVelocityDecl(FigureDSLParser.VelocityDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#velocityDecl}.
	 * @param ctx the parse tree
	 */
	void exitVelocityDecl(FigureDSLParser.VelocityDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#distanceDecl}.
	 * @param ctx the parse tree
	 */
	void enterDistanceDecl(FigureDSLParser.DistanceDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#distanceDecl}.
	 * @param ctx the parse tree
	 */
	void exitDistanceDecl(FigureDSLParser.DistanceDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#rectangleDecl}.
	 * @param ctx the parse tree
	 */
	void enterRectangleDecl(FigureDSLParser.RectangleDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#rectangleDecl}.
	 * @param ctx the parse tree
	 */
	void exitRectangleDecl(FigureDSLParser.RectangleDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#generalShape}.
	 * @param ctx the parse tree
	 */
	void enterGeneralShape(FigureDSLParser.GeneralShapeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#generalShape}.
	 * @param ctx the parse tree
	 */
	void exitGeneralShape(FigureDSLParser.GeneralShapeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#generalShapeType}.
	 * @param ctx the parse tree
	 */
	void enterGeneralShapeType(FigureDSLParser.GeneralShapeTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#generalShapeType}.
	 * @param ctx the parse tree
	 */
	void exitGeneralShapeType(FigureDSLParser.GeneralShapeTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#actions}.
	 * @param ctx the parse tree
	 */
	void enterActions(FigureDSLParser.ActionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#actions}.
	 * @param ctx the parse tree
	 */
	void exitActions(FigureDSLParser.ActionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#action}.
	 * @param ctx the parse tree
	 */
	void enterAction(FigureDSLParser.ActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#action}.
	 * @param ctx the parse tree
	 */
	void exitAction(FigureDSLParser.ActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(FigureDSLParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(FigureDSLParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#command}.
	 * @param ctx the parse tree
	 */
	void enterCommand(FigureDSLParser.CommandContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#command}.
	 * @param ctx the parse tree
	 */
	void exitCommand(FigureDSLParser.CommandContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(FigureDSLParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(FigureDSLParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#position}.
	 * @param ctx the parse tree
	 */
	void enterPosition(FigureDSLParser.PositionContext ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#position}.
	 * @param ctx the parse tree
	 */
	void exitPosition(FigureDSLParser.PositionContext ctx);
	/**
	 * Enter a parse tree produced by {@link FigureDSLParser#vector3}.
	 * @param ctx the parse tree
	 */
	void enterVector3(FigureDSLParser.Vector3Context ctx);
	/**
	 * Exit a parse tree produced by {@link FigureDSLParser#vector3}.
	 * @param ctx the parse tree
	 */
	void exitVector3(FigureDSLParser.Vector3Context ctx);
}