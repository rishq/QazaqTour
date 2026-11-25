package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ky40 {
    public static final /* synthetic */ ky40[] b;
    public static final ky40 zza;
    public static final ky40 zzb;
    public static final ky40 zzc;

    static {
        ky40 ky40Var = new ky40("ALL_CHECKS", 0);
        zza = ky40Var;
        ky40 ky40Var2 = new ky40("SKIP_COMPLIANCE_CHECK", 1);
        zzb = ky40Var2;
        ky40 ky40Var3 = new ky40("SKIP_SECURITY_CHECK", 2);
        ky40 ky40Var4 = new ky40("NO_CHECKS", 3);
        zzc = ky40Var4;
        b = new ky40[]{ky40Var, ky40Var2, ky40Var3, ky40Var4};
    }

    public static ky40[] values() {
        return (ky40[]) b.clone();
    }
}
