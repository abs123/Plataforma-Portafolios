/**
 * 
 */
package pro.pt.passwd;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.mercados.service.util.SpringContextUtil;

import edu.vt.middleware.password.AlphabeticalSequenceRule;
import edu.vt.middleware.password.CharacterCharacteristicsRule;
import edu.vt.middleware.password.DigitCharacterRule;
import edu.vt.middleware.password.LengthRule;
import edu.vt.middleware.password.LowercaseCharacterRule;
import edu.vt.middleware.password.NonAlphanumericCharacterRule;
import edu.vt.middleware.password.NumericalSequenceRule;
import edu.vt.middleware.password.QwertySequenceRule;
import edu.vt.middleware.password.RepeatCharacterRegexRule;
import edu.vt.middleware.password.Rule;
import edu.vt.middleware.password.UppercaseCharacterRule;
import edu.vt.middleware.password.WhitespaceRule;

/**
 * @author Administrador
 *
 */
public class ReglasPassword {

	private final static Logger LOGGER = LoggerFactory.getLogger(ReglasPassword.class);
	
	public static List<Rule> obtenerReglas(){
		List<Rule> ruleList = new ArrayList<Rule>();
		Statement stm = null;
		ResultSet rs = null; 
		String query = "select ComplejidadMayus, ComplejidadMinus, ComplejidadNums, ComplejidadSimbolos, ComplejidadLongitudMin, ComplejidadLongitudMax " +
					   "from SecurityPasswordSpecs";
		int ComplejidadMayus = 0;
		int ComplejidadMinus = 0;
		int ComplejidadNums = 0;
		int ComplejidadSimbolos = 0;
		int ComplejidadLongitudMin = 0;
		int ComplejidadLongitudMax = 0;
		Connection connst = null;
		try{
	         DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	         connst = ds.getConnection();
	         stm = connst.createStatement();
	         rs = stm.executeQuery(query);
	         while(rs.next()){
	        	 ComplejidadMayus = rs.getInt(1);
	        	 ComplejidadMinus = rs.getInt(2); 
	        	 ComplejidadNums =  rs.getInt(3);
	        	 ComplejidadSimbolos = rs.getInt(4);
	        	 ComplejidadLongitudMin = rs.getInt(5);
	        	 ComplejidadLongitudMax = rs.getInt(6);
	         }
	         if(rs!=null)rs.close();
			 if(stm!=null)stm.close();
			 
		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(connst!=null){
					connst.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}
		}
		// password must be between 8 and 16 chars long
		LengthRule lengthRule = new LengthRule(ComplejidadLongitudMin, ComplejidadLongitudMax);

		// don't allow whitespace
		WhitespaceRule whitespaceRule = new WhitespaceRule();

		// control allowed characters
		CharacterCharacteristicsRule charRule = new CharacterCharacteristicsRule();
		// require at least 1 digit in passwords
		charRule.getRules().add(new DigitCharacterRule(ComplejidadNums));
		// require at least 1 non-alphanumeric char
		charRule.getRules().add(new NonAlphanumericCharacterRule(ComplejidadSimbolos));
		// require at least 1 upper case char
		charRule.getRules().add(new UppercaseCharacterRule(ComplejidadMayus));
		// require at least 1 lower case char
		charRule.getRules().add(new LowercaseCharacterRule(ComplejidadMinus));
		// require at least 3 of the previous rules be met
		charRule.setNumberOfCharacteristics(3);

		// don't allow alphabetical sequences
		AlphabeticalSequenceRule alphaSeqRule = new AlphabeticalSequenceRule();

		// don't allow numerical sequences of length 3
		NumericalSequenceRule numSeqRule = new NumericalSequenceRule(3, false);

		// don't allow qwerty sequences
		QwertySequenceRule qwertySeqRule = new QwertySequenceRule();

		// don't allow 4 repeat characters
		RepeatCharacterRegexRule repeatRule = new RepeatCharacterRegexRule(4);

		// group all rules together in a List

		ruleList.add(lengthRule);
		ruleList.add(whitespaceRule);
		ruleList.add(charRule);
		ruleList.add(alphaSeqRule);
		ruleList.add(numSeqRule);
		ruleList.add(qwertySeqRule);
		ruleList.add(repeatRule);
		
		return ruleList;
	}
}
