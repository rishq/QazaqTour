package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a270 {
    public static final /* synthetic */ a270[] b;
    public static final a270 zza;
    public static final a270 zzb;
    public static final a270 zzc;
    public static final a270 zzd;

    static {
        a270 a270Var = new a270("SUCCESS", 0);
        zza = a270Var;
        a270 a270Var2 = new a270("PERMANENT_FAILURE", 1);
        zzb = a270Var2;
        a270 a270Var3 = new a270("RETRIABLE_FAILURE", 2);
        zzc = a270Var3;
        a270 a270Var4 = new a270("BUFFERED", 3);
        zzd = a270Var4;
        b = new a270[]{a270Var, a270Var2, a270Var3, a270Var4};
    }

    public static a270[] values() {
        return (a270[]) b.clone();
    }
}
