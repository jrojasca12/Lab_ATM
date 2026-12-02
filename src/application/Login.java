package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class Login extends VBox{
	private static final TextField accountNo = new TextField();
	private static final TextField PIN = new TextField();
	public String getAccountNo() {
		return accountNo.getText().trim();
	}
	public String PIN() {
		return PIN.getText().trim();
	}
	
	private final Label status = new Label("Enter account details");
	
	public Login() {
		GridPane login = new GridPane();
		login.setHgap(10);
        login.setVgap(10);
        int r=0;	//row
        addRow(login, 0, "Account Number: ", accountNo);
        addRow(login, 1, "PIN: ", PIN);
        Button loginBtn = new Button("Log in");
        loginBtn.setOnAction(e -> submit());
        Button clear = new Button("Clear");
        clear.setOnAction(e -> clearLogin());
        HBox loginBtns = new HBox(10, loginBtn, clear);
        loginBtns.setAlignment(Pos.CENTER_RIGHT);
        
        
        Label title = new Label("Log into your bank account");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        
//		BorderPane root = new BorderPane();
//		root.setTop(title);
//		root.setLeft(loginBtns);
//		root.setCenter(login);
//		root.setBottom(status);
//		root.setStyle("-fx-background-color: white;");
//		BorderPane.setMargin(login, new Insets(5));
        getChildren().addAll(title, login, loginBtns, status);
	}
	public BorderPane getRoot() {
		return getRoot();
	}
	private void addRow(GridPane grid, int row, String text, javafx.scene.Node node) {
        grid.add(new Label(text), 0, row);
        grid.add(node, 1, row);
    }
	private void submit() {
		//validation temporarily here
		if (accountNo.getText().isBlank() || PIN.getText().isBlank()) {
			setStatus("Please complete all fields", true);
		}
		else { setStatus("All fields completed", false); }
	}
	private void clearLogin() {
		accountNo.clear();
		PIN.clear();
	}
	private void setStatus(String msg, boolean error) {
        status.setText(msg);
        status.setStyle(error ? "-fx-text-fill: #b00020;" : "-fx-text-fill: #167545;");
    }
}
