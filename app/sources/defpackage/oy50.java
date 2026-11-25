package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oy50 extends dr60 {
    private static final oy50 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private long zzf;
    private String zzg = "";
    private int zzh;
    private ks60 zzi;
    private ks60 zzj;
    private ks60 zzk;
    private String zzl;
    private boolean zzm;
    private ks60 zzn;
    private ks60 zzo;
    private String zzp;
    private String zzq;
    private jy50 zzr;
    private qy50 zzs;
    private ty50 zzt;
    private ry50 zzu;
    private py50 zzv;

    static {
        oy50 oy50Var = new oy50();
        zzc = oy50Var;
        dr60.f(oy50.class, oy50Var);
    }

    public oy50() {
        ju60 ju60Var = ju60.f;
        this.zzi = ju60Var;
        this.zzj = ju60Var;
        this.zzk = ju60Var;
        this.zzl = "";
        this.zzn = ju60Var;
        this.zzo = ju60Var;
        this.zzp = "";
        this.zzq = "";
    }

    public static void o(oy50 oy50Var) {
        oy50Var.zzk = ju60.f;
    }

    public static void p(oy50 oy50Var, int i, my50 my50Var) {
        ks60 ks60VarA = oy50Var.zzj;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            oy50Var.zzj = ks60VarA;
        }
        ks60VarA.set(i, my50Var);
    }

    public static ny50 t() {
        return (ny50) zzc.h();
    }

    public static oy50 u() {
        return zzc;
    }

    public final ks60 A() {
        return this.zzn;
    }

    public final ks60 B() {
        return this.zzi;
    }

    public final boolean C() {
        return (this.zze & 128) != 0;
    }

    public final boolean D() {
        return (this.zze & 2) != 0;
    }

    public final boolean E() {
        return (this.zze & 512) != 0;
    }

    public final boolean F() {
        return (this.zze & 1) != 0;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (rz50.a[i - 1]) {
            case 1:
                return new oy50();
            case 2:
                return new ny50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", sy50.class, "zzj", my50.class, "zzk", sw50.class, "zzl", "zzm", "zzn", l760.class, "zzo", ky50.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (oy50.class) {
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
        return this.zzn.size();
    }

    public final my50 n(int i) {
        return (my50) this.zzj.get(i);
    }

    public final int q() {
        return this.zzj.size();
    }

    public final long r() {
        return this.zzf;
    }

    public final jy50 s() {
        jy50 jy50Var = this.zzr;
        return jy50Var == null ? jy50.m() : jy50Var;
    }

    public final ty50 v() {
        ty50 ty50Var = this.zzt;
        return ty50Var == null ? ty50.n() : ty50Var;
    }

    public final String w() {
        return this.zzg;
    }

    public final String x() {
        return this.zzp;
    }

    public final List y() {
        return this.zzk;
    }

    public final ks60 z() {
        return this.zzo;
    }
}
