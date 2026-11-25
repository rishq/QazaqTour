package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ho60 extends ot50 {
    private static final ho60 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        ho60 ho60Var = new ho60();
        zzb = ho60Var;
        ot50.q(ho60.class, ho60Var);
    }

    public static /* synthetic */ void t(ho60 ho60Var, String str) {
        ho60Var.zzd |= 8;
        ho60Var.zzh = str;
    }

    public static /* synthetic */ void u(ho60 ho60Var, String str) {
        str.getClass();
        ho60Var.zzd |= 2;
        ho60Var.zzf = str;
    }

    public static /* synthetic */ void v(ho60 ho60Var, int i) {
        ho60Var.zzd |= 16;
        ho60Var.zzi = i;
    }

    public static /* synthetic */ void w(ho60 ho60Var, do60 do60Var) {
        ho60Var.zzg = do60Var.zza();
        ho60Var.zzd |= 4;
    }

    public static /* synthetic */ void x(ho60 ho60Var, int i) {
        ho60Var.zzd |= 1;
        ho60Var.zze = i;
    }

    public static yn60 y() {
        return (yn60) zzb.h();
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", kn60.c, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new ho60();
        }
        if (i2 == 4) {
            return new yn60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
