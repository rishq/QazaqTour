package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ik60 extends rh60 {
    private static final ik60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private hk60 zzd;
    private bh60 zzf;
    private bh60 zzg;
    private int zzh;
    private byte zzi = 2;
    private zh60 zze = ti60.f;

    static {
        ik60 ik60Var = new ik60();
        zza = ik60Var;
        rh60.m(ik60.class, ik60Var);
    }

    public ik60() {
        xg60 xg60Var = bh60.c;
        this.zzf = xg60Var;
        this.zzg = xg60Var;
    }

    public static void A(ik60 ik60Var, fk60 fk60Var) {
        zh60 zh60VarG = ik60Var.zze;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            ik60Var.zze = zh60VarG;
        }
        zh60VarG.add(fk60Var);
    }

    public static gk60 z() {
        return (gk60) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        switch (qh60Var.ordinal()) {
            case 0:
                return Byte.valueOf(this.zzi);
            case 1:
                this.zzi = rh60Var == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return new ui60(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zzc", "zzd", "zze", fk60.class, "zzf", "zzg", "zzh"});
            case 3:
                return new ik60();
            case 4:
                return new gk60(zza);
            case 5:
                return zza;
            case 6:
                qi60 qi60Var = zzb;
                if (qi60Var != null) {
                    return qi60Var;
                }
                synchronized (ik60.class) {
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
