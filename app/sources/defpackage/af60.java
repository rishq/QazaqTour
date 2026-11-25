package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class af60 extends rh60 {
    private static final af60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private ue60 zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        af60 af60Var = new af60();
        zza = af60Var;
        rh60.m(af60.class, af60Var);
    }

    public static ze60 B() {
        return (ze60) zza.f();
    }

    public static /* synthetic */ void D(af60 af60Var, ue60 ue60Var) {
        af60Var.zzd = ue60Var;
        af60Var.zzc |= 1;
    }

    public static void I(af60 af60Var) {
        af60Var.zze = 1;
    }

    public final ue60 A() {
        ue60 ue60Var = this.zzd;
        return ue60Var == null ? ue60.B() : ue60Var;
    }

    public final qf60 C() {
        qf60 qf60VarZzb = qf60.zzb(this.zzg);
        return qf60VarZzb == null ? qf60.UNRECOGNIZED : qf60VarZzb;
    }

    public final boolean G() {
        return (this.zzc & 1) != 0;
    }

    public final int H() {
        int i = this.zze;
        int i2 = 2;
        if (i != 0) {
            if (i == 1) {
                i2 = 3;
            } else if (i != 2) {
                i2 = i != 3 ? 0 : 5;
            } else {
                i2 = 4;
            }
        }
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new af60();
        }
        if (iOrdinal == 4) {
            return new ze60(zza);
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
        synchronized (af60.class) {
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

    public final int z() {
        return this.zzf;
    }
}
