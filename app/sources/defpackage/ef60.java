package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ef60 extends rh60 {
    private static final ef60 zza;
    private static volatile qi60 zzb;
    private String zzc = "";
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ef60 ef60Var = new ef60();
        zza = ef60Var;
        rh60.m(ef60.class, ef60Var);
    }

    public static /* synthetic */ void C(ef60 ef60Var, String str) {
        str.getClass();
        ef60Var.zzc = str;
    }

    public static void D(ef60 ef60Var, int i) {
        if (i != 1) {
            ef60Var.zzd = i - 2;
        } else {
            k530.l("Can't get the number of an unknown enum value.");
        }
    }

    public static df60 z() {
        return (df60) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new ef60();
        }
        if (iOrdinal == 4) {
            return new df60(zza);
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
        synchronized (ef60.class) {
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
