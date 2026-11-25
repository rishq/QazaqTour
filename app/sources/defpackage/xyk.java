package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xyk {
    public static final xyk CardWidths;
    public static final xyk Final;
    public static final /* synthetic */ xyk[] b;
    public static final /* synthetic */ yra c;

    static {
        xyk xykVar = new xyk("CardWidths", 0);
        CardWidths = xykVar;
        xyk xykVar2 = new xyk("Final", 1);
        Final = xykVar2;
        xyk[] xykVarArr = {xykVar, xykVar2};
        b = xykVarArr;
        c = new yra(xykVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xyk valueOf(String str) {
        return (xyk) Enum.valueOf(xyk.class, str);
    }

    public static xyk[] values() {
        return (xyk[]) b.clone();
    }
}
