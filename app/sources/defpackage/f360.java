package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f360 extends dr60 {
    private static final f360 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private ks60 zzk = ju60.f;

    static {
        f360 f360Var = new f360();
        zzc = f360Var;
        dr60.f(f360.class, f360Var);
    }

    public static e360 A() {
        return (e360) zzc.h();
    }

    public static /* synthetic */ void n(f360 f360Var, double d) {
        f360Var.zze |= 16;
        f360Var.zzj = d;
    }

    public static /* synthetic */ void o(f360 f360Var, long j) {
        f360Var.zze |= 4;
        f360Var.zzh = j;
    }

    public static /* synthetic */ void p(f360 f360Var, String str) {
        str.getClass();
        f360Var.zze |= 1;
        f360Var.zzf = str;
    }

    public static void q(f360 f360Var, ArrayList arrayList) {
        ks60 ks60VarA = f360Var.zzk;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            f360Var.zzk = ks60VarA;
        }
        cr60.c(ks60VarA, arrayList);
    }

    public static void r(f360 f360Var, f360 f360Var2) {
        ks60 ks60VarA = f360Var.zzk;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            f360Var.zzk = ks60VarA;
        }
        ks60VarA.add(f360Var2);
    }

    public static /* synthetic */ void s(f360 f360Var) {
        f360Var.zze &= -17;
        f360Var.zzj = 0.0d;
    }

    public static /* synthetic */ void u(f360 f360Var) {
        f360Var.zze &= -5;
        f360Var.zzh = 0L;
    }

    public static /* synthetic */ void v(f360 f360Var, String str) {
        str.getClass();
        f360Var.zze |= 2;
        f360Var.zzg = str;
    }

    public static void x(f360 f360Var) {
        f360Var.zzk = ju60.f;
    }

    public static /* synthetic */ void z(f360 f360Var) {
        f360Var.zze &= -3;
        f360Var.zzg = zzc.zzg;
    }

    public final String B() {
        return this.zzf;
    }

    public final String C() {
        return this.zzg;
    }

    public final List D() {
        return this.zzk;
    }

    public final boolean E() {
        return (this.zze & 16) != 0;
    }

    public final boolean F() {
        return (this.zze & 8) != 0;
    }

    public final boolean G() {
        return (this.zze & 4) != 0;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    public final boolean I() {
        return (this.zze & 2) != 0;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new f360();
            case 2:
                return new e360(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", f360.class});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (f360.class) {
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
        return this.zzj;
    }

    public final float t() {
        return this.zzi;
    }

    public final int w() {
        return this.zzk.size();
    }

    public final long y() {
        return this.zzh;
    }
}
