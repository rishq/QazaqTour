package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v1z {
    public static final v1z ColumnIsPadded;
    public static final v1z ScrollBehind;
    public static final /* synthetic */ v1z[] b;
    public static final /* synthetic */ yra c;

    static {
        v1z v1zVar = new v1z("ScrollBehind", 0);
        ScrollBehind = v1zVar;
        v1z v1zVar2 = new v1z("ColumnIsPadded", 1);
        ColumnIsPadded = v1zVar2;
        v1z[] v1zVarArr = {v1zVar, v1zVar2};
        b = v1zVarArr;
        c = new yra(v1zVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static v1z valueOf(String str) {
        return (v1z) Enum.valueOf(v1z.class, str);
    }

    public static v1z[] values() {
        return (v1z[]) b.clone();
    }
}
