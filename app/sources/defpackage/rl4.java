package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rl4 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;
    public final byte[] e;

    public rl4(long j, long j2, long j3, int i, byte[] bArr) {
        bArr.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = i;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!rl4.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        rl4 rl4Var = (rl4) obj;
        return this.a == rl4Var.a && this.b == rl4Var.b && this.c == rl4Var.c && this.d == rl4Var.d && Arrays.equals(this.e, rl4Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31);
    }

    public final String toString() {
        return "Chunk(startByte=" + this.a + ", endByte=" + this.b + ", totalFileSize=" + this.c + ", contentLength=" + this.d + ", sliceData=" + Arrays.toString(this.e) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
