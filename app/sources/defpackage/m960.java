package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m960 extends u760 {
    public final p960 a;
    public final sk40 b;
    public final qg60 c;
    public final Integer d;

    public m960(p960 p960Var, sk40 sk40Var, qg60 qg60Var, Integer num) {
        this.a = p960Var;
        this.b = sk40Var;
        this.c = qg60Var;
        this.d = num;
    }

    public static m960 f(p960 p960Var, sk40 sk40Var, Integer num) throws GeneralSecurityException {
        qg60 qg60VarB;
        qg60 qg60Var = (qg60) sk40Var.b;
        c860 c860Var = p960Var.a;
        c860 c860Var2 = c860.j;
        if (c860Var != c860Var2 && num == null) {
            throw new GeneralSecurityException(d6e.B("For given Variant ", c860Var.c, " the value of idRequirement must be non-null"));
        }
        if (c860Var == c860Var2 && num != null) {
            vf30.h("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (qg60Var.a.length != 32) {
            throw new GeneralSecurityException(fbu.f(qg60Var.a.length, "XAesGcmKey key must be constructed with key of length 32 bytes, not "));
        }
        if (c860Var == c860Var2) {
            qg60VarB = gb60.a;
        } else {
            if (c860Var != c860.i) {
                k530.f("Unknown Variant: ".concat(c860Var.c));
                return null;
            }
            qg60VarB = gb60.b(num.intValue());
        }
        return new m960(p960Var, sk40Var, qg60VarB, num);
    }
}
