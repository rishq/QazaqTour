package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pld {
    public static final pld INTERRUPTED;
    public static final pld SETTLED;
    public static final /* synthetic */ pld[] b;
    public static final /* synthetic */ yra c;

    static {
        pld pldVar = new pld("SETTLED", 0);
        SETTLED = pldVar;
        pld pldVar2 = new pld("INTERRUPTED", 1);
        INTERRUPTED = pldVar2;
        pld[] pldVarArr = {pldVar, pldVar2};
        b = pldVarArr;
        c = new yra(pldVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pld valueOf(String str) {
        return (pld) Enum.valueOf(pld.class, str);
    }

    public static pld[] values() {
        return (pld[]) b.clone();
    }
}
