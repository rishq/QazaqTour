package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ij60 extends rh60 {
    private static final ij60 zza;
    private static volatile qi60 zzb;
    private zh60 zzc = ti60.f;

    static {
        ij60 ij60Var = new ij60();
        zza = ij60Var;
        rh60.m(ij60.class, ij60Var);
    }

    public static void A(ij60 ij60Var, gj60 gj60Var) {
        zh60 zh60VarG = ij60Var.zzc;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            ij60Var.zzc = zh60VarG;
        }
        zh60VarG.add(gj60Var);
    }

    public static hj60 z() {
        return (hj60) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", gj60.class});
        }
        if (iOrdinal == 3) {
            return new ij60();
        }
        if (iOrdinal == 4) {
            return new hj60(zza);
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
        synchronized (ij60.class) {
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
