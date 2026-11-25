package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y960 {
    public static final jb60 a;
    public static final hb60 b;
    public static final qa60 c;
    public static final oa60 d;

    static {
        qg60 qg60VarB = zb60.b("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        a = new jb60(u860.class, new i660((byte) 3));
        b = new hb60(qg60VarB, new q760((byte) 3));
        c = new qa60(o860.class, new a960((byte) 2));
        d = new oa60(qg60VarB, new r760((byte) 3));
    }

    public static t860 a(qf60 qf60Var) throws GeneralSecurityException {
        int iOrdinal = qf60Var.ordinal();
        if (iOrdinal == 1) {
            return t860.d;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return t860.f;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException(fbu.f(qf60Var.zza(), "Unable to parse OutputPrefixType: "));
            }
        }
        return t860.e;
    }

    public static qf60 b(t860 t860Var) throws GeneralSecurityException {
        if (t860.d == t860Var) {
            return qf60.TINK;
        }
        if (t860.e == t860Var) {
            return qf60.CRUNCHY;
        }
        if (t860.f == t860Var) {
            return qf60.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(t860Var)));
    }
}
