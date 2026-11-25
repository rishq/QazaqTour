package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wcq {
    public static final wcq Default;
    public static final wcq Dynamic;
    public static final /* synthetic */ wcq[] b;
    public static final /* synthetic */ yra c;

    static {
        wcq wcqVar = new wcq("Default", 0);
        Default = wcqVar;
        wcq wcqVar2 = new wcq("Dynamic", 1);
        Dynamic = wcqVar2;
        wcq[] wcqVarArr = {wcqVar, wcqVar2};
        b = wcqVarArr;
        c = new yra(wcqVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wcq valueOf(String str) {
        return (wcq) Enum.valueOf(wcq.class, str);
    }

    public static wcq[] values() {
        return (wcq[]) b.clone();
    }
}
