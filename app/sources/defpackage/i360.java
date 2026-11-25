package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i360 extends dr60 {
    private static final i360 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private ks60 zzf = ju60.f;
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    static {
        i360 i360Var = new i360();
        zzc = i360Var;
        dr60.f(i360.class, i360Var);
    }

    public static h360 n(i360 i360Var) {
        cr60 cr60VarH = zzc.h();
        cr60VarH.a(i360Var);
        return (h360) cr60VarH;
    }

    public static /* synthetic */ void p(i360 i360Var, String str) {
        str.getClass();
        i360Var.zze |= 1;
        i360Var.zzg = str;
    }

    public static void q(i360 i360Var, ArrayList arrayList) {
        ks60 ks60VarA = i360Var.zzf;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            i360Var.zzf = ks60VarA;
        }
        cr60.c(ks60VarA, arrayList);
    }

    public static void r(i360 i360Var, k360 k360Var) {
        ks60 ks60VarA = i360Var.zzf;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            i360Var.zzf = ks60VarA;
        }
        ks60VarA.add(k360Var);
    }

    public static h360 s() {
        return (h360) zzc.h();
    }

    public static void t(i360 i360Var) {
        i360Var.zzf = ju60.f;
    }

    public static /* synthetic */ void u(i360 i360Var, String str) {
        str.getClass();
        i360Var.zze |= 2;
        i360Var.zzh = str;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new i360();
            case 2:
                return new h360(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zze", "zzf", k360.class, "zzg", "zzh", "zzi", hx50.g});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (i360.class) {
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
        return this.zzf.size();
    }

    public final k360 o() {
        return (k360) this.zzf.get(0);
    }

    public final String v() {
        return this.zzg;
    }

    public final String w() {
        return this.zzh;
    }

    public final List x() {
        return this.zzf;
    }

    public final boolean y() {
        return (this.zze & 1) != 0;
    }

    public final boolean z() {
        return (this.zze & 2) != 0;
    }
}
