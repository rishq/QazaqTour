package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vu3 {
    public static final ss4 c = new ss4((byte) 28);
    public Object a;
    public int b;

    public final String toString() {
        StringBuilder sb = new StringBuilder("CachedItem(key=");
        sb.append(this.a);
        sb.append(", mainAxisSize=");
        return rr4.p(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
