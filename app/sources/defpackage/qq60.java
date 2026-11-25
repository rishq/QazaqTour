package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qq60 extends ot50 {
    private static final qq60 zzb;
    private int zzd;
    private ho60 zze;
    private long zzf;

    static {
        qq60 qq60Var = new qq60();
        zzb = qq60Var;
        ot50.q(qq60.class, qq60Var);
    }

    public static /* synthetic */ void t(qq60 qq60Var, ho60 ho60Var) {
        qq60Var.zze = ho60Var;
        qq60Var.zzd |= 1;
    }

    public static /* synthetic */ void u(qq60 qq60Var, long j) {
        qq60Var.zzd |= 2;
        qq60Var.zzf = j;
    }

    public static mq60 v() {
        return (mq60) zzb.h();
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new qq60();
        }
        if (i2 == 4) {
            return new mq60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
