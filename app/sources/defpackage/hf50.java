package defpackage;

import android.os.Looper;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class hf50 {
    public static d760 a(byte[] bArr) {
        try {
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            we60 we60VarB = we60.B(bArr, jh60.c);
            fb60 fb60Var = fb60.b;
            qg60 qg60VarA = zb60.a(we60VarB.E());
            tb60 tb60Var = new tb60((Object) we60VarB, (Object) qg60VarA, (byte) 0);
            yb60 yb60Var = (yb60) fb60Var.a.get();
            yb60Var.getClass();
            return !yb60Var.d.containsKey(new wb60(tb60.class, qg60VarA)) ? new va60(tb60Var) : fb60Var.b(tb60Var);
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }

    public static boolean b() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
