// Generated from F:/Ambiente Trabalho/LAPR4/Projeto/sem4pi-2024-2025-sem4pi_2024_2025_g37/antlr4/Proposal.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ProposalParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ProposalVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ProposalParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(ProposalParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(ProposalParser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody(ProposalParser.BodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#attachment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttachment(ProposalParser.AttachmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#greetings}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreetings(ProposalParser.GreetingsContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#companyInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyInfo(ProposalParser.CompanyInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#introHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntroHeader(ProposalParser.IntroHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#proposal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProposal(ProposalParser.ProposalContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#introBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntroBody(ProposalParser.IntroBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#ensurance}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnsurance(ProposalParser.EnsuranceContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#ending}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnding(ProposalParser.EndingContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#managerName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitManagerName(ProposalParser.ManagerNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#pageBreak}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPageBreak(ProposalParser.PageBreakContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#introAttachment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntroAttachment(ProposalParser.IntroAttachmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalParser#lists}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLists(ProposalParser.ListsContext ctx);
}