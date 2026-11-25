package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a360 extends dr60 {
    private static final a360 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        a360 a360Var = new a360();
        zzc = a360Var;
        dr60.f(a360.class, a360Var);
    }

    public static /* synthetic */ void n(a360 a360Var, int i) {
        a360Var.zze |= 1;
        a360Var.zzf = i;
    }

    public static /* synthetic */ void o(a360 a360Var, long j) {
        a360Var.zze |= 2;
        a360Var.zzg = j;
    }

    public static z260 q() {
        return (z260) zzc.h();
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new a360();
            case 2:
                return new z260(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (a360.class) {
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

    public final long p() {
        return this.zzg;
    }

    public final boolean r() {
        return (this.zze & 2) != 0;
    }

    public final boolean s() {
        return (this.zze & 1) != 0;
    }
}
