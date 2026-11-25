package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class me60 extends rh60 {
    private static final me60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private re60 zzd;
    private int zze;
    private int zzf;

    static {
        me60 me60Var = new me60();
        zza = me60Var;
        rh60.m(me60.class, me60Var);
    }

    public static le60 B() {
        return (le60) zza.f();
    }

    public static me60 C() {
        return zza;
    }

    public static me60 D(bh60 bh60Var, jh60 jh60Var) {
        return (me60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static /* synthetic */ void G(me60 me60Var, re60 re60Var) {
        me60Var.zzd = re60Var;
        me60Var.zzc |= 1;
    }

    public final int A() {
        return this.zzf;
    }

    public final re60 E() {
        re60 re60Var = this.zzd;
        return re60Var == null ? re60.C() : re60Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new me60();
        }
        if (iOrdinal == 4) {
            return new le60(zza);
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
        synchronized (me60.class) {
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
        return this.zze;
    }
}
