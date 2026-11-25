package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kdt {
    public static final kdt EXPLICITLY_IGNORABLE;
    public static final kdt MUST_USE;
    public static final kdt UNSPECIFIED;
    public static final /* synthetic */ kdt[] b;
    public static final /* synthetic */ yra c;

    static {
        kdt kdtVar = new kdt("UNSPECIFIED", 0);
        UNSPECIFIED = kdtVar;
        kdt kdtVar2 = new kdt("MUST_USE", 1);
        MUST_USE = kdtVar2;
        kdt kdtVar3 = new kdt("EXPLICITLY_IGNORABLE", 2);
        EXPLICITLY_IGNORABLE = kdtVar3;
        kdt[] kdtVarArr = {kdtVar, kdtVar2, kdtVar3};
        b = kdtVarArr;
        c = new yra(kdtVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kdt valueOf(String str) {
        return (kdt) Enum.valueOf(kdt.class, str);
    }

    public static kdt[] values() {
        return (kdt[]) b.clone();
    }
}
