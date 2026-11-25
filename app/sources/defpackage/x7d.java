package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x7d {
    public static final x7d BoundsReset;
    public static final x7d Compass;
    public static final x7d Recenter;
    public static final /* synthetic */ x7d[] b;
    public static final /* synthetic */ yra c;

    static {
        x7d x7dVar = new x7d("Compass", 0);
        Compass = x7dVar;
        x7d x7dVar2 = new x7d("Recenter", 1);
        Recenter = x7dVar2;
        x7d x7dVar3 = new x7d("BoundsReset", 2);
        BoundsReset = x7dVar3;
        x7d[] x7dVarArr = {x7dVar, x7dVar2, x7dVar3};
        b = x7dVarArr;
        c = new yra(x7dVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static x7d valueOf(String str) {
        return (x7d) Enum.valueOf(x7d.class, str);
    }

    public static x7d[] values() {
        return (x7d[]) b.clone();
    }
}
