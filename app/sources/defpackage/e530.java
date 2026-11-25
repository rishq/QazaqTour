package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e530 extends d530 {
    public e530(i530 i530Var, WindowInsets windowInsets) {
        super(i530Var, windowInsets);
    }

    @Override // defpackage.x430, defpackage.f530
    public List<Rect> f(int i) {
        return this.c.getBoundingRects(h530.a(i));
    }

    @Override // defpackage.x430, defpackage.f530
    public List<Rect> g(int i) {
        return this.c.getBoundingRectsIgnoringVisibility(h530.a(i));
    }

    public e530(i530 i530Var, e530 e530Var) {
        super(i530Var, e530Var);
    }

    @Override // defpackage.x430, defpackage.f530
    public void q() {
    }
}
