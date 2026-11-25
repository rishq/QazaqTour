package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ka60 {
    public static final jb60 a;
    public static final hb60 b;
    public static final qa60 c;
    public static final oa60 d;

    static {
        qg60 qg60VarB = zb60.b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        a = new jb60(s960.class, new t360((byte) 4));
        b = new hb60(qg60VarB, new i660((byte) 4));
        c = new qa60(q960.class, new q760((byte) 4));
        d = new oa60(qg60VarB, new a960((byte) 3));
    }

    public static d860 a(qf60 qf60Var) throws GeneralSecurityException {
        int iOrdinal = qf60Var.ordinal();
        if (iOrdinal == 1) {
            return d860.g;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return d860.i;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException(fbu.f(qf60Var.zza(), "Unable to parse OutputPrefixType: "));
            }
        }
        return d860.h;
    }

    public static qf60 b(d860 d860Var) throws GeneralSecurityException {
        if (d860.g == d860Var) {
            return qf60.TINK;
        }
        if (d860.h == d860Var) {
            return qf60.CRUNCHY;
        }
        if (d860.i == d860Var) {
            return qf60.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(d860Var.c));
    }
}
