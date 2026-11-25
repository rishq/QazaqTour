package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jy50 extends dr60 {
    private static final jy50 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private ks60 zzf;
    private ks60 zzg;
    private ks60 zzh;
    private boolean zzi;
    private ks60 zzj;

    static {
        jy50 jy50Var = new jy50();
        zzc = jy50Var;
        dr60.f(jy50.class, jy50Var);
    }

    public jy50() {
        ju60 ju60Var = ju60.f;
        this.zzf = ju60Var;
        this.zzg = ju60Var;
        this.zzh = ju60Var;
        this.zzj = ju60Var;
    }

    public static jy50 m() {
        return zzc;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (rz50.a[i - 1]) {
            case 1:
                return new jy50();
            case 2:
                return new xw50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zze", "zzf", ey50.class, "zzg", fy50.class, "zzh", iy50.class, "zzi", "zzj", ey50.class});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (jy50.class) {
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

    public final ks60 n() {
        return this.zzh;
    }

    public final List o() {
        return this.zzf;
    }

    public final List p() {
        return this.zzg;
    }

    public final List q() {
        return this.zzj;
    }

    public final boolean r() {
        return this.zzi;
    }

    public final boolean s() {
        return (this.zze & 1) != 0;
    }
}
