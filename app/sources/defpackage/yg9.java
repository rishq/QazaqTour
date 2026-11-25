package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yg9 {
    public static final yg9 Button;
    public static final yg9 Legacy;
    public static final yg9 Link;
    public static final /* synthetic */ yg9[] b;
    public static final /* synthetic */ yra c;

    static {
        yg9 yg9Var = new yg9("Link", 0);
        Link = yg9Var;
        yg9 yg9Var2 = new yg9("Button", 1);
        Button = yg9Var2;
        yg9 yg9Var3 = new yg9("Legacy", 2);
        Legacy = yg9Var3;
        yg9[] yg9VarArr = {yg9Var, yg9Var2, yg9Var3};
        b = yg9VarArr;
        c = new yra(yg9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static yg9 valueOf(String str) {
        return (yg9) Enum.valueOf(yg9.class, str);
    }

    public static yg9[] values() {
        return (yg9[]) b.clone();
    }
}
