package defpackage;

import android.os.Looper;
import androidx.media3.common.a;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mt9 implements nt9 {
    @Override // defpackage.nt9
    public final pxm b(kt9 kt9Var, a aVar) {
        if (aVar.t == null) {
            return null;
        }
        return new pxm(new DrmSession$DrmSessionException(new UnsupportedDrmException(), 6001));
    }

    @Override // defpackage.nt9
    public final int c(a aVar) {
        return aVar.t != null ? 1 : 0;
    }

    @Override // defpackage.nt9
    public final void a(Looper looper, tiq tiqVar) {
    }
}
