package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l4l {
    public static final l4l Measure;
    public static final l4l Sheet;
    public static final /* synthetic */ l4l[] b;
    public static final /* synthetic */ yra c;

    static {
        l4l l4lVar = new l4l("Measure", 0);
        Measure = l4lVar;
        l4l l4lVar2 = new l4l("Sheet", 1);
        Sheet = l4lVar2;
        l4l[] l4lVarArr = {l4lVar, l4lVar2};
        b = l4lVarArr;
        c = new yra(l4lVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static l4l valueOf(String str) {
        return (l4l) Enum.valueOf(l4l.class, str);
    }

    public static l4l[] values() {
        return (l4l[]) b.clone();
    }
}
