import net.glxn.qrgen.QRCode;
import net.glxn.qrgen.image.ImageType;
import java.io.*;
public class QRCode_File {
    public static void generateTicketQRCode(ticket ticket, String fileName) {
        String ticketData = ticket.toString();
        QRCode qrCode = QRCode.from(ticketData).to(ImageType.PNG);
        try (OutputStream outputStream = new FileOutputStream(fileName +".png")) {
            qrCode.writeTo(outputStream);
            System.out.println("QR code ticket generated successfully");
        } catch (IOException e){
            System.out.println("Error saving QR code ticket: "+e.getMessage());
        }
        File ticketFile = new File(fileName + ".txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ticketFile))) {
            writer.write(ticketData);
            System.out.println("Ticket data saved to text file successfully");
        } catch (IOException e) {
            System.out.println("Error saving ticket data: "+e.getMessage());
        }
    }
}
