package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sq60 {
    public static final /* synthetic */ sq60[] b;
    public static final sq60 zza;
    public static final sq60 zzb;
    public static final sq60 zzc;
    public static final sq60 zzd;

    static {
        sq60 sq60Var = new sq60("SCALAR", 0);
        zza = sq60Var;
        sq60 sq60Var2 = new sq60("VECTOR", 1);
        zzb = sq60Var2;
        sq60 sq60Var3 = new sq60("PACKED_VECTOR", 2);
        zzc = sq60Var3;
        sq60 sq60Var4 = new sq60("MAP", 3);
        zzd = sq60Var4;
        b = new sq60[]{sq60Var, sq60Var2, sq60Var3, sq60Var4};
    }

    public static sq60[] values() {
        return (sq60[]) b.clone();
    }
}
