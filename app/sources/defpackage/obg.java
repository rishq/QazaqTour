package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class obg extends f8f {
    public final boolean a = true;
    public final cic b = cic.IMAGE_FORMAT;

    @Override // defpackage.f8f
    public final cic a() {
        return this.b;
    }

    public final String toString() {
        String strK;
        StringBuilder sb = new StringBuilder("ImageFormatFeature(imageCaptureOutputFormat=");
        boolean z = this.a;
        if (z) {
            strK = !z ? d6e.k("UNDEFINED(", z ? 1 : 0, CoreConstants.RIGHT_PARENTHESIS_CHAR) : "JPEG_R";
        } else {
            strK = "JPEG";
        }
        return u.o(sb, strK, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
