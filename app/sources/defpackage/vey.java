package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vey {
    public static final vey Download;
    public static final vey DownloadedIndicator;
    public static final vey Map;
    public static final vey Save;
    public static final vey SavedHeart;
    public static final vey Start;
    public static final /* synthetic */ vey[] b;
    public static final /* synthetic */ yra c;

    static {
        vey veyVar = new vey("Save", 0);
        Save = veyVar;
        vey veyVar2 = new vey("SavedHeart", 1);
        SavedHeart = veyVar2;
        vey veyVar3 = new vey("Download", 2);
        Download = veyVar3;
        vey veyVar4 = new vey("DownloadedIndicator", 3);
        DownloadedIndicator = veyVar4;
        vey veyVar5 = new vey("Start", 4);
        Start = veyVar5;
        vey veyVar6 = new vey("Map", 5);
        Map = veyVar6;
        vey[] veyVarArr = {veyVar, veyVar2, veyVar3, veyVar4, veyVar5, veyVar6};
        b = veyVarArr;
        c = new yra(veyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vey valueOf(String str) {
        return (vey) Enum.valueOf(vey.class, str);
    }

    public static vey[] values() {
        return (vey[]) b.clone();
    }
}
