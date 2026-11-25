package defpackage;

import com.qazaqtour.qazaqtour.worker.map.MapDownloadException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hn9 extends on9 {
    public final MapDownloadException a;

    public hn9(MapDownloadException mapDownloadException) {
        mapDownloadException.getClass();
        this.a = mapDownloadException;
    }

    public final MapDownloadException a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hn9) && Intrinsics.f(this.a, ((hn9) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Error(error=" + this.a + ")";
    }
}
