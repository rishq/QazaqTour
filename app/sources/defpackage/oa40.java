package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oa40 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    private static final oa40 zze;
    private static volatile qi60 zzf;
    private int zzg;
    private ma40 zzh;
    private zh60 zzi = ti60.f;
    private int zzj;
    private a940 zzk;

    static {
        oa40 oa40Var = new oa40();
        zze = oa40Var;
        rh60.m(oa40.class, oa40Var);
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zze, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003᠌\u0001\u0004ဉ\u0002", new Object[]{"zzg", "zzh", "zzi", z840.class, "zzj", ia40.zze(), "zzk"});
        }
        if (iOrdinal == 3) {
            return new oa40();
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
        synchronized (oa40.class) {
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
