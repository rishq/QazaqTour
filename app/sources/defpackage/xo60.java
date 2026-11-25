package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xo60 extends ot50 {
    private static final xo60 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        xo60 xo60Var = new xo60();
        zzb = xo60Var;
        ot50.q(xo60.class, xo60Var);
    }

    public static /* synthetic */ void A(xo60 xo60Var) {
        xo60Var.zzd |= 64;
        xo60Var.zzk = false;
    }

    public static /* synthetic */ void B(xo60 xo60Var) {
        xo60Var.zzd |= 1;
        xo60Var.zze = dn3.a;
    }

    public static /* synthetic */ void C(xo60 xo60Var, String str) {
        xo60Var.zzd |= 2;
        xo60Var.zzf = str;
    }

    public static wo60 D() {
        return (wo60) zzb.h();
    }

    public static /* synthetic */ void t(xo60 xo60Var, int i) {
        xo60Var.zzd |= 128;
        xo60Var.zzl = i;
    }

    public static /* synthetic */ void u(xo60 xo60Var, int i) {
        xo60Var.zzd |= 256;
        xo60Var.zzm = i;
    }

    public static /* synthetic */ void v(xo60 xo60Var, int i) {
        xo60Var.zzd |= 8;
        xo60Var.zzh = i;
    }

    public static /* synthetic */ void w(xo60 xo60Var, long j) {
        xo60Var.zzd |= 16;
        xo60Var.zzi = j;
    }

    public static /* synthetic */ void x(xo60 xo60Var, long j) {
        xo60Var.zzd |= 32;
        xo60Var.zzj = j;
    }

    public static /* synthetic */ void y(xo60 xo60Var) {
        xo60Var.zzd |= 512;
        xo60Var.zzn = 772604006L;
    }

    public static /* synthetic */ void z(xo60 xo60Var, String str) {
        str.getClass();
        xo60Var.zzd |= 4;
        xo60Var.zzg = str;
    }

    @Override // defpackage.ot50
    public final Object e(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new kg60(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new xo60();
        }
        if (i2 == 4) {
            return new wo60(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
