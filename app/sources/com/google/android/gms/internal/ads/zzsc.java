package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import defpackage.coi;
import defpackage.fbu;
import defpackage.h170;
import defpackage.r670;
import defpackage.u;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzsc extends Exception {
    public final String b;
    public final h170 c;
    public final String d;

    public zzsc(r670 r670Var, Exception exc, h170 h170Var) {
        this(u.j("Decoder init failed: ", h170Var.a, ", ", r670Var.toString()), exc, r670Var.m, h170Var, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : null);
    }

    public zzsc(r670 r670Var, zzsn zzsnVar, int i) {
        this(coi.g("Decoder init failed: [", i, "], ", r670Var.toString()), zzsnVar, r670Var.m, null, fbu.f(Math.abs(i), "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_"));
    }

    public zzsc(String str, Throwable th, String str2, h170 h170Var, String str3) {
        super(str, th);
        this.b = str2;
        this.c = h170Var;
        this.d = str3;
    }
}
