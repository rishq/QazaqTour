package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qkh {
    public static final qkh c = new qkh(null, null);
    public final skh a;
    public final nkh b;

    public qkh(skh skhVar, nkh nkhVar) {
        this.a = skhVar;
        this.b = nkhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qkh)) {
            return false;
        }
        qkh qkhVar = (qkh) obj;
        return this.a == qkhVar.a && Intrinsics.f(this.b, qkhVar.b);
    }

    public final int hashCode() {
        skh skhVar = this.a;
        int iHashCode = (skhVar == null ? 0 : skhVar.hashCode()) * 31;
        nkh nkhVar = this.b;
        return iHashCode + (nkhVar != null ? nkhVar.hashCode() : 0);
    }

    public final String toString() {
        return "KmTypeProjection(variance=" + this.a + ", type=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
