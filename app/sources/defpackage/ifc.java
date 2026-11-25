package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ifc {
    public static final hfc Companion;
    public static final ifc FeatureBenefits;
    public static final ifc Retention;
    public static final /* synthetic */ ifc[] b;
    public static final /* synthetic */ yra c;

    static {
        ifc ifcVar = new ifc("FeatureBenefits", 0);
        FeatureBenefits = ifcVar;
        ifc ifcVar2 = new ifc("Retention", 1);
        Retention = ifcVar2;
        ifc[] ifcVarArr = {ifcVar, ifcVar2};
        b = ifcVarArr;
        c = new yra(ifcVarArr);
        Companion = new hfc();
    }

    public static wra getEntries() {
        return c;
    }

    public static ifc valueOf(String str) {
        return (ifc) Enum.valueOf(ifc.class, str);
    }

    public static ifc[] values() {
        return (ifc[]) b.clone();
    }
}
