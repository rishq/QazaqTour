package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c370 extends mu40 {
    private static final c370 zzb;
    private int zzd;
    private double zzg;
    private float zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private boolean zzl;
    private ay40 zzm;
    private ay40 zzn;
    private ay40 zzo;
    private px40 zzp;
    private ww40 zzq;
    private long zzr;
    private byte zzs = 2;
    private re40 zze = re40.c;
    private String zzf = "";

    static {
        c370 c370Var = new c370();
        zzb = c370Var;
        mu40.i(c370.class, c370Var);
    }

    public c370() {
        fd50 fd50Var = fd50.e;
        this.zzm = fd50Var;
        this.zzn = fd50Var;
        this.zzo = fd50Var;
        this.zzp = m450.e;
        this.zzq = sr40.e;
    }

    public static void l(c370 c370Var, List list) {
        ay40 ay40Var = c370Var.zzp;
        if (!((l240) ay40Var).b) {
            int size = ay40Var.size();
            int i = size == 0 ? 10 : size + size;
            m450 m450Var = (m450) ay40Var;
            if (i < m450Var.d) {
                qfu.e();
                return;
            } else {
                m450 m450Var2 = new m450(Arrays.copyOf(m450Var.c, i), m450Var.d, true);
                c370Var.zzp = m450Var2;
                ay40Var = m450Var2;
            }
        }
        v140.b(list, ay40Var);
    }

    public static void m(c370 c370Var, List list) {
        ay40 ay40Var = c370Var.zzq;
        if (!((l240) ay40Var).b) {
            int size = ay40Var.size();
            int i = size == 0 ? 10 : size + size;
            sr40 sr40Var = (sr40) ay40Var;
            if (i < sr40Var.d) {
                qfu.e();
                return;
            } else {
                sr40 sr40Var2 = new sr40(Arrays.copyOf(sr40Var.c, i), sr40Var.d, true);
                c370Var.zzq = sr40Var2;
                ay40Var = sr40Var2;
            }
        }
        v140.b(list, ay40Var);
    }

    public static /* synthetic */ void n(c370 c370Var, long j) {
        c370Var.zzd |= 256;
        c370Var.zzr = j;
    }

    public static /* synthetic */ void o(c370 c370Var, double d) {
        c370Var.zzd |= 4;
        c370Var.zzg = d;
    }

    public static /* synthetic */ void p(c370 c370Var, float f) {
        c370Var.zzd |= 8;
        c370Var.zzh = f;
    }

    public static f270 q() {
        return (f270) ((xs40) zzb.c(5, null));
    }

    public static /* synthetic */ void r(c370 c370Var, rc40 rc40Var) {
        c370Var.zzd |= 1;
        c370Var.zze = rc40Var;
    }

    public static /* synthetic */ void s(c370 c370Var, long j) {
        c370Var.zzd |= 16;
        c370Var.zzi = j;
    }

    public static /* synthetic */ void t(c370 c370Var, int i) {
        c370Var.zzd |= 32;
        c370Var.zzj = i;
    }

    public static /* synthetic */ void u(c370 c370Var, int i) {
        c370Var.zzd |= 64;
        c370Var.zzk = i;
    }

    public static /* synthetic */ void v(c370 c370Var, boolean z) {
        c370Var.zzd |= 128;
        c370Var.zzl = z;
    }

    public static void w(c370 c370Var, List list) {
        ay40 ay40VarF = c370Var.zzm;
        if (!((l240) ay40VarF).b) {
            ay40VarF = mu40.f(ay40VarF);
            c370Var.zzm = ay40VarF;
        }
        v140.b(list, ay40VarF);
    }

    public static void x(c370 c370Var, v370 v370Var) {
        ay40 ay40VarF = c370Var.zzn;
        if (!((l240) ay40VarF).b) {
            ay40VarF = mu40.f(ay40VarF);
            c370Var.zzn = ay40VarF;
        }
        ay40VarF.add(v370Var);
    }

    public static /* synthetic */ void y(c370 c370Var, String str) {
        c370Var.zzd |= 2;
        c370Var.zzf = str;
    }

    public static void z(c370 c370Var, List list) {
        ay40 ay40VarF = c370Var.zzo;
        if (!((l240) ay40VarF).b) {
            ay40VarF = mu40.f(ay40VarF);
            c370Var.zzo = ay40VarF;
        }
        v140.b(list, ay40VarF);
    }

    @Override // defpackage.mu40
    public final Object c(int i, mu40 mu40Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzs);
        }
        if (i2 == 2) {
            return new ud50(zzb, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0005\u0002\u0001ည\u0000\u0002ဈ\u0001\u0003က\u0002\u0004ခ\u0003\u0005ဂ\u0004\u0006င\u0005\u0007ဏ\u0006\bဇ\u0007\tЛ\nЛ\u000b\u001a\f\u0014\rဂ\b\u000e\u0013", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", t470.class, "zzn", v370.class, "zzo", "zzp", "zzr", "zzq"});
        }
        if (i2 == 3) {
            return new c370();
        }
        if (i2 == 4) {
            return new f270(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzs = mu40Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
