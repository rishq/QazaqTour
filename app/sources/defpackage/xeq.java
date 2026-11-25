package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xeq {
    public final int a;
    public final ByteBuffer b;
    public final int c;

    public xeq(int i, ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        byteBuffer.getClass();
        this.a = i;
        this.b = byteBuffer;
        this.c = iCapacity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xeq)) {
            return false;
        }
        xeq xeqVar = (xeq) obj;
        return this.a == xeqVar.a && Intrinsics.f(this.b, xeqVar.b) && this.c == xeqVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlanePrimitive(rowStride=");
        sb.append((Object) String.valueOf(this.a));
        sb.append(", buffer=");
        sb.append(this.b);
        sb.append(", bufferSize=");
        return rr4.p(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
