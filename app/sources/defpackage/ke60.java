package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ke60 extends rh60 {
    private static final ke60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private re60 zze;
    private bh60 zzf = bh60.c;

    static {
        ke60 ke60Var = new ke60();
        zza = ke60Var;
        rh60.m(ke60.class, ke60Var);
    }

    public static je60 A() {
        return (je60) zza.f();
    }

    public static ke60 B() {
        return zza;
    }

    public static ke60 C(bh60 bh60Var, jh60 jh60Var) {
        return (ke60) rh60.q(zza, bh60Var, jh60Var);
    }

    public static qi60 F() {
        return zza.i();
    }

    public static /* synthetic */ void H(ke60 ke60Var, re60 re60Var) {
        ke60Var.zze = re60Var;
        ke60Var.zzc |= 1;
    }

    public final re60 D() {
        re60 re60Var = this.zze;
        return re60Var == null ? re60.C() : re60Var;
    }

    public final bh60 E() {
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
            return new ke60();
        }
        if (iOrdinal == 4) {
            return new je60(zza);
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
        synchronized (ke60.class) {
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
