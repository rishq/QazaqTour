package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tf60 extends rh60 {
    private static final tf60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private xf60 zze;
    private bh60 zzf = bh60.c;

    static {
        tf60 tf60Var = new tf60();
        zza = tf60Var;
        rh60.m(tf60.class, tf60Var);
    }

    public static sf60 A() {
        return (sf60) zza.f();
    }

    public static tf60 B(bh60 bh60Var, jh60 jh60Var) {
        return (tf60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static /* synthetic */ void F(tf60 tf60Var, xf60 xf60Var) {
        tf60Var.zze = xf60Var;
        tf60Var.zzc |= 1;
    }

    public final xf60 C() {
        xf60 xf60Var = this.zze;
        return xf60Var == null ? xf60.B() : xf60Var;
    }

    public final bh60 D() {
        return this.zzf;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new tf60();
        }
        if (iOrdinal == 4) {
            return new sf60(zza);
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
        synchronized (tf60.class) {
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
