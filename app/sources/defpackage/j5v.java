package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j5v {
    public static final j5v Nearby;
    public static final j5v None;
    public static final j5v SpecificLocationOrPlace;
    public static final /* synthetic */ j5v[] b;
    public static final /* synthetic */ yra c;

    static {
        j5v j5vVar = new j5v("None", 0);
        None = j5vVar;
        j5v j5vVar2 = new j5v("SpecificLocationOrPlace", 1);
        SpecificLocationOrPlace = j5vVar2;
        j5v j5vVar3 = new j5v("Nearby", 2);
        Nearby = j5vVar3;
        j5v[] j5vVarArr = {j5vVar, j5vVar2, j5vVar3};
        b = j5vVarArr;
        c = new yra(j5vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static j5v valueOf(String str) {
        return (j5v) Enum.valueOf(j5v.class, str);
    }

    public static j5v[] values() {
        return (j5v[]) b.clone();
    }
}
