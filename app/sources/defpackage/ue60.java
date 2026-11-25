package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ue60 extends rh60 {
    private static final ue60 zza;
    private static volatile qi60 zzb;
    private String zzc = "";
    private bh60 zzd = bh60.c;
    private int zze;

    static {
        ue60 ue60Var = new ue60();
        zza = ue60Var;
        rh60.m(ue60.class, ue60Var);
    }

    public static ue60 B() {
        return zza;
    }

    public static /* synthetic */ void F(ue60 ue60Var, String str) {
        str.getClass();
        ue60Var.zzc = str;
    }

    public static /* synthetic */ void G(ue60 ue60Var, bh60 bh60Var) {
        bh60Var.getClass();
        ue60Var.zzd = bh60Var;
    }

    public static se60 z() {
        return (se60) zza.f();
    }

    public final te60 A() {
        te60 te60Var;
        int i = this.zze;
        if (i == 0) {
            te60Var = te60.UNKNOWN_KEYMATERIAL;
        } else if (i == 1) {
            te60Var = te60.SYMMETRIC;
        } else if (i == 2) {
            te60Var = te60.ASYMMETRIC_PRIVATE;
        } else if (i != 3) {
            te60Var = i != 4 ? null : te60.REMOTE;
        } else {
            te60Var = te60.ASYMMETRIC_PUBLIC;
        }
        return te60Var == null ? te60.UNRECOGNIZED : te60Var;
    }

    public final bh60 C() {
        return this.zzd;
    }

    public final String D() {
        return this.zzc;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new ue60();
        }
        if (iOrdinal == 4) {
            return new se60(zza);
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
        synchronized (ue60.class) {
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
