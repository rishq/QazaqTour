package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jgn implements wgh {
    public final Object b;

    public jgn(Object obj) {
        mcj.I(obj, "Argument must not be null");
        this.b = obj;
    }

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(wgh.a));
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        if (obj instanceof jgn) {
            return this.b.equals(((jgn) obj).b);
        }
        return false;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return coi.k(new StringBuilder("ObjectKey{object="), this.b, CoreConstants.CURLY_RIGHT);
    }
}
