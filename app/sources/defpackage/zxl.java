package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zxl extends f0m {
    public final a8k b;
    public final String c;

    public zxl(a8k a8kVar, String str) {
        a8kVar.getClass();
        this.b = a8kVar;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zxl)) {
            return false;
        }
        zxl zxlVar = (zxl) obj;
        return Intrinsics.f(this.b, zxlVar.b) && this.c.equals(zxlVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "OnMapPhotoSelected(mapPhoto=" + this.b + ", selectionKey=" + this.c + ")";
    }
}
