package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v6c {
    public static final v6c BOTH;
    public static final v6c CONFLICTS_ONLY;
    public static final v6c SUCCESS_ONLY;
    public static final /* synthetic */ v6c[] b;

    static {
        v6c v6cVar = new v6c("CONFLICTS_ONLY", 0);
        CONFLICTS_ONLY = v6cVar;
        v6c v6cVar2 = new v6c("SUCCESS_ONLY", 1);
        SUCCESS_ONLY = v6cVar2;
        v6c v6cVar3 = new v6c("BOTH", 2);
        BOTH = v6cVar3;
        b = new v6c[]{v6cVar, v6cVar2, v6cVar3};
    }

    public static v6c valueOf(String str) {
        return (v6c) Enum.valueOf(v6c.class, str);
    }

    public static v6c[] values() {
        return (v6c[]) b.clone();
    }
}
