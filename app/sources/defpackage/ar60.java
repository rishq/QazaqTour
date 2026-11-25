package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ar60 extends ot50 {
    private static final ar60 zzb;
    private int zzd;
    private int zze;

    static {
        ar60 ar60Var = new ar60();
        zzb = ar60Var;
        ot50.q(ar60.class, ar60Var);
    }

    public static ar60 t() {
        return zzb;
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", kn60.h});
        }
        if (i2 == 3) {
            return new ar60();
        }
        if (i2 == 4) {
            return new f650(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
