package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l840 extends rh60 {
    public static final int zza = 7;
    public static final int zzb = 8;
    public static final int zzc = 9;
    public static final int zzd = 10;
    public static final int zze = 11;
    public static final int zzf = 12;
    public static final int zzg = 13;
    public static final int zzh = 14;
    public static final int zzi = 15;
    public static final int zzj = 16;
    public static final int zzk = 17;
    private static final l840 zzl;
    private static volatile qi60 zzm;
    private na40 zzA;
    private oa40 zzB;
    private zh60 zzC;
    private int zzn;
    private int zzo;
    private int zzp = 1000;
    private aa40 zzu;
    private ca40 zzv;
    private zh60 zzw;
    private da40 zzx;
    private w840 zzy;
    private q840 zzz;

    static {
        l840 l840Var = new l840();
        zzl = l840Var;
        rh60.m(l840.class, l840Var);
    }

    public l840() {
        ti60 ti60Var = ti60.f;
        this.zzw = ti60Var;
        this.zzC = ti60Var;
    }

    public static l840 C() {
        return zzl;
    }

    public final void A(j840 j840Var) {
        this.zzo = j840Var.zza();
        this.zzn |= 1;
    }

    public final void B(ca40 ca40Var) {
        this.zzv = ca40Var;
        this.zzn |= 8;
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zzl, "\u0004\u000b\u0000\u0001\u0007\u0011\u000b\u0000\u0002\u0000\u0007᠌\u0000\b᠌\u0001\tဉ\u0002\nဉ\u0003\u000b\u001b\fဉ\u0004\rဉ\u0005\u000eဉ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011\u001b", new Object[]{"zzn", "zzo", j840.zze(), "zzp", ia40.zze(), "zzu", "zzv", "zzw", z940.class, "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", d940.class});
        }
        if (iOrdinal == 3) {
            return new l840();
        }
        if (iOrdinal == 4) {
            return new k840(zzl);
        }
        if (iOrdinal == 5) {
            return zzl;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        qi60 qi60Var = zzm;
        if (qi60Var != null) {
            return qi60Var;
        }
        synchronized (l840.class) {
            try {
                ph60Var = zzm;
                if (ph60Var == null) {
                    ph60Var = new ph60();
                    zzm = ph60Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ph60Var;
    }

    public final ca40 z() {
        ca40 ca40Var = this.zzv;
        return ca40Var == null ? ca40.A() : ca40Var;
    }
}
