package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c5t {
    public final cpy a;
    public final c39 b;
    public final boolean c;

    public c5t(cpy cpyVar, c39 c39Var, boolean z) {
        c39Var.getClass();
        this.a = cpyVar;
        this.b = c39Var;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c5t)) {
            return false;
        }
        c5t c5tVar = (c5t) obj;
        return Intrinsics.f(this.a, c5tVar.a) && this.b == c5tVar.b && this.c == c5tVar.c;
    }

    public final int hashCode() {
        cpy cpyVar = this.a;
        int iHashCode = cpyVar == null ? 0 : cpyVar.hashCode();
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReportConditionsToastViewState(toastText=");
        sb.append(this.a);
        sb.append(", toastDuration=");
        sb.append(this.b);
        sb.append(", isError=");
        return u.m(")", sb, this.c);
    }
}
