package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x1o {
    public static final x1o BITMAP;
    public static final x1o DIRECT;
    public static final x1o RENDER_NODE;
    public static final x1o SAVE_LAYER;
    public static final /* synthetic */ x1o[] b;

    static {
        x1o x1oVar = new x1o("DIRECT", 0);
        DIRECT = x1oVar;
        x1o x1oVar2 = new x1o("SAVE_LAYER", 1);
        SAVE_LAYER = x1oVar2;
        x1o x1oVar3 = new x1o("BITMAP", 2);
        BITMAP = x1oVar3;
        x1o x1oVar4 = new x1o("RENDER_NODE", 3);
        RENDER_NODE = x1oVar4;
        b = new x1o[]{x1oVar, x1oVar2, x1oVar3, x1oVar4};
    }

    public static x1o valueOf(String str) {
        return (x1o) Enum.valueOf(x1o.class, str);
    }

    public static x1o[] values() {
        return (x1o[]) b.clone();
    }
}
