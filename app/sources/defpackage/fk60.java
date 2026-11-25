package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fk60 extends rh60 {
    private static final fk60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private bh60 zzd;
    private bh60 zze;
    private byte zzf = 2;

    static {
        fk60 fk60Var = new fk60();
        zza = fk60Var;
        rh60.m(fk60.class, fk60Var);
    }

    public fk60() {
        xg60 xg60Var = bh60.c;
        this.zzd = xg60Var;
        this.zze = xg60Var;
    }

    public static /* synthetic */ void A(fk60 fk60Var, xg60 xg60Var) {
        fk60Var.zzc |= 1;
        fk60Var.zzd = xg60Var;
    }

    public static /* synthetic */ void B(fk60 fk60Var, xg60 xg60Var) {
        fk60Var.zzc |= 2;
        fk60Var.zze = xg60Var;
    }

    public static ek60 z() {
        return (ek60) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        switch (qh60Var.ordinal()) {
            case 0:
                return Byte.valueOf(this.zzf);
            case 1:
                this.zzf = rh60Var == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return new ui60(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 3:
                return new fk60();
            case 4:
                return new ek60(zza);
            case 5:
                return zza;
            case 6:
                qi60 qi60Var = zzb;
                if (qi60Var != null) {
                    return qi60Var;
                }
                synchronized (fk60.class) {
                    try {
                        ph60Var = zzb;
                        if (ph60Var == null) {
                            ph60Var = new ph60();
                            zzb = ph60Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return ph60Var;
            default:
                throw null;
        }
    }
}
