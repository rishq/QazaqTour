package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p360 extends dr60 {
    private static final p360 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private int zzf;
    private pr60 zzg = vs60.f;

    static {
        p360 p360Var = new p360();
        zzc = p360Var;
        dr60.f(p360.class, p360Var);
    }

    public static /* synthetic */ void o(p360 p360Var, int i) {
        p360Var.zze |= 1;
        p360Var.zzf = i;
    }

    public static void p(p360 p360Var, List list) {
        List list2 = p360Var.zzg;
        boolean z = ((co60) list2).b;
        List list3 = list2;
        if (!z) {
            vs60 vs60VarA = ((vs60) list2).a(list2.size() << 1);
            p360Var.zzg = vs60VarA;
            list3 = vs60VarA;
        }
        cr60.c(list3, list);
    }

    public static o360 r() {
        return (o360) zzc.h();
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new p360();
            case 2:
                return new o360(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (p360.class) {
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

    public final long n(int i) {
        return ((vs60) this.zzg).f(i);
    }

    public final int q() {
        return this.zzf;
    }

    public final List s() {
        return this.zzg;
    }

    public final boolean t() {
        return (this.zze & 1) != 0;
    }
}
