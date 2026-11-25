package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oo60 extends ot50 {
    private static final oo60 zzb;

    static {
        oo60 oo60Var = new oo60();
        zzb = oo60Var;
        ot50.q(oo60.class, oo60Var);
    }

    public static oo60 t() {
        return zzb;
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new oo60();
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
