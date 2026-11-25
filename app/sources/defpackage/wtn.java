package defpackage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wtn implements ztn {
    public final File a;
    public final boolean b;

    public wtn(File file, boolean z) {
        this.a = file;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wtn)) {
            return false;
        }
        wtn wtnVar = (wtn) obj;
        return Intrinsics.f(this.a, wtnVar.a) && this.b == wtnVar.b;
    }

    public final int hashCode() {
        File file = this.a;
        return Boolean.hashCode(this.b) + ((file == null ? 0 : file.hashCode()) * 31);
    }

    public final String toString() {
        return "Loading(contentImage=" + this.a + ", showSaveToLogbookButton=" + this.b + ")";
    }
}
