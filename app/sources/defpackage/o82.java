package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o82 implements qnr {
    public final byte a;
    public final onr b;

    /* JADX WARN: Multi-variable type inference failed */
    public o82(int i, onr onrVar) {
        this.a = i;
        this.b = onrVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return qnr.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qnr)) {
            return false;
        }
        qnr qnrVar = (qnr) obj;
        return this.a == qnrVar.tag() && this.b.equals(qnrVar.intEncoding());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (14552422 ^ this.a) + (this.b.hashCode() ^ 2041407134);
    }

    @Override // defpackage.qnr
    public final onr intEncoding() {
        return this.b;
    }

    @Override // defpackage.qnr
    public final int tag() {
        return this.a;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.a) + "intEncoding=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
