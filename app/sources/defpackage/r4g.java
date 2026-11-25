package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r4g {
    public static final r4g BASIC;
    public static final r4g BODY;
    public static final r4g HEADERS;
    public static final r4g NONE;
    public static final /* synthetic */ r4g[] b;

    static {
        r4g r4gVar = new r4g("NONE", 0);
        NONE = r4gVar;
        r4g r4gVar2 = new r4g("BASIC", 1);
        BASIC = r4gVar2;
        r4g r4gVar3 = new r4g("HEADERS", 2);
        HEADERS = r4gVar3;
        r4g r4gVar4 = new r4g("BODY", 3);
        BODY = r4gVar4;
        b = new r4g[]{r4gVar, r4gVar2, r4gVar3, r4gVar4};
    }

    public static r4g valueOf(String str) {
        return (r4g) Enum.valueOf(r4g.class, str);
    }

    public static r4g[] values() {
        return (r4g[]) b.clone();
    }
}
