package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class glv {
    public static final flv Companion;
    public static final glv Imperial;
    public static final glv Metric;
    public static final xvh b;
    public static final /* synthetic */ glv[] c;
    public static final /* synthetic */ yra d;

    static {
        glv glvVar = new glv("Metric", 0);
        Metric = glvVar;
        glv glvVar2 = new glv("Imperial", 1);
        Imperial = glvVar2;
        glv[] glvVarArr = {glvVar, glvVar2};
        c = glvVarArr;
        d = new yra(glvVarArr);
        Companion = new flv();
        b = myh.a(f2i.PUBLICATION, new mcu((byte) 23));
    }

    public static wra getEntries() {
        return d;
    }

    public static glv valueOf(String str) {
        return (glv) Enum.valueOf(glv.class, str);
    }

    public static glv[] values() {
        return (glv[]) c.clone();
    }
}
