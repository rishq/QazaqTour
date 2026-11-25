package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q960 extends u760 {
    public final s960 a;
    public final sk40 b;
    public final qg60 c;
    public final Integer d;

    public q960(s960 s960Var, sk40 sk40Var, qg60 qg60Var, Integer num) {
        this.a = s960Var;
        this.b = sk40Var;
        this.c = qg60Var;
        this.d = num;
    }

    public static q960 f(d860 d860Var, sk40 sk40Var, Integer num) throws GeneralSecurityException {
        qg60 qg60VarB;
        String str = d860Var.c;
        qg60 qg60Var = (qg60) sk40Var.b;
        d860 d860Var2 = d860.i;
        if (d860Var != d860Var2 && num == null) {
            throw new GeneralSecurityException(d6e.B("For given Variant ", str, " the value of idRequirement must be non-null"));
        }
        if (d860Var == d860Var2 && num != null) {
            vf30.h("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (qg60Var.a.length != 32) {
            throw new GeneralSecurityException(fbu.f(qg60Var.a.length, "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not "));
        }
        s960 s960Var = new s960(d860Var);
        if (d860Var == d860Var2) {
            qg60VarB = gb60.a;
        } else if (d860Var == d860.h) {
            qg60VarB = gb60.a(num.intValue());
        } else {
            if (d860Var != d860.g) {
                k530.f("Unknown Variant: ".concat(str));
                return null;
            }
            qg60VarB = gb60.b(num.intValue());
        }
        return new q960(s960Var, sk40Var, qg60VarB, num);
    }
}
