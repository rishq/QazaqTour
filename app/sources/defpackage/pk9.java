package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pk9 {
    public static final /* synthetic */ pk9[] b;
    public static final pk9 html;
    public static final pk9 xml;

    static {
        pk9 pk9Var = new pk9("html", 0);
        html = pk9Var;
        pk9 pk9Var2 = new pk9("xml", 1);
        xml = pk9Var2;
        b = new pk9[]{pk9Var, pk9Var2};
    }

    public static pk9 valueOf(String str) {
        return (pk9) Enum.valueOf(pk9.class, str);
    }

    public static pk9[] values() {
        return (pk9[]) b.clone();
    }
}
