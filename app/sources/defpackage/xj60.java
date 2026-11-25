package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xj60 extends rh60 {
    private static final xj60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private boolean zze;
    private String zzf = "";
    private zh60 zzg;
    private int zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private String zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private zh60 zzu;
    private boolean zzv;
    private long zzw;
    private wh60 zzx;
    private boolean zzy;
    private wh60 zzz;

    static {
        xj60 xj60Var = new xj60();
        zza = xj60Var;
        rh60.m(xj60.class, xj60Var);
    }

    public xj60() {
        ti60 ti60Var = ti60.f;
        this.zzg = ti60Var;
        this.zzl = "";
        this.zzu = ti60Var;
        sh60 sh60Var = sh60.f;
        this.zzx = sh60Var;
        this.zzz = sh60Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0004\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004\u001a\u0005᠌\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006\tဈ\u0007\nင\b\u000bင\t\fင\n\rဇ\u000b\u000e\u001b\u000fဇ\f\u0010ဂ\r\u0011ࠬ\u0012ဇ\u000e\u0013ࠬ", new Object[]{"zzc", "zzd", n140.A, "zze", "zzf", "zzg", "zzh", n140.y, "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", wj60.class, "zzv", "zzw", "zzx", n140.w, "zzy", "zzz", n140.z});
        }
        if (iOrdinal == 3) {
            return new xj60();
        }
        if (iOrdinal == 4) {
            return new la40(zza);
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
        synchronized (xj60.class) {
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
