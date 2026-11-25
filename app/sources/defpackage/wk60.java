package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wk60 extends rh60 {
    private static final wk60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private ik60 zzf;
    private mk60 zzg;
    private int zzh;
    private int zzk;
    private byte zzm = 2;
    private String zze = "";
    private wh60 zzi = sh60.f;
    private String zzj = "";
    private zh60 zzl = ti60.f;

    static {
        wk60 wk60Var = new wk60();
        zza = wk60Var;
        rh60.m(wk60.class, wk60Var);
    }

    public static vk60 A() {
        return (vk60) zza.f();
    }

    public static void C(wk60 wk60Var, String str) {
        str.getClass();
        zh60 zh60VarG = wk60Var.zzl;
        if (!((sg60) zh60VarG).b) {
            int size = zh60VarG.size();
            zh60VarG = zh60VarG.g(size + size);
            wk60Var.zzl = zh60VarG;
        }
        zh60VarG.add(str);
    }

    public static /* synthetic */ void D(wk60 wk60Var, int i) {
        wk60Var.zzc |= 1;
        wk60Var.zzd = i;
    }

    public static /* synthetic */ void E(wk60 wk60Var, ik60 ik60Var) {
        wk60Var.zzf = ik60Var;
        wk60Var.zzc |= 4;
    }

    public static /* synthetic */ void F(wk60 wk60Var, String str) {
        str.getClass();
        wk60Var.zzc |= 2;
        wk60Var.zze = str;
    }

    public static /* synthetic */ void G(wk60 wk60Var, int i) {
        wk60Var.zzk = i - 1;
        wk60Var.zzc |= 64;
    }

    public final String B() {
        return this.zze;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        switch (qh60Var.ordinal()) {
            case 0:
                return Byte.valueOf(this.zzm);
            case 1:
                this.zzm = rh60Var == null ? (byte) 0 : (byte) 1;
                return null;
            case 2:
                return new ui60(zza, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\b᠌\u0006\t\u001a", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", pk60.f, "zzl"});
            case 3:
                return new wk60();
            case 4:
                return new vk60(zza);
            case 5:
                return zza;
            case 6:
                qi60 qi60Var = zzb;
                if (qi60Var != null) {
                    return qi60Var;
                }
                synchronized (wk60.class) {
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

    public final int z() {
        return this.zzl.size();
    }
}
