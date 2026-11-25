package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y4x {
    public static final y4x BACKGROUND;
    public static final y4x COLD;
    public static final y4x WARM;
    public static final /* synthetic */ y4x[] b;
    public static final /* synthetic */ yra c;

    static {
        y4x y4xVar = new y4x("COLD", 0);
        COLD = y4xVar;
        y4x y4xVar2 = new y4x("WARM", 1);
        WARM = y4xVar2;
        y4x y4xVar3 = new y4x("BACKGROUND", 2);
        BACKGROUND = y4xVar3;
        y4x[] y4xVarArr = {y4xVar, y4xVar2, y4xVar3};
        b = y4xVarArr;
        c = new yra(y4xVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static y4x valueOf(String str) {
        return (y4x) Enum.valueOf(y4x.class, str);
    }

    public static y4x[] values() {
        return (y4x[]) b.clone();
    }
}
