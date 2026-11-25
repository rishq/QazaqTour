package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ff60 extends rh60 {
    private static final ff60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private zh60 zzd = ti60.f;

    static {
        ff60 ff60Var = new ff60();
        zza = ff60Var;
        rh60.m(ff60.class, ff60Var);
    }

    public static void A(ff60 ff60Var, ef60 ef60Var) {
        zh60 zh60VarG = ff60Var.zzd;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            ff60Var.zzd = zh60VarG;
        }
        zh60VarG.add(ef60Var);
    }

    public static cf60 z() {
        return (cf60) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzc", "zzd", ef60.class});
        }
        if (iOrdinal == 3) {
            return new ff60();
        }
        if (iOrdinal == 4) {
            return new cf60(zza);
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
        synchronized (ff60.class) {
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
