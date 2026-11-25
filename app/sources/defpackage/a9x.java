package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class a9x {
    public static final a9x ERROR;
    public static final a9x OK;
    public static final a9x UNSET;
    public static final /* synthetic */ a9x[] b;
    public static final /* synthetic */ yra c;

    static {
        a9x a9xVar = new a9x("UNSET", 0);
        UNSET = a9xVar;
        a9x a9xVar2 = new a9x("OK", 1);
        OK = a9xVar2;
        a9x a9xVar3 = new a9x("ERROR", 2);
        ERROR = a9xVar3;
        a9x[] a9xVarArr = {a9xVar, a9xVar2, a9xVar3};
        b = a9xVarArr;
        c = new yra(a9xVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static a9x valueOf(String str) {
        return (a9x) Enum.valueOf(a9x.class, str);
    }

    public static a9x[] values() {
        return (a9x[]) b.clone();
    }
}
