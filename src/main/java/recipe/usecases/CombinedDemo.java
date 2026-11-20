
package recipe.usecases;

import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.zip.Inflater;
import java.util.zip.Deflater;
import java.util.zip.ZipFile;

public class CombinedDemo {

    public static void main(String[] args) {
        // java.util.zip.Inflater and java.util.zip.Deflater
        Inflater inflater = new Inflater();
        Deflater deflater = new Deflater();

        try (ZipFile zipFile = new ZipFile("example.zip")) {
            // Your code here
        } catch (Exception e) {
            e.printStackTrace();
        }

        // javax.net.ssl.SSLSession.getPeerCertificates()
        SSLSession sslSession = null; // Replace with actual SSLSession
        try {
            Certificate[] certChain = sslSession.getPeerCertificates();
            X509Certificate[] peerCertificates = Arrays.stream(certChain)
                    .filter(cert -> cert instanceof X509Certificate)
                    .map(cert -> (X509Certificate) cert)
                    .toArray(X509Certificate[]::new);
        } catch (SSLPeerUnverifiedException e) {
            e.printStackTrace();
        }

        // java.io.FileInputStream and java.io.FileOutputStream
        try (FileInputStream inputStream = new FileInputStream("input.txt");
             FileOutputStream outputStream = new FileOutputStream("output.txt")) {
            // Your code here
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
