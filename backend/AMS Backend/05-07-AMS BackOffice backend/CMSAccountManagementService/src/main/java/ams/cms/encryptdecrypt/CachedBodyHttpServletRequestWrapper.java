package ams.cms.encryptdecrypt;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.servlet.ReadListener;
import javax.servlet.ServletInputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;

public class CachedBodyHttpServletRequestWrapper extends HttpServletRequestWrapper {

    public static byte[] cachedBody;

    public CachedBodyHttpServletRequestWrapper(HttpServletRequest request) throws IOException {
        super(request);
        try {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] chunk = new byte[4096];
            int bytesRead;
            InputStream requestInputStream = request.getInputStream();
            while ((bytesRead = requestInputStream.read(chunk)) != -1) {
                buffer.write(chunk, 0, bytesRead);
            }
            cachedBody = buffer.toByteArray();
        } catch (IOException e) {
            // Handle the exception appropriately
            throw new IOException("Error reading request body", e);
        }
    }

    
    @Override
    public ServletInputStream getInputStream() {
        return new CachedBodyServletInputStream(new ByteArrayInputStream(cachedBody));
    }

    public void resetBodyStream(byte[] newBody) {
        cachedBody = newBody;
    }

    private static class CachedBodyServletInputStream extends ServletInputStream {
        private final InputStream inputStream;

        public CachedBodyServletInputStream(InputStream inputStream) {
            this.inputStream = inputStream;
        }

        @Override
        public int read() throws IOException {
            return inputStream.read();
        }

        @Override
        public boolean isFinished() {
            try {
				return inputStream.available() == 0;
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return false;
        }

        @Override
        public boolean isReady() {
            return true;
        }

        @Override
        public void setReadListener(ReadListener readListener) {
            throw new UnsupportedOperationException();
        }
    }
}
