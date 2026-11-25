package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u960 {
    public static final jb60 a;
    public static final hb60 b;
    public static final qa60 c;
    public static final oa60 d;

    static {
        qg60 qg60VarB = zb60.b("type.googleapis.com/google.crypto.tink.AesEaxKey");
        a = new jb60(j860.class, new bz50((byte) 3));
        b = new hb60(qg60VarB, new fz50((byte) 3));
        c = new qa60(g860.class, new sz50((byte) 3));
        d = new oa60(qg60VarB, new e060((byte) 3));
    }

    public static i860 a(qf60 qf60Var) throws GeneralSecurityException {
        int iOrdinal = qf60Var.ordinal();
        if (iOrdinal == 1) {
            return i860.c;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return i860.e;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException(fbu.f(qf60Var.zza(), "Unable to parse OutputPrefixType: "));
            }
        }
        return i860.d;
    }

    public static qf60 b(i860 i860Var) throws GeneralSecurityException {
        if (i860.c == i860Var) {
            return qf60.TINK;
        }
        if (i860.d == i860Var) {
            return qf60.CRUNCHY;
        }
        if (i860.e == i860Var) {
            return qf60.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(i860Var)));
    }
}
