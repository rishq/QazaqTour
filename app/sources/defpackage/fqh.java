package defpackage;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fqh {
    public final tfg a;
    public final Uri b;

    public fqh(tfg tfgVar, Uri uri) {
        this.a = tfgVar;
        this.b = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fqh)) {
            return false;
        }
        fqh fqhVar = (fqh) obj;
        return this.a.equals(fqhVar.a) && Intrinsics.f(this.b, fqhVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        Uri uri = this.b;
        return iHashCode + (uri == null ? 0 : uri.hashCode());
    }

    public final String toString() {
        return "LandmarkLensShareViewState(destinations=" + this.a + ", uri=" + this.b + ")";
    }
}
