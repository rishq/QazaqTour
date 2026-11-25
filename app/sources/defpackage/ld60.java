package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ld60 extends rh60 {
    private static final ld60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private nd60 zzd;
    private int zze;

    static {
        ld60 ld60Var = new ld60();
        zza = ld60Var;
        rh60.m(ld60.class, ld60Var);
    }

    public static kd60 A() {
        return (kd60) zza.f();
    }

    public static ld60 B() {
        return zza;
    }

    public static /* synthetic */ void E(ld60 ld60Var, nd60 nd60Var) {
        ld60Var.zzd = nd60Var;
        ld60Var.zzc |= 1;
    }

    public final nd60 C() {
        nd60 nd60Var = this.zzd;
        return nd60Var == null ? nd60.B() : nd60Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new ld60();
        }
        if (iOrdinal == 4) {
            return new kd60(zza);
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
        synchronized (ld60.class) {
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
        return this.zze;
    }
}
