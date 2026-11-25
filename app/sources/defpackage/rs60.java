package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rs60 implements Runnable {
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ uq60 i;

    public rs60(uq60 uq60Var, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3) {
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = bundle;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = uq60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.i.g2(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}
