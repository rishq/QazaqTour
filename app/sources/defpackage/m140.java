package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m140 extends rh60 {
    private static final m140 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private int zzd;
    private boolean zzg;
    private x140 zzi;
    private y140 zzj;
    private boolean zzk;
    private boolean zze = true;
    private String zzf = "unknown_host";
    private boolean zzh = true;

    static {
        m140 m140Var = new m140();
        zza = m140Var;
        rh60.m(m140.class, m140Var);
    }

    public static /* synthetic */ void D(m140 m140Var, boolean z) {
        m140Var.zzc |= 8;
        m140Var.zzg = z;
    }

    public static /* synthetic */ void E(m140 m140Var, String str) {
        str.getClass();
        m140Var.zzc |= 4;
        m140Var.zzf = str;
    }

    public static l140 z() {
        return (l140) zza.f();
    }

    public final x140 A() {
        x140 x140Var = this.zzi;
        return x140Var == null ? x140.A() : x140Var;
    }

    public final void B() {
        if (this.zzj == null) {
            int i = y140.zza;
        }
    }

    public final String C() {
        return this.zzf;
    }

    public final boolean F() {
        return this.zzg;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", n140.b, "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (iOrdinal == 3) {
            return new m140();
        }
        if (iOrdinal == 4) {
            return new l140(zza);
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
        synchronized (m140.class) {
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
