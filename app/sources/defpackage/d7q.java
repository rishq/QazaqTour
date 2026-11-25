package defpackage;

import android.content.ContentResolver;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d7q implements m7q {
    public final w9w a;
    public final ContentResolver b;

    public d7q(w9w w9wVar, ContentResolver contentResolver) {
        w9wVar.getClass();
        contentResolver.getClass();
        this.a = w9wVar;
        this.b = contentResolver;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d7q)) {
            return false;
        }
        d7q d7qVar = (d7q) obj;
        return this.a == d7qVar.a && Intrinsics.f(this.b, d7qVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InitialConfigureAutoUpload(showPhotosPermissionStatus=" + this.a + ", contentResolver=" + this.b + ")";
    }
}
