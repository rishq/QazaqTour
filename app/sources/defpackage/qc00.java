package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qc00 {
    public static final oc00 Companion;
    public static final qc00 Download;
    public static final qc00 Downloaded;
    public static final qc00 Downloading;
    public static final qc00 Map;
    public static final qc00 Navigate;
    public static final qc00 Play;
    public static final qc00 PreviewRoute;
    public static final qc00 ShowMap;
    public static final qc00 Start;
    public static final qc00 Unknown;
    public static final /* synthetic */ qc00[] b;
    public static final /* synthetic */ yra c;

    static {
        qc00 qc00Var = new qc00("Unknown", 0);
        Unknown = qc00Var;
        qc00 qc00Var2 = new qc00("Download", 1);
        Download = qc00Var2;
        qc00 qc00Var3 = new qc00("Downloaded", 2);
        Downloaded = qc00Var3;
        qc00 qc00Var4 = new qc00("Downloading", 3);
        Downloading = qc00Var4;
        qc00 qc00Var5 = new qc00("Navigate", 4);
        Navigate = qc00Var5;
        qc00 qc00Var6 = new qc00("ShowMap", 5);
        ShowMap = qc00Var6;
        qc00 qc00Var7 = new qc00("Map", 6);
        Map = qc00Var7;
        qc00 qc00Var8 = new qc00("Play", 7);
        Play = qc00Var8;
        qc00 qc00Var9 = new qc00("PreviewRoute", 8);
        PreviewRoute = qc00Var9;
        qc00 qc00Var10 = new qc00("Start", 9);
        Start = qc00Var10;
        qc00[] qc00VarArr = {qc00Var, qc00Var2, qc00Var3, qc00Var4, qc00Var5, qc00Var6, qc00Var7, qc00Var8, qc00Var9, qc00Var10};
        b = qc00VarArr;
        c = new yra(qc00VarArr);
        Companion = new oc00();
    }

    public static wra getEntries() {
        return c;
    }

    public static qc00 valueOf(String str) {
        return (qc00) Enum.valueOf(qc00.class, str);
    }

    public static qc00[] values() {
        return (qc00[]) b.clone();
    }

    public final ww0 toAnalyticsEnum() {
        switch (pc00.a[ordinal()]) {
            case 1:
                return ww0.Unknown;
            case 2:
                return ww0.Download;
            case 3:
                return ww0.Downloaded;
            case 4:
                return ww0.Downloaded;
            case 5:
                return ww0.Navigate;
            case 6:
                return ww0.Map;
            case 7:
                return ww0.ShowMap;
            case 8:
                return ww0.Play;
            case 9:
                return ww0.PreviewRoute;
            case 10:
                return ww0.Start;
            default:
                k530.a();
                return null;
        }
    }
}
