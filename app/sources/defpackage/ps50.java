package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ps50 extends rh60 {
    private static final ps50 zza;
    private static volatile qi60 zzb;
    private zh60 zzc = ti60.f;

    static {
        ps50 ps50Var = new ps50();
        zza = ps50Var;
        rh60.m(ps50.class, ps50Var);
    }

    public static ms50 A() {
        return (ms50) zza.f();
    }

    public static void B(ps50 ps50Var, os50 os50Var) {
        zh60 zh60VarG = ps50Var.zzc;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            ps50Var.zzc = zh60VarG;
        }
        zh60VarG.add(os50Var);
    }

    public static void C(ps50 ps50Var) {
        ps50Var.zzc = ti60.f;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", os50.class});
        }
        if (iOrdinal == 3) {
            return new ps50();
        }
        if (iOrdinal == 4) {
            return new ms50(zza);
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
        synchronized (ps50.class) {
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
        return this.zzc.size();
    }
}
