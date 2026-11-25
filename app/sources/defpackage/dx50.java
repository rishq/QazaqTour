package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dx50 extends dr60 {
    private static final dx50 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private ks60 zzi = ju60.f;

    static {
        dx50 dx50Var = new dx50();
        zzc = dx50Var;
        dr60.f(dx50.class, dx50Var);
    }

    public static dx50 o() {
        return zzc;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (ew50.a[i - 1]) {
            case 1:
                return new dx50();
            case 2:
                return new xw50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", cx50.zzb(), "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (dx50.class) {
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

    public final int m() {
        return this.zzi.size();
    }

    public final cx50 n() {
        cx50 cx50VarZza = cx50.zza(this.zzf);
        return cx50VarZza == null ? cx50.UNKNOWN_MATCH_TYPE : cx50VarZza;
    }

    public final String p() {
        return this.zzg;
    }

    public final List q() {
        return this.zzi;
    }

    public final boolean r() {
        return this.zzh;
    }

    public final boolean s() {
        return (this.zze & 4) != 0;
    }

    public final boolean t() {
        return (this.zze & 2) != 0;
    }

    public final boolean u() {
        return (this.zze & 1) != 0;
    }
}
