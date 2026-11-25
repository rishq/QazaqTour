package defpackage;

import java.io.FileInputStream;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x0v extends v4e implements Function1 {
    public static final x0v b = new x0v(1, z0v.class, "readProcFile", "readProcFile(Ljava/lang/String;)[B", 1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[1024];
                int i = fileInputStream.read(bArr);
                byte[] bArrCopyOf = i > 0 ? Arrays.copyOf(bArr, i) : null;
                fileInputStream.close();
                return bArrCopyOf;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }
}
