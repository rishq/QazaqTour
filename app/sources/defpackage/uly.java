package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uly {
    public static final uly Filled;
    public static final uly Outlined;
    public static final /* synthetic */ uly[] b;
    public static final /* synthetic */ yra c;

    static {
        uly ulyVar = new uly("Filled", 0);
        Filled = ulyVar;
        uly ulyVar2 = new uly("Outlined", 1);
        Outlined = ulyVar2;
        uly[] ulyVarArr = {ulyVar, ulyVar2};
        b = ulyVarArr;
        c = new yra(ulyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static uly valueOf(String str) {
        return (uly) Enum.valueOf(uly.class, str);
    }

    public static uly[] values() {
        return (uly[]) b.clone();
    }
}
