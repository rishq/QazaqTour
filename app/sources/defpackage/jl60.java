package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jl60 extends rh60 {
    private static final jl60 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private int zzf = 4;
    private zh60 zzg;
    private String zzh;
    private String zzi;
    private boolean zzj;
    private double zzk;
    private zh60 zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private boolean zzu;

    static {
        jl60 jl60Var = new jl60();
        zza = jl60Var;
        rh60.m(jl60.class, jl60Var);
    }

    public jl60() {
        ti60 ti60Var = ti60.f;
        this.zzg = ti60Var;
        this.zzh = "";
        this.zzi = "";
        this.zzl = ti60Var;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0002\u0003\u001a\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007က\u0006\b\u001b\tဈ\u0001\n᠌\u0007\u000bဇ\b\fဇ\t\rဇ\n\u000eဇ\u000b", new Object[]{"zzc", "zzd", "zzf", pk60.k, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", il60.class, "zze", "zzm", pk60.j, "zzn", "zzo", "zzp", "zzu"});
        }
        if (iOrdinal == 3) {
            return new jl60();
        }
        if (iOrdinal == 4) {
            return new dl60(zza);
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
        synchronized (jl60.class) {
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
