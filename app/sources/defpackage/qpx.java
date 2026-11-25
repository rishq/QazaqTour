package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qpx {
    public final l7v a;
    public final u5s b;
    public final boolean c;

    public qpx(l7v l7vVar, u5s u5sVar, boolean z) {
        l7vVar.getClass();
        u5sVar.getClass();
        this.a = l7vVar;
        this.b = u5sVar;
        this.c = z;
    }

    public final l7v a() {
        return this.a;
    }

    public final u5s b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qpx)) {
            return false;
        }
        qpx qpxVar = (qpx) obj;
        return Intrinsics.f(this.a, qpxVar.a) && Intrinsics.f(this.b, qpxVar.b) && this.c == qpxVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuggestionSections(nlsItem=");
        sb.append(this.a);
        sb.append(", recommendedSuggestions=");
        sb.append(this.b);
        sb.append(", isTripAssistantAvailable=");
        return u.m(")", sb, this.c);
    }
}
