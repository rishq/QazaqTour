package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jb4 extends xzk implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;
    public final Context c;
    public final int d;
    public final int e;
    public final boolean f;
    public final Handler g;
    public View o;
    public View p;
    public int q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public boolean w;
    public e0l x;
    public ViewTreeObserver y;
    public PopupWindow.OnDismissListener z;
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();
    public final xl1 j = new xl1(this, 2);
    public final i61 k = new i61(this, 1);
    public final xp30 l = new xp30(this);
    public int m = 0;
    public int n = 0;
    public boolean v = false;

    public jb4(Context context, View view, int i, boolean z) {
        this.c = context;
        this.o = view;
        this.e = i;
        this.f = z;
        this.q = view.getLayoutDirection() == 1 ? (byte) 0 : (byte) 1;
        Resources resources = context.getResources();
        this.d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.g = new Handler();
    }

    @Override // defpackage.caw
    public final void a() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w((dzk) it.next());
        }
        arrayList.clear();
        View view = this.o;
        this.p = view;
        if (view != null) {
            boolean z = this.y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.y = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.j);
            }
            this.p.addOnAttachStateChangeListener(this.k);
        }
    }

    @Override // defpackage.caw
    public final boolean b() {
        ArrayList arrayList = this.i;
        return arrayList.size() > 0 && ((ib4) arrayList.get(0)).a.z.isShowing();
    }

    @Override // defpackage.f0l
    public final boolean c(sgx sgxVar) {
        for (ib4 ib4Var : this.i) {
            if (sgxVar == ib4Var.b) {
                ib4Var.a.d.requestFocus();
                return true;
            }
        }
        if (!sgxVar.hasVisibleItems()) {
            return false;
        }
        m(sgxVar);
        e0l e0lVar = this.x;
        if (e0lVar != null) {
            e0lVar.l(sgxVar);
        }
        return true;
    }

    @Override // defpackage.caw
    public final void dismiss() {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        if (size > 0) {
            ib4[] ib4VarArr = (ib4[]) arrayList.toArray(new ib4[size]);
            for (int i = size - 1; i >= 0; i--) {
                ib4 ib4Var = ib4VarArr[i];
                if (ib4Var.a.z.isShowing()) {
                    ib4Var.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.f0l
    public final void f(dzk dzkVar, boolean z) {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (dzkVar == ((ib4) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((ib4) arrayList.get(i2)).b.c(false);
        }
        ib4 ib4Var = (ib4) arrayList.remove(i);
        dzk dzkVar2 = ib4Var.b;
        d0l d0lVar = ib4Var.a;
        rl1 rl1Var = d0lVar.z;
        dzkVar2.t(this);
        if (this.A) {
            a0l.b(rl1Var, null);
            rl1Var.setAnimationStyle(0);
        }
        d0lVar.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.q = ((ib4) arrayList.get(size2 - 1)).c;
        } else {
            this.q = this.o.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((ib4) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        e0l e0lVar = this.x;
        if (e0lVar != null) {
            e0lVar.f(dzkVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.y.removeGlobalOnLayoutListener(this.j);
            }
            this.y = null;
        }
        this.p.removeOnAttachStateChangeListener(this.k);
        this.z.onDismiss();
    }

    @Override // defpackage.f0l
    public final void g(e0l e0lVar) {
        this.x = e0lVar;
    }

    @Override // defpackage.f0l
    public final Parcelable h() {
        return null;
    }

    @Override // defpackage.f0l
    public final void i(boolean z) {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((ib4) it.next()).a.d.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((azk) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.f0l
    public final boolean j() {
        return false;
    }

    @Override // defpackage.xzk
    public final void m(dzk dzkVar) {
        dzkVar.b(this, this.c);
        if (b()) {
            w(dzkVar);
        } else {
            this.h.add(dzkVar);
        }
    }

    @Override // defpackage.caw
    public final ut9 o() {
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ib4) u.f(1, arrayList)).a.d;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ib4 ib4Var;
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ib4Var = null;
                break;
            }
            ib4Var = (ib4) arrayList.get(i);
            if (!ib4Var.a.z.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (ib4Var != null) {
            ib4Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.xzk
    public final void p(View view) {
        if (this.o != view) {
            this.o = view;
            this.n = Gravity.getAbsoluteGravity(this.m, view.getLayoutDirection());
        }
    }

    @Override // defpackage.xzk
    public final void q(boolean z) {
        this.v = z;
    }

    @Override // defpackage.xzk
    public final void r(int i) {
        if (this.m != i) {
            this.m = i;
            this.n = Gravity.getAbsoluteGravity(i, this.o.getLayoutDirection());
        }
    }

    @Override // defpackage.xzk
    public final void s(int i) {
        this.r = true;
        this.t = i;
    }

    @Override // defpackage.xzk
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.z = onDismissListener;
    }

    @Override // defpackage.xzk
    public final void u(boolean z) {
        this.w = z;
    }

    @Override // defpackage.xzk
    public final void v(int i) {
        this.s = true;
        this.u = i;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0163  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void w(dzk dzkVar) {
        boolean z;
        char c;
        View childAt;
        ib4 ib4Var;
        int i;
        int i2;
        MenuItem item;
        azk azkVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.c;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        azk azkVar2 = new azk(dzkVar, layoutInflaterFrom, this.f, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.v) {
            azkVar2.d = true;
        } else if (b()) {
            int size = dzkVar.f.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = dzkVar.getItem(i3);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i3++;
            }
            azkVar2.d = z;
        }
        int iN = xzk.n(azkVar2, context, this.d);
        d0l d0lVar = new d0l(context, null, this.e, 0);
        d0lVar.C = this.l;
        d0lVar.q = this;
        rl1 rl1Var = d0lVar.z;
        rl1Var.setOnDismissListener(this);
        d0lVar.p = this.o;
        d0lVar.m = this.n;
        d0lVar.y = true;
        rl1Var.setFocusable(true);
        rl1Var.setInputMethodMode(2);
        d0lVar.n(azkVar2);
        d0lVar.r(iN);
        d0lVar.m = this.n;
        ArrayList arrayList = this.i;
        if (arrayList.size() > 0) {
            ib4Var = (ib4) u.f(1, arrayList);
            dzk dzkVar2 = ib4Var.b;
            int size2 = dzkVar2.f.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    item = null;
                    break;
                }
                item = dzkVar2.getItem(i4);
                if (item.hasSubMenu() && dzkVar == item.getSubMenu()) {
                    break;
                } else {
                    i4++;
                }
            }
            if (item == null) {
                c = 0;
                childAt = null;
            } else {
                ut9 ut9Var = ib4Var.a.d;
                ListAdapter adapter = ut9Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    azkVar = (azk) headerViewListAdapter.getWrappedAdapter();
                } else {
                    azkVar = (azk) adapter;
                    headersCount = 0;
                }
                int count = azkVar.getCount();
                int i5 = 0;
                c = 0;
                while (true) {
                    if (i5 >= count) {
                        i5 = -1;
                        break;
                    } else if (item == azkVar.getItem(i5)) {
                        break;
                    } else {
                        i5++;
                    }
                }
                childAt = (i5 != -1 && (firstVisiblePosition = (i5 + headersCount) - ut9Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < ut9Var.getChildCount()) ? ut9Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            c = 0;
            childAt = null;
            ib4Var = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = d0l.D;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[c] = Boolean.FALSE;
                        method.invoke(rl1Var, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                b0l.a(rl1Var, c);
            }
            a0l.a(rl1Var, null);
            ut9 ut9Var2 = ((ib4) arrayList.get(arrayList.size() - 1)).a.d;
            int[] iArr = new int[2];
            ut9Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.p.getWindowVisibleDisplayFrame(rect);
            if (this.q == 1) {
                if (ut9Var2.getWidth() + iArr[0] + iN > rect.right) {
                    i = 0;
                } else {
                    i = 1;
                }
            } else if (iArr[0] - iN < 0) {
                i = 1;
            } else {
                i = 0;
            }
            boolean z2 = i == 1;
            this.q = i;
            d0lVar.p = childAt;
            if ((this.n & 5) != 5) {
                i2 = 0;
                iN = z2 ? childAt.getWidth() : 0 - iN;
            } else if (z2) {
                i2 = 0;
            } else {
                i2 = 0;
                iN = 0 - childAt.getWidth();
            }
            d0lVar.g = iN;
            d0lVar.l = true;
            d0lVar.k = true;
            d0lVar.i(i2);
        } else {
            if (this.r) {
                d0lVar.g = this.t;
            }
            if (this.s) {
                d0lVar.i(this.u);
            }
            Rect rect2 = this.b;
            d0lVar.x = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new ib4(d0lVar, dzkVar, this.q));
        d0lVar.a();
        ut9 ut9Var3 = d0lVar.d;
        ut9Var3.setOnKeyListener(this);
        if (ib4Var == null && this.w && dzkVar.m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) ut9Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(dzkVar.m);
            ut9Var3.addHeaderView(frameLayout, null, false);
            d0lVar.a();
        }
    }

    @Override // defpackage.f0l
    public final void e(Parcelable parcelable) {
    }
}
