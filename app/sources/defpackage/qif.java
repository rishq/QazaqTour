package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qif {
    public static final qif In;
    public static final qif Out;
    public static final /* synthetic */ qif[] b;
    public static final /* synthetic */ yra c;

    static {
        qif qifVar = new qif("In", 0);
        In = qifVar;
        qif qifVar2 = new qif("Out", 1);
        Out = qifVar2;
        qif[] qifVarArr = {qifVar, qifVar2};
        b = qifVarArr;
        c = new yra(qifVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qif valueOf(String str) {
        return (qif) Enum.valueOf(qif.class, str);
    }

    public static qif[] values() {
        return (qif[]) b.clone();
    }
}
