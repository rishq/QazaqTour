package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import ch.qos.logback.classic.Level;
import defpackage.bb20;
import defpackage.e4h;
import defpackage.eks;
import defpackage.fbu;
import defpackage.fks;
import defpackage.k530;
import defpackage.nbo;
import defpackage.sce;
import defpackage.tci;
import defpackage.uci;
import defpackage.ujs;
import defpackage.vci;
import defpackage.vjs;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends e implements e4h, eks {
    public SavedState A;
    public final tci B;
    public final uci C;
    public final byte D;
    public final int[] E;
    public int q;
    public vci r;
    public nbo s;
    public boolean t;
    public final boolean u;
    public boolean v;
    public boolean w;
    public final boolean x;
    public int y;
    public int z;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int b;
        public int c;
        public boolean d;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes2.dex */
        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.b = parcel.readInt();
                savedState.c = parcel.readInt();
                savedState.d = parcel.readInt() == 1;
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d ? 1 : 0);
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.q = 1;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = true;
        this.y = -1;
        this.z = Level.ALL_INT;
        this.A = null;
        this.B = new tci();
        this.C = new uci();
        this.D = (byte) 2;
        this.E = new int[2];
        ujs ujsVarP = e.P(context, attributeSet, i, i2);
        m1(ujsVarP.a);
        boolean z = ujsVarP.c;
        m(null);
        if (z != this.u) {
            this.u = z;
            w0();
        }
        n1(ujsVarP.d);
    }

    @Override // androidx.recyclerview.widget.e
    public final View B(int i) {
        int iG = G();
        if (iG == 0) {
            return null;
        }
        int iO = i - e.O(F(0));
        if (iO >= 0 && iO < iG) {
            View viewF = F(iO);
            if (e.O(viewF) == i) {
                return viewF;
            }
        }
        return super.B(i);
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean G0() {
        if (this.n != 1073741824 && this.m != 1073741824) {
            int iG = G();
            for (int i = 0; i < iG; i++) {
                ViewGroup.LayoutParams layoutParams = F(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.e
    public boolean K0() {
        return this.A == null && this.t == this.w;
    }

    public void L0(fks fksVar, int[] iArr) {
        int i;
        int iK = fksVar.a != -1 ? this.s.k() : 0;
        if (this.r.f == -1) {
            i = 0;
        } else {
            i = iK;
            iK = 0;
        }
        iArr[0] = iK;
        iArr[1] = i;
    }

    public void M0(fks fksVar, vci vciVar, sce sceVar) {
        int i = vciVar.d;
        if (i < 0 || i >= fksVar.b()) {
            return;
        }
        sceVar.b(i, Math.max(0, vciVar.g));
    }

    public final int N0(fks fksVar) {
        if (G() == 0) {
            return 0;
        }
        R0();
        nbo nboVar = this.s;
        boolean z = !this.x;
        return bb20.s(fksVar, nboVar, U0(z), T0(z), this, this.x);
    }

    public final int O0(fks fksVar) {
        if (G() == 0) {
            return 0;
        }
        R0();
        nbo nboVar = this.s;
        boolean z = !this.x;
        return bb20.t(fksVar, nboVar, U0(z), T0(z), this, this.x, this.v);
    }

    public final int P0(fks fksVar) {
        if (G() == 0) {
            return 0;
        }
        R0();
        nbo nboVar = this.s;
        boolean z = !this.x;
        return bb20.u(fksVar, nboVar, U0(z), T0(z), this, this.x);
    }

    public final int Q0(int i) {
        if (i == 1) {
            return (this.q != 1 && e1()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.q != 1 && e1()) ? -1 : 1;
        }
        if (i == 17) {
            if (this.q == 0) {
                return -1;
            }
            return Level.ALL_INT;
        }
        if (i == 33) {
            if (this.q == 1) {
                return -1;
            }
            return Level.ALL_INT;
        }
        if (i == 66) {
            if (this.q == 0) {
                return 1;
            }
            return Level.ALL_INT;
        }
        if (i == 130 && this.q == 1) {
            return 1;
        }
        return Level.ALL_INT;
    }

    public final void R0() {
        if (this.r == null) {
            vci vciVar = new vci();
            vciVar.a = true;
            vciVar.h = 0;
            vciVar.i = 0;
            vciVar.k = null;
            this.r = vciVar;
        }
    }

    public final int S0(f fVar, vci vciVar, fks fksVar, boolean z) {
        int i;
        int i2 = vciVar.c;
        int i3 = vciVar.g;
        if (i3 != Integer.MIN_VALUE) {
            if (i2 < 0) {
                vciVar.g = i3 + i2;
            }
            h1(fVar, vciVar);
        }
        int i4 = vciVar.c + vciVar.h;
        while (true) {
            if ((!vciVar.l && i4 <= 0) || (i = vciVar.d) < 0 || i >= fksVar.b()) {
                break;
            }
            uci uciVar = this.C;
            uciVar.a = 0;
            uciVar.b = false;
            uciVar.c = false;
            uciVar.d = false;
            f1(fVar, fksVar, vciVar, uciVar);
            if (!uciVar.b) {
                int i5 = vciVar.b;
                int i6 = uciVar.a;
                vciVar.b = (vciVar.f * i6) + i5;
                if (!uciVar.c || vciVar.k != null || !fksVar.g) {
                    vciVar.c -= i6;
                    i4 -= i6;
                }
                int i7 = vciVar.g;
                if (i7 != Integer.MIN_VALUE) {
                    int i8 = i7 + i6;
                    vciVar.g = i8;
                    int i9 = vciVar.c;
                    if (i9 < 0) {
                        vciVar.g = i8 + i9;
                    }
                    h1(fVar, vciVar);
                }
                if (z && uciVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i2 - vciVar.c;
    }

    public final View T0(boolean z) {
        return this.v ? Y0(0, G(), z, true) : Y0(G() - 1, -1, z, true);
    }

    public final View U0(boolean z) {
        return this.v ? Y0(G() - 1, -1, z, true) : Y0(0, G(), z, true);
    }

    public final int V0() {
        View viewY0 = Y0(0, G(), false, true);
        if (viewY0 == null) {
            return -1;
        }
        return e.O(viewY0);
    }

    public final int W0() {
        View viewY0 = Y0(G() - 1, -1, false, true);
        if (viewY0 == null) {
            return -1;
        }
        return e.O(viewY0);
    }

    public final View X0(int i, int i2) {
        int i3;
        int i4;
        R0();
        if (i2 <= i && i2 >= i) {
            return F(i);
        }
        if (this.s.e(F(i)) < this.s.j()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.q == 0 ? this.d.j(i, i2, i3, i4) : this.e.j(i, i2, i3, i4);
    }

    public final View Y0(int i, int i2, boolean z, boolean z2) {
        R0();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        return this.q == 0 ? this.d.j(i, i2, i3, i4) : this.e.j(i, i2, i3, i4);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public View Z0(f fVar, fks fksVar, boolean z, boolean z2) {
        int i;
        int iG;
        int i2;
        R0();
        int iG2 = G();
        if (z2) {
            iG = G() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iG2;
            iG = 0;
            i2 = 1;
        }
        int iB = fksVar.b();
        int iJ = this.s.j();
        int iG3 = this.s.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iG != i) {
            View viewF = F(iG);
            int iO = e.O(viewF);
            int iE = this.s.e(viewF);
            int iB2 = this.s.b(viewF);
            if (iO >= 0 && iO < iB) {
                if (!((vjs) viewF.getLayoutParams()).b.isRemoved()) {
                    boolean z3 = iB2 <= iJ && iE < iJ;
                    boolean z4 = iE >= iG3 && iB2 > iG3;
                    if (!z3 && !z4) {
                        return viewF;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewF;
                        } else if (view == null) {
                            view = viewF;
                        }
                    } else if (z3) {
                        view2 = viewF;
                    } else if (view == null) {
                        view = viewF;
                    }
                } else if (view3 == null) {
                    view3 = viewF;
                }
            }
            iG += i2;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // defpackage.eks
    public final PointF a(int i) {
        if (G() == 0) {
            return null;
        }
        int i2 = (i < e.O(F(0))) != this.v ? -1 : 1;
        return this.q == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.e
    public View a0(View view, int i, f fVar, fks fksVar) {
        int iQ0;
        View viewX0;
        j1();
        if (G() != 0 && (iQ0 = Q0(i)) != Integer.MIN_VALUE) {
            R0();
            o1(iQ0, (int) (this.s.k() * 0.33333334f), false, fksVar);
            vci vciVar = this.r;
            vciVar.g = Level.ALL_INT;
            vciVar.a = false;
            S0(fVar, vciVar, fksVar, true);
            boolean z = this.v;
            if (iQ0 == -1) {
                viewX0 = z ? X0(G() - 1, -1) : X0(0, G());
            } else {
                viewX0 = z ? X0(0, G()) : X0(G() - 1, -1);
            }
            View viewD1 = iQ0 == -1 ? d1() : c1();
            if (!viewD1.hasFocusable()) {
                return viewX0;
            }
            if (viewX0 != null) {
                return viewD1;
            }
        }
        return null;
    }

    public final int a1(int i, f fVar, fks fksVar, boolean z) {
        int iG;
        int iG2 = this.s.g() - i;
        if (iG2 <= 0) {
            return 0;
        }
        int i2 = -k1(-iG2, fksVar, fVar);
        int i3 = i + i2;
        if (!z || (iG = this.s.g() - i3) <= 0) {
            return i2;
        }
        this.s.o(iG);
        return iG + i2;
    }

    @Override // androidx.recyclerview.widget.e
    public final void b0(AccessibilityEvent accessibilityEvent) {
        super.b0(accessibilityEvent);
        if (G() > 0) {
            accessibilityEvent.setFromIndex(V0());
            accessibilityEvent.setToIndex(W0());
        }
    }

    public final int b1(int i, f fVar, fks fksVar, boolean z) {
        int iJ;
        int iJ2 = i - this.s.j();
        if (iJ2 <= 0) {
            return 0;
        }
        int i2 = -k1(iJ2, fksVar, fVar);
        int i3 = i + i2;
        if (!z || (iJ = i3 - this.s.j()) <= 0) {
            return i2;
        }
        this.s.o(-iJ);
        return i2 - iJ;
    }

    public final View c1() {
        return F(this.v ? 0 : G() - 1);
    }

    public final View d1() {
        return F(this.v ? G() - 1 : 0);
    }

    public final boolean e1() {
        return N() == 1;
    }

    public void f1(f fVar, fks fksVar, vci vciVar, uci uciVar) {
        int i;
        int iD;
        int i2;
        int iD2;
        View viewB = vciVar.b(fVar);
        if (viewB == null) {
            uciVar.b = true;
            return;
        }
        vjs vjsVar = (vjs) viewB.getLayoutParams();
        List list = vciVar.k;
        boolean z = this.v;
        int i3 = vciVar.f;
        if (list == null) {
            if (z == (i3 == -1)) {
                l(viewB, -1, false);
            } else {
                l(viewB, 0, false);
            }
        } else {
            if (z == (i3 == -1)) {
                l(viewB, -1, true);
            } else {
                l(viewB, 0, true);
            }
        }
        vjs vjsVar2 = (vjs) viewB.getLayoutParams();
        Rect rectP = this.c.P(viewB);
        int i4 = rectP.left + rectP.right;
        int i5 = rectP.top + rectP.bottom;
        int iH = e.H(this.o, this.m, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) vjsVar2).leftMargin + ((ViewGroup.MarginLayoutParams) vjsVar2).rightMargin + i4, ((ViewGroup.MarginLayoutParams) vjsVar2).width, o());
        int iH2 = e.H(this.p, this.n, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) vjsVar2).topMargin + ((ViewGroup.MarginLayoutParams) vjsVar2).bottomMargin + i5, ((ViewGroup.MarginLayoutParams) vjsVar2).height, p());
        if (F0(viewB, iH, iH2, vjsVar2)) {
            viewB.measure(iH, iH2);
        }
        uciVar.a = this.s.c(viewB);
        if (this.q == 1) {
            if (e1()) {
                iD2 = this.o - getPaddingRight();
                iD = iD2 - this.s.d(viewB);
            } else {
                int paddingLeft = getPaddingLeft();
                iD2 = this.s.d(viewB) + paddingLeft;
                iD = paddingLeft;
            }
            int i6 = vciVar.f;
            i2 = vciVar.b;
            int i7 = uciVar.a;
            if (i6 == -1) {
                int i8 = i2 - i7;
                i = i2;
                i2 = i8;
            } else {
                i = i7 + i2;
            }
        } else {
            int paddingTop = getPaddingTop();
            int iD3 = this.s.d(viewB) + paddingTop;
            int i9 = vciVar.f;
            int i10 = vciVar.b;
            int i11 = uciVar.a;
            if (i9 == -1) {
                int i12 = i10 - i11;
                iD2 = i10;
                i2 = paddingTop;
                i = iD3;
                iD = i12;
            } else {
                int i13 = i10 + i11;
                i = iD3;
                iD = i10;
                i2 = paddingTop;
                iD2 = i13;
            }
        }
        e.U(viewB, iD, i2, iD2, i);
        if (vjsVar.b.isRemoved() || vjsVar.b.isUpdated()) {
            uciVar.c = true;
        }
        uciVar.d = viewB.hasFocusable();
    }

    public final void h1(f fVar, vci vciVar) {
        if (!vciVar.a || vciVar.l) {
            return;
        }
        int i = vciVar.g;
        int i2 = vciVar.i;
        if (vciVar.f == -1) {
            int iG = G();
            if (i < 0) {
                return;
            }
            int iF = (this.s.f() - i) + i2;
            if (this.v) {
                for (int i3 = 0; i3 < iG; i3++) {
                    View viewF = F(i3);
                    if (this.s.e(viewF) < iF || this.s.n(viewF) < iF) {
                        i1(fVar, 0, i3);
                        return;
                    }
                }
                return;
            }
            int i4 = iG - 1;
            for (int i5 = i4; i5 >= 0; i5--) {
                View viewF2 = F(i5);
                if (this.s.e(viewF2) < iF || this.s.n(viewF2) < iF) {
                    i1(fVar, i4, i5);
                    return;
                }
            }
            return;
        }
        if (i < 0) {
            return;
        }
        int i6 = i - i2;
        int iG2 = G();
        if (!this.v) {
            for (int i7 = 0; i7 < iG2; i7++) {
                View viewF3 = F(i7);
                if (this.s.b(viewF3) > i6 || this.s.m(viewF3) > i6) {
                    i1(fVar, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iG2 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewF4 = F(i9);
            if (this.s.b(viewF4) > i6 || this.s.m(viewF4) > i6) {
                i1(fVar, i8, i9);
                return;
            }
        }
    }

    public final void i1(f fVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                View viewF = F(i);
                if (F(i) != null) {
                    this.b.j(i);
                }
                fVar.h(viewF);
                i--;
            }
            return;
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            View viewF2 = F(i3);
            if (F(i3) != null) {
                this.b.j(i3);
            }
            fVar.h(viewF2);
        }
    }

    public final void j1() {
        if (this.q == 1 || !e1()) {
            this.v = this.u;
        } else {
            this.v = !this.u;
        }
    }

    public final int k1(int i, fks fksVar, f fVar) {
        if (G() != 0 && i != 0) {
            R0();
            this.r.a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            o1(i2, iAbs, true, fksVar);
            vci vciVar = this.r;
            int iS0 = S0(fVar, vciVar, fksVar, false) + vciVar.g;
            if (iS0 >= 0) {
                if (iAbs > iS0) {
                    i = i2 * iS0;
                }
                this.s.o(-i);
                this.r.j = i;
                return i;
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0199  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:114:0x01de  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:122:0x0218 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x021c  */
    /* JADX WARN: Code duplicated, block: B:126:0x021f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x0223  */
    /* JADX WARN: Code duplicated, block: B:130:0x0226 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0228  */
    /* JADX WARN: Code duplicated, block: B:133:0x022c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0230  */
    /* JADX WARN: Code duplicated, block: B:137:0x0237  */
    /* JADX WARN: Code duplicated, block: B:138:0x023d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0181  */
    /* JADX WARN: Code duplicated, block: B:98:0x0196  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // androidx.recyclerview.widget.e
    public void l0(f fVar, fks fksVar) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z;
        boolean z2;
        View viewZ0;
        boolean z3;
        nbo nboVar;
        int iE;
        int iB2;
        int iJ;
        int iG;
        boolean z4;
        boolean z5;
        vjs vjsVar;
        int i;
        int i2;
        int i3;
        ?? r4;
        List list;
        int i4;
        int i5;
        int iA1;
        int i6;
        View viewB;
        int iE2;
        int iG2;
        int i7;
        int i8 = -1;
        if (!(this.A == null && this.y == -1) && fksVar.b() == 0) {
            s0(fVar);
            return;
        }
        SavedState savedState = this.A;
        if (savedState != null && (i7 = savedState.b) >= 0) {
            this.y = i7;
        }
        R0();
        boolean z6 = false;
        this.r.a = false;
        j1();
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.b.c.contains(focusedChild)) {
            focusedChild = null;
        }
        tci tciVar = this.B;
        if (!tciVar.e || this.y != -1 || this.A != null) {
            tciVar.c();
            tciVar.d = this.v ^ this.w;
            if (fksVar.g || (i = this.y) == -1) {
                if (G() != 0) {
                    recyclerView = this.c;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.b.c.contains(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        vjsVar = (vjs) focusedChild2.getLayoutParams();
                        if (!vjsVar.b.isRemoved() || vjsVar.b.getLayoutPosition() < 0 || vjsVar.b.getLayoutPosition() >= fksVar.b()) {
                            z = this.t;
                            z2 = this.w;
                            if (z == z2 || (viewZ0 = Z0(fVar, fksVar, tciVar.d, z2)) == null) {
                                tciVar.a();
                                if (this.w) {
                                    iB = fksVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                tciVar.b = iB;
                            } else {
                                int iO = e.O(viewZ0);
                                z3 = tciVar.d;
                                nboVar = tciVar.a;
                                if (z3) {
                                    tciVar.c = tciVar.a.l() + nboVar.b(viewZ0);
                                } else {
                                    tciVar.c = nboVar.e(viewZ0);
                                }
                                tciVar.b = iO;
                                if (!fksVar.g && K0()) {
                                    iE = this.s.e(viewZ0);
                                    iB2 = this.s.b(viewZ0);
                                    iJ = this.s.j();
                                    iG = this.s.g();
                                    if (iB2 <= iJ || iE >= iJ) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if (iE >= iG || iB2 <= iG) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z4 || z5) {
                                        if (tciVar.d) {
                                            iJ = iG;
                                        }
                                        tciVar.c = iJ;
                                    }
                                }
                            }
                        } else {
                            tciVar.b(focusedChild2, e.O(focusedChild2));
                        }
                    } else {
                        z = this.t;
                        z2 = this.w;
                        if (z == z2) {
                            tciVar.a();
                            if (this.w) {
                                iB = fksVar.b() - 1;
                            } else {
                                iB = 0;
                            }
                            tciVar.b = iB;
                        } else {
                            int iO2 = e.O(viewZ0);
                            z3 = tciVar.d;
                            nboVar = tciVar.a;
                            if (z3) {
                                tciVar.c = tciVar.a.l() + nboVar.b(viewZ0);
                            } else {
                                tciVar.c = nboVar.e(viewZ0);
                            }
                            tciVar.b = iO2;
                            if (!fksVar.g) {
                                iE = this.s.e(viewZ0);
                                iB2 = this.s.b(viewZ0);
                                iJ = this.s.j();
                                iG = this.s.g();
                                if (iB2 <= iJ) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (iE >= iG) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (tciVar.d) {
                                        iJ = iG;
                                    }
                                    tciVar.c = iJ;
                                } else {
                                    if (tciVar.d) {
                                        iJ = iG;
                                    }
                                    tciVar.c = iJ;
                                }
                            }
                        }
                    }
                } else {
                    tciVar.a();
                    if (this.w) {
                        iB = fksVar.b() - 1;
                    } else {
                        iB = 0;
                    }
                    tciVar.b = iB;
                }
            } else if (i < 0 || i >= fksVar.b()) {
                this.y = -1;
                this.z = Level.ALL_INT;
                if (G() != 0) {
                    recyclerView = this.c;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        vjsVar = (vjs) focusedChild2.getLayoutParams();
                        if (vjsVar.b.isRemoved()) {
                            z = this.t;
                            z2 = this.w;
                            if (z == z2) {
                                tciVar.a();
                                if (this.w) {
                                    iB = fksVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                tciVar.b = iB;
                            } else {
                                int iO3 = e.O(viewZ0);
                                z3 = tciVar.d;
                                nboVar = tciVar.a;
                                if (z3) {
                                    tciVar.c = tciVar.a.l() + nboVar.b(viewZ0);
                                } else {
                                    tciVar.c = nboVar.e(viewZ0);
                                }
                                tciVar.b = iO3;
                                if (!fksVar.g) {
                                    iE = this.s.e(viewZ0);
                                    iB2 = this.s.b(viewZ0);
                                    iJ = this.s.j();
                                    iG = this.s.g();
                                    if (iB2 <= iJ) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (iE >= iG) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z4) {
                                        if (tciVar.d) {
                                            iJ = iG;
                                        }
                                        tciVar.c = iJ;
                                    } else {
                                        if (tciVar.d) {
                                            iJ = iG;
                                        }
                                        tciVar.c = iJ;
                                    }
                                }
                            }
                        } else {
                            z = this.t;
                            z2 = this.w;
                            if (z == z2) {
                                tciVar.a();
                                if (this.w) {
                                    iB = fksVar.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                tciVar.b = iB;
                            } else {
                                int iO4 = e.O(viewZ0);
                                z3 = tciVar.d;
                                nboVar = tciVar.a;
                                if (z3) {
                                    tciVar.c = tciVar.a.l() + nboVar.b(viewZ0);
                                } else {
                                    tciVar.c = nboVar.e(viewZ0);
                                }
                                tciVar.b = iO4;
                                if (!fksVar.g) {
                                    iE = this.s.e(viewZ0);
                                    iB2 = this.s.b(viewZ0);
                                    iJ = this.s.j();
                                    iG = this.s.g();
                                    if (iB2 <= iJ) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (iE >= iG) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z4) {
                                        if (tciVar.d) {
                                            iJ = iG;
                                        }
                                        tciVar.c = iJ;
                                    } else {
                                        if (tciVar.d) {
                                            iJ = iG;
                                        }
                                        tciVar.c = iJ;
                                    }
                                }
                            }
                        }
                    } else {
                        z = this.t;
                        z2 = this.w;
                        if (z == z2) {
                            tciVar.a();
                            if (this.w) {
                                iB = fksVar.b() - 1;
                            } else {
                                iB = 0;
                            }
                            tciVar.b = iB;
                        } else {
                            int iO5 = e.O(viewZ0);
                            z3 = tciVar.d;
                            nboVar = tciVar.a;
                            if (z3) {
                                tciVar.c = tciVar.a.l() + nboVar.b(viewZ0);
                            } else {
                                tciVar.c = nboVar.e(viewZ0);
                            }
                            tciVar.b = iO5;
                            if (!fksVar.g) {
                                iE = this.s.e(viewZ0);
                                iB2 = this.s.b(viewZ0);
                                iJ = this.s.j();
                                iG = this.s.g();
                                if (iB2 <= iJ) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (iE >= iG) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (tciVar.d) {
                                        iJ = iG;
                                    }
                                    tciVar.c = iJ;
                                } else {
                                    if (tciVar.d) {
                                        iJ = iG;
                                    }
                                    tciVar.c = iJ;
                                }
                            }
                        }
                    }
                } else {
                    tciVar.a();
                    if (this.w) {
                        iB = fksVar.b() - 1;
                    } else {
                        iB = 0;
                    }
                    tciVar.b = iB;
                }
            } else {
                int i9 = this.y;
                tciVar.b = i9;
                SavedState savedState2 = this.A;
                if (savedState2 != null && savedState2.b >= 0) {
                    boolean z7 = savedState2.d;
                    tciVar.d = z7;
                    nbo nboVar2 = this.s;
                    if (z7) {
                        tciVar.c = nboVar2.g() - this.A.c;
                    } else {
                        tciVar.c = nboVar2.j() + this.A.c;
                    }
                } else if (this.z == Integer.MIN_VALUE) {
                    View viewB2 = B(i9);
                    if (viewB2 == null) {
                        if (G() > 0) {
                            tciVar.d = (this.y < e.O(F(0))) == this.v;
                        }
                        tciVar.a();
                    } else if (this.s.c(viewB2) > this.s.k()) {
                        tciVar.a();
                    } else {
                        int iE3 = this.s.e(viewB2) - this.s.j();
                        nbo nboVar3 = this.s;
                        if (iE3 < 0) {
                            tciVar.c = nboVar3.j();
                            tciVar.d = false;
                        } else if (nboVar3.g() - this.s.b(viewB2) < 0) {
                            tciVar.c = this.s.g();
                            tciVar.d = true;
                        } else {
                            boolean z8 = tciVar.d;
                            nbo nboVar4 = this.s;
                            tciVar.c = z8 ? this.s.l() + nboVar4.b(viewB2) : nboVar4.e(viewB2);
                        }
                    }
                } else {
                    boolean z9 = this.v;
                    tciVar.d = z9;
                    nbo nboVar5 = this.s;
                    if (z9) {
                        tciVar.c = nboVar5.g() - this.z;
                    } else {
                        tciVar.c = nboVar5.j() + this.z;
                    }
                }
            }
            tciVar.e = true;
        } else if (focusedChild != null && (this.s.e(focusedChild) >= this.s.g() || this.s.b(focusedChild) <= this.s.j())) {
            tciVar.b(focusedChild, e.O(focusedChild));
        }
        vci vciVar = this.r;
        vciVar.f = vciVar.j >= 0 ? 1 : -1;
        int[] iArr = this.E;
        iArr[0] = 0;
        iArr[1] = 0;
        L0(fksVar, iArr);
        int iJ2 = this.s.j() + Math.max(0, iArr[0]);
        int iH = this.s.h() + Math.max(0, iArr[1]);
        if (fksVar.g && (i6 = this.y) != -1 && this.z != Integer.MIN_VALUE && (viewB = B(i6)) != null) {
            boolean z10 = this.v;
            nbo nboVar6 = this.s;
            if (z10) {
                iG2 = nboVar6.g() - this.s.b(viewB);
                iE2 = this.z;
            } else {
                iE2 = nboVar6.e(viewB) - this.s.j();
                iG2 = this.z;
            }
            int i10 = iG2 - iE2;
            if (i10 > 0) {
                iJ2 += i10;
            } else {
                iH -= i10;
            }
        }
        boolean z11 = tciVar.d;
        boolean z12 = this.v;
        if (!z11 ? !z12 : z12) {
            i8 = 1;
        }
        g1(fVar, fksVar, tciVar, i8);
        A(fVar);
        this.r.l = this.s.i() == 0 && this.s.f() == 0;
        this.r.getClass();
        this.r.i = 0;
        boolean z13 = tciVar.d;
        int i11 = tciVar.b;
        if (z13) {
            q1(i11, tciVar.c);
            vci vciVar2 = this.r;
            vciVar2.h = iJ2;
            S0(fVar, vciVar2, fksVar, false);
            vci vciVar3 = this.r;
            i3 = vciVar3.b;
            int i12 = vciVar3.d;
            int i13 = vciVar3.c;
            if (i13 > 0) {
                iH += i13;
            }
            p1(tciVar.b, tciVar.c);
            vci vciVar4 = this.r;
            vciVar4.h = iH;
            vciVar4.d += vciVar4.e;
            S0(fVar, vciVar4, fksVar, false);
            vci vciVar5 = this.r;
            i2 = vciVar5.b;
            int i14 = vciVar5.c;
            if (i14 > 0) {
                q1(i12, i3);
                vci vciVar6 = this.r;
                vciVar6.h = i14;
                S0(fVar, vciVar6, fksVar, false);
                i3 = this.r.b;
            }
        } else {
            p1(i11, tciVar.c);
            vci vciVar7 = this.r;
            vciVar7.h = iH;
            S0(fVar, vciVar7, fksVar, false);
            vci vciVar8 = this.r;
            i2 = vciVar8.b;
            int i15 = vciVar8.d;
            int i16 = vciVar8.c;
            if (i16 > 0) {
                iJ2 += i16;
            }
            q1(tciVar.b, tciVar.c);
            vci vciVar9 = this.r;
            vciVar9.h = iJ2;
            vciVar9.d += vciVar9.e;
            S0(fVar, vciVar9, fksVar, false);
            vci vciVar10 = this.r;
            int i17 = vciVar10.b;
            int i18 = vciVar10.c;
            if (i18 > 0) {
                p1(i15, i2);
                vci vciVar11 = this.r;
                vciVar11.h = i18;
                S0(fVar, vciVar11, fksVar, false);
                i2 = this.r.b;
            }
            i3 = i17;
        }
        if (G() > 0) {
            if (this.v ^ this.w) {
                int iA2 = a1(i2, fVar, fksVar, true);
                i4 = i3 + iA2;
                i5 = i2 + iA2;
                iA1 = b1(i4, fVar, fksVar, false);
            } else {
                int iB1 = b1(i3, fVar, fksVar, true);
                i4 = i3 + iB1;
                i5 = i2 + iB1;
                iA1 = a1(i5, fVar, fksVar, false);
            }
            i3 = i4 + iA1;
            i2 = i5 + iA1;
        }
        if (fksVar.k && G() != 0 && !fksVar.g && K0()) {
            List list2 = fVar.d;
            int size = list2.size();
            int iO6 = e.O(F(0));
            int i19 = 0;
            int iC = 0;
            int iC2 = 0;
            while (i19 < size) {
                h hVar = (h) list2.get(i19);
                if (!hVar.isRemoved()) {
                    boolean z14 = hVar.getLayoutPosition() < iO6 ? true : z6;
                    boolean z15 = this.v;
                    nbo nboVar7 = this.s;
                    View view = hVar.itemView;
                    if (z14 != z15) {
                        iC += nboVar7.c(view);
                    } else {
                        iC2 += nboVar7.c(view);
                    }
                }
                i19++;
                z6 = false;
            }
            this.r.k = list2;
            if (iC > 0) {
                q1(e.O(d1()), i3);
                vci vciVar12 = this.r;
                vciVar12.h = iC;
                r4 = 0;
                vciVar12.c = 0;
                vciVar12.a(null);
                S0(fVar, this.r, fksVar, false);
            } else {
                r4 = 0;
            }
            if (iC2 > 0) {
                p1(e.O(c1()), i2);
                vci vciVar13 = this.r;
                vciVar13.h = iC2;
                vciVar13.c = r4;
                list = null;
                vciVar13.a(null);
                S0(fVar, this.r, fksVar, r4);
            } else {
                list = null;
            }
            this.r.k = list;
        }
        if (fksVar.g) {
            tciVar.c();
        } else {
            nbo nboVar8 = this.s;
            nboVar8.b = nboVar8.k();
        }
        this.t = this.w;
    }

    public final void l1(int i, int i2) {
        this.y = i;
        this.z = i2;
        SavedState savedState = this.A;
        if (savedState != null) {
            savedState.b = -1;
        }
        w0();
    }

    @Override // androidx.recyclerview.widget.e
    public final void m(String str) {
        if (this.A == null) {
            super.m(str);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public void m0(fks fksVar) {
        this.A = null;
        this.y = -1;
        this.z = Level.ALL_INT;
        this.B.c();
    }

    public final void m1(int i) {
        if (i != 0 && i != 1) {
            k530.l(fbu.f(i, "invalid orientation:"));
            return;
        }
        m(null);
        if (i != this.q || this.s == null) {
            nbo nboVarA = nbo.a(this, i);
            this.s = nboVarA;
            this.B.a = nboVarA;
            this.q = i;
            w0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void n0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.A = savedState;
            if (this.y != -1) {
                savedState.b = -1;
            }
            w0();
        }
    }

    public void n1(boolean z) {
        m(null);
        if (this.w == z) {
            return;
        }
        this.w = z;
        w0();
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean o() {
        return this.q == 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final Parcelable o0() {
        if (this.A != null) {
            SavedState savedState = this.A;
            SavedState savedState2 = new SavedState();
            savedState2.b = savedState.b;
            savedState2.c = savedState.c;
            savedState2.d = savedState.d;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (G() <= 0) {
            savedState3.b = -1;
            return savedState3;
        }
        R0();
        boolean z = this.t ^ this.v;
        savedState3.d = z;
        if (z) {
            View viewC1 = c1();
            savedState3.c = this.s.g() - this.s.b(viewC1);
            savedState3.b = e.O(viewC1);
            return savedState3;
        }
        View viewD1 = d1();
        savedState3.b = e.O(viewD1);
        savedState3.c = this.s.e(viewD1) - this.s.j();
        return savedState3;
    }

    public final void o1(int i, int i2, boolean z, fks fksVar) {
        int iJ;
        this.r.l = this.s.i() == 0 && this.s.f() == 0;
        this.r.f = i;
        int[] iArr = this.E;
        iArr[0] = 0;
        iArr[1] = 0;
        L0(fksVar, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i == 1;
        vci vciVar = this.r;
        int i3 = z2 ? iMax2 : iMax;
        vciVar.h = i3;
        if (!z2) {
            iMax = iMax2;
        }
        vciVar.i = iMax;
        if (z2) {
            vciVar.h = this.s.h() + i3;
            View viewC1 = c1();
            vci vciVar2 = this.r;
            vciVar2.e = this.v ? -1 : 1;
            int iO = e.O(viewC1);
            vci vciVar3 = this.r;
            vciVar2.d = iO + vciVar3.e;
            vciVar3.b = this.s.b(viewC1);
            iJ = this.s.b(viewC1) - this.s.g();
        } else {
            View viewD1 = d1();
            vci vciVar4 = this.r;
            vciVar4.h = this.s.j() + vciVar4.h;
            vci vciVar5 = this.r;
            vciVar5.e = this.v ? 1 : -1;
            int iO2 = e.O(viewD1);
            vci vciVar6 = this.r;
            vciVar5.d = iO2 + vciVar6.e;
            vciVar6.b = this.s.e(viewD1);
            iJ = (-this.s.e(viewD1)) + this.s.j();
        }
        vci vciVar7 = this.r;
        vciVar7.c = i2;
        if (z) {
            vciVar7.c = i2 - iJ;
        }
        vciVar7.g = iJ;
    }

    @Override // androidx.recyclerview.widget.e
    public boolean p() {
        return this.q == 1;
    }

    public final void p1(int i, int i2) {
        this.r.c = this.s.g() - i2;
        vci vciVar = this.r;
        vciVar.e = this.v ? -1 : 1;
        vciVar.d = i;
        vciVar.f = 1;
        vciVar.b = i2;
        vciVar.g = Level.ALL_INT;
    }

    public final void q1(int i, int i2) {
        this.r.c = i2 - this.s.j();
        vci vciVar = this.r;
        vciVar.d = i;
        vciVar.e = this.v ? 1 : -1;
        vciVar.f = -1;
        vciVar.b = i2;
        vciVar.g = Level.ALL_INT;
    }

    @Override // androidx.recyclerview.widget.e
    public void s(int i, int i2, fks fksVar, sce sceVar) {
        if (this.q != 0) {
            i = i2;
        }
        if (G() == 0 || i == 0) {
            return;
        }
        R0();
        o1(i > 0 ? 1 : -1, Math.abs(i), true, fksVar);
        M0(fksVar, this.r, sceVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final void t(int i, sce sceVar) {
        boolean z;
        int i2;
        SavedState savedState = this.A;
        if (savedState == null || (i2 = savedState.b) < 0) {
            j1();
            z = this.v;
            i2 = this.y;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = savedState.d;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.D && i2 >= 0 && i2 < i; i4++) {
            sceVar.b(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final int u(fks fksVar) {
        return N0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public int v(fks fksVar) {
        return O0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public int w(fks fksVar) {
        return P0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int x(fks fksVar) {
        return N0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public int x0(int i, fks fksVar, f fVar) {
        if (this.q == 1) {
            return 0;
        }
        return k1(i, fksVar, fVar);
    }

    @Override // androidx.recyclerview.widget.e
    public int y(fks fksVar) {
        return O0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final void y0(int i) {
        this.y = i;
        this.z = Level.ALL_INT;
        SavedState savedState = this.A;
        if (savedState != null) {
            savedState.b = -1;
        }
        w0();
    }

    @Override // androidx.recyclerview.widget.e
    public int z(fks fksVar) {
        return P0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public int z0(int i, fks fksVar, f fVar) {
        if (this.q == 0) {
            return 0;
        }
        return k1(i, fksVar, fVar);
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.q = 1;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = true;
        this.y = -1;
        this.z = Level.ALL_INT;
        this.A = null;
        this.B = new tci();
        this.C = new uci();
        this.D = (byte) 2;
        this.E = new int[2];
        m1(i);
        m(null);
        if (z == this.u) {
            return;
        }
        this.u = z;
        w0();
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public void g1(f fVar, fks fksVar, tci tciVar, int i) {
    }
}
