package com.google.android.gms.internal.ads;

import defpackage.d6e;
import defpackage.h18;
import defpackage.r670;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzpb extends Exception {
    public final int b;
    public final boolean c;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzpb(int i, int i2, int i3, int i4, r670 r670Var, boolean z, RuntimeException runtimeException) {
        String strValueOf = String.valueOf(r670Var);
        StringBuilder sbS = d6e.s(i, i2, "AudioTrack init failed ", " Config(", ", ");
        h18.o(i3, i4, ", ", ") ", sbS);
        sbS.append(strValueOf);
        sbS.append(true != z ? "" : " (recoverable)");
        super(sbS.toString(), runtimeException);
        this.b = i;
        this.c = z;
    }
}
