package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ae60 extends rh60 {
    private static final ae60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;

    static {
        ae60 ae60Var = new ae60();
        zza = ae60Var;
        rh60.m(ae60.class, ae60Var);
    }

    public static zd60 B() {
        return (zd60) zza.f();
    }

    public static ae60 C(bh60 bh60Var, jh60 jh60Var) {
        return (ae60) rh60.q(zza, bh60Var, jh60Var);
    }

    public final int A() {
        return this.zzd;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new ae60();
        }
        if (iOrdinal == 4) {
            return new zd60(zza);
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
        synchronized (ae60.class) {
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
        return this.zzc;
    }
}
