package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p940 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final p940 zzd;
    private static volatile qi60 zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    static {
        p940 p940Var = new p940();
        zzd = p940Var;
        rh60.m(p940.class, p940Var);
    }

    public static o940 C() {
        return (o940) zzd.f();
    }

    public final void A(boolean z) {
        this.zzf |= 2;
        this.zzh = z;
    }

    public final void B(int i) {
        this.zzf |= 4;
        this.zzi = i;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new p940();
        }
        if (iOrdinal == 4) {
            return new o940(zzd);
        }
        if (iOrdinal == 5) {
            return zzd;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zze;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (p940.class) {
            try {
                ph60Var = zze;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zze = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final void z(boolean z) {
        this.zzf |= 1;
        this.zzg = z;
    }
}
