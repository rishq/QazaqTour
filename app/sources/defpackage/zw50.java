package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zw50 extends dr60 {
    private static final zw50 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        zw50 zw50Var = new zw50();
        zzc = zw50Var;
        dr60.f(zw50.class, zw50Var);
    }

    public static zw50 n() {
        return zzc;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (ew50.a[i - 1]) {
            case 1:
                return new zw50();
            case 2:
                return new xw50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", yw50.zzb(), "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (zw50.class) {
                    try {
                        r160Var = zzd;
                        if (r160Var == null) {
                            r160Var = new r160((byte) 8);
                            zzd = r160Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return r160Var;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    public final yw50 m() {
        yw50 yw50VarZza = yw50.zza(this.zzf);
        return yw50VarZza == null ? yw50.UNKNOWN_COMPARISON_TYPE : yw50VarZza;
    }

    public final String o() {
        return this.zzh;
    }

    public final String p() {
        return this.zzj;
    }

    public final String q() {
        return this.zzi;
    }

    public final boolean r() {
        return this.zzg;
    }

    public final boolean s() {
        return (this.zze & 1) != 0;
    }

    public final boolean t() {
        return (this.zze & 4) != 0;
    }

    public final boolean u() {
        return (this.zze & 2) != 0;
    }

    public final boolean v() {
        return (this.zze & 16) != 0;
    }

    public final boolean w() {
        return (this.zze & 8) != 0;
    }
}
