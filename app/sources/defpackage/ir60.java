package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ir60 extends ot50 {
    private static final ir60 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ir60 ir60Var = new ir60();
        zzb = ir60Var;
        ot50.q(ir60.class, ir60Var);
    }

    public static /* synthetic */ void t(ir60 ir60Var, boolean z) {
        ir60Var.zzd |= 8;
        ir60Var.zzh = z;
    }

    public static /* synthetic */ void u(ir60 ir60Var) {
        ir60Var.zzd |= 16;
        ir60Var.zzi = 0;
    }

    public static /* synthetic */ void v(ir60 ir60Var, long j) {
        ir60Var.zzd |= 4;
        ir60Var.zzg = j;
    }

    public static /* synthetic */ void w(ir60 ir60Var) {
        ir60Var.zzd |= 2;
        ir60Var.zzf = true;
    }

    public static er60 x() {
        return (er60) zzb.h();
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ir60();
        }
        if (i2 == 4) {
            return new er60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
