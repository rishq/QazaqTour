package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oph {
    public static final oph LANDSCAPE;
    public static final oph LANDSCAPE_INVERSE;
    public static final oph PORTRAIT;
    public static final oph PORTRAIT_INVERSE;
    public static final /* synthetic */ oph[] b;
    public static final /* synthetic */ yra c;

    static {
        oph ophVar = new oph("PORTRAIT", 0);
        PORTRAIT = ophVar;
        oph ophVar2 = new oph("LANDSCAPE", 1);
        LANDSCAPE = ophVar2;
        oph ophVar3 = new oph("PORTRAIT_INVERSE", 2);
        PORTRAIT_INVERSE = ophVar3;
        oph ophVar4 = new oph("LANDSCAPE_INVERSE", 3);
        LANDSCAPE_INVERSE = ophVar4;
        oph[] ophVarArr = {ophVar, ophVar2, ophVar3, ophVar4};
        b = ophVarArr;
        c = new yra(ophVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static oph valueOf(String str) {
        return (oph) Enum.valueOf(oph.class, str);
    }

    public static oph[] values() {
        return (oph[]) b.clone();
    }
}
