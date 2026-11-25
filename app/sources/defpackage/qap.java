package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qap {
    public static final qap INSUFFICIENT_STORAGE;
    public static final qap NONE;
    public static final qap OFFLINE;
    public static final /* synthetic */ qap[] b;
    public static final /* synthetic */ yra c;

    static {
        qap qapVar = new qap("OFFLINE", 0);
        OFFLINE = qapVar;
        qap qapVar2 = new qap("INSUFFICIENT_STORAGE", 1);
        INSUFFICIENT_STORAGE = qapVar2;
        qap qapVar3 = new qap("NONE", 2);
        NONE = qapVar3;
        qap[] qapVarArr = {qapVar, qapVar2, qapVar3};
        b = qapVarArr;
        c = new yra(qapVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qap valueOf(String str) {
        return (qap) Enum.valueOf(qap.class, str);
    }

    public static qap[] values() {
        return (qap[]) b.clone();
    }
}
