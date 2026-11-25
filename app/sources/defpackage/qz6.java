package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qz6 {
    public static final qz6 Content;
    public static final qz6 Measure;
    public static final /* synthetic */ qz6[] b;
    public static final /* synthetic */ yra c;

    static {
        qz6 qz6Var = new qz6("Measure", 0);
        Measure = qz6Var;
        qz6 qz6Var2 = new qz6("Content", 1);
        Content = qz6Var2;
        qz6[] qz6VarArr = {qz6Var, qz6Var2};
        b = qz6VarArr;
        c = new yra(qz6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qz6 valueOf(String str) {
        return (qz6) Enum.valueOf(qz6.class, str);
    }

    public static qz6[] values() {
        return (qz6[]) b.clone();
    }
}
