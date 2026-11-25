package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nnr {
    public static final nnr EDITIONS;
    public static final nnr PROTO2;
    public static final nnr PROTO3;
    public static final /* synthetic */ nnr[] b;

    static {
        nnr nnrVar = new nnr("PROTO2", 0);
        PROTO2 = nnrVar;
        nnr nnrVar2 = new nnr("PROTO3", 1);
        PROTO3 = nnrVar2;
        nnr nnrVar3 = new nnr("EDITIONS", 2);
        EDITIONS = nnrVar3;
        b = new nnr[]{nnrVar, nnrVar2, nnrVar3};
    }

    public static nnr valueOf(String str) {
        return (nnr) Enum.valueOf(nnr.class, str);
    }

    public static nnr[] values() {
        return (nnr[]) b.clone();
    }
}
