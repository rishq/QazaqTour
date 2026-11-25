package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q940 extends rh60 {
    public static final int zza = 1;
    private static final q940 zzb;
    private static volatile qi60 zzc;
    private zh60 zzd = ti60.f;

    static {
        q940 q940Var = new q940();
        zzb = q940Var;
        rh60.m(q940.class, q940Var);
    }

    public static k940 A() {
        return (k940) zzb.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", j940.class});
        }
        if (iOrdinal == 3) {
            return new q940();
        }
        if (iOrdinal == 4) {
            return new k940(zzb);
        }
        if (iOrdinal == 5) {
            return zzb;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzc;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (q940.class) {
            try {
                ph60Var = zzc;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzc = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final void z(j940 j940Var) {
        zh60 zh60VarG = this.zzd;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            this.zzd = zh60VarG;
        }
        zh60VarG.add(j940Var);
    }
}
