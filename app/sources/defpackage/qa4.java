package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qa4 {
    public static final qa4 Horizontal;
    public static final qa4 Vertical;
    public static final /* synthetic */ qa4[] b;
    public static final /* synthetic */ yra c;

    static {
        qa4 qa4Var = new qa4("Vertical", 0);
        Vertical = qa4Var;
        qa4 qa4Var2 = new qa4("Horizontal", 1);
        Horizontal = qa4Var2;
        qa4[] qa4VarArr = {qa4Var, qa4Var2};
        b = qa4VarArr;
        c = new yra(qa4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qa4 valueOf(String str) {
        return (qa4) Enum.valueOf(qa4.class, str);
    }

    public static qa4[] values() {
        return (qa4[]) b.clone();
    }
}
