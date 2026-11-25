package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e6l {
    public static final e6l Expanded;
    public static final e6l HalfExpanded;
    public static final e6l Hidden;
    public static final /* synthetic */ e6l[] b;
    public static final /* synthetic */ yra c;

    static {
        e6l e6lVar = new e6l("Hidden", 0);
        Hidden = e6lVar;
        e6l e6lVar2 = new e6l("Expanded", 1);
        Expanded = e6lVar2;
        e6l e6lVar3 = new e6l("HalfExpanded", 2);
        HalfExpanded = e6lVar3;
        e6l[] e6lVarArr = {e6lVar, e6lVar2, e6lVar3};
        b = e6lVarArr;
        c = new yra(e6lVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static e6l valueOf(String str) {
        return (e6l) Enum.valueOf(e6l.class, str);
    }

    public static e6l[] values() {
        return (e6l[]) b.clone();
    }
}
