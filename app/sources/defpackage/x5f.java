package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x5f {
    public static final x5f Details;
    public static final x5f Layers;
    public static final x5f Other;
    public static final /* synthetic */ x5f[] b;
    public static final /* synthetic */ yra c;

    static {
        x5f x5fVar = new x5f("Layers", 0);
        Layers = x5fVar;
        x5f x5fVar2 = new x5f("Details", 1);
        Details = x5fVar2;
        x5f x5fVar3 = new x5f("Other", 2);
        Other = x5fVar3;
        x5f[] x5fVarArr = {x5fVar, x5fVar2, x5fVar3};
        b = x5fVarArr;
        c = new yra(x5fVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static x5f valueOf(String str) {
        return (x5f) Enum.valueOf(x5f.class, str);
    }

    public static x5f[] values() {
        return (x5f[]) b.clone();
    }
}
