package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v6x implements fhj {
    public final xvv a;
    public final List b;

    public v6x(xvv xvvVar, List list) {
        list.getClass();
        this.a = xvvVar;
        this.b = list;
    }

    @Override // defpackage.fhj
    public final xvv a() {
        return this.a;
    }

    @Override // defpackage.fhj
    public final List b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v6x)) {
            return false;
        }
        v6x v6xVar = (v6x) obj;
        return this.a == v6xVar.a && Intrinsics.f(this.b, v6xVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StaticConfig(minSeverity=");
        sb.append(this.a);
        sb.append(", logWriterList=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.b, sb);
    }
}
