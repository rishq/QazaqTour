package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rd60 extends rh60 {
    private static final rd60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private td60 zzd;
    private int zze;

    static {
        rd60 rd60Var = new rd60();
        zza = rd60Var;
        rh60.m(rd60.class, rd60Var);
    }

    public static qd60 A() {
        return (qd60) zza.f();
    }

    public static rd60 B(bh60 bh60Var, jh60 jh60Var) {
        return (rd60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static /* synthetic */ void E(rd60 rd60Var, td60 td60Var) {
        rd60Var.zzd = td60Var;
        rd60Var.zzc |= 1;
    }

    public final td60 C() {
        td60 td60Var = this.zzd;
        return td60Var == null ? td60.B() : td60Var;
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
            return new rd60();
        }
        if (iOrdinal == 4) {
            return new qd60(zza);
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
        synchronized (rd60.class) {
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
