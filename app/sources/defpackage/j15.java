package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j15 {
    public final c1j a;
    public final c1j b;
    public final c1j c;
    public final e1j d;
    public final e1j e;

    public j15(c1j c1jVar, c1j c1jVar2, c1j c1jVar3, e1j e1jVar, e1j e1jVar2) {
        c1jVar.getClass();
        c1jVar2.getClass();
        c1jVar3.getClass();
        e1jVar.getClass();
        this.a = c1jVar;
        this.b = c1jVar2;
        this.c = c1jVar3;
        this.d = e1jVar;
        this.e = e1jVar2;
        if (e1jVar.e && e1jVar2 != null) {
            boolean z = e1jVar2.e;
        }
        boolean z2 = e1jVar.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j15.class != obj.getClass()) {
            return false;
        }
        j15 j15Var = (j15) obj;
        return Intrinsics.f(this.a, j15Var.a) && Intrinsics.f(this.b, j15Var.b) && Intrinsics.f(this.c, j15Var.c) && Intrinsics.f(this.d, j15Var.d) && Intrinsics.f(this.e, j15Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        e1j e1jVar = this.e;
        return iHashCode + (e1jVar != null ? e1jVar.hashCode() : 0);
    }

    public final String toString() {
        return "CombinedLoadStates(refresh=" + this.a + ", prepend=" + this.b + ", append=" + this.c + ", source=" + this.d + ", mediator=" + this.e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
