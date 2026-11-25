package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g960 {
    public static final jb60 a;
    public static final hb60 b;
    public static final qa60 c;
    public static final oa60 d;

    static {
        qg60 qg60VarB = zb60.b("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        a = new jb60(d960.class, new r760((byte) 1));
        b = new hb60(qg60VarB, new s760((byte) 1));
        c = new qa60(c960.class, new bz50((byte) 2));
        d = new oa60(qg60VarB, new sz50((byte) 2));
    }

    public static tx9 a(qf60 qf60Var) throws GeneralSecurityException {
        int iOrdinal = qf60Var.ordinal();
        if (iOrdinal == 1) {
            return tx9.f;
        }
        if (iOrdinal == 3) {
            return tx9.g;
        }
        throw new GeneralSecurityException(fbu.f(qf60Var.zza(), "Unable to parse OutputPrefixType: "));
    }
}
