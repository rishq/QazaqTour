package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jhm {
    public static final jhm Rain;
    public static final jhm Snow;
    public static final /* synthetic */ jhm[] b;
    public static final /* synthetic */ yra c;

    static {
        jhm jhmVar = new jhm("Rain", 0);
        Rain = jhmVar;
        jhm jhmVar2 = new jhm("Snow", 1);
        Snow = jhmVar2;
        jhm[] jhmVarArr = {jhmVar, jhmVar2};
        b = jhmVarArr;
        c = new yra(jhmVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jhm valueOf(String str) {
        return (jhm) Enum.valueOf(jhm.class, str);
    }

    public static jhm[] values() {
        return (jhm[]) b.clone();
    }
}
