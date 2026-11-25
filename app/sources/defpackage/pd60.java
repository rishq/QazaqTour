package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pd60 extends rh60 {
    private static final pd60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private td60 zze;
    private bh60 zzf = bh60.c;

    static {
        pd60 pd60Var = new pd60();
        zza = pd60Var;
        rh60.m(pd60.class, pd60Var);
    }

    public static od60 A() {
        return (od60) zza.f();
    }

    public static pd60 B(bh60 bh60Var, jh60 jh60Var) {
        return (pd60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static qi60 E() {
        return zza.i();
    }

    public static /* synthetic */ void G(pd60 pd60Var, td60 td60Var) {
        pd60Var.zze = td60Var;
        pd60Var.zzc |= 1;
    }

    public final td60 C() {
        td60 td60Var = this.zze;
        return td60Var == null ? td60.B() : td60Var;
    }

    public final bh60 D() {
        return this.zzf;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new pd60();
        }
        if (iOrdinal == 4) {
            return new od60(zza);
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
        synchronized (pd60.class) {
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
