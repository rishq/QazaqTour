package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y530 implements x530 {
    public final k39 b;

    public y530() {
        this.b = Build.VERSION.SDK_INT >= 34 ? l39.b : fb20.f;
        iz4.f(1, 2, 4, 8, 16, 32, 64, 128);
    }
}
