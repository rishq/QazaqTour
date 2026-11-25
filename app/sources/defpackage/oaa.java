package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oaa {
    public static final oaa NONE;
    public static final oaa SOURCE;
    public static final oaa TRANSFORMED;
    public static final /* synthetic */ oaa[] b;

    static {
        oaa oaaVar = new oaa("SOURCE", 0);
        SOURCE = oaaVar;
        oaa oaaVar2 = new oaa("TRANSFORMED", 1);
        TRANSFORMED = oaaVar2;
        oaa oaaVar3 = new oaa("NONE", 2);
        NONE = oaaVar3;
        b = new oaa[]{oaaVar, oaaVar2, oaaVar3};
    }

    public static oaa valueOf(String str) {
        return (oaa) Enum.valueOf(oaa.class, str);
    }

    public static oaa[] values() {
        return (oaa[]) b.clone();
    }
}
