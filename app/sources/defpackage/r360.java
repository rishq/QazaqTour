package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r360 extends dr60 {
    private static final r360 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        r360 r360Var = new r360();
        zzc = r360Var;
        dr60.f(r360.class, r360Var);
    }

    public static /* synthetic */ void n(r360 r360Var, double d) {
        r360Var.zze |= 32;
        r360Var.zzk = d;
    }

    public static /* synthetic */ void o(r360 r360Var, long j) {
        r360Var.zze |= 8;
        r360Var.zzi = j;
    }

    public static /* synthetic */ void p(r360 r360Var, String str) {
        str.getClass();
        r360Var.zze |= 2;
        r360Var.zzg = str;
    }

    public static /* synthetic */ void q(r360 r360Var) {
        r360Var.zze &= -33;
        r360Var.zzk = 0.0d;
    }

    public static /* synthetic */ void s(r360 r360Var) {
        r360Var.zze &= -9;
        r360Var.zzi = 0L;
    }

    public static /* synthetic */ void t(r360 r360Var, long j) {
        r360Var.zze |= 1;
        r360Var.zzf = j;
    }

    public static /* synthetic */ void u(r360 r360Var, String str) {
        r360Var.zze |= 4;
        r360Var.zzh = str;
    }

    public static /* synthetic */ void w(r360 r360Var) {
        r360Var.zze &= -5;
        r360Var.zzh = zzc.zzh;
    }

    public static q360 y() {
        return (q360) zzc.h();
    }

    public final String A() {
        return this.zzh;
    }

    public final boolean B() {
        return (this.zze & 32) != 0;
    }

    public final boolean C() {
        return (this.zze & 16) != 0;
    }

    public final boolean D() {
        return (this.zze & 8) != 0;
    }

    public final boolean E() {
        return (this.zze & 1) != 0;
    }

    public final boolean F() {
        return (this.zze & 4) != 0;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new r360();
            case 2:
                return new q360(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (r360.class) {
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

    public final float r() {
        return this.zzj;
    }

    public final long v() {
        return this.zzi;
    }

    public final long x() {
        return this.zzf;
    }

    public final String z() {
        return this.zzg;
    }
}
