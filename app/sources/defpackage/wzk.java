package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wzk {
    public static final wzk DownloadOnly;
    public static final wzk Selection;
    public static final /* synthetic */ wzk[] b;
    public static final /* synthetic */ yra c;

    static {
        wzk wzkVar = new wzk("Selection", 0);
        Selection = wzkVar;
        wzk wzkVar2 = new wzk("DownloadOnly", 1);
        DownloadOnly = wzkVar2;
        wzk[] wzkVarArr = {wzkVar, wzkVar2};
        b = wzkVarArr;
        c = new yra(wzkVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wzk valueOf(String str) {
        return (wzk) Enum.valueOf(wzk.class, str);
    }

    public static wzk[] values() {
        return (wzk[]) b.clone();
    }
}
