package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yk60 extends rh60 {
    private static final yk60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private long zze;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private boolean zzk;
    private String zzd = "";
    private String zzh = "";
    private String zzi = "";

    static {
        yk60 yk60Var = new yk60();
        zza = yk60Var;
        rh60.m(yk60.class, yk60Var);
    }

    public static /* synthetic */ void A(yk60 yk60Var, String str) {
        yk60Var.zzc |= 1;
        yk60Var.zzd = str;
    }

    public static /* synthetic */ void B(yk60 yk60Var, long j) {
        yk60Var.zzc |= 2;
        yk60Var.zze = j;
    }

    public static /* synthetic */ void C(yk60 yk60Var, boolean z) {
        yk60Var.zzc |= 4;
        yk60Var.zzf = z;
    }

    public static xk60 z() {
        return (xk60) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဇ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", pk60.g, "zzh", "zzi", "zzj", "zzk"});
        }
        if (iOrdinal == 3) {
            return new yk60();
        }
        if (iOrdinal == 4) {
            return new xk60(zza);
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
        synchronized (yk60.class) {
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
