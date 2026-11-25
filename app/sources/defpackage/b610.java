package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b610 {
    public static final b610 DisplayOriginalText;
    public static final b610 DisplayTranslatedText;
    public static final /* synthetic */ b610[] b;
    public static final /* synthetic */ yra c;

    static {
        b610 b610Var = new b610("DisplayOriginalText", 0);
        DisplayOriginalText = b610Var;
        b610 b610Var2 = new b610("DisplayTranslatedText", 1);
        DisplayTranslatedText = b610Var2;
        b610[] b610VarArr = {b610Var, b610Var2};
        b = b610VarArr;
        c = new yra(b610VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static b610 valueOf(String str) {
        return (b610) Enum.valueOf(b610.class, str);
    }

    public static b610[] values() {
        return (b610[]) b.clone();
    }
}
