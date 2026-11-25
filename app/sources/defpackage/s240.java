package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s240 extends rh60 {
    private static final s240 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private long zzf;
    private long zzh;
    private String zzd = "";
    private String zze = "";
    private String zzg = "D";

    static {
        s240 s240Var = new s240();
        zza = s240Var;
        rh60.m(s240.class, s240Var);
    }

    public static /* synthetic */ void A(s240 s240Var) {
        s240Var.zzc |= 1;
        s240Var.zzd = "1.671910402";
    }

    public static /* synthetic */ void B(s240 s240Var, String str) {
        str.getClass();
        s240Var.zzc |= 2;
        s240Var.zze = str;
    }

    public static /* synthetic */ void C(s240 s240Var, String str) {
        str.getClass();
        s240Var.zzc |= 8;
        s240Var.zzg = str;
    }

    public static /* synthetic */ void D(s240 s240Var, long j) {
        s240Var.zzc |= 4;
        s240Var.zzf = j;
    }

    public static /* synthetic */ void E(s240 s240Var, long j) {
        s240Var.zzc |= 16;
        s240Var.zzh = j;
    }

    public static r240 z() {
        return (r240) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဈ\u0003\u0005ဂ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (iOrdinal == 3) {
            return new s240();
        }
        if (iOrdinal == 4) {
            return new r240(zza);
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
        synchronized (s240.class) {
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
