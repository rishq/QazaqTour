package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e940 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final e940 zzd;
    private static volatile qi60 zze;
    private int zzf;
    private int zzg = 1000;
    private g940 zzh;
    private a940 zzi;

    static {
        e940 e940Var = new e940();
        zzd = e940Var;
        rh60.m(e940.class, e940Var);
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", ia40.zze(), "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new e940();
        }
        if (iOrdinal == 4) {
            return new p140(zzd);
        }
        if (iOrdinal == 5) {
            return zzd;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zze;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (e940.class) {
            try {
                ph60Var = zze;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zze = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }
}
