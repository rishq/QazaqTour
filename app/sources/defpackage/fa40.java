package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fa40 extends rh60 {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final fa40 zzi;
    private static volatile qi60 zzj;
    private int zzk;
    private a940 zzm;
    private int zzn;
    private c940 zzo;
    private int zzp;
    private String zzl = "";
    private int zzu = 1000;
    private int zzv = 1000;
    private int zzw = 1000;

    static {
        fa40 fa40Var = new fa40();
        zzi = fa40Var;
        rh60.m(fa40.class, fa40Var);
    }

    public static fa40 B() {
        return zzi;
    }

    public final void A(c940 c940Var) {
        this.zzo = c940Var;
        this.zzk |= 8;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzi, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007", new Object[]{"zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", ia40.zze(), "zzv", ia40.zze(), "zzw", ia40.zze()});
        }
        if (iOrdinal == 3) {
            return new fa40();
        }
        if (iOrdinal == 4) {
            return new ea40(zzi);
        }
        if (iOrdinal == 5) {
            return zzi;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzj;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (fa40.class) {
            try {
                ph60Var = zzj;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzj = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final void z(String str) {
        this.zzk |= 1;
        this.zzl = str;
    }
}
