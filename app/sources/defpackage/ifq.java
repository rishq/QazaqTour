package defpackage;

import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ifq extends c6j {
    @Override // defpackage.c6j
    public final void H(float f, long j, long j2) {
        Magnifier magnifier = (Magnifier) this.c;
        if (!Float.isNaN(f)) {
            magnifier.setZoom(f);
        }
        if ((9223372034707292159L & j2) != 9205357640488583168L) {
            magnifier.show(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
        } else {
            magnifier.show(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }
}
