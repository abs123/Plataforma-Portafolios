package pro.pt.passwd;

import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import edu.vt.middleware.password.MessageResolver;
import edu.vt.middleware.password.Password;
import edu.vt.middleware.password.PasswordData;
import edu.vt.middleware.password.Rule;
import edu.vt.middleware.password.RuleResult;
import pro.pt.tools.UserPwdUtils;

public class ProTrackerPwdValidator {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(ProTrackerPwdValidator.class);

	private MessageResolver resolver;
	private Integer userId;
	private StringBuilder password;
	private StringBuilder message;

	public ProTrackerPwdValidator(int userId, String password) {
		this.userId = new Integer(userId);
		this.password = new StringBuilder(password);
		this.message = new StringBuilder();
	}

	public int validate(Connection conn) throws SQLException, InvalidKeySpecException, NoSuchAlgorithmException {
		return UserPwdUtils.isPasswordOk(conn, this.userId, password.toString());
	}

	public boolean isThisPasswordTheSame(String otherPassword) {
		if (this.password.toString().compareTo(otherPassword) == 0) {
			return true;
		} else {
			return false;
		}
	}

	public void loadLocalizedMessagesFile(InputStream inStream) throws IOException {
		// Obtener archivo con mensajes para las reglas
		Properties props = new Properties();
		if (inStream != null) {
			props.load(inStream);
			this.resolver = new MessageResolver(props);
		} else {
			LOGGER.info("Lo siento, no se ha podido encontrar el archivo de mensajes personalizados...");
		}
	}

	public boolean isPwdRuleCheckupOk() {
		// Obtener lista de reglas
		List<Rule> ruleList = ReglasPassword.obtenerReglas();
		edu.vt.middleware.password.PasswordValidator validator = new edu.vt.middleware.password.PasswordValidator(
				this.resolver, ruleList);
		PasswordData passwordData = new PasswordData(new Password(this.password.toString()));
		RuleResult result = validator.validate(passwordData);
		this.clearMessageBuilder();
		if (!result.isValid()) {
			this.message = this.message.append("Password Inv�lido. <br>");
			// execute=false;
			for (String msg : validator.getMessages(result)) {
				if (msg.indexOf("digit") > 0) {
					this.message.append("- " + msg.replaceFirst("digit", "d�gito") + "<br>");
				} else if (msg.indexOf("non-alphanumeric") > 0) {
					this.message.append("- " + msg.replaceFirst("non-alphanumeric", "no alfanum�ricos") + "<br>");
				} else if (msg.indexOf("uppercase") > 0) {
					this.message.append("- " + msg.replaceFirst("uppercase", "en may�scula(s)") + "<br>");
				} else if (msg.indexOf("lowercase") > 0) {
					this.message.append("- " + msg.replaceFirst("lowercase", "en min�scula(s)") + "<br>");
				} else {
					this.message.append("- " + msg + "<br>");
				}
			}
			return false;
		} else {
			return true;
		}
	}

	private void clearMessageBuilder() {
		if (this.message.length() > 0) {
			this.message.delete(0, this.message.length());
		}
	}

	public String getMessage() {
		return this.message.toString();
	}

	public String getPassword() {
		return this.password.toString();
	}
}
