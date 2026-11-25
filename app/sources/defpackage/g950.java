package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g950 extends ot50 {
    private static final g950 zzb;
    private int zzd;
    private String zze = "";

    static {
        g950 g950Var = new g950();
        zzb = g950Var;
        ot50.q(g950.class, g950Var);
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        byte b = 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return ot50.n(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new g950();
        }
        if (i2 == 4) {
            return new f650(b);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
