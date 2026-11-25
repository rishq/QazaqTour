package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oob {
    public static final oob Heavy;
    public static final oob Light;
    public static final oob Moderate;
    public static final /* synthetic */ oob[] b;
    public static final /* synthetic */ yra c;

    static {
        oob oobVar = new oob("Light", 0);
        Light = oobVar;
        oob oobVar2 = new oob("Moderate", 1);
        Moderate = oobVar2;
        oob oobVar3 = new oob("Heavy", 2);
        Heavy = oobVar3;
        oob[] oobVarArr = {oobVar, oobVar2, oobVar3};
        b = oobVarArr;
        c = new yra(oobVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static oob valueOf(String str) {
        return (oob) Enum.valueOf(oob.class, str);
    }

    public static oob[] values() {
        return (oob[]) b.clone();
    }
}
