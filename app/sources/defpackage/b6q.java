package defpackage;

import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b6q implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b6q(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int lineCount;
        int height;
        int height2;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                z5q z5qVar = (z5q) ((unm) obj).c;
                TextView textView = z5qVar.y;
                textView.getClass();
                Layout layout = textView.getLayout();
                if (layout != null && (lineCount = layout.getLineCount()) > 0 && layout.getEllipsisCount(lineCount - 1) > 0) {
                    ConstraintLayout constraintLayout = z5qVar.s;
                    constraintLayout.getClass();
                    l86 l86Var = new l86();
                    l86Var.e(R.layout.photo_bottom_details_view_multiline, z5qVar.d.getContext());
                    l86Var.b(constraintLayout);
                    break;
                }
                break;
            case 1:
                kiq kiqVar = (kiq) obj;
                int i9 = kiqVar.t;
                PopupWindow popupWindow = kiqVar.s;
                int i10 = i4 - i2;
                int i11 = i8 - i6;
                if ((i3 - i != i7 - i5 || i10 != i11) && popupWindow.isShowing()) {
                    kiqVar.u();
                    popupWindow.update(view, (kiqVar.getWidth() - popupWindow.getWidth()) - i9, (-popupWindow.getHeight()) - i9, -1, -1);
                }
                break;
            case 2:
                piq piqVar = (piq) obj;
                kiq kiqVar2 = piqVar.a;
                int width = (kiqVar2.getWidth() - kiqVar2.getPaddingLeft()) - kiqVar2.getPaddingRight();
                int height3 = (kiqVar2.getHeight() - kiqVar2.getPaddingBottom()) - kiqVar2.getPaddingTop();
                ViewGroup viewGroup = piqVar.d;
                int iC = piq.c(viewGroup) - (viewGroup != null ? viewGroup.getPaddingRight() + viewGroup.getPaddingLeft() : 0);
                if (viewGroup == null) {
                    height = 0;
                } else {
                    height = viewGroup.getHeight();
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        height += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    }
                }
                int paddingBottom = height - (viewGroup != null ? viewGroup.getPaddingBottom() + viewGroup.getPaddingTop() : 0);
                int iMax = Math.max(iC, piq.c(piqVar.l) + piq.c(piqVar.j));
                ViewGroup viewGroup2 = piqVar.e;
                if (viewGroup2 == null) {
                    height2 = 0;
                } else {
                    height2 = viewGroup2.getHeight();
                    ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        height2 += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                    }
                }
                boolean z = width <= iMax || height3 <= (height2 * 2) + paddingBottom;
                if (piqVar.B != z) {
                    piqVar.B = z;
                    view.post(new liq(piqVar, (byte) 1));
                }
                boolean z2 = i3 - i != i7 - i5;
                if (!piqVar.B && z2) {
                    view.post(new liq(piqVar, (byte) 2));
                    break;
                }
                break;
            default:
                u4r u4rVar = (u4r) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    u4rVar.a();
                    egj.R();
                    u4rVar.getViewPort();
                }
                break;
        }
    }
}
