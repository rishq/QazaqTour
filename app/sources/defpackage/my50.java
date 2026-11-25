package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class my50 extends dr60 {
    private static final my50 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private String zzf = "";
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    static {
        my50 my50Var = new my50();
        zzc = my50Var;
        dr60.f(my50.class, my50Var);
    }

    public static /* synthetic */ void n(my50 my50Var, String str) {
        str.getClass();
        my50Var.zze |= 1;
        my50Var.zzf = str;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (rz50.a[i - 1]) {
            case 1:
                return new my50();
            case 2:
                return new ly50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (my50.class) {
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
        return this.zzi;
    }

    public final String o() {
        return this.zzf;
    }

    public final boolean p() {
        return this.zzg;
    }

    public final boolean q() {
        return this.zzh;
    }

    public final boolean r() {
        return (this.zze & 2) != 0;
    }

    public final boolean s() {
        return (this.zze & 4) != 0;
    }

    public final boolean t() {
        return (this.zze & 8) != 0;
    }
}
