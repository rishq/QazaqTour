package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ppk implements s170 {
    public final int b;
    public MediaCodecInfo[] c;

    public ppk(boolean z, boolean z2, boolean z3) {
        this.b = (z || z2 || z3) ? 1 : 0;
    }

    @Override // defpackage.s170
    public int b() {
        MediaCodecInfo[] codecInfos = this.c;
        if (codecInfos == null) {
            codecInfos = new MediaCodecList(this.b).getCodecInfos();
            this.c = codecInfos;
        }
        return codecInfos.length;
    }

    @Override // defpackage.s170
    public boolean c() {
        return true;
    }

    @Override // defpackage.s170
    public boolean g(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // defpackage.s170
    public boolean l(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // defpackage.s170
    public MediaCodecInfo w(int i) {
        MediaCodecInfo[] codecInfos = this.c;
        if (codecInfos == null) {
            codecInfos = new MediaCodecList(this.b).getCodecInfos();
            this.c = codecInfos;
        }
        return codecInfos[i];
    }

    public ppk(boolean z, boolean z2) {
        int i = 1;
        if (!z && !z2) {
            i = 0;
        }
        this.b = i;
    }
}
