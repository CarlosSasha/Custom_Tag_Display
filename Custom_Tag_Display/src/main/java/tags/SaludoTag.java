package tags;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.tagext.TagSupport;

public class SaludoTag extends TagSupport {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1184590924655598303L;

	@Override
	public int doStartTag() throws JspException {
		// TODO Auto-generated method stub
		
		try {
			//permite escribir dentro de codigo html
			pageContext.getOut().write("<h1>Tag, creado</h1>");
			pageContext.getOut().write("<h1>Hola, giles de giles</h1>");
			
		} catch (Exception e) {
			// TODO: handle exception
			throw new JspException("Erro al escribir en el JSP: " + e.getMessage());
		}
		
		
		return SKIP_BODY;
	}
	

	public int doStartTag2() throws JspException {
		// TODO Auto-generated method stub
		
		try {
			//permite escribir dentro de codigo html
			pageContext.getOut().write("<h1>Hola, giles de giles</h1>");
			
		} catch (Exception e) {
			// TODO: handle exception
			throw new JspException("Erro al escribir en el JSP: " + e.getMessage());
		}
		
		
		return SKIP_BODY;
	}

	
	
}
