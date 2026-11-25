package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i240 extends rh60 {
    private static final i240 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private long zzj = -1;
    private long zzk = -1;

    static {
        i240 i240Var = new i240();
        zza = i240Var;
        rh60.m(i240.class, i240Var);
    }

    public static /* synthetic */ void B(i240 i240Var, long j) {
        i240Var.zzc |= 32;
        i240Var.zzi = j;
    }

    public static /* synthetic */ void C(i240 i240Var, long j) {
        i240Var.zzc |= 4;
        i240Var.zzf = j;
    }

    public static /* synthetic */ void D(i240 i240Var, long j) {
        i240Var.zzc |= 1;
        i240Var.zzd = j;
    }

    public static /* synthetic */ void E(i240 i240Var, long j) {
        i240Var.zzc |= 8;
        i240Var.zzg = j;
    }

    public static /* synthetic */ void F(i240 i240Var, long j) {
        i240Var.zzc |= 16;
        i240Var.zzh = j;
    }

    public static h240 z() {
        return (h240) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return rh60.k(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (iOrdinal == 3) {
            return new i240();
        }
        if (iOrdinal == 4) {
            return new h240();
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
        synchronized (i240.class) {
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
