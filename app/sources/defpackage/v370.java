package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v370 extends mu40 {
    private static final v370 zzb;
    private int zzd;
    private c370 zzf;
    private byte zzg = 2;
    private int zze = 1;

    static {
        v370 v370Var = new v370();
        zzb = v370Var;
        mu40.i(v370.class, v370Var);
    }

    public static xy60 l() {
        return (xy60) ((xs40) zzb.c(5, null));
    }

    public static /* synthetic */ void m(c370 c370Var, v370 v370Var) {
        v370Var.zzf = c370Var;
        v370Var.zzd |= 2;
    }

    public static /* synthetic */ void o(v370 v370Var, int i) {
        v370Var.zze = i;
        v370Var.zzd |= 1;
    }

    @Override // defpackage.mu40
    public final Object c(int i, mu40 mu40Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new ud50(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᴌ\u0000\u0002ᐉ\u0001", new Object[]{"zzd", "zze", a0t.v, "zzf"});
        }
        if (i2 == 3) {
            return new v370();
        }
        if (i2 == 4) {
            return new xy60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = mu40Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int n() {
        int i;
        switch (this.zze) {
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            case 9:
                i = 9;
                break;
            case 10:
                i = 10;
                break;
            case 11:
                i = 11;
                break;
            case 12:
                i = 12;
                break;
            case 13:
                i = 13;
                break;
            case 14:
                i = 14;
                break;
            case 15:
                i = 15;
                break;
            default:
                i = 0;
                break;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
