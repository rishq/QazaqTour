package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class stu {
    public static final stu BottomBar;
    public static final stu Fab;
    public static final stu MainContent;
    public static final stu Snackbar;
    public static final stu TopBar;
    public static final /* synthetic */ stu[] b;
    public static final /* synthetic */ yra c;

    static {
        stu stuVar = new stu("TopBar", 0);
        TopBar = stuVar;
        stu stuVar2 = new stu("MainContent", 1);
        MainContent = stuVar2;
        stu stuVar3 = new stu("Snackbar", 2);
        Snackbar = stuVar3;
        stu stuVar4 = new stu("Fab", 3);
        Fab = stuVar4;
        stu stuVar5 = new stu("BottomBar", 4);
        BottomBar = stuVar5;
        stu[] stuVarArr = {stuVar, stuVar2, stuVar3, stuVar4, stuVar5};
        b = stuVarArr;
        c = new yra(stuVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static stu valueOf(String str) {
        return (stu) Enum.valueOf(stu.class, str);
    }

    public static stu[] values() {
        return (stu[]) b.clone();
    }
}
