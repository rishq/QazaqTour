package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vk4 {
    public final ljs a;
    public View e;
    public byte d = 0;
    public final uk4 b = new uk4();
    public final ArrayList c = new ArrayList();

    public vk4(ljs ljsVar) {
        this.a = ljsVar;
    }

    public final void a(View view, int i, boolean z) {
        RecyclerView recyclerView = this.a.a;
        int childCount = i < 0 ? recyclerView.getChildCount() : f(i);
        this.b.e(childCount, z);
        if (z) {
            i(view);
        }
        recyclerView.addView(view, childCount);
        h hVarN = RecyclerView.N(view);
        c cVar = recyclerView.n;
        if (cVar != null && hVarN != null) {
            cVar.onViewAttachedToWindow(hVarN);
        }
        ArrayList arrayList = recyclerView.D;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((wjs) recyclerView.D.get(size)).b(view);
            }
        }
    }

    public final void b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = this.a.a;
        int childCount = i < 0 ? recyclerView.getChildCount() : f(i);
        this.b.e(childCount, z);
        if (z) {
            i(view);
        }
        h hVarN = RecyclerView.N(view);
        if (hVarN != null) {
            if (!hVarN.isTmpDetached() && !hVarN.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(hVarN);
                wg3.q(sb, recyclerView.C());
                return;
            } else {
                if (RecyclerView.Z1) {
                    Log.d("RecyclerView", "reAttach " + hVarN);
                }
                hVarN.clearTmpDetachFlag();
            }
        } else if (RecyclerView.Y1) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            String strC = recyclerView.C();
            sb2.append(", index: ");
            sb2.append(childCount);
            sb2.append(strC);
            throw new IllegalArgumentException(sb2.toString());
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i) {
        int iF = f(i);
        this.b.f(iF);
        RecyclerView recyclerView = this.a.a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null) {
            h hVarN = RecyclerView.N(childAt);
            if (hVarN != null) {
                if (hVarN.isTmpDetached() && !hVarN.shouldIgnore()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(hVarN);
                    wg3.q(sb, recyclerView.C());
                    return;
                } else {
                    if (RecyclerView.Z1) {
                        Log.d("RecyclerView", "tmpDetach " + hVarN);
                    }
                    hVarN.addFlags(256);
                }
            }
        } else if (RecyclerView.Y1) {
            wg3.i(iF, "No view at offset ", recyclerView.C());
            return;
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i) {
        return this.a.a.getChildAt(f(i));
    }

    public final int e() {
        return this.a.a.getChildCount() - this.c.size();
    }

    public final int f(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = this.a.a.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            uk4 uk4Var = this.b;
            int iB = i - (i2 - uk4Var.b(i2));
            if (iB == 0) {
                while (uk4Var.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB;
        }
        return -1;
    }

    public final View g(int i) {
        return this.a.a.getChildAt(i);
    }

    public final int h() {
        return this.a.a.getChildCount();
    }

    public final void i(View view) {
        this.c.add(view);
        h hVarN = RecyclerView.N(view);
        if (hVarN != null) {
            hVarN.onEnteredHiddenState(this.a.a);
        }
    }

    public final void j(int i) {
        ljs ljsVar = this.a;
        byte b = this.d;
        if (b == 1) {
            k530.f("Cannot call removeView(At) within removeView(At)");
            return;
        }
        if (b == 2) {
            k530.f("Cannot call removeView(At) within removeViewIfHidden");
            return;
        }
        try {
            int iF = f(i);
            View childAt = ljsVar.a.getChildAt(iF);
            if (childAt == null) {
                return;
            }
            this.d = (byte) 1;
            this.e = childAt;
            if (this.b.f(iF)) {
                k(childAt);
            }
            ljsVar.c(iF);
        } finally {
            this.d = (byte) 0;
            this.e = null;
        }
    }

    public final void k(View view) {
        h hVarN;
        if (!this.c.remove(view) || (hVarN = RecyclerView.N(view)) == null) {
            return;
        }
        hVarN.onLeftHiddenState(this.a.a);
    }

    public final String toString() {
        return this.b.toString() + ", hidden list:" + this.c.size();
    }
}
