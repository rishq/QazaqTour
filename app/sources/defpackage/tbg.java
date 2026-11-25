package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface tbg extends z0s {
    public static final er2 A0;
    public static final er2 y0;
    public static final er2 z0;

    static {
        Class cls = Integer.TYPE;
        y0 = new er2("camerax.core.imageInput.inputFormat", cls, null);
        z0 = new er2("camerax.core.imageInput.secondaryInputFormat", cls, null);
        A0 = new er2("camerax.core.imageInput.inputDynamicRange", cx9.class, null);
    }

    default int m() {
        return ((Integer) g(y0)).intValue();
    }
}
