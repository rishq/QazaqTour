package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hg20 {
    public static final hg20 Bottom;
    public static final hg20 Top;
    public static final /* synthetic */ hg20[] b;
    public static final /* synthetic */ yra c;

    static {
        hg20 hg20Var = new hg20("Top", 0);
        Top = hg20Var;
        hg20 hg20Var2 = new hg20("Bottom", 1);
        Bottom = hg20Var2;
        hg20[] hg20VarArr = {hg20Var, hg20Var2};
        b = hg20VarArr;
        c = new yra(hg20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static hg20 valueOf(String str) {
        return (hg20) Enum.valueOf(hg20.class, str);
    }

    public static hg20[] values() {
        return (hg20[]) b.clone();
    }
}
