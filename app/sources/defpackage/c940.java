package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c940 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final c940 zzd;
    private static volatile qi60 zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        c940 c940Var = new c940();
        zzd = c940Var;
        rh60.m(c940.class, c940Var);
    }

    public static b940 C() {
        return (b940) zzd.f();
    }

    public final void A(int i) {
        this.zzf |= 4;
        this.zzi = i;
    }

    public final void B(int i) {
        this.zzf |= 2;
        this.zzh = i;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new c940();
        }
        if (iOrdinal == 4) {
            return new b940(zzd);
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
        synchronized (c940.class) {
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

    public final void z(int i) {
        this.zzf |= 1;
        this.zzg = i;
    }
}
