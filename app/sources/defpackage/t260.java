package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t260 extends dr60 {
    private static final t260 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private long zzi;
    private long zzm;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";

    static {
        t260 t260Var = new t260();
        zzc = t260Var;
        dr60.f(t260.class, t260Var);
    }

    public static /* synthetic */ void A(t260 t260Var) {
        t260Var.zze &= -33;
        t260Var.zzk = zzc.zzk;
    }

    public static /* synthetic */ void B(t260 t260Var, String str) {
        t260Var.zze |= 32;
        t260Var.zzk = str;
    }

    public static /* synthetic */ void D(t260 t260Var) {
        t260Var.zze &= -17;
        t260Var.zzj = zzc.zzj;
    }

    public static /* synthetic */ void E(t260 t260Var, String str) {
        t260Var.zze |= 16;
        t260Var.zzj = str;
    }

    public static /* synthetic */ void n(t260 t260Var) {
        t260Var.zze &= -5;
        t260Var.zzh = zzc.zzh;
    }

    public static /* synthetic */ void o(t260 t260Var, long j) {
        t260Var.zze |= 8;
        t260Var.zzi = j;
    }

    public static /* synthetic */ void p(t260 t260Var, String str) {
        t260Var.zze |= 4;
        t260Var.zzh = str;
    }

    public static /* synthetic */ void r(t260 t260Var) {
        t260Var.zze &= -3;
        t260Var.zzg = zzc.zzg;
    }

    public static /* synthetic */ void s(t260 t260Var, long j) {
        t260Var.zze |= 128;
        t260Var.zzm = j;
    }

    public static /* synthetic */ void t(t260 t260Var, String str) {
        t260Var.zze |= 2;
        t260Var.zzg = str;
    }

    public static /* synthetic */ void u(t260 t260Var) {
        t260Var.zze &= -2;
        t260Var.zzf = zzc.zzf;
    }

    public static /* synthetic */ void v(t260 t260Var, String str) {
        t260Var.zze |= 1;
        t260Var.zzf = str;
    }

    public static s260 w() {
        return (s260) zzc.h();
    }

    public static /* synthetic */ void x(t260 t260Var) {
        t260Var.zze &= -65;
        t260Var.zzl = zzc.zzl;
    }

    public static /* synthetic */ void y(t260 t260Var, String str) {
        t260Var.zze |= 64;
        t260Var.zzl = str;
    }

    public static t260 z() {
        return zzc;
    }

    public final String C() {
        return this.zzh;
    }

    public final String F() {
        return this.zzg;
    }

    public final String G() {
        return this.zzf;
    }

    public final String H() {
        return this.zzl;
    }

    public final String I() {
        return this.zzk;
    }

    public final String J() {
        return this.zzj;
    }

    public final boolean K() {
        return (this.zze & 4) != 0;
    }

    public final boolean L() {
        return (this.zze & 2) != 0;
    }

    public final boolean M() {
        return (this.zze & 1) != 0;
    }

    public final boolean N() {
        return (this.zze & 8) != 0;
    }

    public final boolean O() {
        return (this.zze & 128) != 0;
    }

    public final boolean P() {
        return (this.zze & 64) != 0;
    }

    public final boolean Q() {
        return (this.zze & 32) != 0;
    }

    public final boolean R() {
        return (this.zze & 16) != 0;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new t260();
            case 2:
                return new s260(zzc);
            case 3:
                return new nu60(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (t260.class) {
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

    public final long m() {
        return this.zzi;
    }

    public final long q() {
        return this.zzm;
    }
}
