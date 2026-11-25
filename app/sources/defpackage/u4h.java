package defpackage;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u4h {
    public static final u4h BYTE_ARRAY;
    public static final u4h MULTIPART;
    public static final u4h STRING;
    public static final /* synthetic */ u4h[] b;

    static {
        u4h u4hVar = new u4h() { // from class: r4h
        };
        BYTE_ARRAY = u4hVar;
        u4h u4hVar2 = new u4h() { // from class: s4h
            @Override // defpackage.u4h
            public final void a(HttpURLConnection httpURLConnection, Object obj, boolean z) {
                throw jwo.i(obj);
            }
        };
        MULTIPART = u4hVar2;
        u4h u4hVar3 = new u4h() { // from class: t4h
            @Override // defpackage.u4h
            public final void a(HttpURLConnection httpURLConnection, Object obj, boolean z) throws IOException {
                byte[] bytes = ((String) obj).getBytes();
                int length = bytes.length;
                if (z || length > 0) {
                    httpURLConnection.setRequestProperty("Content-Length", String.valueOf(length));
                    if (httpURLConnection.getRequestProperty("Content-Type") == null) {
                        httpURLConnection.setRequestProperty("Content-Type", HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    if (length > 0) {
                        outputStream.write(bytes);
                    }
                }
            }
        };
        STRING = u4hVar3;
        b = new u4h[]{u4hVar, u4hVar2, u4hVar3};
    }

    public static u4h valueOf(String str) {
        return (u4h) Enum.valueOf(u4h.class, str);
    }

    public static u4h[] values() {
        return (u4h[]) b.clone();
    }

    public void a(HttpURLConnection httpURLConnection, Object obj, boolean z) throws IOException {
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        if (z || length > 0) {
            httpURLConnection.setRequestProperty("Content-Length", String.valueOf(length));
            if (httpURLConnection.getRequestProperty("Content-Type") == null) {
                httpURLConnection.setRequestProperty("Content-Type", HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
            }
            httpURLConnection.setDoOutput(true);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            if (length > 0) {
                outputStream.write(bArr);
            }
        }
    }
}
