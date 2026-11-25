package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fg9 {
    public static final fg9 ELEVATION;
    public static final fg9 HACCURACY;
    public static final fg9 LATITUDE;
    public static final fg9 LONGITUDE;
    public static final fg9 REFERENCE_INDEX;
    public static final fg9 TIMESTAMP;
    public static final /* synthetic */ fg9[] b;
    public static final /* synthetic */ yra c;

    static {
        fg9 fg9Var = new fg9("LATITUDE", 0);
        LATITUDE = fg9Var;
        fg9 fg9Var2 = new fg9("LONGITUDE", 1);
        LONGITUDE = fg9Var2;
        fg9 fg9Var3 = new fg9("ELEVATION", 2);
        ELEVATION = fg9Var3;
        fg9 fg9Var4 = new fg9("TIMESTAMP", 3);
        TIMESTAMP = fg9Var4;
        fg9 fg9Var5 = new fg9("HACCURACY", 4);
        HACCURACY = fg9Var5;
        fg9 fg9Var6 = new fg9("REFERENCE_INDEX", 5);
        REFERENCE_INDEX = fg9Var6;
        fg9[] fg9VarArr = {fg9Var, fg9Var2, fg9Var3, fg9Var4, fg9Var5, fg9Var6};
        b = fg9VarArr;
        c = new yra(fg9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fg9 valueOf(String str) {
        return (fg9) Enum.valueOf(fg9.class, str);
    }

    public static fg9[] values() {
        return (fg9[]) b.clone();
    }
}
