// Generated from F:\Ambiente Trabalho\LAPR4\Projeto\sem4pi-2024-2025-sem4pi_2024_2025_g37\shodrone.core\src\main\resources\plugin\showProposalPlugin\ShowProposal.g4 by ANTLR 4.13.0
package shodrone.pluginManagement.domain.showProposalPlugin;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ShowProposalParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ShowProposalVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#start}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStart(ShowProposalParser.StartContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptVersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtVersion(ShowProposalParser.PtVersionContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enVersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnVersion(ShowProposalParser.EnVersionContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enVIPVersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnVIPVersion(ShowProposalParser.EnVIPVersionContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtHeader(ShowProposalParser.PtHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtBody(ShowProposalParser.PtBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptAttachment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtAttachment(ShowProposalParser.PtAttachmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnHeader(ShowProposalParser.EnHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnBody(ShowProposalParser.EnBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enAttachment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnAttachment(ShowProposalParser.EnAttachmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enVIPHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnVIPHeader(ShowProposalParser.EnVIPHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enVIPBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnVIPBody(ShowProposalParser.EnVIPBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptGreetings}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtGreetings(ShowProposalParser.PtGreetingsContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enGreetings}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnGreetings(ShowProposalParser.EnGreetingsContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enVIPGreetings}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnVIPGreetings(ShowProposalParser.EnVIPGreetingsContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#companyInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyInfo(ShowProposalParser.CompanyInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#representativeName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRepresentativeName(ShowProposalParser.RepresentativeNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#companyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyName(ShowProposalParser.CompanyNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#companyAddress}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyAddress(ShowProposalParser.CompanyAddressContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#companyCode}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyCode(ShowProposalParser.CompanyCodeContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptIntroHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtIntroHeader(ShowProposalParser.PtIntroHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enIntroHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnIntroHeader(ShowProposalParser.EnIntroHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptProposal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtProposal(ShowProposalParser.PtProposalContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enProposal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnProposal(ShowProposalParser.EnProposalContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptIntroBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtIntroBody(ShowProposalParser.PtIntroBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enIntroBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnIntroBody(ShowProposalParser.EnIntroBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enVIPIntroBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnVIPIntroBody(ShowProposalParser.EnVIPIntroBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enBodyPart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnBodyPart(ShowProposalParser.EnBodyPartContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptEnsurance}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtEnsurance(ShowProposalParser.PtEnsuranceContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enEnsurance}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnEnsurance(ShowProposalParser.EnEnsuranceContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptEnding}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtEnding(ShowProposalParser.PtEndingContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enEnding}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnEnding(ShowProposalParser.EnEndingContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enVIPEnding}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnVIPEnding(ShowProposalParser.EnVIPEndingContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#pageBreak}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPageBreak(ShowProposalParser.PageBreakContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptAttachmentInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtAttachmentInfo(ShowProposalParser.PtAttachmentInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enAttachmentInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnAttachmentInfo(ShowProposalParser.EnAttachmentInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#ptLists}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPtLists(ShowProposalParser.PtListsContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#enLists}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnLists(ShowProposalParser.EnListsContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#droneLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneLine(ShowProposalParser.DroneLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#droneList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDroneList(ShowProposalParser.DroneListContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#figureLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureLine(ShowProposalParser.FigureLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link ShowProposalParser#figureList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFigureList(ShowProposalParser.FigureListContext ctx);
}