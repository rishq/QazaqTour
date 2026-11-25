package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jd60 extends rh60 {
    private static final jd60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private nd60 zze;
    private bh60 zzf = bh60.c;

    static {
        jd60 jd60Var = new jd60();
        zza = jd60Var;
        rh60.m(jd60.class, jd60Var);
    }

    public static id60 A() {
        return (id60) zza.f();
    }

    public static jd60 B() {
        return zza;
    }

    public static /* synthetic */ void F(jd60 jd60Var, nd60 nd60Var) {
        jd60Var.zze = nd60Var;
        jd60Var.zzc |= 1;
    }

    public final nd60 C() {
        nd60 nd60Var = this.zze;
        return nd60Var == null ? nd60.B() : nd60Var;
    }

    public final bh60 D() {
        return this.zzf;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new jd60();
        }
        if (iOrdinal == 4) {
            return new id60(zza);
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
        synchronized (jd60.class) {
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
        return this.zzd;
    }
}
