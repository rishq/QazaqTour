package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jqh {
    public static final jqh Map;
    public static final jqh Park;
    public static final jqh Unknown;
    public static final /* synthetic */ jqh[] b;
    public static final /* synthetic */ yra c;

    static {
        jqh jqhVar = new jqh("Unknown", 0);
        Unknown = jqhVar;
        jqh jqhVar2 = new jqh("Map", 1);
        Map = jqhVar2;
        jqh jqhVar3 = new jqh("Park", 2);
        Park = jqhVar3;
        jqh[] jqhVarArr = {jqhVar, jqhVar2, jqhVar3};
        b = jqhVarArr;
        c = new yra(jqhVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jqh valueOf(String str) {
        return (jqh) Enum.valueOf(jqh.class, str);
    }

    public static jqh[] values() {
        return (jqh[]) b.clone();
    }
}
