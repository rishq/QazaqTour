package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e540 extends rh60 {
    private static final e540 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private k540 zzd;
    private bh60 zze;
    private bh60 zzf;

    static {
        e540 e540Var = new e540();
        zza = e540Var;
        rh60.m(e540.class, e540Var);
    }

    public e540() {
        xg60 xg60Var = bh60.c;
        this.zze = xg60Var;
        this.zzf = xg60Var;
    }

    public static e540 z(xg60 xg60Var, jh60 jh60Var) {
        return (e540) rh60.q(zza, xg60Var, jh60Var);
    }

    public final k540 A() {
        k540 k540Var = this.zzd;
        return k540Var == null ? k540.D() : k540Var;
    }

    public final bh60 B() {
        return this.zzf;
    }

    public final bh60 C() {
        return this.zze;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new e540();
        }
        if (iOrdinal == 4) {
            return new p140(zza);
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
        synchronized (e540.class) {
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
