package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vv50 extends rh60 {
    private static final vv50 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private wh60 zzd = sh60.f;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        vv50 vv50Var = new vv50();
        zza = vv50Var;
        rh60.m(vv50.class, vv50Var);
    }

    public static /* synthetic */ void A(vv50 vv50Var, String str) {
        str.getClass();
        vv50Var.zzc |= 1;
        vv50Var.zze = str;
    }

    public static void B(vv50 vv50Var) {
        zh60 zh60Var = vv50Var.zzd;
        boolean z = ((sg60) zh60Var).b;
        zh60 zh60Var2 = zh60Var;
        if (!z) {
            int size = zh60Var.size();
            sh60 sh60VarG = ((sh60) zh60Var).g(size + size);
            vv50Var.zzd = sh60VarG;
            zh60Var2 = sh60VarG;
        }
        ((sh60) zh60Var2).n(2);
    }

    public static uv50 z() {
        return (uv50) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zzc", "zzd", n140.u, "zze", "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new vv50();
        }
        if (iOrdinal == 4) {
            return new uv50(zza);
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
        synchronized (vv50.class) {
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
