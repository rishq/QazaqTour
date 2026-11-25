package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hq60 extends ot50 {
    private static final hq60 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private xo60 zzg;
    private zo60 zzh;

    static {
        hq60 hq60Var = new hq60();
        zzb = hq60Var;
        ot50.q(hq60.class, hq60Var);
    }

    public static /* synthetic */ void t(hq60 hq60Var, hn60 hn60Var) {
        hq60Var.zzf = hn60Var;
        hq60Var.zze = 2;
    }

    public static /* synthetic */ void u(hq60 hq60Var, wn60 wn60Var) {
        hq60Var.zzf = wn60Var;
        hq60Var.zze = 3;
    }

    public static /* synthetic */ void v(hq60 hq60Var, oo60 oo60Var) {
        oo60Var.getClass();
        hq60Var.zzf = oo60Var;
        hq60Var.zze = 7;
    }

    public static /* synthetic */ void w(hq60 hq60Var, xo60 xo60Var) {
        xo60Var.getClass();
        hq60Var.zzg = xo60Var;
        hq60Var.zzd |= 1;
    }

    public static /* synthetic */ void x(hq60 hq60Var, qq60 qq60Var) {
        hq60Var.zzf = qq60Var;
        hq60Var.zze = 8;
    }

    public static /* synthetic */ void y(hq60 hq60Var, ar60 ar60Var) {
        hq60Var.zzf = ar60Var;
        hq60Var.zze = 4;
    }

    public static dq60 z() {
        return (dq60) zzb.h();
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", hn60.class, wn60.class, ar60.class, vo60.class, "zzh", oo60.class, qq60.class});
        }
        if (i2 == 3) {
            return new hq60();
        }
        if (i2 == 4) {
            return new dq60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
