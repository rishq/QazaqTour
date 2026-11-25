package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o2v {
    public final String a;
    public final cpy b;
    public final kmd c;
    public final vmd d;

    public o2v(String str, cpy cpyVar, kmd kmdVar, vmd vmdVar) {
        str.getClass();
        cpyVar.getClass();
        kmdVar.getClass();
        vmdVar.getClass();
        this.a = str;
        this.b = cpyVar;
        this.c = kmdVar;
        this.d = vmdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2v)) {
            return false;
        }
        o2v o2vVar = (o2v) obj;
        return Intrinsics.f(this.a, o2vVar.a) && Intrinsics.f(this.b, o2vVar.b) && Intrinsics.f(this.c, o2vVar.c) && Intrinsics.f(this.d, o2vVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + rr4.b(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "SearchBoxTextFieldParams(searchText=" + this.a + ", searchHint=" + this.b + ", focusManager=" + this.c + ", focusRequester=" + this.d + ")";
    }
}
