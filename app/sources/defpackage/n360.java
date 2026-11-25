package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n360 extends dr60 {
    private static final n360 zzc;
    private static volatile eu60 zzd;
    private pr60 zze;
    private pr60 zzf;
    private ks60 zzg;
    private ks60 zzh;

    static {
        n360 n360Var = new n360();
        zzc = n360Var;
        dr60.f(n360.class, n360Var);
    }

    public n360() {
        vs60 vs60Var = vs60.f;
        this.zze = vs60Var;
        this.zzf = vs60Var;
        ju60 ju60Var = ju60.f;
        this.zzg = ju60Var;
        this.zzh = ju60Var;
    }

    public static void n(n360 n360Var) {
        n360Var.zzg = ju60.f;
    }

    public static void o(n360 n360Var, ArrayList arrayList) {
        ks60 ks60VarA = n360Var.zzg;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            n360Var.zzg = ks60VarA;
        }
        cr60.c(ks60VarA, arrayList);
    }

    public static void q(n360 n360Var) {
        n360Var.zzf = vs60.f;
    }

    public static void r(n360 n360Var, List list) {
        List list2 = n360Var.zzf;
        boolean z = ((co60) list2).b;
        List list3 = list2;
        if (!z) {
            vs60 vs60VarA = ((vs60) list2).a(list2.size() << 1);
            n360Var.zzf = vs60VarA;
            list3 = vs60VarA;
        }
        cr60.c(list3, list);
    }

    public static void t(n360 n360Var) {
        n360Var.zzh = ju60.f;
    }

    public static void u(n360 n360Var, Iterable iterable) {
        ks60 ks60VarA = n360Var.zzh;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            n360Var.zzh = ks60VarA;
        }
        cr60.c(ks60VarA, iterable);
    }

    public static void w(n360 n360Var) {
        n360Var.zze = vs60.f;
    }

    public static void x(n360 n360Var, Iterable iterable) {
        List list = n360Var.zze;
        boolean z = ((co60) list).b;
        List list2 = list;
        if (!z) {
            vs60 vs60VarA = ((vs60) list).a(list.size() << 1);
            n360Var.zze = vs60VarA;
            list2 = vs60VarA;
        }
        cr60.c(list2, iterable);
    }

    public static m360 y() {
        return (m360) zzc.h();
    }

    public static n360 z() {
        return zzc;
    }

    public final ks60 A() {
        return this.zzg;
    }

    public final List B() {
        return this.zzf;
    }

    public final ks60 C() {
        return this.zzh;
    }

    public final List D() {
        return this.zze;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new n360();
            case 2:
                return new m360(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", a360.class, "zzh", p360.class});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (n360.class) {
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
        return this.zzg.size();
    }

    public final int p() {
        return this.zzf.size();
    }

    public final int s() {
        return this.zzh.size();
    }

    public final int v() {
        return this.zze.size();
    }
}
