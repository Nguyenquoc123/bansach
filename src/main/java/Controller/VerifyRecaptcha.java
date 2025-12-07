package Controller;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;


public class VerifyRecaptcha {

    private static final String SECRET_KEY = "6LfPUBAsAAAAAGgZrM1OVghCgKUHlfyv-mBXkTE0";

    public static boolean verify(String gRecaptchaResponse) {
        String secret = "6LfPUBAsAAAAAGgZrM1OVghCgKUHlfyv-mBXkTE0";
        if (gRecaptchaResponse == null || gRecaptchaResponse.isEmpty()) return false;
        
        try {
            String url = "https://www.google.com/recaptcha/api/siteverify";
            String params = "secret=" + URLEncoder.encode(secret, "UTF-8")
                            + "&response=" + URLEncoder.encode(gRecaptchaResponse, "UTF-8");

            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);

            try (OutputStream out = conn.getOutputStream()) {
                out.write(params.getBytes(StandardCharsets.UTF_8));
            }

            StringBuilder sb = new StringBuilder();
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append(line);
                }
            }

            // Check nếu success=true có trong JSON string
            return sb.toString().contains("\"success\": true");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
