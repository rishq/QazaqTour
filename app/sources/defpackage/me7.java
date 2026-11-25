package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class me7 {
    public static final me7 COLLAPSED;
    public static final me7 EXPANDED;
    public static final /* synthetic */ me7[] b;
    public static final /* synthetic */ yra c;

    static {
        me7 me7Var = new me7("EXPANDED", 0);
        EXPANDED = me7Var;
        me7 me7Var2 = new me7("COLLAPSED", 1);
        COLLAPSED = me7Var2;
        me7[] me7VarArr = {me7Var, me7Var2};
        b = me7VarArr;
        c = new yra(me7VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static me7 valueOf(String str) {
        return (me7) Enum.valueOf(me7.class, str);
    }

    public static me7[] values() {
        return (me7[]) b.clone();
    }
}
