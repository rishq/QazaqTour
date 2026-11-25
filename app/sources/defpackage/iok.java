package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iok {
    public static final iok Final;
    public static final iok Initial;
    public static final /* synthetic */ iok[] b;
    public static final /* synthetic */ yra c;

    static {
        iok iokVar = new iok("Initial", 0);
        Initial = iokVar;
        iok iokVar2 = new iok("Final", 1);
        Final = iokVar2;
        iok[] iokVarArr = {iokVar, iokVar2};
        b = iokVarArr;
        c = new yra(iokVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static iok valueOf(String str) {
        return (iok) Enum.valueOf(iok.class, str);
    }

    public static iok[] values() {
        return (iok[]) b.clone();
    }
}
