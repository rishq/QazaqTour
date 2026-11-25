package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import defpackage.tur;
import kotlin.Metadata;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/internal/compat/quirk/PreviewUnderExposureQuirk;", "Ltur;", "<init>", "()V", "camera-camera2_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreviewUnderExposureQuirk implements tur {
    public static final PreviewUnderExposureQuirk a = new PreviewUnderExposureQuirk();
    public static final boolean b = c.n(Build.BRAND, "TCL", true);

    private PreviewUnderExposureQuirk() {
    }
}
