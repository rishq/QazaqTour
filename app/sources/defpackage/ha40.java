package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ha40 extends rh60 {
    public static final int zza = 5;
    public static final int zzb = 6;
    public static final int zzc = 7;
    public static final int zzd = 8;
    private static final ha40 zze;
    private static volatile qi60 zzf;
    private int zzg;
    private int zzh;
    private c940 zzi;
    private String zzj = "";
    private String zzk = "";

    static {
        ha40 ha40Var = new ha40();
        zze = ha40Var;
        rh60.m(ha40.class, ha40Var);
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zze, "\u0004\u0004\u0000\u0001\u0005\b\u0004\u0000\u0000\u0000\u0005᠌\u0000\u0006ဉ\u0001\u0007ဈ\u0002\bဈ\u0003", new Object[]{"zzg", "zzh", ga40.zze(), "zzi", "zzj", "zzk"});
        }
        if (iOrdinal == 3) {
            return new ha40();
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
        synchronized (ha40.class) {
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
