package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wn60 extends ot50 {
    private static final wn60 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        wn60 wn60Var = new wn60();
        zzb = wn60Var;
        ot50.q(wn60.class, wn60Var);
    }

    public static /* synthetic */ void u(wn60 wn60Var, ro60 ro60Var) {
        wn60Var.zzh = ro60Var.zza();
        wn60Var.zzd |= 2;
    }

    public static /* synthetic */ void v(wn60 wn60Var, cp60 cp60Var) {
        wn60Var.zzf = cp60Var;
        wn60Var.zze = 2;
    }

    public static /* synthetic */ void w(wn60 wn60Var, bq60 bq60Var) {
        wn60Var.zzf = bq60Var;
        wn60Var.zze = 4;
    }

    public static /* synthetic */ void x(wn60 wn60Var, ir60 ir60Var) {
        wn60Var.zzf = ir60Var;
        wn60Var.zze = 3;
    }

    public static /* synthetic */ void y(wn60 wn60Var, int i) {
        wn60Var.zzg = i - 1;
        wn60Var.zzd |= 1;
    }

    public static mn60 z() {
        return (mn60) zzb.h();
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", kn60.b, cp60.class, ir60.class, bq60.class, "zzh", kn60.d});
        }
        if (i2 == 3) {
            return new wn60();
        }
        if (i2 == 4) {
            return new mn60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final bq60 t() {
        return this.zze == 4 ? (bq60) this.zzf : bq60.u();
    }
}
