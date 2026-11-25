package defpackage;

import android.util.Range;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dvd extends f8f {
    public static final Range d = new Range(30, 30);
    public final byte a = 60;
    public final byte b = 60;
    public final cic c = cic.FPS_RANGE;

    @Override // defpackage.f8f
    public final cic a() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FpsRangeFeature(minFps=");
        sb.append((int) this.a);
        sb.append(", maxFps=");
        return rr4.p(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
