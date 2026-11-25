package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e4g {
    public static final e4g DELETE;
    public static final e4g GET;
    public static final e4g PATCH;
    public static final e4g POST;
    public static final e4g PUT;
    public static final /* synthetic */ e4g[] b;
    public static final /* synthetic */ yra c;

    static {
        e4g e4gVar = new e4g("GET", 0);
        GET = e4gVar;
        e4g e4gVar2 = new e4g("POST", 1);
        POST = e4gVar2;
        e4g e4gVar3 = new e4g("PUT", 2);
        PUT = e4gVar3;
        e4g e4gVar4 = new e4g("DELETE", 3);
        DELETE = e4gVar4;
        e4g e4gVar5 = new e4g("PATCH", 4);
        PATCH = e4gVar5;
        e4g[] e4gVarArr = {e4gVar, e4gVar2, e4gVar3, e4gVar4, e4gVar5};
        b = e4gVarArr;
        c = new yra(e4gVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static e4g valueOf(String str) {
        return (e4g) Enum.valueOf(e4g.class, str);
    }

    public static e4g[] values() {
        return (e4g[]) b.clone();
    }
}
