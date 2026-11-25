package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class isj {
    public static final isj Failure;
    public static final isj Pending;
    public static final isj Success;
    public static final /* synthetic */ isj[] b;
    public static final /* synthetic */ yra c;

    static {
        isj isjVar = new isj("Failure", 0);
        Failure = isjVar;
        isj isjVar2 = new isj("Success", 1);
        Success = isjVar2;
        isj isjVar3 = new isj("Pending", 2);
        Pending = isjVar3;
        isj[] isjVarArr = {isjVar, isjVar2, isjVar3};
        b = isjVarArr;
        c = new yra(isjVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static isj valueOf(String str) {
        return (isj) Enum.valueOf(isj.class, str);
    }

    public static isj[] values() {
        return (isj[]) b.clone();
    }
}
