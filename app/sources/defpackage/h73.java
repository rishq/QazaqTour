package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.timepicker.ClockFaceView;
import com.google.android.material.timepicker.ClockHandView;
import io.ktor.utils.io.ByteChannelKt;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h73 extends m7 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public h73(DrawerLayout drawerLayout) {
        this.e = (byte) 3;
        this.f = drawerLayout;
        new Rect();
    }

    @Override // defpackage.m7
    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.e) {
            case 3:
                DrawerLayout drawerLayout = (DrawerLayout) this.f;
                if (accessibilityEvent.getEventType() != 32) {
                    return this.b.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
                }
                accessibilityEvent.getText();
                View viewE = drawerLayout.e();
                if (viewE != null) {
                    int iG = drawerLayout.g(viewE);
                    WeakHashMap weakHashMap = tj20.a;
                    Gravity.getAbsoluteGravity(iG, drawerLayout.getLayoutDirection());
                }
                return true;
            default:
                return super.a(view, accessibilityEvent);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // defpackage.m7
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        boolean z;
        wyo wyoVar;
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) obj).e);
                break;
            case 3:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
                break;
            case 9:
                lm20 lm20Var = (lm20) obj;
                super.c(view, accessibilityEvent);
                accessibilityEvent.setClassName(lm20.class.getName());
                wyo wyoVar2 = lm20Var.f;
                if (wyoVar2 != null) {
                    z = wyoVar2.d() > 1;
                }
                accessibilityEvent.setScrollable(z);
                if (accessibilityEvent.getEventType() == 4096 && (wyoVar = lm20Var.f) != null) {
                    accessibilityEvent.setItemCount(wyoVar.d());
                    accessibilityEvent.setFromIndex(lm20Var.g);
                    accessibilityEvent.setToIndex(lm20Var.g);
                    break;
                }
                break;
            default:
                super.c(view, accessibilityEvent);
                break;
        }
    }

    @Override // defpackage.m7
    public final void d(View view, b8 b8Var) {
        byte b = this.e;
        int i = -1;
        boolean z = false;
        Object obj = this.f;
        View.AccessibilityDelegate accessibilityDelegate = this.b;
        switch (b) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = b8Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                b8Var.a(ByteChannelKt.CHANNEL_MAX_SIZE);
                accessibilityNodeInfo.setDismissable(true);
                break;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = b8Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo2.setCheckable(checkableImageButton.f);
                accessibilityNodeInfo2.setChecked(checkableImageButton.e);
                break;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo3 = b8Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
                if (iIntValue > 0) {
                    accessibilityNodeInfo3.setTraversalAfter((View) ((ClockFaceView) obj).x.get(iIntValue - 1));
                }
                b8Var.j(a8.b(0, 1, iIntValue, 1, view.isSelected()));
                accessibilityNodeInfo3.setClickable(true);
                b8Var.b(v7.g);
                break;
            case 3:
                int[] iArr = DrawerLayout.C;
                AccessibilityNodeInfo accessibilityNodeInfo4 = b8Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo4);
                b8Var.h("androidx.drawerlayout.widget.DrawerLayout");
                accessibilityNodeInfo4.setFocusable(false);
                accessibilityNodeInfo4.setFocused(false);
                accessibilityNodeInfo4.removeAction((AccessibilityNodeInfo.AccessibilityAction) v7.e.a);
                accessibilityNodeInfo4.removeAction((AccessibilityNodeInfo.AccessibilityAction) v7.f.a);
                break;
            case 4:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, b8Var.a);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i2 = MaterialButtonToggleGroup.l;
                if (view instanceof MaterialButton) {
                    int i3 = 0;
                    for (int i4 = 0; i4 < materialButtonToggleGroup.getChildCount(); i4++) {
                        if (materialButtonToggleGroup.getChildAt(i4) == view) {
                            i = i3;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i4) instanceof MaterialButton) && materialButtonToggleGroup.c(i4)) {
                                i3++;
                            }
                        }
                    }
                }
                b8Var.j(a8.b(0, 1, i, 1, ((MaterialButton) view).o));
                break;
            case 5:
                AccessibilityNodeInfo accessibilityNodeInfo5 = b8Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo5);
                MaterialCalendar materialCalendar = (MaterialCalendar) obj;
                accessibilityNodeInfo5.setHintText(materialCalendar.l.getVisibility() == 0 ? materialCalendar.getString(R.string.mtrl_picker_toggle_to_year_selection) : materialCalendar.getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
            case 6:
                AccessibilityNodeInfo accessibilityNodeInfo6 = b8Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo6);
                accessibilityNodeInfo6.setCheckable(((NavigationMenuItemView) obj).y);
                break;
            case 7:
                a0r a0rVar = (a0r) obj;
                a0rVar.h.d(view, b8Var);
                RecyclerView recyclerView = a0rVar.g;
                recyclerView.getClass();
                int iL = RecyclerView.L(view);
                c adapter = recyclerView.getAdapter();
                if (adapter instanceof szq) {
                    ((szq) adapter).i(iL);
                    break;
                }
                break;
            case 8:
                view.getClass();
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, b8Var.a);
                b8Var.b(new v7(16, (String) obj));
                break;
            default:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, b8Var.a);
                b8Var.h(lm20.class.getName());
                lm20 lm20Var = (lm20) obj;
                wyo wyoVar = lm20Var.f;
                if (wyoVar != null && wyoVar.d() > 1) {
                    z = true;
                }
                b8Var.l(z);
                if (lm20Var.canScrollHorizontally(1)) {
                    b8Var.a(4096);
                }
                if (lm20Var.canScrollHorizontally(-1)) {
                    b8Var.a(8192);
                }
                break;
        }
    }

    @Override // defpackage.m7
    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        switch (this.e) {
            case 3:
                int[] iArr = DrawerLayout.C;
                return this.b.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            default:
                return super.f(viewGroup, view, accessibilityEvent);
        }
    }

    @Override // defpackage.m7
    public boolean g(View view, int i, Bundle bundle) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (i != 1048576) {
                    return super.g(view, i, bundle);
                }
                ((m73) obj).b();
                return true;
            case 2:
                ClockHandView clockHandView = ((ClockFaceView) obj).u;
                if (i != 16) {
                    return super.g(view, i, bundle);
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                float width = (view.getWidth() / 2.0f) + view.getX();
                float height = (view.getHeight() / 2.0f) + view.getY();
                clockHandView.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, width, height, 0));
                clockHandView.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, width, height, 0));
                return true;
            case 7:
                return ((a0r) obj).h.g(view, i, bundle);
            case 9:
                lm20 lm20Var = (lm20) obj;
                if (super.g(view, i, bundle)) {
                    return true;
                }
                if (i != 4096) {
                    if (i == 8192 && lm20Var.canScrollHorizontally(-1)) {
                        lm20Var.setCurrentItem(lm20Var.g - 1);
                        return true;
                    }
                } else if (lm20Var.canScrollHorizontally(1)) {
                    lm20Var.setCurrentItem(lm20Var.g + 1);
                    return true;
                }
                return false;
            default:
                return super.g(view, i, bundle);
        }
    }

    public /* synthetic */ h73(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }
}
