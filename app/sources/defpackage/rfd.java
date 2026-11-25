package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rfd {
    public static final rfd Clip;
    public static final rfd ExpandIndicator;
    public static final rfd ExpandOrCollapseIndicator;
    public static final rfd Visible;
    public static final /* synthetic */ rfd[] b;
    public static final /* synthetic */ yra c;

    static {
        rfd rfdVar = new rfd("Visible", 0);
        Visible = rfdVar;
        rfd rfdVar2 = new rfd("Clip", 1);
        Clip = rfdVar2;
        rfd rfdVar3 = new rfd("ExpandIndicator", 2);
        ExpandIndicator = rfdVar3;
        rfd rfdVar4 = new rfd("ExpandOrCollapseIndicator", 3);
        ExpandOrCollapseIndicator = rfdVar4;
        rfd[] rfdVarArr = {rfdVar, rfdVar2, rfdVar3, rfdVar4};
        b = rfdVarArr;
        c = new yra(rfdVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rfd valueOf(String str) {
        return (rfd) Enum.valueOf(rfd.class, str);
    }

    public static rfd[] values() {
        return (rfd[]) b.clone();
    }
}
