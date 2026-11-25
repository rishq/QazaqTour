package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ri20 extends f8f {
    public static final qi20 c = qi20.OFF;
    public final qi20 a;
    public final cic b;

    public ri20(qi20 qi20Var) {
        qi20Var.getClass();
        this.a = qi20Var;
        this.b = cic.VIDEO_STABILIZATION;
    }

    @Override // defpackage.f8f
    public final cic a() {
        return this.b;
    }

    public final String toString() {
        return "VideoStabilizationFeature(mode=" + this.a.name() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
