package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kzq {
    public static final kzq Apply;
    public static final kzq Commit;
    public static final /* synthetic */ kzq[] b;
    public static final /* synthetic */ yra c;

    static {
        kzq kzqVar = new kzq("Apply", 0);
        Apply = kzqVar;
        kzq kzqVar2 = new kzq("Commit", 1);
        Commit = kzqVar2;
        kzq[] kzqVarArr = {kzqVar, kzqVar2};
        b = kzqVarArr;
        c = new yra(kzqVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kzq valueOf(String str) {
        return (kzq) Enum.valueOf(kzq.class, str);
    }

    public static kzq[] values() {
        return (kzq[]) b.clone();
    }
}
