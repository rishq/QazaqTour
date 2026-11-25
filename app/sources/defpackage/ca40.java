package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ca40 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    private static final ca40 zzf;
    private static volatile qi60 zzg;
    private int zzh;
    private String zzi = "";
    private zh60 zzj = ti60.f;
    private int zzk = 1000;
    private int zzl = 1000;
    private int zzm = 1000;

    static {
        ca40 ca40Var = new ca40();
        zzf = ca40Var;
        rh60.m(ca40.class, ca40Var);
    }

    public static ca40 A() {
        return zzf;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzf, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001\u0004᠌\u0002\u0005᠌\u0003", new Object[]{"zzh", "zzi", "zzj", z940.class, "zzk", ia40.zze(), "zzl", ia40.zze(), "zzm", ia40.zze()});
        }
        if (iOrdinal == 3) {
            return new ca40();
        }
        if (iOrdinal == 4) {
            return new ba40(zzf);
        }
        if (iOrdinal == 5) {
            return zzf;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzg;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (ca40.class) {
            try {
                ph60Var = zzg;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzg = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final void z(String str) {
        str.getClass();
        this.zzh |= 1;
        this.zzi = str;
    }
}
