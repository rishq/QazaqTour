package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mk60 extends rh60 {
    private static final mk60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private jk60 zzd;
    private bh60 zzf;
    private bh60 zzg;
    private int zzh;
    private bh60 zzi;
    private byte zzj = 2;
    private zh60 zze = ti60.f;

    static {
        mk60 mk60Var = new mk60();
        zza = mk60Var;
        rh60.m(mk60.class, mk60Var);
    }

    public mk60() {
        xg60 xg60Var = bh60.c;
        this.zzf = xg60Var;
        this.zzg = xg60Var;
        this.zzi = xg60Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        switch (qh60Var.ordinal()) {
            case 0:
                return Byte.valueOf(this.zzj);
            case 1:
                this.zzj = rh60Var == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return new ui60(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zzc", "zzd", "zze", fk60.class, "zzf", "zzg", "zzh", "zzi"});
            case 3:
                return new mk60();
            case 4:
                return new la40(zza);
            case 5:
                return zza;
            case 6:
                qi60 qi60Var = zzb;
                if (qi60Var != null) {
                    return qi60Var;
                }
                synchronized (mk60.class) {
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
