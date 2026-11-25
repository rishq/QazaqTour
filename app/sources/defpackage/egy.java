package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class egy {
    public static final egy FULLY_COMPLETE;
    public static final egy SOURCE_COMPLETE;
    public static final /* synthetic */ egy[] b;
    public static final /* synthetic */ yra c;

    static {
        egy egyVar = new egy("FULLY_COMPLETE", 0);
        FULLY_COMPLETE = egyVar;
        egy egyVar2 = new egy("SOURCE_COMPLETE", 1);
        SOURCE_COMPLETE = egyVar2;
        egy[] egyVarArr = {egyVar, egyVar2};
        b = egyVarArr;
        c = new yra(egyVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static egy valueOf(String str) {
        return (egy) Enum.valueOf(egy.class, str);
    }

    public static egy[] values() {
        return (egy[]) b.clone();
    }
}
