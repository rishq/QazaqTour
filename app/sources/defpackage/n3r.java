package defpackage;

import android.net.Uri;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n3r {
    public final String a;
    public final Uri b;
    public final File c;
    public final wh20 d;

    public n3r(String str, Uri uri, File file, wh20 wh20Var) {
        str.getClass();
        uri.getClass();
        file.getClass();
        wh20Var.getClass();
        this.a = str;
        this.b = uri;
        this.c = file;
        this.d = wh20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3r)) {
            return false;
        }
        n3r n3rVar = (n3r) obj;
        return Intrinsics.f(this.a, n3rVar.a) && Intrinsics.f(this.b, n3rVar.b) && Intrinsics.f(this.c, n3rVar.c) && Intrinsics.f(this.d, n3rVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PreparedVideoUpload(clientUid=" + this.a + ", sourceUri=" + this.b + ", localFile=" + this.c + ", metadata=" + this.d + ")";
    }
}
