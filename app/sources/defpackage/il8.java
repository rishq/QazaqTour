package defpackage;

import android.view.View;
import androidx.media3.common.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import java.util.Objects;
import ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class il8 {
    public int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public il8(a aVar, a aVar2, int i, int i2, id2 id2Var, kd2 kd2Var, avy avyVar, Object obj) {
        this.c = aVar;
        this.d = aVar2;
        this.a = i;
        this.b = i2;
        this.e = id2Var;
        this.f = kd2Var;
        this.g = avyVar;
        this.h = obj;
    }

    public il8 a(id2 id2Var) {
        return new il8((a) this.c, (a) this.d, this.a, this.b, id2Var, (kd2) this.f, (avy) this.g, this.h);
    }

    public int b() {
        for (int i = 0; i < ((RecyclerView) this.d).getChildCount(); i++) {
            View childAt = ((RecyclerView) this.d).getChildAt(i);
            float x = childAt.getX();
            int measuredWidth = childAt.getMeasuredWidth();
            float measuredWidth2 = (((RecyclerView) this.d).getMeasuredWidth() - d()) / 2.0f;
            float fD = d() + ((((RecyclerView) this.d).getMeasuredWidth() - d()) / 2.0f);
            if (((LinearLayoutManager) this.e).q == 1) {
                x = childAt.getY();
                measuredWidth = childAt.getMeasuredHeight();
                measuredWidth2 = (((RecyclerView) this.d).getMeasuredHeight() - c()) / 2.0f;
                fD = e();
            }
            if (x >= measuredWidth2 && x + measuredWidth <= fD) {
                RecyclerView recyclerView = (RecyclerView) this.d;
                View viewE = recyclerView.E(childAt);
                h hVarM = viewE == null ? null : recyclerView.M(viewE);
                if (hVarM != null && hVarM.getAdapterPosition() != -1) {
                    return hVarM.getAdapterPosition();
                }
            }
        }
        return -1;
    }

    public float c() {
        if (this.b == 0) {
            for (int i = 0; i < ((RecyclerView) this.d).getChildCount(); i++) {
                View childAt = ((RecyclerView) this.d).getChildAt(i);
                if (childAt.getMeasuredHeight() != 0) {
                    int measuredHeight = childAt.getMeasuredHeight();
                    this.b = measuredHeight;
                    return measuredHeight;
                }
            }
        }
        return this.b;
    }

    public float d() {
        if (this.a == 0) {
            for (int i = 0; i < ((RecyclerView) this.d).getChildCount(); i++) {
                View childAt = ((RecyclerView) this.d).getChildAt(i);
                if (childAt.getMeasuredWidth() != 0) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    this.a = measuredWidth;
                    return measuredWidth;
                }
            }
        }
        return this.a;
    }

    public float e() {
        return c() + ((((RecyclerView) this.d).getMeasuredHeight() - c()) / 2.0f);
    }

    public boolean f() {
        return Objects.equals(((a) this.c).p, "audio/raw");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064 A[PHI: r6
  0x0064: PHI (r6v5 int) = (r6v4 int), (r6v7 int) binds: [B:17:0x0062, B:12:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    public void g() {
        int y;
        int iG = ((LinearLayoutManager) this.e).G();
        View view = null;
        if (iG != 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < iG; i2++) {
                View viewF = ((LinearLayoutManager) this.e).F(i2);
                if (((LinearLayoutManager) this.e).q == 0) {
                    y = (int) viewF.getX();
                    if (viewF.getMeasuredWidth() + y < i && viewF.getMeasuredWidth() + y >= (((RecyclerView) this.d).getMeasuredWidth() - d()) / 2.0f) {
                        view = viewF;
                        i = y;
                    }
                } else {
                    y = (int) viewF.getY();
                    if (viewF.getMeasuredHeight() + y < i && viewF.getMeasuredHeight() + y >= e()) {
                        view = viewF;
                        i = y;
                    }
                }
            }
        }
        if (view == null) {
            return;
        }
        ((RecyclerView) this.d).getClass();
        int iL = RecyclerView.L(view);
        if (iL == -1) {
            return;
        }
        int itemCount = ((c) this.f).getItemCount();
        if (iL >= itemCount && itemCount != 0) {
            iL %= itemCount;
        }
        float measuredWidth = ((LinearLayoutManager) this.e).q == 0 ? (((((RecyclerView) this.d).getMeasuredWidth() - d()) / 2.0f) - view.getX()) / view.getMeasuredWidth() : (e() - view.getY()) / view.getMeasuredHeight();
        if (measuredWidth < 0.0f || measuredWidth > 1.0f || iL >= itemCount) {
            return;
        }
        ((ScrollingPagerIndicator) this.c).d(iL, measuredWidth);
    }
}
