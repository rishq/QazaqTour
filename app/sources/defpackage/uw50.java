package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uw50 extends dr60 {
    private static final uw50 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private ks60 zzh = ju60.f;
    private boolean zzi;
    private zw50 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        uw50 uw50Var = new uw50();
        zzc = uw50Var;
        dr60.f(uw50.class, uw50Var);
    }

    public static void o(uw50 uw50Var, int i, ww50 ww50Var) {
        ks60 ks60VarA = uw50Var.zzh;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            uw50Var.zzh = ks60VarA;
        }
        ks60VarA.set(i, ww50Var);
    }

    public static /* synthetic */ void p(uw50 uw50Var, String str) {
        uw50Var.zze |= 2;
        uw50Var.zzg = str;
    }

    public static tw50 r() {
        return (tw50) zzc.h();
    }

    public final boolean A() {
        return (this.zze & 64) != 0;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (ew50.a[i - 1]) {
            case 1:
                return new uw50();
            case 2:
                return new tw50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", ww50.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (uw50.class) {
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
        return this.zzh.size();
    }

    public final ww50 n(int i) {
        return (ww50) this.zzh.get(i);
    }

    public final int q() {
        return this.zzf;
    }

    public final zw50 s() {
        zw50 zw50Var = this.zzj;
        return zw50Var == null ? zw50.n() : zw50Var;
    }

    public final String t() {
        return this.zzg;
    }

    public final ks60 u() {
        return this.zzh;
    }

    public final boolean v() {
        return this.zzk;
    }

    public final boolean w() {
        return this.zzl;
    }

    public final boolean x() {
        return this.zzm;
    }

    public final boolean y() {
        return (this.zze & 8) != 0;
    }

    public final boolean z() {
        return (this.zze & 1) != 0;
    }
}
