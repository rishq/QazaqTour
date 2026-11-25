package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lf60 extends rh60 {
    private static final lf60 zza;
    private static volatile qi60 zzb;
    private String zzc = "";

    static {
        lf60 lf60Var = new lf60();
        zza = lf60Var;
        rh60.m(lf60.class, lf60Var);
    }

    public static lf60 A() {
        return zza;
    }

    public static lf60 B(bh60 bh60Var, jh60 jh60Var) {
        return (lf60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static /* synthetic */ void D(lf60 lf60Var, String str) {
        str.getClass();
        lf60Var.zzc = str;
    }

    public static if60 z() {
        return (if60) zza.f();
    }

    public final String C() {
        return this.zzc;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzc"});
        }
        if (iOrdinal == 3) {
            return new lf60();
        }
        if (iOrdinal == 4) {
            return new if60(zza);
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
        synchronized (lf60.class) {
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
