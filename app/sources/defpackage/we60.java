package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class we60 extends rh60 {
    private static final we60 zza;
    private static volatile qi60 zzb;
    private String zzc = "";
    private bh60 zzd = bh60.c;
    private int zze;

    static {
        we60 we60Var = new we60();
        zza = we60Var;
        rh60.m(we60.class, we60Var);
    }

    public static we60 A() {
        return zza;
    }

    public static we60 B(byte[] bArr, jh60 jh60Var) {
        return (we60) rh60.r(zza, bArr, jh60Var);
    }

    public static /* synthetic */ void G(we60 we60Var, String str) {
        str.getClass();
        we60Var.zzc = str;
    }

    public static /* synthetic */ void H(we60 we60Var, bh60 bh60Var) {
        bh60Var.getClass();
        we60Var.zzd = bh60Var;
    }

    public static ve60 z() {
        return (ve60) zza.f();
    }

    public final qf60 C() {
        qf60 qf60VarZzb = qf60.zzb(this.zze);
        return qf60VarZzb == null ? qf60.UNRECOGNIZED : qf60VarZzb;
    }

    public final bh60 D() {
        return this.zzd;
    }

    public final String E() {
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
            return new we60();
        }
        if (iOrdinal == 4) {
            return new ve60(zza);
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
        synchronized (we60.class) {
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
