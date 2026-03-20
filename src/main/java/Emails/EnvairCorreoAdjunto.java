package Emails;


public class EnvairCorreoAdjunto {

/*
    public class EnviarCorreoAdjunto {

            // 1. Configuración
            String host = "smtp.gmail.com";
            final String user = "ing.cristhianher@gmail.com";
            final String pass = "Askatazuma1992*"; // Usa contraseña de aplicación

            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", host);
            props.put("mail.smtp.port", "587");

            // 2. Sesión y Autenticación
            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(user, pass);
                }
            });

            try {
                // 3. Crear mensaje
                MimeMessage message = new MimeMessage(session);
                message.setFrom(new InternetAddress(user));
                message.addRecipient(Message.RecipientType.TO, new InternetAddress("destino@gmail.com"));
                message.setSubject("Asunto: Correo con Adjunto");

                // 4. Multipart para texto y archivo
                Multipart multipart = new MimeMultipart();

                // Parte 1: Texto
                MimeBodyPart textPart = new MimeBodyPart();
                textPart.setText("Hola, este es un correo con adjunto.");
                multipart.addBodyPart(textPart);

                // Parte 2: Adjunto
                MimeBodyPart attachPart = new MimeBodyPart();
                String pathFile = "ruta/a/tu/archivo.pdf";
                attachPart.setDataHandler(new DataHandler(new FileDataSource(pathFile)));
                attachPart.setFileName("archivo.pdf");
                multipart.addBodyPart(attachPart);

                message.setContent(multipart);

                // Enviar
                Transport.send(message);
                System.out.println("Correo enviado exitosamente.");

            } catch (MessagingException e) {
                e.printStackTrace();
            }

    }*/

}
