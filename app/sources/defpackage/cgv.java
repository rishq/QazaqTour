package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cgv {
    public static final cgv Left;
    public static final cgv Middle;
    public static final cgv Right;
    public static final /* synthetic */ cgv[] b;
    public static final /* synthetic */ yra c;

    static {
        cgv cgvVar = new cgv("Left", 0);
        Left = cgvVar;
        cgv cgvVar2 = new cgv("Middle", 1);
        Middle = cgvVar2;
        cgv cgvVar3 = new cgv("Right", 2);
        Right = cgvVar3;
        cgv[] cgvVarArr = {cgvVar, cgvVar2, cgvVar3};
        b = cgvVarArr;
        c = new yra(cgvVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static cgv valueOf(String str) {
        return (cgv) Enum.valueOf(cgv.class, str);
    }

    public static cgv[] values() {
        return (cgv[]) b.clone();
    }
}
