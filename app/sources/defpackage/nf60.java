package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nf60 extends rh60 {
    private static final nf60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private pf60 zze;

    static {
        nf60 nf60Var = new nf60();
        zza = nf60Var;
        rh60.m(nf60.class, nf60Var);
    }

    public static mf60 A() {
        return (mf60) zza.f();
    }

    public static nf60 B(bh60 bh60Var, jh60 jh60Var) {
        return (nf60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static qi60 D() {
        return zza.i();
    }

    public static /* synthetic */ void E(nf60 nf60Var, pf60 pf60Var) {
        nf60Var.zze = pf60Var;
        nf60Var.zzc |= 1;
    }

    public final pf60 C() {
        pf60 pf60Var = this.zze;
        return pf60Var == null ? pf60.B() : pf60Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new nf60();
        }
        if (iOrdinal == 4) {
            return new mf60(zza);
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
        synchronized (nf60.class) {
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
