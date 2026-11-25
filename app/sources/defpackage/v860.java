package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v860 extends u760 {
    public final y860 a;
    public final sk40 b;
    public final qg60 c;
    public final Integer d;

    public v860(y860 y860Var, sk40 sk40Var, qg60 qg60Var, Integer num) {
        this.a = y860Var;
        this.b = sk40Var;
        this.c = qg60Var;
        this.d = num;
    }

    public static v860 f(x860 x860Var, sk40 sk40Var, Integer num) throws GeneralSecurityException {
        qg60 qg60VarB;
        String str = x860Var.c;
        qg60 qg60Var = (qg60) sk40Var.b;
        x860 x860Var2 = x860.f;
        if (x860Var != x860Var2 && num == null) {
            throw new GeneralSecurityException(d6e.B("For given Variant ", str, " the value of idRequirement must be non-null"));
        }
        if (x860Var == x860Var2 && num != null) {
            vf30.h("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (qg60Var.a.length != 32) {
            throw new GeneralSecurityException(fbu.f(qg60Var.a.length, "ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
        y860 y860Var = new y860(x860Var);
        if (x860Var == x860Var2) {
            qg60VarB = gb60.a;
        } else if (x860Var == x860.e) {
            qg60VarB = gb60.a(num.intValue());
        } else {
            if (x860Var != x860.d) {
                k530.f("Unknown Variant: ".concat(str));
                return null;
            }
            qg60VarB = gb60.b(num.intValue());
        }
        return new v860(y860Var, sk40Var, qg60VarB, num);
    }
}
