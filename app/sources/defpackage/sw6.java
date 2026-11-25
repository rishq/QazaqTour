package defpackage;

import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import com.canhub.cropper.CropImageOptions;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sw6 {
    public final Uri a;
    public final CropImageOptions b;

    public sw6(Uri uri, CropImageOptions cropImageOptions) {
        this.a = uri;
        this.b = cropImageOptions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sw6)) {
            return false;
        }
        sw6 sw6Var = (sw6) obj;
        return Intrinsics.f(this.a, sw6Var.a) && this.b.equals(sw6Var.b);
    }

    public final int hashCode() {
        Uri uri = this.a;
        return this.b.hashCode() + ((uri == null ? 0 : uri.hashCode()) * 31);
    }

    public final String toString() {
        return "CropImageContractOptions(uri=" + this.a + ", cropImageOptions=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
