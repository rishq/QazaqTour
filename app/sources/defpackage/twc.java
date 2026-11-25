package defpackage;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class twc {
    public final String a;
    public final Handler b;

    public twc(Handler handler, String str) {
        str.getClass();
        this.a = str;
        this.b = handler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof twc)) {
            return false;
        }
        twc twcVar = (twc) obj;
        return Intrinsics.f(this.a, twcVar.a) && this.b.equals(twcVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(10) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "FileLoggingConfiguration(filesDir=" + this.a + ", handler=" + this.b + ", rollingLogFiles=10)";
    }
}
