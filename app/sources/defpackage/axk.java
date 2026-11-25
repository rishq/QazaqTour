package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class axk {
    public static final axk Carousel;
    public static final axk Grid;
    public static final /* synthetic */ axk[] b;
    public static final /* synthetic */ yra c;

    static {
        axk axkVar = new axk("Carousel", 0);
        Carousel = axkVar;
        axk axkVar2 = new axk("Grid", 1);
        Grid = axkVar2;
        axk[] axkVarArr = {axkVar, axkVar2};
        b = axkVarArr;
        c = new yra(axkVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static axk valueOf(String str) {
        return (axk) Enum.valueOf(axk.class, str);
    }

    public static axk[] values() {
        return (axk[]) b.clone();
    }
}
