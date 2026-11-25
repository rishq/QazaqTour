package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class caj {
    public static final caj Accurate;
    public static final caj AccurateDeferred;
    public static final caj Approximate;
    public static final caj None;
    public static final /* synthetic */ caj[] b;
    public static final /* synthetic */ yra c;

    static {
        caj cajVar = new caj("None", 0);
        None = cajVar;
        caj cajVar2 = new caj("Approximate", 1);
        Approximate = cajVar2;
        caj cajVar3 = new caj("AccurateDeferred", 2);
        AccurateDeferred = cajVar3;
        caj cajVar4 = new caj("Accurate", 3);
        Accurate = cajVar4;
        caj[] cajVarArr = {cajVar, cajVar2, cajVar3, cajVar4};
        b = cajVarArr;
        c = new yra(cajVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static caj valueOf(String str) {
        return (caj) Enum.valueOf(caj.class, str);
    }

    public static caj[] values() {
        return (caj[]) b.clone();
    }
}
