package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hf60 extends rh60 {
    private static final hf60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private lf60 zze;

    static {
        hf60 hf60Var = new hf60();
        zza = hf60Var;
        rh60.m(hf60.class, hf60Var);
    }

    public static gf60 A() {
        return (gf60) zza.f();
    }

    public static hf60 B(bh60 bh60Var, jh60 jh60Var) {
        return (hf60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static qi60 D() {
        return zza.i();
    }

    public static /* synthetic */ void E(hf60 hf60Var, lf60 lf60Var) {
        hf60Var.zze = lf60Var;
        hf60Var.zzc |= 1;
    }

    public final lf60 C() {
        lf60 lf60Var = this.zze;
        return lf60Var == null ? lf60.A() : lf60Var;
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
            return new hf60();
        }
        if (iOrdinal == 4) {
            return new gf60(zza);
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
        synchronized (hf60.class) {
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
