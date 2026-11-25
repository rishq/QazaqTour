package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sb50 {
    public static final /* synthetic */ sb50[] b;
    public static final sb50 zza;
    public static final sb50 zzb;
    public static final sb50 zzc;

    static {
        sb50 sb50Var = new sb50("AD_REQUESTED", 0);
        zza = sb50Var;
        sb50 sb50Var2 = new sb50("AD_LOADED", 1);
        zzb = sb50Var2;
        sb50 sb50Var3 = new sb50("AD_LOAD_FAILED", 2);
        zzc = sb50Var3;
        b = new sb50[]{sb50Var, sb50Var2, sb50Var3};
    }

    public static sb50[] values() {
        return (sb50[]) b.clone();
    }
}
