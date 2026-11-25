package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t470 extends mu40 {
    private static final t470 zzb;
    private int zzd;
    private v370 zzf;
    private byte zzg = 2;
    private String zze = "";

    static {
        t470 t470Var = new t470();
        zzb = t470Var;
        mu40.i(t470.class, t470Var);
    }

    public static nx60 l() {
        return (nx60) ((xs40) zzb.c(5, null));
    }

    public static /* synthetic */ void m(t470 t470Var, String str) {
        str.getClass();
        t470Var.zzd |= 1;
        t470Var.zze = str;
    }

    public static /* synthetic */ void n(t470 t470Var, v370 v370Var) {
        v370Var.getClass();
        t470Var.zzf = v370Var;
        t470Var.zzd |= 2;
    }

    @Override // defpackage.mu40
    public final Object c(int i, mu40 mu40Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new ud50(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new t470();
        }
        if (i2 == 4) {
            return new nx60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = mu40Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
