package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lan {
    public static final lan ANIMATE_HIDE_DISMISS_BUTTON;
    public static final lan ANIMATE_HIDE_ENTIRE_ROW;
    public static final lan ANIMATE_TO_SELECTED;
    public static final lan ANIMATE_TO_UNSELECTED;
    public static final /* synthetic */ lan[] b;
    public static final /* synthetic */ yra c;

    static {
        lan lanVar = new lan("ANIMATE_HIDE_DISMISS_BUTTON", 0);
        ANIMATE_HIDE_DISMISS_BUTTON = lanVar;
        lan lanVar2 = new lan("ANIMATE_HIDE_ENTIRE_ROW", 1);
        ANIMATE_HIDE_ENTIRE_ROW = lanVar2;
        lan lanVar3 = new lan("ANIMATE_TO_SELECTED", 2);
        ANIMATE_TO_SELECTED = lanVar3;
        lan lanVar4 = new lan("ANIMATE_TO_UNSELECTED", 3);
        ANIMATE_TO_UNSELECTED = lanVar4;
        lan[] lanVarArr = {lanVar, lanVar2, lanVar3, lanVar4};
        b = lanVarArr;
        c = new yra(lanVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static lan valueOf(String str) {
        return (lan) Enum.valueOf(lan.class, str);
    }

    public static lan[] values() {
        return (lan[]) b.clone();
    }
}
