package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bbo implements wgh {
    public final uu3 b = new uu3(0);

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            uu3 uu3Var = this.b;
            if (i >= uu3Var.d) {
                return;
            }
            xao xaoVar = (xao) uu3Var.h(i);
            Object objL = this.b.l(i);
            wao waoVar = xaoVar.b;
            if (xaoVar.d == null) {
                xaoVar.d = xaoVar.c.getBytes(wgh.a);
            }
            waoVar.d(xaoVar.d, objL, messageDigest);
            i++;
        }
    }

    public final Object c(xao xaoVar) {
        uu3 uu3Var = this.b;
        return uu3Var.containsKey(xaoVar) ? uu3Var.get(xaoVar) : xaoVar.a;
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        if (obj instanceof bbo) {
            return this.b.equals(((bbo) obj).b);
        }
        return false;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.b + CoreConstants.CURLY_RIGHT;
    }
}
