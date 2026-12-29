module P2043818_CheeWeiLiang_Mini_Project {
	requires javafx.controls;
	requires javafx.fxml;
	requires java.sql;
	requires javafx.base;
	requires java.mail;
	requires javafx.graphics;
	requires itextpdf;

	
	opens application to javafx.graphics, javafx.fxml, javafx.base,java.mail;
}
