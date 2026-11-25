package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j760 extends dr60 {
    private static final j760 zzc;
    private static volatile eu60 zzd;
    private ks60 zze = ju60.f;

    static {
        j760 j760Var = new j760();
        zzc = j760Var;
        dr60.f(j760.class, j760Var);
    }

    public static j760 n() {
        return zzc;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (r860.a[i - 1]) {
            case 1:
                return new j760();
            case 2:
                return new xw50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", k760.class});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (j760.class) {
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
        return this.zze.size();
    }

    public final List o() {
        return this.zze;
    }
}
