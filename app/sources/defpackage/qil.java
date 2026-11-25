package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qil {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public qil(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qil)) {
            return false;
        }
        qil qilVar = (qil) obj;
        return this.a == qilVar.a && this.b == qilVar.b && this.c == qilVar.c && this.d == qilVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Progress(bytesUploaded=");
        sb.append(this.a);
        sb.append(", totalBytes=");
        sb.append(this.b);
        sb.append(", startTime=");
        sb.append(this.c);
        sb.append(", updatedTime=");
        return u.n(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
