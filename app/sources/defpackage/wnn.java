package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wnn {
    public static final wnn INCORRECT_DESCRIPTION;
    public static final wnn INCORRECT_REFERENCE_IMAGE;
    public static final wnn OTHER;
    public static final wnn WRONG_IDENTIFICATION;
    public static final /* synthetic */ wnn[] b;
    public static final /* synthetic */ yra c;

    static {
        wnn wnnVar = new wnn("WRONG_IDENTIFICATION", 0);
        WRONG_IDENTIFICATION = wnnVar;
        wnn wnnVar2 = new wnn("INCORRECT_DESCRIPTION", 1);
        INCORRECT_DESCRIPTION = wnnVar2;
        wnn wnnVar3 = new wnn("INCORRECT_REFERENCE_IMAGE", 2);
        INCORRECT_REFERENCE_IMAGE = wnnVar3;
        wnn wnnVar4 = new wnn("OTHER", 3);
        OTHER = wnnVar4;
        wnn[] wnnVarArr = {wnnVar, wnnVar2, wnnVar3, wnnVar4};
        b = wnnVarArr;
        c = new yra(wnnVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wnn valueOf(String str) {
        return (wnn) Enum.valueOf(wnn.class, str);
    }

    public static wnn[] values() {
        return (wnn[]) b.clone();
    }
}
