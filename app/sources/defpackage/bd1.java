package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bd1 {
    public final ceh a;
    public final Object b;

    public bd1(nuu nuuVar) {
        ceh cehVarB = tos.a.b(nuuVar.getClass());
        Object key = nuuVar.getKey();
        this.a = cehVarB;
        this.b = key;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd1)) {
            return false;
        }
        bd1 bd1Var = (bd1) obj;
        return Intrinsics.f(this.a, bd1Var.a) && Intrinsics.f(this.b, bd1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimatedSceneKey(clazz=");
        sb.append(this.a);
        sb.append(", key=");
        return coi.k(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
