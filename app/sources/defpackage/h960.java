package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h960 extends u760 {
    public final j960 a;
    public final Integer b;

    public h960(j960 j960Var, qg60 qg60Var, Integer num) {
        this.a = j960Var;
        this.b = num;
    }

    public static h960 f(j960 j960Var, Integer num) throws GeneralSecurityException {
        qg60 qg60VarB;
        y660 y660Var = j960Var.a;
        if (y660Var == y660.h) {
            if (num != null) {
                vf30.h("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            qg60VarB = gb60.a;
        } else {
            if (y660Var != y660.g) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(y660Var)));
            }
            if (num == null) {
                vf30.h("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            qg60VarB = gb60.b(num.intValue());
        }
        return new h960(j960Var, qg60VarB, num);
    }
}
