package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sak extends rak {
    public final String b;
    public final qbw c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sak(String str, qbw qbwVar) {
        super(str);
        str.getClass();
        this.b = str;
        this.c = qbwVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sak)) {
            return false;
        }
        sak sakVar = (sak) obj;
        return Intrinsics.f(this.b, sakVar.b) && this.c.equals(sakVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "TrailClusterSelection(source=" + this.b + ", bounds=" + this.c + ")";
    }
}
