package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bx50 extends dr60 {
    private static final bx50 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private ww50 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        bx50 bx50Var = new bx50();
        zzc = bx50Var;
        dr60.f(bx50.class, bx50Var);
    }

    public static /* synthetic */ void n(bx50 bx50Var, String str) {
        bx50Var.zze |= 2;
        bx50Var.zzg = str;
    }

    public static ax50 p() {
        return (ax50) zzc.h();
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (ew50.a[i - 1]) {
            case 1:
                return new bx50();
            case 2:
                return new ax50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (bx50.class) {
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

    public final ww50 o() {
        ww50 ww50Var = this.zzh;
        return ww50Var == null ? ww50.n() : ww50Var;
    }

    public final String q() {
        return this.zzg;
    }

    public final boolean r() {
        return this.zzi;
    }

    public final boolean s() {
        return this.zzj;
    }

    public final boolean t() {
        return this.zzk;
    }

    public final boolean u() {
        return (this.zze & 1) != 0;
    }

    public final boolean v() {
        return (this.zze & 32) != 0;
    }
}
