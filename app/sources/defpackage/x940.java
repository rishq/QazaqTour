package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x940 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final x940 zzc;
    private static volatile qi60 zzd;
    private int zze;
    private boolean zzf;
    private int zzg;

    static {
        x940 x940Var = new x940();
        zzc = x940Var;
        rh60.m(x940.class, x940Var);
    }

    public static w940 B() {
        return (w940) zzc.f();
    }

    public final void A(int i) {
        this.zze |= 2;
        this.zzg = i;
    }

    public final boolean C() {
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
            return new ui60(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new x940();
        }
        if (iOrdinal == 4) {
            return new w940(zzc);
        }
        if (iOrdinal == 5) {
            return zzc;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzd;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (x940.class) {
            try {
                ph60Var = zzd;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzd = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final void z(boolean z) {
        this.zze |= 1;
        this.zzf = z;
    }
}
