package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jfn {
    public static final jfn HEADER;
    public static final jfn QUERY_STRING;
    public static final /* synthetic */ jfn[] b;

    static {
        jfn jfnVar = new jfn("HEADER", 0);
        HEADER = jfnVar;
        jfn jfnVar2 = new jfn("QUERY_STRING", 1);
        QUERY_STRING = jfnVar2;
        b = new jfn[]{jfnVar, jfnVar2};
    }

    public static jfn valueOf(String str) {
        return (jfn) Enum.valueOf(jfn.class, str);
    }

    public static jfn[] values() {
        return (jfn[]) b.clone();
    }
}
