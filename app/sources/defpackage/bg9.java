package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bg9 {
    public static final bg9 ITEM_TO_PLACEHOLDER;
    public static final bg9 PLACEHOLDER_POSITION_CHANGE;
    public static final bg9 PLACEHOLDER_TO_ITEM;
    public static final /* synthetic */ bg9[] b;
    public static final /* synthetic */ yra c;

    static {
        bg9 bg9Var = new bg9("ITEM_TO_PLACEHOLDER", 0);
        ITEM_TO_PLACEHOLDER = bg9Var;
        bg9 bg9Var2 = new bg9("PLACEHOLDER_TO_ITEM", 1);
        PLACEHOLDER_TO_ITEM = bg9Var2;
        bg9 bg9Var3 = new bg9("PLACEHOLDER_POSITION_CHANGE", 2);
        PLACEHOLDER_POSITION_CHANGE = bg9Var3;
        bg9[] bg9VarArr = {bg9Var, bg9Var2, bg9Var3};
        b = bg9VarArr;
        c = new yra(bg9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bg9 valueOf(String str) {
        return (bg9) Enum.valueOf(bg9.class, str);
    }

    public static bg9[] values() {
        return (bg9[]) b.clone();
    }
}
