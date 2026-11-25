package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import defpackage.h170;
import defpackage.vi50;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class zzry extends zzgy {
    public final int b;

    public zzry(IllegalStateException illegalStateException, h170 h170Var) {
        super("Decoder failed: ".concat(String.valueOf(h170Var == null ? null : h170Var.a)), illegalStateException);
        boolean z = illegalStateException instanceof MediaCodec.CodecException;
        if (z) {
            ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        int i = vi50.a;
        this.b = z ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0;
    }
}
