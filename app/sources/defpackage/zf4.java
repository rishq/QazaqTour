package defpackage;

import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zf4 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zf4(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(((View) obj).getLayoutParams().width);
            case 6:
                return Float.valueOf(((View) obj).getLayoutParams().height);
            case 7:
                WeakHashMap weakHashMap = tj20.a;
                return Float.valueOf(((View) obj).getPaddingStart());
            default:
                WeakHashMap weakHashMap2 = tj20.a;
                return Float.valueOf(((View) obj).getPaddingEnd());
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((cg4) obj).b((PointF) obj2);
                break;
            case 1:
                ((cg4) obj).a((PointF) obj2);
                break;
            case 2:
                View view = (View) obj;
                PointF pointF = (PointF) obj2;
                tn20.c(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF2 = (PointF) obj2;
                tn20.c(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF3 = (PointF) obj2;
                int iRound = Math.round(pointF3.x);
                int iRound2 = Math.round(pointF3.y);
                tn20.c(view3, iRound, iRound2, view3.getWidth() + iRound, view3.getHeight() + iRound2);
                break;
            case 5:
                View view4 = (View) obj;
                view4.getLayoutParams().width = ((Float) obj2).intValue();
                view4.requestLayout();
                break;
            case 6:
                View view5 = (View) obj;
                view5.getLayoutParams().height = ((Float) obj2).intValue();
                view5.requestLayout();
                break;
            case 7:
                View view6 = (View) obj;
                int iIntValue = ((Float) obj2).intValue();
                int paddingTop = view6.getPaddingTop();
                WeakHashMap weakHashMap = tj20.a;
                view6.setPaddingRelative(iIntValue, paddingTop, view6.getPaddingEnd(), view6.getPaddingBottom());
                break;
            default:
                View view7 = (View) obj;
                WeakHashMap weakHashMap2 = tj20.a;
                view7.setPaddingRelative(view7.getPaddingStart(), view7.getPaddingTop(), ((Float) obj2).intValue(), view7.getPaddingBottom());
                break;
        }
    }
}
