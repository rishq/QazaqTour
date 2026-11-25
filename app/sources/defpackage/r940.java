package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r940 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final r940 zzf;
    private static volatile qi60 zzg;
    private int zzh;
    private int zzi = 1000;
    private g940 zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    static {
        r940 r940Var = new r940();
        zzf = r940Var;
        rh60.m(r940.class, r940Var);
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzf, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzh", "zzi", ia40.zze(), "zzj", "zzk", "zzl", "zzm"});
        }
        if (iOrdinal == 3) {
            return new r940();
        }
        if (iOrdinal == 4) {
            return new p140(zzf);
        }
        if (iOrdinal == 5) {
            return zzf;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzg;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (r940.class) {
            try {
                ph60Var = zzg;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzg = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }
}
