package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w240 extends rh60 {
    private static final w240 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private zh60 zzd = ti60.f;
    private bh60 zze = bh60.c;
    private int zzf = 1;
    private int zzg = 1;

    static {
        w240 w240Var = new w240();
        zza = w240Var;
        rh60.m(w240.class, w240Var);
    }

    public static void A(w240 w240Var, xg60 xg60Var) {
        zh60 zh60VarG = w240Var.zzd;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            w240Var.zzd = zh60VarG;
        }
        zh60VarG.add(xg60Var);
    }

    public static /* synthetic */ void B(w240 w240Var, xg60 xg60Var) {
        w240Var.zzc |= 1;
        w240Var.zze = xg60Var;
    }

    public static /* synthetic */ void C(w240 w240Var, int i) {
        w240Var.zzg = i - 1;
        w240Var.zzc |= 4;
    }

    public static /* synthetic */ void D(w240 w240Var) {
        w240Var.zzf = 4;
        w240Var.zzc |= 2;
    }

    public static v240 z() {
        return (v240) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zzc", "zzd", "zze", "zzf", n140.k, "zzg", n140.i});
        }
        if (iOrdinal == 3) {
            return new w240();
        }
        if (iOrdinal == 4) {
            return new v240(zza);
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
        synchronized (w240.class) {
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
