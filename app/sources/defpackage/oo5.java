package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oo5 {
    public static final oo5 MapButton;
    public static final oo5 TapAnywhereMenu;
    public static final /* synthetic */ oo5[] b;
    public static final /* synthetic */ yra c;

    static {
        oo5 oo5Var = new oo5("MapButton", 0);
        MapButton = oo5Var;
        oo5 oo5Var2 = new oo5("TapAnywhereMenu", 1);
        TapAnywhereMenu = oo5Var2;
        oo5[] oo5VarArr = {oo5Var, oo5Var2};
        b = oo5VarArr;
        c = new yra(oo5VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static oo5 valueOf(String str) {
        return (oo5) Enum.valueOf(oo5.class, str);
    }

    public static oo5[] values() {
        return (oo5[]) b.clone();
    }
}
