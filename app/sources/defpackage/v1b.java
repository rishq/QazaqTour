package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v1b {
    public static final v1b APPEND;
    public static final v1b APPEND_OR_REPLACE;
    public static final v1b KEEP;
    public static final v1b REPLACE;
    public static final /* synthetic */ v1b[] b;

    static {
        v1b v1bVar = new v1b("REPLACE", 0);
        REPLACE = v1bVar;
        v1b v1bVar2 = new v1b("KEEP", 1);
        KEEP = v1bVar2;
        v1b v1bVar3 = new v1b("APPEND", 2);
        APPEND = v1bVar3;
        v1b v1bVar4 = new v1b("APPEND_OR_REPLACE", 3);
        APPEND_OR_REPLACE = v1bVar4;
        b = new v1b[]{v1bVar, v1bVar2, v1bVar3, v1bVar4};
    }

    public static v1b valueOf(String str) {
        return (v1b) Enum.valueOf(v1b.class, str);
    }

    public static v1b[] values() {
        return (v1b[]) b.clone();
    }
}
