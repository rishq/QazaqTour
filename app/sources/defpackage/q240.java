package defpackage;

import com.google.android.gms.internal.ads.zzgwz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q240 extends rh60 {
    private static final q240 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private bh60 zzd;
    private bh60 zze;
    private bh60 zzf;
    private bh60 zzg;

    static {
        q240 q240Var = new q240();
        zza = q240Var;
        rh60.m(q240.class, q240Var);
    }

    public q240() {
        xg60 xg60Var = bh60.c;
        this.zzd = xg60Var;
        this.zze = xg60Var;
        this.zzf = xg60Var;
        this.zzg = xg60Var;
    }

    public static q240 A(byte[] bArr, jh60 jh60Var) throws zzgwz {
        rh60 rh60VarX = rh60.x(zza, bArr, bArr.length, jh60Var);
        rh60.w(rh60VarX);
        return (q240) rh60VarX;
    }

    public static /* synthetic */ void F(q240 q240Var, xg60 xg60Var) {
        q240Var.zzc |= 1;
        q240Var.zzd = xg60Var;
    }

    public static /* synthetic */ void G(q240 q240Var, xg60 xg60Var) {
        q240Var.zzc |= 2;
        q240Var.zze = xg60Var;
    }

    public static /* synthetic */ void H(q240 q240Var, xg60 xg60Var) {
        q240Var.zzc |= 8;
        q240Var.zzg = xg60Var;
    }

    public static /* synthetic */ void I(q240 q240Var, xg60 xg60Var) {
        q240Var.zzc |= 4;
        q240Var.zzf = xg60Var;
    }

    public static p240 z() {
        return (p240) zza.f();
    }

    public final bh60 B() {
        return this.zzd;
    }

    public final bh60 C() {
        return this.zze;
    }

    public final bh60 D() {
        return this.zzg;
    }

    public final bh60 E() {
        return this.zzf;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
        }
        if (iOrdinal == 3) {
            return new q240();
        }
        if (iOrdinal == 4) {
            return new p240(zza);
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
        synchronized (q240.class) {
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
