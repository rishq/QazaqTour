package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ja60 {
    public static final jb60 a;
    public static final hb60 b;
    public static final qa60 c;
    public static final oa60 d;

    static {
        qg60 qg60VarB = zb60.b("type.googleapis.com/google.crypto.tink.XAesGcmKey");
        a = new jb60(p960.class, new e060((byte) 4));
        b = new hb60(qg60VarB, new l060((byte) 4));
        c = new qa60(m960.class, new y060((byte) 4));
        d = new oa60(qg60VarB, new r160((byte) 4));
    }

    public static c860 a(qf60 qf60Var) throws GeneralSecurityException {
        int iOrdinal = qf60Var.ordinal();
        if (iOrdinal == 1) {
            return c860.i;
        }
        if (iOrdinal == 3) {
            return c860.j;
        }
        throw new GeneralSecurityException(fbu.f(qf60Var.zza(), "Unable to parse OutputPrefixType: "));
    }
}
