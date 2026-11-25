package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p840 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    private static final p840 zzc;
    private static volatile qi60 zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        p840 p840Var = new p840();
        zzc = p840Var;
        rh60.m(p840.class, p840Var);
    }

    public static m840 B() {
        return (m840) zzc.f();
    }

    public final void A(o840 o840Var) {
        this.zzf = o840Var.zza();
        this.zze |= 1;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", o840.zze(), "zzg", n840.zze()});
        }
        if (iOrdinal == 3) {
            return new p840();
        }
        if (iOrdinal == 4) {
            return new m840(zzc);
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
        synchronized (p840.class) {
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

    public final void z(n840 n840Var) {
        this.zzg = n840Var.zza();
        this.zze |= 2;
    }
}
