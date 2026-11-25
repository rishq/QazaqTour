package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hdi extends idi {
    public final String a;
    public final jny b;

    public hdi(String str, jny jnyVar) {
        this.a = str;
        this.b = jnyVar;
    }

    @Override // defpackage.idi
    public final jny b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hdi)) {
            return false;
        }
        hdi hdiVar = (hdi) obj;
        return this.a.equals(hdiVar.a) && Intrinsics.f(this.b, hdiVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        jny jnyVar = this.b;
        return (iHashCode + (jnyVar != null ? jnyVar.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return u.o(new StringBuilder("LinkAnnotation.Url(url="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
