package defpackage;

import android.os.Build;
import android.util.Base64;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class he2 implements zrx {
    public final /* synthetic */ byte b;

    public /* synthetic */ he2(byte b) {
        this.b = b;
    }

    @Override // defpackage.zrx
    public final Object get() {
        switch (this.b) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(va20.G("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                byte[] bArr = new byte[12];
                eq8.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 2:
                return new qo8(new m13(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, hqs.h);
            case 3:
                String strG = va20.G("ro.vendor.api_level");
                if (strG == null) {
                    strG = "";
                }
                return j62.c0(strG);
            case 4:
                try {
                    return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                } catch (Exception e) {
                    bwm.r(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
