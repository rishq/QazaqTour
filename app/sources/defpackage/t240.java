package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t240 extends rh60 {
    private static final t240 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private long zzd;
    private String zze = "";
    private bh60 zzf = bh60.c;

    static {
        t240 t240Var = new t240();
        zza = t240Var;
        rh60.m(t240.class, t240Var);
    }

    public static t240 A() {
        return zza;
    }

    public final bh60 B() {
        return this.zzf;
    }

    public final String C() {
        return this.zze;
    }

    public final boolean D() {
        return (this.zzc & 1) != 0;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new t240();
        }
        if (iOrdinal == 4) {
            return new p140(zza);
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
        synchronized (t240.class) {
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

    public final long z() {
        return this.zzd;
    }
}
