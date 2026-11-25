package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tg1 {
    public static final tg1 Clickable;
    public static final tg1 Link;
    public static final tg1 Paragraph;
    public static final tg1 Span;
    public static final tg1 String;
    public static final tg1 Url;
    public static final tg1 VerbatimTts;
    public static final /* synthetic */ tg1[] b;
    public static final /* synthetic */ yra c;

    static {
        tg1 tg1Var = new tg1("Paragraph", 0);
        Paragraph = tg1Var;
        tg1 tg1Var2 = new tg1("Span", 1);
        Span = tg1Var2;
        tg1 tg1Var3 = new tg1("VerbatimTts", 2);
        VerbatimTts = tg1Var3;
        tg1 tg1Var4 = new tg1("Url", 3);
        Url = tg1Var4;
        tg1 tg1Var5 = new tg1("Link", 4);
        Link = tg1Var5;
        tg1 tg1Var6 = new tg1("Clickable", 5);
        Clickable = tg1Var6;
        tg1 tg1Var7 = new tg1("String", 6);
        String = tg1Var7;
        tg1[] tg1VarArr = {tg1Var, tg1Var2, tg1Var3, tg1Var4, tg1Var5, tg1Var6, tg1Var7};
        b = tg1VarArr;
        c = new yra(tg1VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static tg1 valueOf(String str) {
        return (tg1) Enum.valueOf(tg1.class, str);
    }

    public static tg1[] values() {
        return (tg1[]) b.clone();
    }
}
