package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l6c implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l6c(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        byte b = this.b;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                View view = (View) obj;
                i530 i530Var = (i530) obj2;
                Rect rect = ((elg) obj3).a;
                dlg dlgVar = (dlg) obj4;
                ViewGroup.MarginLayoutParams marginLayoutParams = dlgVar != null ? dlgVar.a : null;
                view.getClass();
                i530Var.getClass();
                Pair pairM = q6c.m(i530Var, (f6t) obj5);
                int iIntValue = ((Number) pairM.b).intValue();
                int iIntValue2 = ((Number) pairM.c).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    k530.j("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return null;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams2.topMargin = (marginLayoutParams != null ? marginLayoutParams.topMargin : 0) + iIntValue;
                marginLayoutParams2.bottomMargin = (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0) + iIntValue2;
                view.setLayoutParams(marginLayoutParams2);
                return Unit.a;
            case 1:
                View view2 = (View) obj;
                i530 i530Var2 = (i530) obj2;
                Rect rect2 = ((elg) obj3).a;
                view2.getClass();
                i530Var2.getClass();
                Pair pairM2 = q6c.m(i530Var2, (f6t) obj5);
                int iIntValue3 = ((Number) pairM2.b).intValue();
                int iIntValue4 = ((Number) pairM2.c).intValue();
                int i2 = rect2.top;
                view2.setPadding(view2.getPaddingLeft(), iIntValue3 + i2, view2.getPaddingRight(), i2 + iIntValue4);
                return Unit.a;
            default:
                exh exhVar = (exh) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i = (((wce) rk5Var).h(exhVar) ? 4 : 2) | iIntValue6;
                } else {
                    i = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue5) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    z110 z110Var = (z110) ((List) obj5).get(iIntValue5);
                    wceVar.F0(-1113561567);
                    tqi.b(z110Var, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
        }
    }
}
