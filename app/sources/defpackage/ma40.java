package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ma40 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final ma40 zze;
    private static volatile qi60 zzf;
    private int zzg;
    private int zzi;
    private a940 zzk;
    private String zzh = "";
    private wh60 zzj = sh60.f;

    static {
        ma40 ma40Var = new ma40();
        zze = ma40Var;
        rh60.m(ma40.class, ma40Var);
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zze, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003\u0016\u0004ဉ\u0002", new Object[]{"zzg", "zzh", "zzi", ia40.zze(), "zzj", "zzk"});
        }
        if (iOrdinal == 3) {
            return new ma40();
        }
        if (iOrdinal == 4) {
            return new la40(zze);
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
        synchronized (ma40.class) {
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
