package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class w6c {
    public static final w6c INCOMPATIBLE;
    public static final w6c OVERRIDABLE;
    public static final w6c UNKNOWN;
    public static final /* synthetic */ w6c[] b;

    static {
        w6c w6cVar = new w6c("OVERRIDABLE", 0);
        OVERRIDABLE = w6cVar;
        w6c w6cVar2 = new w6c("INCOMPATIBLE", 1);
        INCOMPATIBLE = w6cVar2;
        w6c w6cVar3 = new w6c("UNKNOWN", 2);
        UNKNOWN = w6cVar3;
        b = new w6c[]{w6cVar, w6cVar2, w6cVar3};
    }

    public static w6c valueOf(String str) {
        return (w6c) Enum.valueOf(w6c.class, str);
    }

    public static w6c[] values() {
        return (w6c[]) b.clone();
    }
}
