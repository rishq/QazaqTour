package defpackage;

import android.graphics.Rect;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x750 implements s540 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gt40 c;

    public /* synthetic */ x750(gt40 gt40Var, byte b) {
        this.b = b;
        this.c = gt40Var;
    }

    @Override // defpackage.s540
    public final void H(r540 r540Var) {
        byte b = this.b;
        gt40 gt40Var = this.c;
        switch (b) {
            case 0:
                wt40 wt40VarW = gt40Var.W();
                Rect rect = r540Var.d;
                wt40VarW.e0(rect.left, rect.top);
                break;
            case 1:
                HashMap map = new HashMap();
                map.put("isVisible", true != r540Var.j ? "0" : "1");
                gt40Var.c("onAdVisibilityChanged", map);
                break;
            default:
                wt40 wt40VarW2 = gt40Var.W();
                Rect rect2 = r540Var.d;
                wt40VarW2.e0(rect2.left, rect2.top);
                break;
        }
    }
}
