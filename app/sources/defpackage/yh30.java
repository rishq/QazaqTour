package defpackage;

import java.net.URL;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class yh30 extends mi30 {
    public final URL a;
    public final List b;

    public yh30(URL url, List list) {
        url.getClass();
        list.getClass();
        this.a = url;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh30)) {
            return false;
        }
        yh30 yh30Var = (yh30) obj;
        return Intrinsics.f(this.a, yh30Var.a) && Intrinsics.f(this.b, yh30Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(localFileUrl=" + this.a + ", eventDigest=" + this.b + ")";
    }
}
