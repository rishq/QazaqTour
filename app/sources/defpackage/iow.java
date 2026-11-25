package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iow {
    public static final iow Indefinite;
    public static final iow Long;
    public static final iow Short;
    public static final /* synthetic */ iow[] b;
    public static final /* synthetic */ yra c;

    static {
        iow iowVar = new iow("Short", 0);
        Short = iowVar;
        iow iowVar2 = new iow("Long", 1);
        Long = iowVar2;
        iow iowVar3 = new iow("Indefinite", 2);
        Indefinite = iowVar3;
        iow[] iowVarArr = {iowVar, iowVar2, iowVar3};
        b = iowVarArr;
        c = new yra(iowVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static iow valueOf(String str) {
        return (iow) Enum.valueOf(iow.class, str);
    }

    public static iow[] values() {
        return (iow[]) b.clone();
    }
}
