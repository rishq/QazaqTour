package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j72 extends l72 {
    public final b2p a;

    public j72(b2p b2pVar) {
        this.a = b2pVar;
    }

    @Override // defpackage.l72
    public final b2p a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j72) && Intrinsics.f(this.a, ((j72) obj).a);
    }

    public final int hashCode() {
        b2p b2pVar = this.a;
        if (b2pVar == null) {
            return 0;
        }
        return b2pVar.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
