package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class raf extends taf {
    public final zbf a;
    public final int b;
    public final int c;
    public final String d;

    public raf(zbf zbfVar, int i, int i2, String str) {
        zbfVar.getClass();
        str.getClass();
        this.a = zbfVar;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof raf)) {
            return false;
        }
        raf rafVar = (raf) obj;
        return this.a == rafVar.a && this.b == rafVar.b && this.c == rafVar.c && Intrinsics.f(this.d, rafVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Sections(sectionType=" + this.a + ", sectionIndex=" + this.b + ", sectionItemIndex=" + this.c + ", analyticsTitle=" + this.d + ")";
    }
}
