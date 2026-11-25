package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cyu {
    public final civ a;
    public final int b;
    public final qug c;
    public final w4n d;

    public cyu(civ civVar, int i, qug qugVar, w4n w4nVar) {
        this.a = civVar;
        this.b = i;
        this.c = qugVar;
        this.d = w4nVar;
    }

    public final String toString() {
        return "ScrollCaptureCandidate(node=" + this.a + ", depth=" + this.b + ", viewportBoundsInWindow=" + this.c + ", coordinates=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
