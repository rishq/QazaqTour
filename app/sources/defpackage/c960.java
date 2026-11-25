package defpackage;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c960 extends u760 {
    public final d960 a;
    public final Integer b;

    public c960(d960 d960Var, qg60 qg60Var, Integer num) {
        this.a = d960Var;
        this.b = num;
    }

    public static c960 f(d960 d960Var, Integer num) throws GeneralSecurityException {
        qg60 qg60VarA;
        tx9 tx9Var = d960Var.b;
        if (tx9Var == tx9.f) {
            if (num == null) {
                vf30.h("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            qg60VarA = qg60.a(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (tx9Var != tx9.g) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(tx9Var.c));
            }
            if (num != null) {
                vf30.h("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            qg60VarA = qg60.a(new byte[0]);
        }
        return new c960(d960Var, qg60VarA, num);
    }
}
