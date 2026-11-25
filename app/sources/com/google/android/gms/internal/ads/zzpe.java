package com.google.android.gms.internal.ads;

import defpackage.fbu;
import defpackage.r670;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzpe extends Exception {
    public final int b;
    public final boolean c;
    public final r670 d;

    public zzpe(int i, r670 r670Var, boolean z) {
        super(fbu.f(i, "AudioTrack write failed: "));
        this.c = z;
        this.b = i;
        this.d = r670Var;
    }
}
