package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class aa60 {
    public static final jb60 a;
    public static final hb60 b;
    public static final qa60 c;
    public static final oa60 d;

    static {
        qg60 qg60VarB = zb60.b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        a = new jb60(y860.class, new s760((byte) 3));
        b = new hb60(qg60VarB, new bz50((byte) 4));
        c = new qa60(v860.class, new fz50((byte) 4));
        d = new oa60(qg60VarB, new sz50((byte) 4));
    }

    public static x860 a(qf60 qf60Var) throws GeneralSecurityException {
        int iOrdinal = qf60Var.ordinal();
        if (iOrdinal == 1) {
            return x860.d;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return x860.f;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException(fbu.f(qf60Var.zza(), "Unable to parse OutputPrefixType: "));
            }
        }
        return x860.e;
    }

    public static qf60 b(x860 x860Var) throws GeneralSecurityException {
        if (x860.d == x860Var) {
            return qf60.TINK;
        }
        if (x860.e == x860Var) {
            return qf60.CRUNCHY;
        }
        if (x860.f == x860Var) {
            return qf60.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(x860Var.c));
    }
}
