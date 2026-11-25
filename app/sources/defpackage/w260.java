package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w260 extends dr60 {
    private static final w260 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        w260 w260Var = new w260();
        zzc = w260Var;
        dr60.f(w260.class, w260Var);
    }

    public static v260 m() {
        return (v260) zzc.h();
    }

    public static /* synthetic */ void n(w260 w260Var, boolean z) {
        w260Var.zze |= 32;
        w260Var.zzk = z;
    }

    public static /* synthetic */ void o(w260 w260Var, boolean z) {
        w260Var.zze |= 16;
        w260Var.zzj = z;
    }

    public static w260 p() {
        return zzc;
    }

    public static /* synthetic */ void q(w260 w260Var, boolean z) {
        w260Var.zze |= 1;
        w260Var.zzf = z;
    }

    public static /* synthetic */ void r(w260 w260Var, boolean z) {
        w260Var.zze |= 64;
        w260Var.zzl = z;
    }

    public static /* synthetic */ void t(w260 w260Var, boolean z) {
        w260Var.zze |= 2;
        w260Var.zzg = z;
    }

    public static /* synthetic */ void v(w260 w260Var, boolean z) {
        w260Var.zze |= 4;
        w260Var.zzh = z;
    }

    public static /* synthetic */ void x(w260 w260Var, boolean z) {
        w260Var.zze |= 8;
        w260Var.zzi = z;
    }

    public final boolean A() {
        return this.zzh;
    }

    public final boolean B() {
        return this.zzi;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new w260();
            case 2:
                return new v260(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (w260.class) {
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

    public final boolean s() {
        return this.zzk;
    }

    public final boolean u() {
        return this.zzj;
    }

    public final boolean w() {
        return this.zzf;
    }

    public final boolean y() {
        return this.zzl;
    }

    public final boolean z() {
        return this.zzg;
    }
}
