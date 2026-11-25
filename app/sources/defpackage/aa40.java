package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class aa40 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final aa40 zzd;
    private static volatile qi60 zze;
    private int zzf;
    private String zzg = "";
    private zh60 zzh = ti60.f;
    private int zzi;

    static {
        aa40 aa40Var = new aa40();
        zzd = aa40Var;
        rh60.m(aa40.class, aa40Var);
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001", new Object[]{"zzf", "zzg", "zzh", z940.class, "zzi", ia40.zze()});
        }
        if (iOrdinal == 3) {
            return new aa40();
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
        synchronized (aa40.class) {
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
