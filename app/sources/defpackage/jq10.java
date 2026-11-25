package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jq10 {
    public final gqv a;
    public final mq10 b;
    public final ev2 c;
    public final List d;
    public boolean e = false;
    public boolean f = false;

    public jq10(gqv gqvVar, mq10 mq10Var, ev2 ev2Var, List list) {
        this.a = gqvVar;
        this.b = mq10Var;
        this.c = ev2Var;
        this.d = list;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UseCaseAttachInfo{mSessionConfig=");
        sb.append(this.a);
        sb.append(", mUseCaseConfig=");
        sb.append(this.b);
        sb.append(", mStreamSpec=");
        sb.append(this.c);
        sb.append(", mCaptureTypes=");
        sb.append(this.d);
        sb.append(", mAttached=");
        sb.append(this.e);
        sb.append(", mActive=");
        return fbu.n(sb, this.f, CoreConstants.CURLY_RIGHT);
    }
}
