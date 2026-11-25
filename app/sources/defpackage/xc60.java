package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xc60 extends rh60 {
    private static final xc60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private bh60 zze = bh60.c;
    private dd60 zzf;

    static {
        xc60 xc60Var = new xc60();
        zza = xc60Var;
        rh60.m(xc60.class, xc60Var);
    }

    public static wc60 A() {
        return (wc60) zza.f();
    }

    public static xc60 B(bh60 bh60Var, jh60 jh60Var) {
        return (xc60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static qi60 E() {
        return zza.i();
    }

    public static /* synthetic */ void G(xc60 xc60Var, dd60 dd60Var) {
        xc60Var.zzf = dd60Var;
        xc60Var.zzc |= 1;
    }

    public final dd60 C() {
        dd60 dd60Var = this.zzf;
        return dd60Var == null ? dd60.B() : dd60Var;
    }

    public final bh60 D() {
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
            return new ui60(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new xc60();
        }
        if (iOrdinal == 4) {
            return new wc60(zza);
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
        synchronized (xc60.class) {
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
