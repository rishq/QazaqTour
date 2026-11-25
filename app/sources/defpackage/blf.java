package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class blf {
    public static final blf INSTALLED;
    public static final blf NOT_INSTALLED;
    public static final blf NOT_SUPPORTED;
    public static final /* synthetic */ blf[] b;
    public static final /* synthetic */ yra c;

    static {
        blf blfVar = new blf("INSTALLED", 0);
        INSTALLED = blfVar;
        blf blfVar2 = new blf("NOT_INSTALLED", 1);
        NOT_INSTALLED = blfVar2;
        blf blfVar3 = new blf("NOT_SUPPORTED", 2);
        NOT_SUPPORTED = blfVar3;
        blf[] blfVarArr = {blfVar, blfVar2, blfVar3};
        b = blfVarArr;
        c = new yra(blfVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static blf valueOf(String str) {
        return (blf) Enum.valueOf(blf.class, str);
    }

    public static blf[] values() {
        return (blf[]) b.clone();
    }
}
