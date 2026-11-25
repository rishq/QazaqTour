package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n760 extends dr60 {
    private static final n760 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private int zzf;
    private ks60 zzg = ju60.f;
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    static {
        n760 n760Var = new n760();
        zzc = n760Var;
        dr60.f(n760.class, n760Var);
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (r860.a[i - 1]) {
            case 1:
                return new n760();
            case 2:
                return new xw50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", m760.zzb(), "zzg", n760.class, "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (n760.class) {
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

    public final double m() {
        return this.zzk;
    }

    public final m760 n() {
        m760 m760VarZza = m760.zza(this.zzf);
        return m760VarZza == null ? m760.UNKNOWN : m760VarZza;
    }

    public final String o() {
        return this.zzh;
    }

    public final String p() {
        return this.zzi;
    }

    public final List q() {
        return this.zzg;
    }

    public final boolean r() {
        return this.zzj;
    }

    public final boolean s() {
        return (this.zze & 8) != 0;
    }

    public final boolean t() {
        return (this.zze & 16) != 0;
    }

    public final boolean u() {
        return (this.zze & 4) != 0;
    }
}
