package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.media.ImageReader;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wfc implements AutoCloseable {
    public final OutputConfiguration b;
    public final ImageReader c;

    public wfc(OutputConfiguration outputConfiguration, ImageReader imageReader) {
        this.b = outputConfiguration;
        this.c = imageReader;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ImageReader imageReader = this.c;
        if (imageReader != null) {
            imageReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wfc)) {
            return false;
        }
        wfc wfcVar = (wfc) obj;
        return this.b.equals(wfcVar.b) && Intrinsics.f(this.c, wfcVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        ImageReader imageReader = this.c;
        return iHashCode + (imageReader == null ? 0 : imageReader.hashCode());
    }

    public final String toString() {
        return "CloseableOutputConfiguration(value=" + this.b + ", backingImageReader=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
