package defpackage;

import android.os.Build;
import ch.qos.logback.classic.Level;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k360 extends dr60 {
    private static final k360 zzc;
    private static volatile eu60 zzd;
    private String zzaa;
    private long zzab;
    private int zzac;
    private String zzad;
    private String zzae;
    private boolean zzaf;
    private ks60 zzag;
    private String zzah;
    private int zzai;
    private int zzaj;
    private int zzak;
    private String zzal;
    private long zzam;
    private long zzan;
    private String zzao;
    private String zzap;
    private int zzaq;
    private String zzar;
    private l360 zzas;
    private fs60 zzat;
    private long zzau;
    private long zzav;
    private String zzaw;
    private String zzax;
    private int zzay;
    private boolean zzaz;
    private String zzba;
    private boolean zzbb;
    private g360 zzbc;
    private String zzbd;
    private ks60 zzbe;
    private String zzbf;
    private long zzbg;
    private boolean zzbh;
    private String zzbi;
    private boolean zzbj;
    private String zzbk;
    private int zzbl;
    private String zzbm;
    private w260 zzbn;
    private int zzbo;
    private t260 zzbp;
    private String zzbq;
    private int zze;
    private int zzf;
    private int zzg;
    private ks60 zzh;
    private ks60 zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private String zzo;
    private String zzp;
    private String zzq;
    private String zzr;
    private int zzs;
    private String zzt;
    private String zzu;
    private String zzv;
    private long zzw;
    private long zzx;
    private String zzy;
    private boolean zzz;

    static {
        k360 k360Var = new k360();
        zzc = k360Var;
        dr60.f(k360.class, k360Var);
    }

    public k360() {
        ju60 ju60Var = ju60.f;
        this.zzh = ju60Var;
        this.zzi = ju60Var;
        this.zzo = "";
        this.zzp = "";
        this.zzq = "";
        this.zzr = "";
        this.zzt = "";
        this.zzu = "";
        this.zzv = "";
        this.zzy = "";
        this.zzaa = "";
        this.zzad = "";
        this.zzae = "";
        this.zzag = ju60Var;
        this.zzah = "";
        this.zzal = "";
        this.zzao = "";
        this.zzap = "";
        this.zzar = "";
        this.zzat = jr60.f;
        this.zzaw = "";
        this.zzax = "";
        this.zzba = "";
        this.zzbd = "";
        this.zzbe = ju60Var;
        this.zzbf = "";
        this.zzbi = "";
        this.zzbk = "";
        this.zzbm = "";
        this.zzbq = "";
    }

    public static /* synthetic */ void A1(k360 k360Var) {
        k360Var.zze &= -65537;
        k360Var.zzy = zzc.zzy;
    }

    public static /* synthetic */ void B1(k360 k360Var, long j) {
        k360Var.zze |= 2;
        k360Var.zzj = j;
    }

    public static /* synthetic */ void C1(k360 k360Var, String str) {
        str.getClass();
        k360Var.zzf |= 16384;
        k360Var.zzbf = str;
    }

    public static /* synthetic */ void E1(k360 k360Var) {
        k360Var.zzf &= -8193;
        k360Var.zzbd = zzc.zzbd;
    }

    public static /* synthetic */ void F1(k360 k360Var, String str) {
        k360Var.zze |= 16777216;
        k360Var.zzah = str;
    }

    public static /* synthetic */ void G1(k360 k360Var) {
        k360Var.zze |= 32768;
        k360Var.zzx = 106000L;
    }

    public static void H0(k360 k360Var) {
        k360Var.zzag = ju60.f;
    }

    public static /* synthetic */ void I0(k360 k360Var, int i) {
        k360Var.zzf |= ByteChannelKt.CHANNEL_MAX_SIZE;
        k360Var.zzbl = i;
    }

    public static /* synthetic */ void I1(k360 k360Var) {
        k360Var.zze &= -268435457;
        k360Var.zzal = zzc.zzal;
    }

    public static /* synthetic */ void J0(k360 k360Var, long j) {
        k360Var.zze |= 524288;
        k360Var.zzab = j;
    }

    public static /* synthetic */ void J1(k360 k360Var, String str) {
        str.getClass();
        k360Var.zze |= 4194304;
        k360Var.zzae = str;
    }

    public static /* synthetic */ void K0(k360 k360Var, String str) {
        k360Var.zze |= 262144;
        k360Var.zzaa = str;
    }

    public static void L0(k360 k360Var, ArrayList arrayList) {
        List list = k360Var.zzat;
        boolean z = ((co60) list).b;
        List list2 = list;
        if (!z) {
            jr60 jr60VarF = ((jr60) list).a(list.size() << 1);
            k360Var.zzat = jr60VarF;
            list2 = jr60VarF;
        }
        cr60.c(list2, arrayList);
    }

    public static /* synthetic */ void L1(k360 k360Var, String str) {
        k360Var.zze |= 2097152;
        k360Var.zzad = str;
    }

    public static /* synthetic */ void M0(k360 k360Var, boolean z) {
        k360Var.zze |= 131072;
        k360Var.zzz = z;
    }

    public static /* synthetic */ void N1(k360 k360Var, String str) {
        str.getClass();
        k360Var.zze |= 128;
        k360Var.zzp = str;
    }

    public static /* synthetic */ void P1(k360 k360Var) {
        k360Var.zze |= 64;
        k360Var.zzo = "android";
    }

    public static /* synthetic */ void Q0(k360 k360Var) {
        k360Var.zze &= -257;
        k360Var.zzq = zzc.zzq;
    }

    public static /* synthetic */ void R0(k360 k360Var, int i) {
        k360Var.zze |= 33554432;
        k360Var.zzai = i;
    }

    public static /* synthetic */ void R1(k360 k360Var, String str) {
        str.getClass();
        k360Var.zze |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        k360Var.zzy = str;
    }

    public static /* synthetic */ void S0(k360 k360Var, long j) {
        k360Var.zzf |= 16;
        k360Var.zzau = j;
    }

    public static /* synthetic */ void T0(k360 k360Var, String str) {
        str.getClass();
        k360Var.zze |= 2048;
        k360Var.zzt = str;
    }

    public static /* synthetic */ void T1(k360 k360Var, String str) {
        str.getClass();
        k360Var.zzf |= 8192;
        k360Var.zzbd = str;
    }

    public static void U0(k360 k360Var, Set set) {
        ks60 ks60VarA = k360Var.zzbe;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            k360Var.zzbe = ks60VarA;
        }
        cr60.c(ks60VarA, set);
    }

    public static /* synthetic */ void V0(k360 k360Var) {
        k360Var.zze |= 8388608;
        k360Var.zzaf = false;
    }

    public static /* synthetic */ void V1(k360 k360Var, String str) {
        str.getClass();
        k360Var.zze |= 512;
        k360Var.zzr = str;
    }

    public static /* synthetic */ void X0(k360 k360Var) {
        k360Var.zze &= Integer.MAX_VALUE;
        k360Var.zzao = zzc.zzao;
    }

    public static /* synthetic */ void Y0(k360 k360Var, int i) {
        k360Var.zze |= ByteChannelKt.CHANNEL_MAX_SIZE;
        k360Var.zzac = i;
    }

    public static /* synthetic */ void Z0(k360 k360Var, long j) {
        k360Var.zze |= 8;
        k360Var.zzl = j;
    }

    public static j360 Z1() {
        return (j360) zzc.h();
    }

    public static /* synthetic */ void a1(k360 k360Var, String str) {
        str.getClass();
        k360Var.zze |= 8192;
        k360Var.zzv = str;
    }

    public static /* synthetic */ void c0(k360 k360Var) {
        k360Var.zze &= -262145;
        k360Var.zzaa = zzc.zzaa;
    }

    public static void c1(k360 k360Var) {
        k360Var.zzh = ju60.f;
    }

    public static /* synthetic */ void d0(k360 k360Var, int i) {
        k360Var.O0();
        k360Var.zzi.remove(i);
    }

    public static /* synthetic */ void d1(k360 k360Var, int i) {
        k360Var.zzf |= 8388608;
        k360Var.zzbo = i;
    }

    public static /* synthetic */ void e0(k360 k360Var, long j) {
        k360Var.zze |= 536870912;
        k360Var.zzam = j;
    }

    public static /* synthetic */ void e1(k360 k360Var, long j) {
        k360Var.zze |= 16384;
        k360Var.zzw = j;
    }

    public static /* synthetic */ void f0(k360 k360Var, String str) {
        str.getClass();
        k360Var.zze |= 4096;
        k360Var.zzu = str;
    }

    public static /* synthetic */ void f1(k360 k360Var, String str) {
        k360Var.zzf |= 131072;
        k360Var.zzbi = str;
    }

    public static void g0(k360 k360Var, ArrayList arrayList) {
        k360Var.N0();
        cr60.c(k360Var.zzh, arrayList);
    }

    public static /* synthetic */ void h0(k360 k360Var, boolean z) {
        k360Var.zzf |= 262144;
        k360Var.zzbj = z;
    }

    public static /* synthetic */ void h1(k360 k360Var) {
        k360Var.zze &= -2097153;
        k360Var.zzad = zzc.zzad;
    }

    public static /* synthetic */ void i1(k360 k360Var, long j) {
        k360Var.zze |= 32;
        k360Var.zzn = j;
    }

    public static /* synthetic */ void j1(k360 k360Var, String str) {
        k360Var.zzf |= 128;
        k360Var.zzax = str;
    }

    public static /* synthetic */ void k1(k360 k360Var) {
        k360Var.zze |= 1;
        k360Var.zzg = 1;
    }

    public static /* synthetic */ void m1(k360 k360Var) {
        k360Var.zze &= -131073;
        k360Var.zzz = false;
    }

    public static /* synthetic */ void n1(k360 k360Var, int i) {
        k360Var.zzf |= 2;
        k360Var.zzaq = i;
    }

    public static j360 o(k360 k360Var) {
        cr60 cr60VarH = zzc.h();
        cr60VarH.a(k360Var);
        return (j360) cr60VarH;
    }

    public static /* synthetic */ void o1(k360 k360Var, long j) {
        k360Var.zze |= 16;
        k360Var.zzm = j;
    }

    public static /* synthetic */ void p(k360 k360Var, int i) {
        k360Var.N0();
        k360Var.zzh.remove(i);
    }

    public static /* synthetic */ void p1(k360 k360Var, String str) {
        str.getClass();
        k360Var.zzf |= 524288;
        k360Var.zzbk = str;
    }

    public static /* synthetic */ void q(k360 k360Var, int i, c360 c360Var) {
        k360Var.N0();
        k360Var.zzh.set(i, c360Var);
    }

    public static /* synthetic */ void r(k360 k360Var, int i, r360 r360Var) {
        k360Var.O0();
        k360Var.zzi.set(i, r360Var);
    }

    public static /* synthetic */ void r1(k360 k360Var) {
        k360Var.zze &= -33;
        k360Var.zzn = 0L;
    }

    public static /* synthetic */ void s(k360 k360Var, long j) {
        k360Var.zzf |= 32;
        k360Var.zzav = j;
    }

    public static /* synthetic */ void s1(k360 k360Var, int i) {
        k360Var.zze |= 1024;
        k360Var.zzs = i;
    }

    public static /* synthetic */ void t(k360 k360Var, String str) {
        str.getClass();
        k360Var.zzf |= 4;
        k360Var.zzar = str;
    }

    public static /* synthetic */ void t1(k360 k360Var, long j) {
        k360Var.zze |= 4;
        k360Var.zzk = j;
    }

    public static void u(k360 k360Var, ArrayList arrayList) {
        ks60 ks60VarA = k360Var.zzag;
        if (!((co60) ks60VarA).b) {
            ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
            k360Var.zzag = ks60VarA;
        }
        cr60.c(ks60VarA, arrayList);
    }

    public static /* synthetic */ void u1(k360 k360Var) {
        String str = Build.MODEL;
        str.getClass();
        k360Var.zze |= 256;
        k360Var.zzq = str;
    }

    public static /* synthetic */ void v(k360 k360Var, t260 t260Var) {
        k360Var.zzbp = t260Var;
        k360Var.zzf |= 16777216;
    }

    public static /* synthetic */ void w(k360 k360Var, w260 w260Var) {
        k360Var.zzbn = w260Var;
        k360Var.zzf |= 4194304;
    }

    public static /* synthetic */ void w1(k360 k360Var) {
        k360Var.zze &= -17;
        k360Var.zzm = 0L;
    }

    public static /* synthetic */ void x(k360 k360Var, c360 c360Var) {
        k360Var.N0();
        k360Var.zzh.add(c360Var);
    }

    public static /* synthetic */ void x1(k360 k360Var, long j) {
        k360Var.zzf |= 32768;
        k360Var.zzbg = j;
    }

    public static /* synthetic */ void y(k360 k360Var, r360 r360Var) {
        k360Var.O0();
        k360Var.zzi.add(r360Var);
    }

    public static /* synthetic */ void y1(k360 k360Var, String str) {
        str.getClass();
        k360Var.zze |= Level.ALL_INT;
        k360Var.zzao = str;
    }

    public static /* synthetic */ void z(k360 k360Var, boolean z) {
        k360Var.zzf |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        k360Var.zzbh = z;
    }

    public final String A() {
        return this.zzaa;
    }

    public final boolean A0() {
        return (this.zzf & 8192) != 0;
    }

    public final String B() {
        return this.zzt;
    }

    public final boolean B0() {
        return (this.zze & 4) != 0;
    }

    public final String C() {
        return this.zzv;
    }

    public final boolean C0() {
        return (this.zzf & 32768) != 0;
    }

    public final String D() {
        return this.zzbi;
    }

    public final boolean D0() {
        return (this.zze & 1024) != 0;
    }

    public final long D1() {
        return this.zzau;
    }

    public final String E() {
        return this.zzax;
    }

    public final boolean E0() {
        return (this.zze & 2) != 0;
    }

    public final String F() {
        return this.zzbk;
    }

    public final boolean F0() {
        return (this.zze & 32768) != 0;
    }

    public final String G() {
        return this.zzq;
    }

    public final int G0() {
        return this.zzac;
    }

    public final String H() {
        return this.zzao;
    }

    public final long H1() {
        return this.zzl;
    }

    public final String I() {
        return this.zzah;
    }

    public final String J() {
        return this.zzae;
    }

    public final String K() {
        return this.zzad;
    }

    public final long K1() {
        return this.zzw;
    }

    public final String L() {
        return this.zzp;
    }

    public final String M() {
        return this.zzo;
    }

    public final long M1() {
        return this.zzn;
    }

    public final String N() {
        return this.zzy;
    }

    public final void N0() {
        ks60 ks60Var = this.zzh;
        if (((co60) ks60Var).b) {
            return;
        }
        this.zzh = ks60Var.a(ks60Var.size() << 1);
    }

    public final String O() {
        return this.zzbd;
    }

    public final void O0() {
        ks60 ks60Var = this.zzi;
        if (((co60) ks60Var).b) {
            return;
        }
        this.zzi = ks60Var.a(ks60Var.size() << 1);
    }

    public final long O1() {
        return this.zzm;
    }

    public final String P() {
        return this.zzr;
    }

    public final int P0() {
        return this.zzbo;
    }

    public final ks60 Q() {
        return this.zzag;
    }

    public final long Q1() {
        return this.zzk;
    }

    public final ks60 R() {
        return this.zzh;
    }

    public final ks60 S() {
        return this.zzi;
    }

    public final long S1() {
        return this.zzbg;
    }

    public final boolean T() {
        return this.zzbh;
    }

    public final boolean U() {
        return this.zzbj;
    }

    public final long U1() {
        return this.zzj;
    }

    public final boolean V() {
        return this.zzz;
    }

    public final boolean W() {
        return this.zzaf;
    }

    public final int W0() {
        return this.zzh.size();
    }

    public final long W1() {
        return this.zzx;
    }

    public final boolean X() {
        return (this.zzf & 16777216) != 0;
    }

    public final t260 X1() {
        t260 t260Var = this.zzbp;
        return t260Var == null ? t260.z() : t260Var;
    }

    public final boolean Y() {
        return (this.zze & 33554432) != 0;
    }

    public final w260 Y1() {
        w260 w260Var = this.zzbn;
        return w260Var == null ? w260.p() : w260Var;
    }

    public final boolean Z() {
        return (this.zzf & 4194304) != 0;
    }

    public final int a0() {
        return this.zzai;
    }

    public final String a2() {
        return this.zzar;
    }

    public final r360 b0(int i) {
        return (r360) this.zzi.get(i);
    }

    public final int b1() {
        return this.zzg;
    }

    public final String b2() {
        return this.zzu;
    }

    @Override // defpackage.dr60
    public final Object c(int i) {
        eu60 r160Var;
        switch (z160.a[i - 1]) {
            case 1:
                return new k360();
            case 2:
                return new j360(zzc);
            case 3:
                return new nu60(zzc, "\u0004?\u0000\u0002\u0001P?\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9", new Object[]{"zze", "zzf", "zzg", "zzh", c360.class, "zzi", r360.class, "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzm", "zzaf", "zzag", y260.class, "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav", "zzaw", "zzax", "zzay", hx50.f, "zzaz", "zzba", "zzbb", "zzbc", "zzbd", "zzbe", "zzbf", "zzbg", "zzbh", "zzbi", "zzbj", "zzbk", "zzbl", "zzbm", "zzbn", "zzbo", "zzbp", "zzbq"});
            case 4:
                return zzc;
            case 5:
                eu60 eu60Var = zzd;
                if (eu60Var != null) {
                    return eu60Var;
                }
                synchronized (k360.class) {
                    try {
                        r160Var = zzd;
                        if (r160Var == null) {
                            r160Var = new r160((byte) 8);
                            zzd = r160Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return r160Var;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    public final int g1() {
        return this.zzaq;
    }

    public final boolean i0() {
        return (this.zze & ByteChannelKt.CHANNEL_MAX_SIZE) != 0;
    }

    public final boolean j0() {
        return (this.zze & 536870912) != 0;
    }

    public final boolean k0() {
        return (this.zzf & 131072) != 0;
    }

    public final boolean l0() {
        return (this.zzf & 128) != 0;
    }

    public final int l1() {
        return this.zzs;
    }

    public final int m() {
        return this.zzbl;
    }

    public final boolean m0() {
        return (this.zzf & 524288) != 0;
    }

    public final c360 n(int i) {
        return (c360) this.zzh.get(i);
    }

    public final boolean n0() {
        return (this.zzf & 8388608) != 0;
    }

    public final boolean o0() {
        return (this.zze & 524288) != 0;
    }

    public final boolean p0() {
        return (this.zze & Level.ALL_INT) != 0;
    }

    public final boolean q0() {
        return (this.zzf & 16) != 0;
    }

    public final int q1() {
        return this.zzi.size();
    }

    public final boolean r0() {
        return (this.zze & 8) != 0;
    }

    public final boolean s0() {
        return (this.zze & 16384) != 0;
    }

    public final boolean t0() {
        return (this.zzf & 262144) != 0;
    }

    public final boolean u0() {
        return (this.zze & 131072) != 0;
    }

    public final boolean v0() {
        return (this.zze & 32) != 0;
    }

    public final long v1() {
        return this.zzam;
    }

    public final boolean w0() {
        return (this.zze & 16) != 0;
    }

    public final boolean x0() {
        return (this.zze & 1) != 0;
    }

    public final boolean y0() {
        return (this.zzf & 2) != 0;
    }

    public final boolean z0() {
        return (this.zze & 8388608) != 0;
    }

    public final long z1() {
        return this.zzab;
    }
}
