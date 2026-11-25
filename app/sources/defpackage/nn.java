package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nn implements rn {
    public final String a;
    public final Uri b;

    public nn(Uri uri, String str) {
        str.getClass();
        uri.getClass();
        this.a = str;
        this.b = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nn)) {
            return false;
        }
        nn nnVar = (nn) obj;
        return Intrinsics.f(this.a, nnVar.a) && Intrinsics.f(this.b, nnVar.b);
    }

    @Override // defpackage.rn
    public final String getKey() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Copying(key=" + this.a + ", sourceUri=" + this.b + ")";
    }
}
