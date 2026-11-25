package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cp60 extends ot50 {
    private static final cp60 zzb;
    private int zzd;
    private int zze;

    static {
        cp60 cp60Var = new cp60();
        zzb = cp60Var;
        ot50.q(cp60.class, cp60Var);
    }

    public static /* synthetic */ void t(cp60 cp60Var, int i) {
        cp60Var.zze = i - 1;
        cp60Var.zzd |= 1;
    }

    public static ap60 u() {
        return (ap60) zzb.h();
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", kn60.f});
        }
        if (i2 == 3) {
            return new cp60();
        }
        if (i2 == 4) {
            return new ap60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
