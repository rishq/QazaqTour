package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q9c {
    public final Uri a;
    public final Throwable b;

    public q9c(Uri uri, Throwable th) {
        uri.getClass();
        this.a = uri;
        this.b = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9c)) {
            return false;
        }
        q9c q9cVar = (q9c) obj;
        return Intrinsics.f(this.a, q9cVar.a) && this.b.equals(q9cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FailedVideoPick(sourceUri=" + this.a + ", cause=" + this.b + ")";
    }
}
