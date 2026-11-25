package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bq60 extends ot50 {
    private static final bq60 zzb;
    private int zzd;
    private fw50 zze = ag60.f;
    private String zzf = "";
    private boolean zzg;

    static {
        bq60 bq60Var = new bq60();
        zzb = bq60Var;
        ot50.q(bq60.class, bq60Var);
    }

    public static /* synthetic */ void t(bq60 bq60Var, boolean z) {
        bq60Var.zzd |= 2;
        bq60Var.zzg = z;
    }

    public static bq60 u() {
        return zzb;
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", up60.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new bq60();
        }
        if (i2 == 4) {
            return new qp60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
