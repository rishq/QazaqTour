package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xv50 extends rh60 {
    private static final xv50 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private vv50 zzg;

    static {
        xv50 xv50Var = new xv50();
        zza = xv50Var;
        rh60.m(xv50.class, xv50Var);
    }

    public static /* synthetic */ void A(xv50 xv50Var, String str) {
        str.getClass();
        xv50Var.zzc |= 2;
        xv50Var.zze = str;
    }

    public static /* synthetic */ void B(xv50 xv50Var, vv50 vv50Var) {
        xv50Var.zzg = vv50Var;
        xv50Var.zzc |= 8;
    }

    public static /* synthetic */ void C(xv50 xv50Var) {
        xv50Var.zzd = 1;
        xv50Var.zzc = 1 | xv50Var.zzc;
    }

    public static wv50 z() {
        return (wv50) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zzc", "zzd", n140.v, "zze", "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new xv50();
        }
        if (iOrdinal == 4) {
            return new wv50(zza);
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
        synchronized (xv50.class) {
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
