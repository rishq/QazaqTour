package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i72 extends l72 {
    public final b2p a;
    public final eua b;

    public i72(b2p b2pVar, eua euaVar) {
        this.a = b2pVar;
        this.b = euaVar;
    }

    @Override // defpackage.l72
    public final b2p a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i72)) {
            return false;
        }
        i72 i72Var = (i72) obj;
        return Intrinsics.f(this.a, i72Var.a) && this.b.equals(i72Var.b);
    }

    public final int hashCode() {
        b2p b2pVar = this.a;
        return this.b.hashCode() + ((b2pVar == null ? 0 : b2pVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.a + ", result=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
