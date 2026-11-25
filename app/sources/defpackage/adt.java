package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class adt {
    public static final adt Default;
    public static final adt Primary;
    public static final /* synthetic */ adt[] b;
    public static final /* synthetic */ yra c;

    static {
        adt adtVar = new adt("Primary", 0);
        Primary = adtVar;
        adt adtVar2 = new adt("Default", 1);
        Default = adtVar2;
        adt[] adtVarArr = {adtVar, adtVar2};
        b = adtVarArr;
        c = new yra(adtVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static adt valueOf(String str) {
        return (adt) Enum.valueOf(adt.class, str);
    }

    public static adt[] values() {
        return (adt[]) b.clone();
    }
}
