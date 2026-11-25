package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x140 extends rh60 {
    private static final x140 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private boolean zzd;
    private int zze = Level.TRACE_INT;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;

    static {
        x140 x140Var = new x140();
        zza = x140Var;
        rh60.m(x140.class, x140Var);
    }

    public static x140 A() {
        return zza;
    }

    public final boolean B() {
        return this.zzd;
    }

    public final boolean C() {
        return this.zzg;
    }

    public final boolean D() {
        return this.zzf;
    }

    public final boolean E() {
        return this.zzh;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0004\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0003င\u0001\u0004ဇ\u0002\u0005ဇ\u0003\u0006ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (iOrdinal == 3) {
            return new x140();
        }
        if (iOrdinal == 4) {
            return new p140(zza);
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
        synchronized (x140.class) {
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

    public final int z() {
        return this.zze;
    }
}
