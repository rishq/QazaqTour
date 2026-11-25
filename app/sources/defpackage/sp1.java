package defpackage;

import android.app.ApplicationExitInfo;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class sp1 {
    public static final v2y a = myh.b(new u6((byte) 29));

    public static final String a(ApplicationExitInfo applicationExitInfo, hct hctVar, int i) throws IOException {
        int i2;
        int i3;
        InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
        if (traceInputStream == null) {
            return null;
        }
        if (!hctVar.z(31) || applicationExitInfo.getReason() != 5) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(traceInputStream, Charsets.UTF_8), 8192);
            try {
                StringBuilder sb = new StringBuilder(8192);
                char[] cArr = new char[8192];
                while (sb.length() <= i && (i2 = bufferedReader.read(cArr)) != -1) {
                    sb.append(cArr, 0, i2);
                }
                String string = sb.toString();
                bufferedReader.close();
                return string;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(bufferedReader, th);
                    throw th2;
                }
            }
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            byte[] bArr = new byte[8192];
            while (byteArrayOutputStream.size() <= i && (i3 = traceInputStream.read(bArr)) != -1) {
                byteArrayOutputStream.write(bArr, 0, i3);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            String strX = ta20.X(byteArray);
            traceInputStream.close();
            return strX;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                vbh.o(traceInputStream, th3);
                throw th4;
            }
        }
    }
}
