package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qck {
    public static final qck ThreeD;
    public static final qck TwoD;
    public static final /* synthetic */ qck[] b;
    public static final /* synthetic */ yra c;

    static {
        qck qckVar = new qck("TwoD", 0);
        TwoD = qckVar;
        qck qckVar2 = new qck("ThreeD", 1);
        ThreeD = qckVar2;
        qck[] qckVarArr = {qckVar, qckVar2};
        b = qckVarArr;
        c = new yra(qckVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qck valueOf(String str) {
        return (qck) Enum.valueOf(qck.class, str);
    }

    public static qck[] values() {
        return (qck[]) b.clone();
    }
}
