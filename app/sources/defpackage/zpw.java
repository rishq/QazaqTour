package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zpw {
    public static MessageDigest b;
    public final Object a;

    public zpw(byte b2) {
        switch (b2) {
            case 1:
                this.a = new Object();
                break;
            default:
                this.a = new Object();
                break;
        }
    }

    public abstract void a(yiv yivVar);

    public abstract void b();

    public abstract void c();

    public abstract Function1 d(yiv yivVar);

    public abstract void e(ch4 ch4Var);

    public MessageDigest f() {
        synchronized (this.a) {
            MessageDigest messageDigest = b;
            if (messageDigest != null) {
                return messageDigest;
            }
            for (int i = 0; i < 2; i++) {
                try {
                    b = MessageDigest.getInstance("MD5");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return b;
        }
    }
}
