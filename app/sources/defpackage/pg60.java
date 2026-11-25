package defpackage;

import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pg60 implements c760 {
    public static final byte[] e = {0};
    public final vc60 a;
    public final int b;
    public final byte[] c;
    public final byte[] d;

    public pg60(hc60 hc60Var) {
        String strValueOf = String.valueOf(hc60Var.a.d);
        this.a = new uc50("HMAC".concat(strValueOf), new SecretKeySpec(((qg60) hc60Var.b.b).b(), "HMAC"));
        lc60 lc60Var = hc60Var.a;
        this.b = lc60Var.b;
        this.c = hc60Var.c.b();
        if (lc60Var.c != kc60.d) {
            this.d = new byte[0];
        } else {
            this.d = Arrays.copyOf(e, 1);
        }
    }

    public pg60(ac60 ac60Var) {
        this.a = new ng60(((qg60) ac60Var.b.b).b());
        cc60 cc60Var = ac60Var.a;
        this.b = cc60Var.b;
        this.c = ac60Var.c.b();
        if (cc60Var.c != i860.h) {
            this.d = new byte[0];
        } else {
            this.d = Arrays.copyOf(e, 1);
        }
    }

    public pg60(int i, uc50 uc50Var) throws InvalidAlgorithmParameterException {
        this.a = uc50Var;
        this.b = i;
        this.c = new byte[0];
        this.d = new byte[0];
        uc50Var.b(i, new byte[0]);
    }
}
