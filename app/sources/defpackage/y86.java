package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y86 {
    public final Uri a;
    public final boolean b;

    public y86(boolean z, Uri uri) {
        uri.getClass();
        this.a = uri;
        this.b = z;
    }

    public final Uri a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!y86.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        y86 y86Var = (y86) obj;
        return Intrinsics.f(this.a, y86Var.a) && this.b == y86Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
