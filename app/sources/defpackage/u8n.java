package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u8n {
    public final long a;
    public final hr10 b;
    public final int c;
    public final kr10 d;

    public u8n(long j, hr10 hr10Var, int i, kr10 kr10Var) {
        hr10Var.getClass();
        kr10Var.getClass();
        this.a = j;
        this.b = hr10Var;
        this.c = i;
        this.d = kr10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u8n)) {
            return false;
        }
        u8n u8nVar = (u8n) obj;
        return this.a == u8nVar.a && Intrinsics.f(this.b, u8nVar.b) && this.c == u8nVar.c && Intrinsics.f(this.d, u8nVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + d6e.a(-1, d6e.a(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "NotificationConnectionActionDetails(targetUserId=" + this.a + ", action=" + this.b + ", itemIndex=" + this.c + ", carouselIndex=-1, suggestionContext=" + this.d + ")";
    }
}
