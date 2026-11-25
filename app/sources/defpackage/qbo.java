package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qbo {
    public static final qbo Horizontal;
    public static final qbo Vertical;
    public static final /* synthetic */ qbo[] b;
    public static final /* synthetic */ yra c;

    static {
        qbo qboVar = new qbo("Vertical", 0);
        Vertical = qboVar;
        qbo qboVar2 = new qbo("Horizontal", 1);
        Horizontal = qboVar2;
        qbo[] qboVarArr = {qboVar, qboVar2};
        b = qboVarArr;
        c = new yra(qboVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qbo valueOf(String str) {
        return (qbo) Enum.valueOf(qbo.class, str);
    }

    public static qbo[] values() {
        return (qbo[]) b.clone();
    }
}
