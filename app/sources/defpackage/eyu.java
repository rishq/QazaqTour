package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eyu extends zjs {
    public kl5 a;
    public final ViewPager2 b;
    public final km20 c;
    public final LinearLayoutManager d;
    public int e;
    public byte f;
    public final dyu g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;

    public eyu(ViewPager2 viewPager2) {
        this.b = viewPager2;
        km20 km20Var = viewPager2.k;
        this.c = km20Var;
        this.d = (LinearLayoutManager) km20Var.getLayoutManager();
        this.g = new dyu();
        e();
    }

    @Override // defpackage.zjs
    public final void a(RecyclerView recyclerView, int i) {
        kl5 kl5Var;
        int i2 = this.e;
        if (!(i2 == 1 && this.f == 1) && i == 1) {
            this.e = 1;
            int i3 = this.i;
            if (i3 != -1) {
                this.h = i3;
                this.i = -1;
            } else if (this.h == -1) {
                this.h = this.d.V0();
            }
            d(1);
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 2) {
            if (this.k) {
                d(2);
                this.j = true;
                return;
            }
            return;
        }
        dyu dyuVar = this.g;
        if ((i2 == 1 || i2 == 4) && i == 0) {
            f();
            if (!this.k) {
                int i4 = dyuVar.b;
                if (i4 != -1 && (kl5Var = this.a) != null) {
                    kl5Var.b(i4, 0.0f, 0);
                }
            } else if (dyuVar.c == 0) {
                int i5 = this.h;
                int i6 = dyuVar.b;
                if (i5 != i6) {
                    c(i6);
                }
            }
            d(0);
            e();
        }
        if (this.e == 2 && i == 0 && this.l) {
            f();
            if (dyuVar.c == 0) {
                int i7 = this.i;
                int i8 = dyuVar.b;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    c(i8);
                }
                d(0);
                e();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // defpackage.zjs
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        this.k = true;
        f();
        boolean z = this.j;
        dyu dyuVar = this.g;
        if (z) {
            this.j = false;
            if (i2 <= 0) {
                if (i2 == 0) {
                    if ((i < 0) == (this.b.h.N() == 1)) {
                        if (dyuVar.c != 0) {
                            i3 = dyuVar.b + 1;
                        }
                    }
                }
                i3 = dyuVar.b;
            } else if (dyuVar.c != 0) {
                i3 = dyuVar.b + 1;
            } else {
                i3 = dyuVar.b;
            }
            this.i = i3;
            if (this.h != i3) {
                c(i3);
            }
        } else if (this.e == 0) {
            int i4 = dyuVar.b;
            if (i4 == -1) {
                i4 = 0;
            }
            c(i4);
        }
        int i5 = dyuVar.b;
        if (i5 == -1) {
            i5 = 0;
        }
        float f = dyuVar.a;
        int i6 = dyuVar.c;
        kl5 kl5Var = this.a;
        if (kl5Var != null) {
            kl5Var.b(i5, f, i6);
        }
        int i7 = dyuVar.b;
        int i8 = this.i;
        if ((i7 == i8 || i8 == -1) && dyuVar.c == 0 && this.f != 1) {
            d(0);
            e();
        }
    }

    public final void c(int i) {
        kl5 kl5Var = this.a;
        if (kl5Var != null) {
            kl5Var.c(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(int i) {
        if ((this.e == 3 && this.f == 0) || this.f == i) {
            return;
        }
        this.f = i;
        kl5 kl5Var = this.a;
        if (kl5Var != null) {
            kl5Var.a(i);
        }
    }

    public final void e() {
        this.e = 0;
        this.f = (byte) 0;
        dyu dyuVar = this.g;
        dyuVar.b = -1;
        dyuVar.a = 0.0f;
        dyuVar.c = 0;
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.l = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x013e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148 A[LOOP:2: B:64:0x013c->B:67:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x014b A[SYNTHETIC] */
    public final void f() {
        int top;
        int iG;
        int top2;
        int i;
        int bottom;
        int i2;
        LinearLayoutManager linearLayoutManager = this.d;
        int iV0 = linearLayoutManager.V0();
        dyu dyuVar = this.g;
        dyuVar.b = iV0;
        if (iV0 == -1) {
            dyuVar.b = -1;
            dyuVar.a = 0.0f;
            dyuVar.c = 0;
            return;
        }
        View viewB = linearLayoutManager.B(iV0);
        if (viewB == null) {
            dyuVar.b = -1;
            dyuVar.a = 0.0f;
            dyuVar.c = 0;
            return;
        }
        int i3 = ((vjs) viewB.getLayoutParams()).c.left;
        int i4 = ((vjs) viewB.getLayoutParams()).c.right;
        int i5 = ((vjs) viewB.getLayoutParams()).c.top;
        int i6 = ((vjs) viewB.getLayoutParams()).c.bottom;
        ViewGroup.LayoutParams layoutParams = viewB.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i3 += marginLayoutParams.leftMargin;
            i4 += marginLayoutParams.rightMargin;
            i5 += marginLayoutParams.topMargin;
            i6 += marginLayoutParams.bottomMargin;
        }
        int height = viewB.getHeight() + i5 + i6;
        int width = viewB.getWidth() + i3 + i4;
        int i7 = linearLayoutManager.q;
        km20 km20Var = this.c;
        if (i7 == 0) {
            top = (viewB.getLeft() - i3) - km20Var.getPaddingLeft();
            if (this.b.h.N() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewB.getTop() - i5) - km20Var.getPaddingTop();
        }
        int i8 = -top;
        dyuVar.c = i8;
        if (i8 >= 0) {
            dyuVar.a = height != 0 ? i8 / height : 0.0f;
            return;
        }
        int iG2 = linearLayoutManager.G();
        if (iG2 != 0) {
            boolean z = linearLayoutManager.q == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iG2, 2);
            for (int i9 = 0; i9 < iG2; i9++) {
                View viewF = linearLayoutManager.F(i9);
                if (viewF == null) {
                    k530.f("null view contained in the view hierarchy");
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = viewF.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : vb1.a;
                int[] iArr2 = iArr[i9];
                if (z) {
                    top2 = viewF.getLeft();
                    i = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewF.getTop();
                    i = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i;
                int[] iArr3 = iArr[i9];
                if (z) {
                    bottom = viewF.getRight();
                    i2 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewF.getBottom();
                    i2 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i2;
            }
            Arrays.sort(iArr, new gp6((byte) 12));
            int i10 = 1;
            while (true) {
                if (i10 >= iG2) {
                    int[] iArr4 = iArr[0];
                    int i11 = iArr4[1];
                    int i12 = iArr4[0];
                    int i13 = i11 - i12;
                    if (i12 <= 0 && iArr[iG2 - 1][1] >= i13) {
                        if (linearLayoutManager.G() <= 1) {
                        }
                    }
                } else if (iArr[i10 - 1][1] == iArr[i10][0]) {
                    i10++;
                }
                iG = linearLayoutManager.G();
                for (int i14 = 0; i14 < iG; i14++) {
                    if (!vb1.a(linearLayoutManager.F(i14))) {
                        k530.f("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                        return;
                    }
                }
            }
        } else if (linearLayoutManager.G() <= 1) {
            iG = linearLayoutManager.G();
            while (i14 < iG) {
                if (!vb1.a(linearLayoutManager.F(i14))) {
                    k530.f("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    return;
                }
            }
        }
        Locale locale = Locale.US;
        k530.f(fbu.f(dyuVar.c, "Page can only be offset by a positive amount, not by "));
    }
}
