package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class leo {
    public static final leo MainLine;
    public static final leo Outline;
    public static final /* synthetic */ leo[] b;
    public static final /* synthetic */ yra c;

    static {
        leo leoVar = new leo("Outline", 0);
        Outline = leoVar;
        leo leoVar2 = new leo("MainLine", 1);
        MainLine = leoVar2;
        leo[] leoVarArr = {leoVar, leoVar2};
        b = leoVarArr;
        c = new yra(leoVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static leo valueOf(String str) {
        return (leo) Enum.valueOf(leo.class, str);
    }

    public static leo[] values() {
        return (leo[]) b.clone();
    }
}
