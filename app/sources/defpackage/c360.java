package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c360 extends dr60 {
    private static final c360 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private ks60 zzf = ju60.f;
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    static {
        c360 c360Var = new c360();
        zzc = c360Var;
        dr60.f(c360.class, c360Var);
    }

    public static /* synthetic */ void o(int i, c360 c360Var) {
        c360Var.F();
        c360Var.zzf.remove(i);
    }

    public static /* synthetic */ void p(long j, c360 c360Var) {
        c360Var.zze |= 4;
        c360Var.zzi = j;
    }

    public static void q(c360 c360Var) {
        c360Var.zzf = ju60.f;
    }

    public static /* synthetic */ void r(c360 c360Var, int i, f360 f360Var) {
        c360Var.F();
        c360Var.zzf.set(i, f360Var);
    }

    public static void s(c360 c360Var, Iterable iterable) {
        c360Var.F();
        cr60.c(c360Var.zzf, iterable);
    }

    public static /* synthetic */ void t(c360 c360Var, String str) {
        str.getClass();
        c360Var.zze |= 1;
        c360Var.zzg = str;
    }

    public static /* synthetic */ void u(c360 c360Var, f360 f360Var) {
        f360Var.getClass();
        c360Var.F();
        c360Var.zzf.add(f360Var);
    }

    public static /* synthetic */ void w(long j, c360 c360Var) {
        c360Var.zze |= 2;
        c360Var.zzh = j;
    }

    public static b360 z() {
        return (b360) zzc.h();
    }

    public final String A() {
        return this.zzg;
    }

    public final ks60 B() {
        return this.zzf;
    }

    public final boolean C() {
        return (this.zze & 8) != 0;
    }

    public final boolean D() {
        return (this.zze & 4) != 0;
    }

    public final boolean E() {
        return (this.zze & 2) != 0;
    }

    public final void F() {
        ks60 ks60Var = this.zzf;
        if (((co60) ks60Var).b) {
            return;
        }
        this.zzf = ks60Var.a(ks60Var.size() << 1);
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new c360();
            case 2:
                return new b360(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", f360.class, "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (c360.class) {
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
        return this.zzj;
    }

    public final f360 n(int i) {
        return (f360) this.zzf.get(i);
    }

    public final int v() {
        return this.zzf.size();
    }

    public final long x() {
        return this.zzi;
    }

    public final long y() {
        return this.zzh;
    }
}
