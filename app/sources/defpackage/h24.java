package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface h24 extends z0s {
    public static final er2 d0 = new er2("camerax.core.camera.useCaseConfigFactory", pq10.class, null);
    public static final er2 e0 = new er2("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class, null);
    public static final er2 f0 = new er2("camerax.core.camera.SessionProcessor", atv.class, null);
    public static final er2 g0 = new er2("camerax.core.camera.isPostviewSupported", Boolean.class, null);
    public static final er2 h0 = new er2("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class, null);

    default void z() {
        if (b(f0, null) == null) {
            return;
        }
        rbc.f();
    }
}
