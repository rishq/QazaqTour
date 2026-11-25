package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sw50 extends dr60 {
    private static final sw50 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private int zzf;
    private ks60 zzg;
    private ks60 zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        sw50 sw50Var = new sw50();
        zzc = sw50Var;
        dr60.f(sw50.class, sw50Var);
    }

    public sw50() {
        ju60 ju60Var = ju60.f;
        this.zzg = ju60Var;
        this.zzh = ju60Var;
    }

    public static void o(sw50 sw50Var, int i, uw50 uw50Var) {
        ks60 ks60VarA = sw50Var.zzh;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            sw50Var.zzh = ks60VarA;
        }
        ks60VarA.set(i, uw50Var);
    }

    public static void p(sw50 sw50Var, int i, bx50 bx50Var) {
        ks60 ks60VarA = sw50Var.zzg;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            sw50Var.zzg = ks60VarA;
        }
        ks60VarA.set(i, bx50Var);
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (ew50.a[i - 1]) {
            case 1:
                return new sw50();
            case 2:
                return new rw50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", bx50.class, "zzh", uw50.class, "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (sw50.class) {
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
        return this.zzf;
    }

    public final uw50 n(int i) {
        return (uw50) this.zzh.get(i);
    }

    public final int q() {
        return this.zzh.size();
    }

    public final bx50 r(int i) {
        return (bx50) this.zzg.get(i);
    }

    public final int s() {
        return this.zzg.size();
    }

    public final List t() {
        return this.zzh;
    }

    public final List u() {
        return this.zzg;
    }

    public final boolean v() {
        return (this.zze & 1) != 0;
    }
}
