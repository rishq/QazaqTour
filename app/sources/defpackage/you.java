package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class you {
    public final uou a;
    public final cpy b;
    public final cpy c;
    public final x8g d;

    public you(uou uouVar, cpy cpyVar, cpy cpyVar2, x8g x8gVar) {
        uouVar.getClass();
        x8gVar.getClass();
        this.a = uouVar;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = x8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof you)) {
            return false;
        }
        you youVar = (you) obj;
        return Intrinsics.f(this.a, youVar.a) && this.b.equals(youVar.b) && this.c.equals(youVar.c) && Intrinsics.f(this.d, youVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + rr4.b(this.c, rr4.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "SavedSearchResultViewState(id=" + this.a + ", title=" + this.b + ", subtitle=" + this.c + ", icon=" + this.d + ")";
    }
}
