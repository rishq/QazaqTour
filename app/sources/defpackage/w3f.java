package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w3f {
    public static final w3f LINEAR;
    public static final w3f RADIAL;
    public static final /* synthetic */ w3f[] b;

    static {
        w3f w3fVar = new w3f("LINEAR", 0);
        LINEAR = w3fVar;
        w3f w3fVar2 = new w3f("RADIAL", 1);
        RADIAL = w3fVar2;
        b = new w3f[]{w3fVar, w3fVar2};
    }

    public static w3f valueOf(String str) {
        return (w3f) Enum.valueOf(w3f.class, str);
    }

    public static w3f[] values() {
        return (w3f[]) b.clone();
    }
}
