package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.coroutines.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oo6 extends a {
    public static final c66 c = new c66((byte) 1);
    public final String b;

    public oo6(String str) {
        super(c);
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oo6) && this.b.equals(((oo6) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return u.o(new StringBuilder("CoroutineName("), this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
