package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j940 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    private static final j940 zzd;
    private static volatile qi60 zze;
    private int zzf;
    private int zzg;
    private n940 zzh;
    private p940 zzi;

    static {
        j940 j940Var = new j940();
        zzd = j940Var;
        rh60.m(j940.class, j940Var);
    }

    public static i940 C() {
        return (i940) zzd.f();
    }

    public final void A(n940 n940Var) {
        n940Var.getClass();
        this.zzh = n940Var;
        this.zzf |= 2;
    }

    public final void B(p940 p940Var) {
        this.zzi = p940Var;
        this.zzf |= 4;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzd, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", l940.zze(), "zzh", "zzi"});
        }
        if (iOrdinal == 3) {
            return new j940();
        }
        if (iOrdinal == 4) {
            return new i940(zzd);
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
        synchronized (j940.class) {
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

    public final void z(l940 l940Var) {
        this.zzg = l940Var.zza();
        this.zzf |= 1;
    }
}
