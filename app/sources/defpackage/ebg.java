package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ebg implements mq10, dcg, a1h {
    public static final er2 c;
    public static final er2 d;
    public static final er2 e;
    public static final er2 f;
    public static final er2 g;
    public static final er2 h;
    public static final er2 i;
    public static final er2 j;
    public static final er2 k;
    public static final er2 l;
    public static final er2 m;
    public final ebo b;

    static {
        Class cls = Integer.TYPE;
        c = new er2("camerax.core.imageCapture.captureMode", cls, null);
        d = new er2("camerax.core.imageCapture.flashMode", cls, null);
        e = new er2("camerax.core.imageCapture.captureBundle", w74.class, null);
        f = new er2("camerax.core.imageCapture.bufferFormat", Integer.class, null);
        g = new er2("camerax.core.imageCapture.outputFormat", Integer.class, null);
        h = new er2("camerax.core.imageCapture.imageReaderProxyProvider", mcg.class, null);
        i = new er2("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE, null);
        j = new er2("camerax.core.imageCapture.flashType", cls, null);
        k = new er2("camerax.core.imageCapture.jpegCompressionQuality", cls, null);
        l = new er2("camerax.core.imageCapture.screenFlash", cbg.class, null);
        m = new er2("camerax.core.useCase.isPostviewEnabled", Boolean.class, null);
    }

    public ebg(ebo eboVar) {
        this.b = eboVar;
    }

    @Override // defpackage.z0s
    public final lq5 getConfig() {
        return this.b;
    }

    @Override // defpackage.tbg
    public final int m() {
        return ((Integer) g(tbg.y0)).intValue();
    }
}
