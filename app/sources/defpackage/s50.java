package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s50 {
    public static final s50 MapBoxInitialSupport;
    public static final s50 MapBoxUpgradeAndMapDownloaderRefactor2024;
    public static final /* synthetic */ s50[] b;
    public static final /* synthetic */ yra c;

    static {
        s50 s50Var = new s50("MapBoxInitialSupport", 0);
        MapBoxInitialSupport = s50Var;
        s50 s50Var2 = new s50("MapBoxUpgradeAndMapDownloaderRefactor2024", 1);
        MapBoxUpgradeAndMapDownloaderRefactor2024 = s50Var2;
        s50[] s50VarArr = {s50Var, s50Var2};
        b = s50VarArr;
        c = new yra(s50VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static s50 valueOf(String str) {
        return (s50) Enum.valueOf(s50.class, str);
    }

    public static s50[] values() {
        return (s50[]) b.clone();
    }
}
