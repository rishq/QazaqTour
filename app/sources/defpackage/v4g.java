package defpackage;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v4g {
    public static final v4g DELETE;
    public static final v4g GET;
    public static final v4g POST;
    public static final /* synthetic */ v4g[] b;

    static {
        v4g v4gVar = new v4g("GET", 0);
        GET = v4gVar;
        v4g v4gVar2 = new v4g("POST", 1);
        POST = v4gVar2;
        v4g v4gVar3 = new v4g("DELETE", 2);
        DELETE = v4gVar3;
        b = new v4g[]{v4gVar, v4gVar2, v4gVar3};
    }

    public static v4g valueOf(String str) {
        str.getClass();
        return (v4g) Enum.valueOf(v4g.class, str);
    }

    public static v4g[] values() {
        return (v4g[]) Arrays.copyOf(b, 3);
    }
}
