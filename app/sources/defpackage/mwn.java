package defpackage;

import com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class mwn extends ywn {
    public static final lwn Companion = new lwn();
    public static final xvh[] c = {myh.a(f2i.PUBLICATION, new c3n(HttpConstants.CR))};
    public final CameraEntryPoint b;

    public /* synthetic */ mwn(int i, CameraEntryPoint cameraEntryPoint) {
        if (1 == (i & 1)) {
            this.b = cameraEntryPoint;
        } else {
            waj.j0(i, 1, kwn.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mwn) && this.b == ((mwn) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Camera(entryPoint=" + this.b + ")";
    }

    public mwn(CameraEntryPoint cameraEntryPoint) {
        cameraEntryPoint.getClass();
        this.b = cameraEntryPoint;
    }
}
