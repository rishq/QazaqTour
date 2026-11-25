package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ubr {
    public final int a;
    public final nv2 b;
    public final Rect c;
    public final int d;
    public final int e;
    public final Matrix f;
    public final y7t g;
    public final String h;
    public final lpi j;
    public int k = -1;
    public final ArrayList i = new ArrayList();

    public ubr(w74 w74Var, nv2 nv2Var, y7t y7tVar, lpi lpiVar, int i) {
        this.a = i;
        this.b = nv2Var;
        this.e = nv2Var.h;
        this.d = nv2Var.g;
        this.c = nv2Var.e;
        this.f = nv2Var.f;
        this.g = y7tVar;
        this.h = String.valueOf(w74Var.hashCode());
        List<p84> list = w74Var.a;
        Objects.requireNonNull(list);
        for (p84 p84Var : list) {
            ArrayList arrayList = this.i;
            p84Var.getClass();
            arrayList.add(0);
        }
        this.j = lpiVar;
    }
}
