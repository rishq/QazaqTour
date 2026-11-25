package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ce60 extends rh60 {
    private static final ce60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private bh60 zzd = bh60.c;

    static {
        ce60 ce60Var = new ce60();
        zza = ce60Var;
        rh60.m(ce60.class, ce60Var);
    }

    public static be60 A() {
        return (be60) zza.f();
    }

    public static ce60 B(bh60 bh60Var, jh60 jh60Var) {
        return (ce60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static qi60 D() {
        return zza.i();
    }

    public final bh60 C() {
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
            return new ui60(zza, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new ce60();
        }
        if (iOrdinal == 4) {
            return new be60(zza);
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
        synchronized (ce60.class) {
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
        return this.zzc;
    }
}
