package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e7w {
    public static final e7w Results;
    public static final e7w WaypointCategoryPicker;
    public static final e7w WaypointEditor;
    public static final e7w WaypointPage;
    public static final /* synthetic */ e7w[] b;
    public static final /* synthetic */ yra c;

    static {
        e7w e7wVar = new e7w("Results", 0);
        Results = e7wVar;
        e7w e7wVar2 = new e7w("WaypointPage", 1);
        WaypointPage = e7wVar2;
        e7w e7wVar3 = new e7w("WaypointEditor", 2);
        WaypointEditor = e7wVar3;
        e7w e7wVar4 = new e7w("WaypointCategoryPicker", 3);
        WaypointCategoryPicker = e7wVar4;
        e7w[] e7wVarArr = {e7wVar, e7wVar2, e7wVar3, e7wVar4};
        b = e7wVarArr;
        c = new yra(e7wVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static e7w valueOf(String str) {
        return (e7w) Enum.valueOf(e7w.class, str);
    }

    public static e7w[] values() {
        return (e7w[]) b.clone();
    }
}
