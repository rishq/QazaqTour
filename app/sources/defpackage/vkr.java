package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vkr extends FrameLayout {
    public static final Object d = new Object();
    public final ArrayList b;
    public ukr c;

    public vkr(Context context, List list) {
        super(context);
        this.b = new ArrayList();
        setProtections(list);
    }

    private e3y getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof e3y) {
            return (e3y) tag;
        }
        e3y e3yVar = new e3y(viewGroup);
        viewGroup.setTag(R.id.tag_system_bar_state_monitor, e3yVar);
        return e3yVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2 A[LOOP:0: B:7:0x0028->B:27:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bb A[SYNTHETIC] */
    public final void a() {
        int i;
        int i2;
        int i3;
        FrameLayout.LayoutParams layoutParams;
        View view;
        zxm zxmVar;
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            b();
            return;
        }
        e3y orInstallSystemBarStateMonitor = getOrInstallSystemBarStateMonitor();
        b();
        this.c = new ukr(orInstallSystemBarStateMonitor, arrayList);
        int childCount = getChildCount();
        int size = this.c.a.size();
        for (int i4 = 0; i4 < size; i4++) {
            f05 f05Var = (f05) this.c.a.get(i4);
            Context context = getContext();
            int i5 = i4 + childCount;
            tkr tkrVar = f05Var.b;
            byte b = f05Var.a;
            int i6 = -1;
            if (b != 1) {
                if (b == 2) {
                    i3 = tkrVar.b;
                    i2 = 48;
                } else if (b == 4) {
                    i = tkrVar.a;
                    i2 = 5;
                } else if (b != 8) {
                    k530.l(fbu.f(b, "Unexpected side: "));
                    return;
                } else {
                    i3 = tkrVar.b;
                    i2 = 80;
                }
                layoutParams = new FrameLayout.LayoutParams(i6, i3, i2);
                zng zngVar = tkrVar.c;
                layoutParams.leftMargin = zngVar.a;
                layoutParams.topMargin = zngVar.b;
                layoutParams.rightMargin = zngVar.c;
                layoutParams.bottomMargin = zngVar.d;
                view = new View(context);
                view.setTag(d);
                view.setTranslationX(tkrVar.f);
                view.setTranslationY(tkrVar.g);
                view.setAlpha(tkrVar.h);
                view.setVisibility(tkrVar.d ? 0 : 8);
                view.setBackground(tkrVar.e);
                zxmVar = new zxm(layoutParams, view, (byte) 7);
                if (tkrVar.i == null) {
                    k530.f("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
                    return;
                } else {
                    tkrVar.i = zxmVar;
                    addView(view, i5, layoutParams);
                }
            } else {
                i = tkrVar.a;
                i2 = 3;
            }
            i6 = i;
            i3 = -1;
            layoutParams = new FrameLayout.LayoutParams(i6, i3, i2);
            zng zngVar2 = tkrVar.c;
            layoutParams.leftMargin = zngVar2.a;
            layoutParams.topMargin = zngVar2.b;
            layoutParams.rightMargin = zngVar2.c;
            layoutParams.bottomMargin = zngVar2.d;
            view = new View(context);
            view.setTag(d);
            view.setTranslationX(tkrVar.f);
            view.setTranslationY(tkrVar.g);
            view.setAlpha(tkrVar.h);
            view.setVisibility(tkrVar.d ? 0 : 8);
            view.setBackground(tkrVar.e);
            zxmVar = new zxm(layoutParams, view, (byte) 7);
            if (tkrVar.i == null) {
                k530.f("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
                return;
            } else {
                tkrVar.i = zxmVar;
                addView(view, i5, layoutParams);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != d) {
            ukr ukrVar = this.c;
            int childCount = getChildCount() - (ukrVar != null ? ukrVar.a.size() : 0);
            if (i > childCount || i < 0) {
                i = childCount;
            }
        }
        super.addView(view, i, layoutParams);
    }

    public final void b() {
        ukr ukrVar;
        if (this.c != null) {
            removeViews(getChildCount() - this.c.a.size(), this.c.a.size());
            int size = this.c.a.size();
            int i = 0;
            while (true) {
                ukrVar = this.c;
                if (i >= size) {
                    break;
                }
                ((f05) ukrVar.a.get(i)).b.i = null;
                i++;
            }
            ArrayList arrayList = ukrVar.a;
            if (!ukrVar.f) {
                ukrVar.f = true;
                ukrVar.b.b.remove(ukrVar);
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((f05) arrayList.get(size2)).e = null;
                }
                arrayList.clear();
            }
            this.c = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(R.id.tag_system_bar_state_monitor);
        if (tag instanceof e3y) {
            e3y e3yVar = (e3y) tag;
            if (e3yVar.b.isEmpty()) {
                e3yVar.a.post(new ovx(e3yVar, (byte) 2));
                viewGroup.setTag(R.id.tag_system_bar_state_monitor, null);
            }
        }
    }

    public void setProtections(List<f05> list) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            a();
            requestApplyInsets();
        }
    }
}
