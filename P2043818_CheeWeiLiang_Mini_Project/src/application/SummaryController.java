package application;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

public class SummaryController {
	Execute e;

	
	SummaryController(Execute e){
		this.e = e;
	}	
	
	public void process(Event event,User user,String summary) {
		e.execute(event, user,summary);
	}
}

abstract class Execute {
	   abstract void execute(Event event,User user,String summary);
}

class PDFCreation extends Execute {
public void execute (Event event,User user,String summary) {
	Document doc;
	doc = new Document();

		try {
			String pdfFilename = user.getUsername()+"_"+event.getName()+"_summary.pdf";
			PdfWriter.getInstance(doc, new FileOutputStream("./src/pdf/"+pdfFilename));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (DocumentException e) {
			e.printStackTrace();
		}
		
		doc.open();
		summary= "For User: "+user.getUsername()+", your registration and payment for "+event.getName() +" is success \n\n"+summary;
		 Paragraph paragraph1 = new Paragraph(summary);    
		try {
			doc.add(paragraph1);
		} catch (DocumentException e) {
			e.printStackTrace();
		}
		doc.close();
	}}  

class EmailCreation extends Execute {

	@Override
	void execute(Event event, User user, String summary) {
		 String toEmail = user.getEmail(); 
	      String senderEmail = "<REPLACE_EMAIL>@gmail.com";
	      String mailportstr = "<REPLACE_PORT_NUMBER>"; 
	      int mailport = Integer.parseInt(mailportstr);
	      String mailhost = "smtp.gmail.com";
	  
	     //Get the session object  
	      Properties properties = System.getProperties();  
	      properties.setProperty("mail.smtp.host", mailportstr);  
	      Session session = Session.getDefaultInstance(properties);  
	  
	     //compose the message  
	      try{  
	         MimeMessage message = new MimeMessage(session);  
	         message.setFrom(new InternetAddress(senderEmail));  
	         message.addRecipient(Message.RecipientType.TO,new InternetAddress(toEmail));  
	         message.setSubject("Event: "+event.getName()+" registration is successful!"); 
	         
	         String content = "Dear "+user.getUsername()+",\n"+"You have successfully registered "+event.getName()+" .\nThe event and payment summary is as followed:\n";
	         message.setText(content+summary);  
	  
	         // Send message  
	         Transport transport = session.getTransport("smtps");
	         transport.connect ("smtp.gmail.com", mailport, senderEmail, "<REPLACE_MAIL_APP_PASSWORD>"+ "");
	         transport.sendMessage(message, message.getAllRecipients());
	         transport.close(); 
	 
	      }catch (MessagingException mex) {mex.printStackTrace();}
		
	}
	}





