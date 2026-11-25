package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l760 extends dr60 {
    private static final l760 zzc;
    private static volatile eu60 zzd;
    private int zze;
    private ks60 zzf = ju60.f;
    private j760 zzg;

    static {
        l760 l760Var = new l760();
        zzc = l760Var;
        dr60.f(l760.class, l760Var);
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (r860.a[i - 1]) {
            case 1:
                return new l760();
            case 2:
                return new xw50(zzc);
            case 3:
                return new nu60(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", n760.class, "zzg"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (l760.class) {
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

    public final j760 m() {
        j760 j760Var = this.zzg;
        return j760Var == null ? j760.n() : j760Var;
    }

    public final ks60 n() {
        return this.zzf;
    }
}
