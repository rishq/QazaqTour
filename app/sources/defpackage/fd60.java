package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fd60 extends rh60 {
    private static final fd60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private jd60 zze;
    private ke60 zzf;

    static {
        fd60 fd60Var = new fd60();
        zza = fd60Var;
        rh60.m(fd60.class, fd60Var);
    }

    public static ed60 A() {
        return (ed60) zza.f();
    }

    public static fd60 B(bh60 bh60Var, jh60 jh60Var) {
        return (fd60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static qi60 E() {
        return zza.i();
    }

    public static /* synthetic */ void F(fd60 fd60Var, jd60 jd60Var) {
        fd60Var.zze = jd60Var;
        fd60Var.zzc |= 1;
    }

    public static /* synthetic */ void G(fd60 fd60Var, ke60 ke60Var) {
        fd60Var.zzf = ke60Var;
        fd60Var.zzc |= 2;
    }

    public final jd60 C() {
        jd60 jd60Var = this.zze;
        return jd60Var == null ? jd60.B() : jd60Var;
    }

    public final ke60 D() {
        ke60 ke60Var = this.zzf;
        return ke60Var == null ? ke60.B() : ke60Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new fd60();
        }
        if (iOrdinal == 4) {
            return new ed60(zza);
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
        synchronized (fd60.class) {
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
        return this.zzd;
    }
}
