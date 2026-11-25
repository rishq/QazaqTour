package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i170 {
    public static final /* synthetic */ i170[] b;
    public static final i170 zza;
    public static final i170 zzb;
    public static final i170 zzc;
    public static final i170 zzd;
    public static final i170 zze;

    static {
        i170 i170Var = new i170("DEBUG", 0);
        zza = i170Var;
        i170 i170Var2 = new i170("ERROR", 1);
        zzb = i170Var2;
        i170 i170Var3 = new i170("INFO", 2);
        zzc = i170Var3;
        i170 i170Var4 = new i170("VERBOSE", 3);
        zzd = i170Var4;
        i170 i170Var5 = new i170("WARN", 4);
        zze = i170Var5;
        b = new i170[]{i170Var, i170Var2, i170Var3, i170Var4, i170Var5};
    }

    public static i170[] values() {
        return (i170[]) b.clone();
    }

    public static i170 zza(int i) {
        if (i == 2) {
            return zzd;
        }
        if (i == 3) {
            return zza;
        }
        if (i != 5) {
            return i != 6 ? zzc : zzb;
        }
        return zze;
    }
}
