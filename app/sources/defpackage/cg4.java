package defpackage;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cg4 {
    public int a;
    public int b;
    public int c;
    public int d;
    public final View e;
    public int f;
    public int g;

    public cg4(View view) {
        this.e = view;
    }

    public final void a(PointF pointF) {
        this.c = Math.round(pointF.x);
        int iRound = Math.round(pointF.y);
        this.d = iRound;
        int i = this.g + 1;
        this.g = i;
        if (this.f == i) {
            tn20.c(this.e, this.a, this.b, this.c, iRound);
            this.f = 0;
            this.g = 0;
        }
    }

    public final void b(PointF pointF) {
        this.a = Math.round(pointF.x);
        int iRound = Math.round(pointF.y);
        this.b = iRound;
        int i = this.f + 1;
        this.f = i;
        if (i == this.g) {
            tn20.c(this.e, this.a, iRound, this.c, this.d);
            this.f = 0;
            this.g = 0;
        }
    }
}
