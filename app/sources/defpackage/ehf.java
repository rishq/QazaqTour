package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ehf {
    public static final ehf Cursor;
    public static final ehf SelectionEnd;
    public static final ehf SelectionStart;
    public static final /* synthetic */ ehf[] b;
    public static final /* synthetic */ yra c;

    static {
        ehf ehfVar = new ehf("Cursor", 0);
        Cursor = ehfVar;
        ehf ehfVar2 = new ehf("SelectionStart", 1);
        SelectionStart = ehfVar2;
        ehf ehfVar3 = new ehf("SelectionEnd", 2);
        SelectionEnd = ehfVar3;
        ehf[] ehfVarArr = {ehfVar, ehfVar2, ehfVar3};
        b = ehfVarArr;
        c = new yra(ehfVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ehf valueOf(String str) {
        return (ehf) Enum.valueOf(ehf.class, str);
    }

    public static ehf[] values() {
        return (ehf[]) b.clone();
    }
}
