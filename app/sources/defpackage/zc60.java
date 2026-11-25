package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zc60 extends rh60 {
    private static final zc60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private dd60 zze;

    static {
        zc60 zc60Var = new zc60();
        zza = zc60Var;
        rh60.m(zc60.class, zc60Var);
    }

    public static yc60 A() {
        return (yc60) zza.f();
    }

    public static zc60 B(bh60 bh60Var, jh60 jh60Var) {
        return (zc60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static /* synthetic */ void E(zc60 zc60Var, dd60 dd60Var) {
        zc60Var.zze = dd60Var;
        zc60Var.zzc |= 1;
    }

    public final dd60 C() {
        dd60 dd60Var = this.zze;
        return dd60Var == null ? dd60.B() : dd60Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zc60();
        }
        if (iOrdinal == 4) {
            return new yc60(zza);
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
        synchronized (zc60.class) {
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
