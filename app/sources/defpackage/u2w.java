package defpackage;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u2w {
    public final String a;
    public final String b;
    public final Drawable c;
    public final int d;
    public final boolean e;

    public u2w(String str, String str2, Drawable drawable, int i, boolean z) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = drawable;
        this.d = i;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u2w)) {
            return false;
        }
        u2w u2wVar = (u2w) obj;
        return this.a.equals(u2wVar.a) && Intrinsics.f(this.b, u2wVar.b) && Intrinsics.f(this.c, u2wVar.c) && this.d == u2wVar.d && this.e == u2wVar.e;
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        Drawable drawable = this.c;
        return Boolean.hashCode(this.e) + d6e.a(this.d, (iA + (drawable == null ? 0 : drawable.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ShareTargetDataItem(id=", this.a, ", title=", this.b, ", drawable=");
        sbW.append(this.c);
        sbW.append(", paddingPx=");
        sbW.append(this.d);
        sbW.append(", enabled=");
        return u.m(")", sbW, this.e);
    }
}
