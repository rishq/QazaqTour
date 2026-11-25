package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k540 extends rh60 {
    private static final k540 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        k540 k540Var = new k540();
        zza = k540Var;
        rh60.m(k540.class, k540Var);
    }

    public static f540 C() {
        return (f540) zza.f();
    }

    public static k540 D() {
        return zza;
    }

    public static k540 E(xg60 xg60Var) {
        k540 k540Var = zza;
        jh60 jh60Var = jh60.b;
        si60 si60Var = si60.c;
        rh60 rh60VarQ = rh60.q(k540Var, xg60Var, jh60.c);
        rh60.w(rh60VarQ);
        return (k540) rh60VarQ;
    }

    public static k540 F(xg60 xg60Var, jh60 jh60Var) {
        return (k540) rh60.q(zza, xg60Var, jh60Var);
    }

    public static /* synthetic */ void I(k540 k540Var, String str) {
        str.getClass();
        k540Var.zzc |= 2;
        k540Var.zze = str;
    }

    public static /* synthetic */ void J(k540 k540Var, long j) {
        k540Var.zzc |= 8;
        k540Var.zzg = j;
    }

    public static /* synthetic */ void K(k540 k540Var, long j) {
        k540Var.zzc |= 4;
        k540Var.zzf = j;
    }

    public static /* synthetic */ void L(k540 k540Var, long j) {
        k540Var.zzc |= 16;
        k540Var.zzh = j;
    }

    public static /* synthetic */ void M(k540 k540Var, String str) {
        str.getClass();
        k540Var.zzc |= 1;
        k540Var.zzd = str;
    }

    public final long A() {
        return this.zzf;
    }

    public final long B() {
        return this.zzh;
    }

    public final String G() {
        return this.zze;
    }

    public final String H() {
        return this.zzd;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (iOrdinal == 3) {
            return new k540();
        }
        if (iOrdinal == 4) {
            return new f540(zza);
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
        synchronized (k540.class) {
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

    public final long z() {
        return this.zzg;
    }
}
