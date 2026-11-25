package defpackage;

import android.content.ContentResolver;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h7q implements j7q {
    public final w9w a;
    public final ContentResolver b;

    public h7q(w9w w9wVar, ContentResolver contentResolver) {
        w9wVar.getClass();
        contentResolver.getClass();
        this.a = w9wVar;
        this.b = contentResolver;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h7q)) {
            return false;
        }
        h7q h7qVar = (h7q) obj;
        return this.a == h7qVar.a && Intrinsics.f(this.b, h7qVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AutoUpload(showPhotosPermissionStatus=" + this.a + ", contentResolver=" + this.b + ")";
    }
}
