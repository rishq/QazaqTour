package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ww50 extends dr60 {
    private static final ww50 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private dx50 zzf;
    private zw50 zzg;
    private boolean zzh;
    private String zzi = "";

    static {
        ww50 ww50Var = new ww50();
        zzc = ww50Var;
        dr60.f(ww50.class, ww50Var);
    }

    public static /* synthetic */ void m(ww50 ww50Var, String str) {
        ww50Var.zze |= 8;
        ww50Var.zzi = str;
    }

    public static ww50 n() {
        return zzc;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (ew50.a[i - 1]) {
            case 1:
                return new ww50();
            case 2:
                return new vw50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (ww50.class) {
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

    public final zw50 o() {
        zw50 zw50Var = this.zzg;
        return zw50Var == null ? zw50.n() : zw50Var;
    }

    public final dx50 p() {
        dx50 dx50Var = this.zzf;
        return dx50Var == null ? dx50.o() : dx50Var;
    }

    public final String q() {
        return this.zzi;
    }

    public final boolean r() {
        return this.zzh;
    }

    public final boolean s() {
        return (this.zze & 4) != 0;
    }

    public final boolean t() {
        return (this.zze & 2) != 0;
    }

    public final boolean u() {
        return (this.zze & 8) != 0;
    }

    public final boolean v() {
        return (this.zze & 1) != 0;
    }
}
