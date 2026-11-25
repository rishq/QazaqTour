package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class tc60 {
    public static final jb60 a;
    public static final hb60 b;
    public static final qa60 c;
    public static final oa60 d;

    static {
        qg60 qg60VarB = zb60.b("type.googleapis.com/google.crypto.tink.AesCmacKey");
        a = new jb60(cc60.class, new r160((byte) 5));
        b = new hb60(qg60VarB, new t360((byte) 5));
        c = new qa60(ac60.class, new i660((byte) 5));
        d = new oa60(qg60VarB, new q760((byte) 5));
    }

    public static i860 a(qf60 qf60Var) throws GeneralSecurityException {
        int iOrdinal = qf60Var.ordinal();
        if (iOrdinal == 1) {
            return i860.f;
        }
        if (iOrdinal == 2) {
            return i860.h;
        }
        if (iOrdinal == 3) {
            return i860.i;
        }
        if (iOrdinal == 4) {
            return i860.g;
        }
        throw new GeneralSecurityException(fbu.f(qf60Var.zza(), "Unable to parse OutputPrefixType: "));
    }

    public static qf60 b(i860 i860Var) throws GeneralSecurityException {
        if (i860.f == i860Var) {
            return qf60.TINK;
        }
        if (i860.g == i860Var) {
            return qf60.CRUNCHY;
        }
        if (i860.i == i860Var) {
            return qf60.RAW;
        }
        if (i860.h == i860Var) {
            return qf60.LEGACY;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(i860Var)));
    }
}
