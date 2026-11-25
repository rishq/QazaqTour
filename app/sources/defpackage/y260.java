package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y260 extends dr60 {
    private static final y260 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private int zzf;
    private n360 zzg;
    private n360 zzh;
    private boolean zzi;

    static {
        y260 y260Var = new y260();
        zzc = y260Var;
        dr60.f(y260.class, y260Var);
    }

    public static /* synthetic */ void n(y260 y260Var, int i) {
        y260Var.zze |= 1;
        y260Var.zzf = i;
    }

    public static /* synthetic */ void o(y260 y260Var, n360 n360Var) {
        y260Var.zzg = n360Var;
        y260Var.zze |= 2;
    }

    public static /* synthetic */ void p(y260 y260Var, boolean z) {
        y260Var.zze |= 8;
        y260Var.zzi = z;
    }

    public static x260 q() {
        return (x260) zzc.h();
    }

    public static /* synthetic */ void r(y260 y260Var, n360 n360Var) {
        n360Var.getClass();
        y260Var.zzh = n360Var;
        y260Var.zze |= 4;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new y260();
            case 2:
                return new x260(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (y260.class) {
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

    public final n360 s() {
        n360 n360Var = this.zzg;
        return n360Var == null ? n360.z() : n360Var;
    }

    public final n360 t() {
        n360 n360Var = this.zzh;
        return n360Var == null ? n360.z() : n360Var;
    }

    public final boolean u() {
        return this.zzi;
    }

    public final boolean v() {
        return (this.zze & 1) != 0;
    }

    public final boolean w() {
        return (this.zze & 8) != 0;
    }

    public final boolean x() {
        return (this.zze & 4) != 0;
    }
}
