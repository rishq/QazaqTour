package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tc {
    public static final tc Primary;
    public static final tc Secondary;
    public static final tc Tertiary;
    public static final /* synthetic */ tc[] b;
    public static final /* synthetic */ yra c;

    static {
        tc tcVar = new tc("Primary", 0);
        Primary = tcVar;
        tc tcVar2 = new tc("Secondary", 1);
        Secondary = tcVar2;
        tc tcVar3 = new tc("Tertiary", 2);
        Tertiary = tcVar3;
        tc[] tcVarArr = {tcVar, tcVar2, tcVar3};
        b = tcVarArr;
        c = new yra(tcVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static tc valueOf(String str) {
        return (tc) Enum.valueOf(tc.class, str);
    }

    public static tc[] values() {
        return (tc[]) b.clone();
    }
}
