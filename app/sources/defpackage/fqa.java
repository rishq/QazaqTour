package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fqa {
    public static final fqa Moderate;
    public static final fqa Steep;
    public static final fqa VerySteep;
    public static final /* synthetic */ fqa[] b;
    public static final /* synthetic */ yra c;

    static {
        fqa fqaVar = new fqa("Moderate", 0);
        Moderate = fqaVar;
        fqa fqaVar2 = new fqa("Steep", 1);
        Steep = fqaVar2;
        fqa fqaVar3 = new fqa("VerySteep", 2);
        VerySteep = fqaVar3;
        fqa[] fqaVarArr = {fqaVar, fqaVar2, fqaVar3};
        b = fqaVarArr;
        c = new yra(fqaVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fqa valueOf(String str) {
        return (fqa) Enum.valueOf(fqa.class, str);
    }

    public static fqa[] values() {
        return (fqa[]) b.clone();
    }
}
