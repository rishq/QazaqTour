package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g240 extends rh60 {
    private static final g240 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private long zzw;
    private long zzx;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private int zzj = 1000;
    private long zzk = -1;
    private long zzl = -1;
    private long zzm = -1;
    private int zzn = 1000;
    private long zzo = -1;
    private long zzp = -1;
    private long zzu = -1;
    private long zzv = -1;
    private long zzy = -1;
    private long zzz = -1;
    private long zzA = -1;
    private long zzB = -1;

    static {
        g240 g240Var = new g240();
        zza = g240Var;
        rh60.m(g240.class, g240Var);
    }

    public static /* synthetic */ void A(g240 g240Var) {
        g240Var.zzc &= -9;
        g240Var.zzg = -1L;
    }

    public static /* synthetic */ void B(g240 g240Var, long j) {
        g240Var.zzc |= 8;
        g240Var.zzg = j;
    }

    public static /* synthetic */ void C(g240 g240Var, long j) {
        g240Var.zzc |= 32;
        g240Var.zzi = j;
    }

    public static /* synthetic */ void D(g240 g240Var, long j) {
        g240Var.zzc |= 4096;
        g240Var.zzp = j;
    }

    public static /* synthetic */ void E(g240 g240Var, long j) {
        g240Var.zzc |= 512;
        g240Var.zzm = j;
    }

    public static /* synthetic */ void F(g240 g240Var, long j) {
        g240Var.zzc |= 2048;
        g240Var.zzo = j;
    }

    public static /* synthetic */ void G(g240 g240Var, long j) {
        g240Var.zzc |= 4;
        g240Var.zzf = j;
    }

    public static /* synthetic */ void H(g240 g240Var, long j) {
        g240Var.zzc |= 16;
        g240Var.zzh = j;
    }

    public static /* synthetic */ void I(g240 g240Var, long j) {
        g240Var.zzc |= 128;
        g240Var.zzk = j;
    }

    public static /* synthetic */ void J(g240 g240Var, long j) {
        g240Var.zzc |= 131072;
        g240Var.zzy = j;
    }

    public static /* synthetic */ void K(g240 g240Var, long j) {
        g240Var.zzc |= 1;
        g240Var.zzd = j;
    }

    public static /* synthetic */ void L(g240 g240Var, long j) {
        g240Var.zzc |= 262144;
        g240Var.zzz = j;
    }

    public static /* synthetic */ void M(g240 g240Var, long j) {
        g240Var.zzc |= 2;
        g240Var.zze = j;
    }

    public static /* synthetic */ void N(g240 g240Var, long j) {
        g240Var.zzc |= 256;
        g240Var.zzl = j;
    }

    public static /* synthetic */ void O(g240 g240Var, long j) {
        g240Var.zzc |= 32768;
        g240Var.zzw = j;
    }

    public static /* synthetic */ void P(g240 g240Var, long j) {
        g240Var.zzc |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        g240Var.zzx = j;
    }

    public static /* synthetic */ void Q(g240 g240Var, long j) {
        g240Var.zzc |= 8192;
        g240Var.zzu = j;
    }

    public static /* synthetic */ void R(g240 g240Var, long j) {
        g240Var.zzc |= 16384;
        g240Var.zzv = j;
    }

    public static /* synthetic */ void S(g240 g240Var, int i) {
        g240Var.zzn = i - 1;
        g240Var.zzc |= 1024;
    }

    public static /* synthetic */ void T(g240 g240Var, int i) {
        g240Var.zzj = i - 1;
        g240Var.zzc |= 64;
    }

    public static f240 z() {
        return (f240) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            n140 n140Var = n140.j;
            return new ui60(zza, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000b᠌\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", n140Var, "zzk", "zzl", "zzm", "zzn", n140Var, "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB"});
        }
        if (iOrdinal == 3) {
            return new g240();
        }
        if (iOrdinal == 4) {
            return new f240(zza);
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
        synchronized (g240.class) {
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
