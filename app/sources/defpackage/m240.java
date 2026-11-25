package defpackage;

import ch.qos.logback.classic.Level;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m240 extends rh60 {
    private static final m240 zza;
    private static volatile qi60 zzb;
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private long zzE;
    private long zzI;
    private long zzJ;
    private long zzK;
    private long zzM;
    private o240 zzP;
    private e240 zzaG;
    private long zzaM;
    private b240 zzaP;
    private c240 zzaQ;
    private int zzaT;
    private long zzaU;
    private boolean zzaX;
    private long zzaZ;
    private g240 zzah;
    private i240 zzaj;
    private int zzau;
    private int zzav;
    private int zzaw;
    private int zzax;
    private u240 zzay;
    private t240 zzba;
    private int zzc;
    private int zzd;
    private int zze;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzu;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;
    private String zzf = "";
    private String zzg = "";
    private String zzv = "";
    private String zzF = "";
    private String zzG = "D";
    private String zzH = "";
    private String zzL = "";
    private long zzN = -1;
    private long zzO = -1;
    private long zzQ = -1;
    private long zzR = -1;
    private long zzS = -1;
    private long zzT = -1;
    private long zzU = -1;
    private long zzV = -1;
    private String zzW = "D";
    private String zzX = "D";
    private long zzY = -1;
    private int zzZ = 1000;
    private int zzaa = 1000;
    private long zzab = -1;
    private long zzac = -1;
    private long zzad = -1;
    private long zzae = -1;
    private long zzaf = -1;
    private int zzag = 1000;
    private zh60 zzai = rh60.g();
    private long zzak = -1;
    private long zzal = -1;
    private long zzam = -1;
    private long zzan = -1;
    private long zzao = -1;
    private long zzap = -1;
    private long zzaq = -1;
    private long zzar = -1;
    private String zzas = "D";
    private long zzat = -1;
    private long zzaz = -1;
    private int zzaA = 1000;
    private int zzaB = 1000;
    private String zzaC = "D";
    private zh60 zzaD = rh60.g();
    private int zzaE = 1000;
    private zh60 zzaF = rh60.g();
    private String zzaH = "";
    private long zzaI = -1;
    private long zzaJ = -1;
    private long zzaK = -1;
    private long zzaL = -1;
    private long zzaN = -1;
    private String zzaO = "";
    private long zzaR = -1;
    private long zzaS = -1;
    private String zzaV = "";
    private int zzaW = 2;
    private String zzaY = "";
    private long zzbb = -1;
    private String zzbc = "";

    static {
        m240 m240Var = new m240();
        zza = m240Var;
        rh60.m(m240.class, m240Var);
    }

    public static /* synthetic */ void A(m240 m240Var, String str) {
        str.getClass();
        m240Var.zzd |= 256;
        m240Var.zzX = str;
    }

    public static /* synthetic */ void A0(m240 m240Var, String str) {
        str.getClass();
        m240Var.zzd |= 128;
        m240Var.zzW = str;
    }

    public static /* synthetic */ void B(m240 m240Var, String str) {
        str.getClass();
        m240Var.zzc |= 4194304;
        m240Var.zzF = str;
    }

    public static /* synthetic */ void B0(m240 m240Var, long j) {
        m240Var.zzc |= 4;
        m240Var.zzh = j;
    }

    public static /* synthetic */ void C(m240 m240Var, long j) {
        m240Var.zzc |= ByteChannelKt.CHANNEL_MAX_SIZE;
        m240Var.zzD = j;
    }

    public static /* synthetic */ void C0(m240 m240Var, long j) {
        m240Var.zzd |= 2097152;
        m240Var.zzal = j;
    }

    public static /* synthetic */ void D(m240 m240Var, long j) {
        m240Var.zzc |= 1024;
        m240Var.zzp = j;
    }

    public static /* synthetic */ void D0(m240 m240Var, long j) {
        m240Var.zzc |= 32;
        m240Var.zzk = j;
    }

    public static /* synthetic */ void E(m240 m240Var, long j) {
        m240Var.zzc |= 2048;
        m240Var.zzu = j;
    }

    public static /* synthetic */ void E0(m240 m240Var, long j) {
        m240Var.zzc |= 16;
        m240Var.zzj = j;
    }

    public static /* synthetic */ void F(m240 m240Var, String str) {
        str.getClass();
        m240Var.zzc |= 1;
        m240Var.zzf = str;
    }

    public static /* synthetic */ void F0(m240 m240Var, String str) {
        str.getClass();
        m240Var.zzc |= 16777216;
        m240Var.zzH = str;
    }

    public static /* synthetic */ void G(m240 m240Var, long j) {
        m240Var.zzd |= 4194304;
        m240Var.zzam = j;
    }

    public static /* synthetic */ void G0(m240 m240Var, long j) {
        m240Var.zzd |= 32;
        m240Var.zzU = j;
    }

    public static /* synthetic */ void H(m240 m240Var, long j) {
        m240Var.zzc |= 524288;
        m240Var.zzC = j;
    }

    public static /* synthetic */ void H0(m240 m240Var, long j) {
        m240Var.zzd |= 4096;
        m240Var.zzab = j;
    }

    public static /* synthetic */ void I(m240 m240Var, long j) {
        m240Var.zzd |= 8388608;
        m240Var.zzan = j;
    }

    public static /* synthetic */ void I0(m240 m240Var, long j) {
        m240Var.zzd |= 8192;
        m240Var.zzac = j;
    }

    public static /* synthetic */ void J(m240 m240Var, long j) {
        m240Var.zzd |= 64;
        m240Var.zzV = j;
    }

    public static /* synthetic */ void J0(m240 m240Var, long j) {
        m240Var.zze |= 134217728;
        m240Var.zzaZ = j;
    }

    public static /* synthetic */ void K(m240 m240Var, long j) {
        m240Var.zzd |= 16;
        m240Var.zzT = j;
    }

    public static /* synthetic */ void K0(m240 m240Var, long j) {
        m240Var.zze |= 8192;
        m240Var.zzaL = j;
    }

    public static /* synthetic */ void L(m240 m240Var, long j) {
        m240Var.zzc |= Level.ALL_INT;
        m240Var.zzO = j;
    }

    public static /* synthetic */ void M(m240 m240Var, long j) {
        m240Var.zzd |= 8;
        m240Var.zzS = j;
    }

    public static /* synthetic */ void N(m240 m240Var, long j) {
        m240Var.zzd |= 4;
        m240Var.zzR = j;
    }

    public static /* synthetic */ void O(m240 m240Var, long j) {
        m240Var.zzc |= Pow2.MAX_POW2;
        m240Var.zzN = j;
    }

    public static /* synthetic */ void P(m240 m240Var, long j) {
        m240Var.zzc |= 32768;
        m240Var.zzy = j;
    }

    public static /* synthetic */ void Q(m240 m240Var, long j) {
        m240Var.zzd |= 2;
        m240Var.zzQ = j;
    }

    public static /* synthetic */ void R(m240 m240Var, long j) {
        m240Var.zzc |= 8192;
        m240Var.zzw = j;
    }

    public static /* synthetic */ void S(m240 m240Var, long j) {
        m240Var.zzc |= 16384;
        m240Var.zzx = j;
    }

    public static /* synthetic */ void T(m240 m240Var, long j) {
        m240Var.zzd |= 16384;
        m240Var.zzad = j;
    }

    public static /* synthetic */ void U(m240 m240Var, long j) {
        m240Var.zze |= 1024;
        m240Var.zzaI = j;
    }

    public static /* synthetic */ void V(m240 m240Var, g240 g240Var) {
        m240Var.zzah = g240Var;
        m240Var.zzd |= 262144;
    }

    public static /* synthetic */ void W(m240 m240Var, long j) {
        m240Var.zzc |= 67108864;
        m240Var.zzJ = j;
    }

    public static /* synthetic */ void X(m240 m240Var, long j) {
        m240Var.zzc |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        m240Var.zzz = j;
    }

    public static /* synthetic */ void Y(m240 m240Var, long j) {
        m240Var.zzc |= 2097152;
        m240Var.zzE = j;
    }

    public static z140 Z() {
        return (z140) zza.f();
    }

    public static /* synthetic */ void a0(m240 m240Var, long j) {
        m240Var.zzc |= 134217728;
        m240Var.zzK = j;
    }

    public static /* synthetic */ void b0(m240 m240Var, long j) {
        m240Var.zzc |= 33554432;
        m240Var.zzI = j;
    }

    public static /* synthetic */ void c0(m240 m240Var, long j) {
        m240Var.zzc |= 536870912;
        m240Var.zzM = j;
    }

    public static /* synthetic */ void d0(m240 m240Var, i240 i240Var) {
        m240Var.zzaj = i240Var;
        m240Var.zzd |= 524288;
    }

    public static /* synthetic */ void e0(m240 m240Var, String str) {
        str.getClass();
        m240Var.zzc |= 268435456;
        m240Var.zzL = str;
    }

    public static /* synthetic */ void h0(m240 m240Var, int i) {
        m240Var.zzaa = i - 1;
        m240Var.zzd |= 2048;
    }

    public static /* synthetic */ void i0(m240 m240Var, int i) {
        m240Var.zzag = i - 1;
        m240Var.zzd |= 131072;
    }

    public static /* synthetic */ void j0(m240 m240Var, int i) {
        m240Var.zzaB = i - 1;
        m240Var.zze |= 32;
    }

    public static /* synthetic */ void k0(m240 m240Var, int i) {
        m240Var.zzaT = i - 1;
        m240Var.zze |= 2097152;
    }

    public static /* synthetic */ void l0(m240 m240Var, int i) {
        m240Var.zzaA = i - 1;
        m240Var.zze |= 16;
    }

    public static /* synthetic */ void m0(m240 m240Var, int i) {
        m240Var.zzZ = i - 1;
        m240Var.zzd |= 1024;
    }

    public static m240 o0() {
        return zza;
    }

    public static m240 p0(byte[] bArr, jh60 jh60Var) {
        return (m240) rh60.r(zza, bArr, jh60Var);
    }

    public static /* synthetic */ void s0(m240 m240Var, g240 g240Var) {
        sg60 sg60Var = (sg60) m240Var.zzai;
        if (!sg60Var.d()) {
            m240Var.zzai = rh60.h(sg60Var);
        }
        m240Var.zzai.add(g240Var);
    }

    public static /* synthetic */ void u0(m240 m240Var, long j) {
        m240Var.zzd |= 67108864;
        m240Var.zzaq = j;
    }

    public static /* synthetic */ void v0(m240 m240Var, String str) {
        str.getClass();
        m240Var.zzd |= 268435456;
        m240Var.zzas = str;
    }

    public static /* synthetic */ void w0(m240 m240Var, long j) {
        m240Var.zzd |= 134217728;
        m240Var.zzar = j;
    }

    public static /* synthetic */ void x0(m240 m240Var, long j) {
        m240Var.zze |= 2048;
        m240Var.zzaJ = j;
    }

    public static /* synthetic */ void y0(m240 m240Var, String str) {
        str.getClass();
        m240Var.zze |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        m240Var.zzaO = str;
    }

    public static /* synthetic */ void z(m240 m240Var, long j) {
        m240Var.zze |= 4096;
        m240Var.zzaK = j;
    }

    public static /* synthetic */ void z0(m240 m240Var, String str) {
        str.getClass();
        m240Var.zzc |= 2;
        m240Var.zzg = str;
    }

    public final boolean f0() {
        return (this.zzc & 4194304) != 0;
    }

    public final boolean g0() {
        return (this.zze & 268435456) != 0;
    }

    public final t240 q0() {
        t240 t240Var = this.zzba;
        return t240Var == null ? t240.A() : t240Var;
    }

    public final String r0() {
        return this.zzF;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            n140 n140Var = n140.e;
            n140 n140Var2 = n140.j;
            return rh60.k(zza, "\u0001b\u0000\u0003\u0001Įb\u0000\u0003\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000bဂ\n\fဂ\u000b\rဈ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂV\u0016ဂ\u0014\u0017ဂ\u0015\u0018ဈW\u0019ဂ[\u001a᠌X\u001bဈ\u0016\u001cဇY\u001dဈ\u0018\u001eဈZ\u001fဂ\u0019 ဂ\u001a!ဂ\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဂ\u001f&ဉ 'ဂ!(ဂ\")ဂ#*ဂ$+\u001b,ဂ%-ဂ&.ဈ'/ဈ(0᠌*1᠌+2ဉ23ဂ,4ဂ-5ဂ.6ဂ/7ဂ08᠌19ဉ3:ဂ4;ဂ5<ဂ6=ဂ7>ဂ:?ဂ;@ဂ=A᠌>B᠌?Cဈ<D᠌AEဉBFဂCGဂ8Hဂ9I᠌DJဂ)Kဈ\u0017L᠌EMဈFN\u001bO᠌GP\u001bQဉHRဈISဂJTဂKUဂLVဂMWဂNXဂOYဈPZဉQ[ဉR\\ဂS]ဂT^᠌U_᠌@Éဉ\\ĭဂ]Įဈ^", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzaU", "zzD", "zzE", "zzaV", "zzaZ", "zzaW", n140Var, "zzF", "zzaX", "zzH", "zzaY", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzai", g240.class, "zzU", "zzV", "zzW", "zzX", "zzZ", n140Var2, "zzaa", n140Var2, "zzah", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", n140Var2, "zzaj", "zzak", "zzal", "zzam", "zzan", "zzaq", "zzar", "zzat", "zzau", n140.i, "zzav", n140.k, "zzas", "zzax", n140.d, "zzay", "zzaz", "zzao", "zzap", "zzaA", n140Var2, "zzY", "zzG", "zzaB", n140Var2, "zzaC", "zzaD", d240.class, "zzaE", n140Var2, "zzaF", a240.class, "zzaG", "zzaH", "zzaI", "zzaJ", "zzaK", "zzaL", "zzaM", "zzaN", "zzaO", "zzaP", "zzaQ", "zzaR", "zzaS", "zzaT", n140.h, "zzaw", n140.f, "zzba", "zzbb", "zzbc"});
        }
        if (iOrdinal == 3) {
            return new m240();
        }
        if (iOrdinal == 4) {
            return new z140();
        }
        if (iOrdinal == 5) {
            return zza;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzb;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (m240.class) {
            try {
                ph60Var = zzb;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzb = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }
}
