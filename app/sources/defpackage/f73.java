package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f73 implements Handler.Callback {
    public final /* synthetic */ byte b;

    public /* synthetic */ f73(byte b) {
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        byte b = 1;
        int height = 0;
        Object[] objArr = 0;
        switch (this.b) {
            case 0:
                int i = message.what;
                if (i != 0) {
                    if (i != 1) {
                        return false;
                    }
                    m73 m73Var = (m73) message.obj;
                    int i2 = message.arg1;
                    l73 l73Var = m73Var.c;
                    AccessibilityManager accessibilityManager = m73Var.o;
                    if ((accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) || l73Var.getVisibility() != 0) {
                        m73Var.h(i2);
                        return true;
                    }
                    if (l73Var.getAnimationMode() == 1) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.setInterpolator(ve1.a);
                        valueAnimatorOfFloat.addUpdateListener(new d73(m73Var, (byte) 0));
                        valueAnimatorOfFloat.setDuration(75L);
                        valueAnimatorOfFloat.addListener(new c73(m73Var, i2, objArr == true ? 1 : 0));
                        valueAnimatorOfFloat.start();
                        return true;
                    }
                    ValueAnimator valueAnimator = new ValueAnimator();
                    l73 l73Var2 = m73Var.c;
                    int height2 = l73Var2.getHeight();
                    ViewGroup.LayoutParams layoutParams = l73Var2.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        height2 += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    }
                    valueAnimator.setIntValues(0, height2);
                    valueAnimator.setInterpolator(ve1.b);
                    valueAnimator.setDuration(250L);
                    valueAnimator.addListener(new c73(m73Var, i2, b));
                    valueAnimator.addUpdateListener(new d73(m73Var, (byte) 3));
                    valueAnimator.start();
                    return true;
                }
                m73 m73Var2 = (m73) message.obj;
                l73 l73Var3 = m73Var2.c;
                ViewGroup viewGroup = m73Var2.a;
                if (l73Var3.getParent() == null) {
                    ViewGroup.LayoutParams layoutParams2 = l73Var3.getLayoutParams();
                    if (layoutParams2 instanceof gm6) {
                        gm6 gm6Var = (gm6) layoutParams2;
                        BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                        pxm pxmVar = baseTransientBottomBar$Behavior.h;
                        pxmVar.getClass();
                        pxmVar.b = m73Var2.p;
                        baseTransientBottomBar$Behavior.b = new owm((Object) m73Var2, (byte) 8);
                        gm6Var.b(baseTransientBottomBar$Behavior);
                        if (m73Var2.d() == null) {
                            gm6Var.g = 80;
                        }
                    }
                    l73Var3.k = true;
                    viewGroup.addView(l73Var3);
                    l73Var3.k = false;
                    if (m73Var2.d() != null) {
                        int[] iArr = new int[2];
                        m73Var2.d().getLocationOnScreen(iArr);
                        int i3 = iArr[1];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        height = (viewGroup.getHeight() + iArr2[1]) - i3;
                    }
                    m73Var2.l = height;
                    m73Var2.m();
                    l73Var3.setVisibility(4);
                }
                WeakHashMap weakHashMap = tj20.a;
                if (l73Var3.isLaidOut()) {
                    m73Var2.l();
                    return true;
                }
                m73Var2.m = true;
                return true;
            case 1:
                if (message.what != 1) {
                    return false;
                }
                f1r f1rVar = (f1r) message.obj;
                f1rVar.c.j(f1rVar);
                return true;
            default:
                if (message.what != 1) {
                    return false;
                }
                ((iat) message.obj).c();
                return true;
        }
    }
}
