package defpackage;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class is9 extends xsc {
    public final Drawable a;
    public final boolean b;
    public final b98 c;

    public is9(Drawable drawable, boolean z, b98 b98Var) {
        this.a = drawable;
        this.b = z;
        this.c = b98Var;
    }

    public final b98 a() {
        return this.c;
    }

    public final Drawable b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof is9)) {
            return false;
        }
        is9 is9Var = (is9) obj;
        return Intrinsics.f(this.a, is9Var.a) && this.b == is9Var.b && this.c == is9Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }
}
