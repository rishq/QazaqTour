package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b78 implements wgh {
    public final wgh b;
    public final wgh c;

    public b78(wgh wghVar, wgh wghVar2) {
        this.b = wghVar;
        this.c = wghVar2;
    }

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
        this.c.b(messageDigest);
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        if (obj instanceof b78) {
            b78 b78Var = (b78) obj;
            if (this.b.equals(b78Var.b) && this.c.equals(b78Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + CoreConstants.CURLY_RIGHT;
    }
}
