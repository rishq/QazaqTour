package defpackage;

import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vtn implements ztn {
    public final long a;
    public final snn b;
    public final Throwable c;
    public final File d;
    public final boolean e;
    public final ResultEntryPoint f;

    public vtn(long j, snn snnVar, Throwable th, File file, boolean z, ResultEntryPoint resultEntryPoint) {
        th.getClass();
        file.getClass();
        resultEntryPoint.getClass();
        this.a = j;
        this.b = snnVar;
        this.c = th;
        this.d = file;
        this.e = z;
        this.f = resultEntryPoint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vtn)) {
            return false;
        }
        vtn vtnVar = (vtn) obj;
        return this.a == vtnVar.a && this.b.equals(vtnVar.b) && Intrinsics.f(this.c, vtnVar.c) && Intrinsics.f(this.d, vtnVar.d) && this.e == vtnVar.e && this.f == vtnVar.f;
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31)) * 31, 31, this.e);
    }

    public final String toString() {
        return "Error(localId=" + this.a + ", data=" + this.b + ", throwable=" + this.c + ", contentImage=" + this.d + ", canRetry=" + this.e + ", entryPoint=" + this.f + ")";
    }
}
