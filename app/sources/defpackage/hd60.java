package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hd60 extends rh60 {
    private static final hd60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private ld60 zzd;
    private me60 zze;

    static {
        hd60 hd60Var = new hd60();
        zza = hd60Var;
        rh60.m(hd60.class, hd60Var);
    }

    public static hd60 A(bh60 bh60Var, jh60 jh60Var) {
        return (hd60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static /* synthetic */ void D(hd60 hd60Var, ld60 ld60Var) {
        hd60Var.zzd = ld60Var;
        hd60Var.zzc |= 1;
    }

    public static /* synthetic */ void E(hd60 hd60Var, me60 me60Var) {
        hd60Var.zze = me60Var;
        hd60Var.zzc |= 2;
    }

    public static gd60 z() {
        return (gd60) zza.f();
    }

    public final ld60 B() {
        ld60 ld60Var = this.zzd;
        return ld60Var == null ? ld60.B() : ld60Var;
    }

    public final me60 C() {
        me60 me60Var = this.zze;
        return me60Var == null ? me60.C() : me60Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new hd60();
        }
        if (iOrdinal == 4) {
            return new gd60(zza);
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
        synchronized (hd60.class) {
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
}
