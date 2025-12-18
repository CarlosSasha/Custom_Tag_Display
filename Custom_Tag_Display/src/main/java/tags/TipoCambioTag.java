package tags;

import java.text.DecimalFormat;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.tagext.TagSupport;

public class TipoCambioTag extends TagSupport {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4266701791533871366L;

	private double montoSoles;
	private double tipoCambio;
	
	public void setMontoSoles(double montoSoles) {
		this.montoSoles = montoSoles;
	}
	public void setTipoCambio(double tipoCambio) {
		this.tipoCambio = tipoCambio;
	}
	
	
	@Override
	public int doStartTag() throws JspException {
		// TODO Auto-generated method stub
		
		if(tipoCambio <= 0) {
			throw new JspException("El tipo de cambio debe ser un valor positivo");
		}
		
		double montoDolares = montoSoles / tipoCambio;
		
		DecimalFormat df = new DecimalFormat("#,##0.00");
		String resultadoSoles = df.format(montoSoles);
		String resultadoDolares = df.format(montoDolares);
		
		try {
			
			StringBuilder sb = new StringBuilder();
			sb.append("<h3>Monto en soles: S/").append(resultadoSoles).append("</h3>");
			sb.append("<h3>Monto en Dolares: S/").append(resultadoDolares).append("</h3>");
			sb.append("<h3>Tipo Cambio: S/").append(tipoCambio).append("</h3>");
			
			
			pageContext.getOut().write(sb.toString());
		} catch (Exception e) {
			// TODO: handle exception
			throw new JspException("Erro al escribir en el JSP: " + e.getMessage());
		}
		
		return SKIP_BODY;
	}
	
	
	
	
}
