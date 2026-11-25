package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nvo implements svo {
    public final String a;
    public final tfg b;
    public final u8v c;

    public nvo(String str, tfg tfgVar, u8v u8vVar) {
        this.a = str;
        this.b = tfgVar;
        this.c = u8vVar;
    }

    @Override // defpackage.svo
    public final u8v b() {
        return this.c;
    }

    @Override // defpackage.svo
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nvo)) {
            return false;
        }
        nvo nvoVar = (nvo) obj;
        return this.a.equals(nvoVar.a) && this.b.equals(nvoVar.b) && Intrinsics.f(this.c, nvoVar.c);
    }

    public final int hashCode() {
        int iB = fbu.b(this.a.hashCode() * 31, 31, this.b.b);
        u8v u8vVar = this.c;
        return iB + (u8vVar == null ? 0 : u8vVar.hashCode());
    }

    public final String toString() {
        return "PhotoHighlightsCarousel(sectionId=" + a9v.a(this.a) + ", items=" + this.b + ", eventProperties=" + this.c + ")";
    }
}
