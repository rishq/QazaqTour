package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ruo extends xuo {
    public final ArrayList a;
    public final String b;
    public final u8v c;

    public ruo(ArrayList arrayList, String str, u8v u8vVar) {
        this.a = arrayList;
        this.b = str;
        this.c = u8vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ruo)) {
            return false;
        }
        ruo ruoVar = (ruo) obj;
        return this.a.equals(ruoVar.a) && this.b.equals(ruoVar.b) && Intrinsics.f(this.c, ruoVar.c);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        u8v u8vVar = this.c;
        return iA + (u8vVar == null ? 0 : u8vVar.hashCode());
    }

    public final String toString() {
        return "PhotoHighlightsCarousel(items=" + this.a + ", sectionId=" + a9v.a(this.b) + ", eventProperties=" + this.c + ")";
    }
}
