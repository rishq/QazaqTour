package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rf60 extends rh60 {
    public static final /* synthetic */ int zza = 0;
    private static final rf60 zzb;
    private static volatile qi60 zzc;
    private String zzd = "";
    private zh60 zze = ti60.f;

    static {
        rf60 rf60Var = new rf60();
        zzb = rf60Var;
        rh60.m(rf60.class, rf60Var);
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzd", "zze", xe60.class});
        }
        if (iOrdinal == 3) {
            return new rf60();
        }
        if (iOrdinal == 4) {
            return new la40(zzb);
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
        synchronized (rf60.class) {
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
}
