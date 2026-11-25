package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uk60 extends rh60 {
    private static final uk60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private bh60 zzf;
    private bh60 zzg;

    static {
        uk60 uk60Var = new uk60();
        zza = uk60Var;
        rh60.m(uk60.class, uk60Var);
    }

    public uk60() {
        xg60 xg60Var = bh60.c;
        this.zzf = xg60Var;
        this.zzg = xg60Var;
    }

    public static /* synthetic */ void A(uk60 uk60Var, bh60 bh60Var) {
        bh60Var.getClass();
        uk60Var.zzc |= 4;
        uk60Var.zzf = bh60Var;
    }

    public static /* synthetic */ void B(uk60 uk60Var) {
        uk60Var.zzc |= 2;
        uk60Var.zze = "image/png";
    }

    public static /* synthetic */ void C(uk60 uk60Var) {
        uk60Var.zzd = 1;
        uk60Var.zzc = 1 | uk60Var.zzc;
    }

    public static tk60 z() {
        return (tk60) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzc", "zzd", pk60.d, "zze", "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new uk60();
        }
        if (iOrdinal == 4) {
            return new tk60(zza);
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
        synchronized (uk60.class) {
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
