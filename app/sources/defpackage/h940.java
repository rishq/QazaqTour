package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h940 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final h940 zze;
    private static volatile qi60 zzf;
    private int zzg;
    private c940 zzh;
    private int zzi = 1000;
    private g940 zzj;
    private a940 zzk;

    static {
        h940 h940Var = new h940();
        zze = h940Var;
        rh60.m(h940.class, h940Var);
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zze, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzg", "zzh", "zzi", ia40.zze(), "zzj", "zzk"});
        }
        if (iOrdinal == 3) {
            return new h940();
        }
        if (iOrdinal == 4) {
            return new p140(zze);
        }
        if (iOrdinal == 5) {
            return zze;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzf;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (h940.class) {
            try {
                ph60Var = zzf;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzf = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }
}
