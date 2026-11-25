package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pf60 extends rh60 {
    private static final pf60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private String zzd = "";
    private we60 zze;

    static {
        pf60 pf60Var = new pf60();
        zza = pf60Var;
        rh60.m(pf60.class, pf60Var);
    }

    public static of60 A() {
        return (of60) zza.f();
    }

    public static pf60 B() {
        return zza;
    }

    public static pf60 C(bh60 bh60Var, jh60 jh60Var) {
        return (pf60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static /* synthetic */ void E(pf60 pf60Var, we60 we60Var) {
        we60Var.getClass();
        pf60Var.zze = we60Var;
        pf60Var.zzc |= 1;
    }

    public static /* synthetic */ void F(pf60 pf60Var, String str) {
        str.getClass();
        pf60Var.zzd = str;
    }

    public final String D() {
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
            return new ui60(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new pf60();
        }
        if (iOrdinal == 4) {
            return new of60(zza);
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
        synchronized (pf60.class) {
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

    public final we60 z() {
        we60 we60Var = this.zze;
        return we60Var == null ? we60.A() : we60Var;
    }
}
