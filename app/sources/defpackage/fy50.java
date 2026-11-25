package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fy50 extends dr60 {
    private static final fy50 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        fy50 fy50Var = new fy50();
        zzc = fy50Var;
        dr60.f(fy50.class, fy50Var);
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (rz50.a[i - 1]) {
            case 1:
                return new fy50();
            case 2:
                return new xw50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", hy50.zzb(), "zzg", hy50.zzb()});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (fy50.class) {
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

    public final hy50 m() {
        hy50 hy50VarZza = hy50.zza(this.zzg);
        return hy50VarZza == null ? hy50.CONSENT_TYPE_UNSPECIFIED : hy50VarZza;
    }

    public final hy50 n() {
        hy50 hy50VarZza = hy50.zza(this.zzf);
        return hy50VarZza == null ? hy50.CONSENT_TYPE_UNSPECIFIED : hy50VarZza;
    }
}
