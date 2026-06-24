package pro.pt.sec;

public class PortafolioAccess {
	private int portfolioID;
	private String portfolioName;
	private boolean defaultPortfolio;
	private boolean edit;
	private boolean view;
	public int getPortfolioID() {
		return portfolioID;
	}
	public void setPortfolioID(int portfolioID) {
		this.portfolioID = portfolioID;
	}
	public String getPortfolioName() {
		return portfolioName;
	}
	public void setPortfolioName(String portfolioName) {
		this.portfolioName = portfolioName;
	}
	public boolean isDefaultPortfolio() {
		return defaultPortfolio;
	}
	public void setDefaultPortfolio(boolean defaultPortfolio) {
		this.defaultPortfolio = defaultPortfolio;
	}
	public boolean isEdit() {
		return edit;
	}
	public void setEdit(boolean edit) {
		this.edit = edit;
	}
	public boolean isView() {
		return view;
	}
	public void setView(boolean view) {
		this.view = view;
	}
	
	
	
	
}
