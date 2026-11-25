package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class re60 extends rh60 {
    private static final re60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;

    static {
        re60 re60Var = new re60();
        zza = re60Var;
        rh60.m(re60.class, re60Var);
    }

    public static ne60 B() {
        return (ne60) zza.f();
    }

    public static re60 C() {
        return zza;
    }

    public final ie60 A() {
        ie60 ie60Var;
        int i = this.zzc;
        if (i == 0) {
            ie60Var = ie60.UNKNOWN_HASH;
        } else if (i == 1) {
            ie60Var = ie60.SHA1;
        } else if (i == 2) {
            ie60Var = ie60.SHA384;
        } else if (i == 3) {
            ie60Var = ie60.SHA256;
        } else if (i != 4) {
            ie60Var = i != 5 ? null : ie60.SHA224;
        } else {
            ie60Var = ie60.SHA512;
        }
        return ie60Var == null ? ie60.UNRECOGNIZED : ie60Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new re60();
        }
        if (iOrdinal == 4) {
            return new ne60(zza);
        }
        if (iOrdinal == 5) {
            return zza;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzb;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (re60.class) {
            try {
                ph60Var = zzb;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzb = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final int z() {
        return this.zzd;
    }
}
