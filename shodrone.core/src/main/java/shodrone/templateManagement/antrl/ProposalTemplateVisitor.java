// Generated from F:/Ambiente Trabalho/LAPR4/Projeto/sem4pi-2024-2025-sem4pi_2024_2025_g37/antlr4/ProposalTemplate.g4 by ANTLR 4.13.2
package shodrone.templateManagement.antrl;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ProposalTemplateParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ProposalTemplateVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(ProposalTemplateParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#header}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHeader(ProposalTemplateParser.HeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#body}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBody(ProposalTemplateParser.BodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#attachment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttachment(ProposalTemplateParser.AttachmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#greetings}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreetings(ProposalTemplateParser.GreetingsContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#companyInfo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyInfo(ProposalTemplateParser.CompanyInfoContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#companyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyName(ProposalTemplateParser.CompanyNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#companyAddress}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyAddress(ProposalTemplateParser.CompanyAddressContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#companyCode}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompanyCode(ProposalTemplateParser.CompanyCodeContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#introHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntroHeader(ProposalTemplateParser.IntroHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#proposal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProposal(ProposalTemplateParser.ProposalContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#introBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntroBody(ProposalTemplateParser.IntroBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#ensurance}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnsurance(ProposalTemplateParser.EnsuranceContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#ending}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnding(ProposalTemplateParser.EndingContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#managerName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitManagerName(ProposalTemplateParser.ManagerNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#pageBreak}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPageBreak(ProposalTemplateParser.PageBreakContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#introAttachment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntroAttachment(ProposalTemplateParser.IntroAttachmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link ProposalTemplateParser#lists}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLists(ProposalTemplateParser.ListsContext ctx);
}