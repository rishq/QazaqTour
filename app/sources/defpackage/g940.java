package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g940 extends rh60 {
    public static final int zza = 1;
    private static final g940 zzb;
    private static volatile qi60 zzc;
    private int zzd;
    private int zze;

    static {
        g940 g940Var = new g940();
        zzb = g940Var;
        rh60.m(g940.class, g940Var);
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", f940.zze()});
        }
        if (iOrdinal == 3) {
            return new g940();
        }
        if (iOrdinal == 4) {
            return new p140(zzb);
        }
        if (iOrdinal == 5) {
            return zzb;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzc;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (g940.class) {
            try {
                ph60Var = zzc;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzc = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }
}
