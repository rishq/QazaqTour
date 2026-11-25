package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t940 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    private static final t940 zzg;
    private static volatile qi60 zzh;
    private int zzi;
    private int zzj = 1000;
    private g940 zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private long zzo;

    static {
        t940 t940Var = new t940();
        zzg = t940Var;
        rh60.m(t940.class, t940Var);
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzg, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006ဃ\u0005", new Object[]{"zzi", "zzj", ia40.zze(), "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (iOrdinal == 3) {
            return new t940();
        }
        if (iOrdinal == 4) {
            return new p140(zzg);
        }
        if (iOrdinal == 5) {
            return zzg;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzh;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (t940.class) {
            try {
                ph60Var = zzh;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzh = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }
}
