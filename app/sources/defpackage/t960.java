package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t960 {
    public static final jb60 a;
    public static final hb60 b;
    public static final qa60 c;
    public static final oa60 d;

    static {
        qg60 qg60VarB = zb60.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        a = new jb60(f860.class, new q760((byte) 2));
        b = new hb60(qg60VarB, new a960((byte) 1));
        c = new qa60(y760.class, new r760((byte) 2));
        d = new oa60(qg60VarB, new s760((byte) 2));
    }

    public static c860 a(ie60 ie60Var) throws GeneralSecurityException {
        int iOrdinal = ie60Var.ordinal();
        if (iOrdinal == 1) {
            return c860.d;
        }
        if (iOrdinal == 2) {
            return c860.g;
        }
        if (iOrdinal == 3) {
            return c860.f;
        }
        if (iOrdinal == 4) {
            return c860.h;
        }
        if (iOrdinal == 5) {
            return c860.e;
        }
        throw new GeneralSecurityException(fbu.f(ie60Var.zza(), "Unable to parse HashType: "));
    }

    public static d860 b(qf60 qf60Var) throws GeneralSecurityException {
        int iOrdinal = qf60Var.ordinal();
        if (iOrdinal == 1) {
            return d860.d;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return d860.f;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException(fbu.f(qf60Var.zza(), "Unable to parse OutputPrefixType: "));
            }
        }
        return d860.e;
    }

    public static re60 c(f860 f860Var) {
        ie60 ie60Var;
        ne60 ne60VarB = re60.B();
        int i = f860Var.d;
        ne60VarB.d();
        ((re60) ne60VarB.c).zzd = i;
        c860 c860Var = f860Var.f;
        if (c860.d == c860Var) {
            ie60Var = ie60.SHA1;
        } else if (c860.e == c860Var) {
            ie60Var = ie60.SHA224;
        } else if (c860.f == c860Var) {
            ie60Var = ie60.SHA256;
        } else if (c860.g == c860Var) {
            ie60Var = ie60.SHA384;
        } else {
            if (c860.h != c860Var) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(c860Var)));
            }
            ie60Var = ie60.SHA512;
        }
        ne60VarB.d();
        ((re60) ne60VarB.c).zzc = ie60Var.zza();
        return (re60) ne60VarB.c();
    }

    public static qf60 d(d860 d860Var) throws GeneralSecurityException {
        if (d860.d == d860Var) {
            return qf60.TINK;
        }
        if (d860.e == d860Var) {
            return qf60.CRUNCHY;
        }
        if (d860.f == d860Var) {
            return qf60.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(d860Var)));
    }
}
