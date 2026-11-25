package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vqb {
    public static final vqb Area;
    public static final vqb Poi;
    public static final vqb Trail;
    public static final /* synthetic */ vqb[] b;
    public static final /* synthetic */ yra c;

    static {
        vqb vqbVar = new vqb("Trail", 0);
        Trail = vqbVar;
        vqb vqbVar2 = new vqb("Area", 1);
        Area = vqbVar2;
        vqb vqbVar3 = new vqb("Poi", 2);
        Poi = vqbVar3;
        vqb[] vqbVarArr = {vqbVar, vqbVar2, vqbVar3};
        b = vqbVarArr;
        c = new yra(vqbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vqb valueOf(String str) {
        return (vqb) Enum.valueOf(vqb.class, str);
    }

    public static vqb[] values() {
        return (vqb[]) b.clone();
    }
}
