package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zjn {
    public final long a;
    public final mon b;
    public final String c;
    public final List d;
    public final mnn e;
    public final bqn f;

    public zjn(long j, mon monVar, String str, List list, mnn mnnVar, bqn bqnVar) {
        str.getClass();
        list.getClass();
        this.a = j;
        this.b = monVar;
        this.c = str;
        this.d = list;
        this.e = mnnVar;
        this.f = bqnVar;
    }

    public final uun a(long j) {
        Object next;
        Iterator it = this.d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((uun) next).a != j);
        uun uunVar = (uun) next;
        if (uunVar != null) {
            return uunVar;
        }
        k530.f("Observation suggestion ID is invalid");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zjn)) {
            return false;
        }
        zjn zjnVar = (zjn) obj;
        return this.a == zjnVar.a && Intrinsics.f(this.b, zjnVar.b) && Intrinsics.f(this.c, zjnVar.c) && Intrinsics.f(this.d, zjnVar.d) && Intrinsics.f(this.e, zjnVar.e) && Intrinsics.f(this.f, zjnVar.f);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        mon monVar = this.b;
        int iB = fbu.b(fbu.a((iHashCode + (monVar == null ? 0 : Long.hashCode(monVar.a))) * 31, 31, this.c), 31, this.d);
        mnn mnnVar = this.e;
        int iHashCode2 = (iB + (mnnVar == null ? 0 : mnnVar.hashCode())) * 31;
        bqn bqnVar = this.f;
        return iHashCode2 + (bqnVar != null ? bqnVar.hashCode() : 0);
    }

    public final String toString() {
        return "Observation(localId=" + this.a + ", canonicalId=" + this.b + ", imageFileName=" + this.c + ", suggestions=" + this.d + ", details=" + this.e + ", metadata=" + this.f + ")";
    }
}
