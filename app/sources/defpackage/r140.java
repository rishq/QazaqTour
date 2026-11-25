package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r140 extends rh60 {
    private static final r140 zza;
    private static volatile qi60 zzb;
    private int zzc;
    private long zze;
    private long zzi;
    private long zzj;
    private long zzl;
    private int zzp;
    private String zzd = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzk = "";
    private String zzm = "";
    private String zzn = "";
    private zh60 zzo = ti60.f;

    static {
        r140 r140Var = new r140();
        zza = r140Var;
        rh60.m(r140.class, r140Var);
    }

    public static /* synthetic */ void A(r140 r140Var, String str) {
        str.getClass();
        r140Var.zzc |= 1;
        r140Var.zzd = str;
    }

    public static /* synthetic */ void B(r140 r140Var, String str) {
        r140Var.zzc |= 16;
        r140Var.zzh = str;
    }

    public static /* synthetic */ void C(r140 r140Var, String str) {
        r140Var.zzc |= 1024;
        r140Var.zzn = str;
    }

    public static /* synthetic */ void D(r140 r140Var, String str) {
        r140Var.zzc |= 8;
        r140Var.zzg = str;
    }

    public static /* synthetic */ void E(r140 r140Var, long j) {
        r140Var.zzc |= 2;
        r140Var.zze = j;
    }

    public static /* synthetic */ void F(r140 r140Var, String str) {
        str.getClass();
        r140Var.zzc |= 4;
        r140Var.zzf = str;
    }

    public static /* synthetic */ void G(r140 r140Var, int i) {
        r140Var.zzp = i - 1;
        r140Var.zzc |= 2048;
    }

    public static o140 z() {
        return (o140) zza.f();
    }

    @Override // defpackage.rh60
    public final Object v(qh60 qh60Var, rh60 rh60Var) {
        qi60 ph60Var;
        int iOrdinal = qh60Var.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return new ui60(zza, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\r᠌\u000b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", q140.class, "zzp", n140.c});
        }
        if (iOrdinal == 3) {
            return new r140();
        }
        if (iOrdinal == 4) {
            return new o140(zza);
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
        synchronized (r140.class) {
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
