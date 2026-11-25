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
import defpackage.e0x;
import defpackage.eks;
import defpackage.f0x;
import defpackage.fks;
import defpackage.k530;
import defpackage.nbo;
import defpackage.sce;
import defpackage.svh;
import defpackage.tj20;
import defpackage.u;
import defpackage.ujs;
import defpackage.ujw;
import defpackage.vd;
import defpackage.vjs;
import defpackage.wci;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class StaggeredGridLayoutManager extends e implements eks {
    public final i C;
    public final byte D;
    public boolean E;
    public boolean F;
    public SavedState G;
    public final Rect H;
    public final e0x I;
    public final boolean J;
    public int[] K;
    public final vd L;
    public final int q;
    public final ujw[] r;
    public final nbo s;
    public final nbo t;
    public final int u;
    public int v;
    public final svh w;
    public boolean x;
    public final BitSet z;
    public boolean y = false;
    public int A = -1;
    public int B = Level.ALL_INT;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int b;
        public int c;
        public int d;
        public int[] e;
        public int f;
        public int[] g;
        public ArrayList h;
        public boolean i;
        public boolean j;
        public boolean k;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.b = parcel.readInt();
                savedState.c = parcel.readInt();
                int i = parcel.readInt();
                savedState.d = i;
                if (i > 0) {
                    int[] iArr = new int[i];
                    savedState.e = iArr;
                    parcel.readIntArray(iArr);
                }
                int i2 = parcel.readInt();
                savedState.f = i2;
                if (i2 > 0) {
                    int[] iArr2 = new int[i2];
                    savedState.g = iArr2;
                    parcel.readIntArray(iArr2);
                }
                savedState.i = parcel.readInt() == 1;
                savedState.j = parcel.readInt() == 1;
                savedState.k = parcel.readInt() == 1;
                savedState.h = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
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
            parcel.writeInt(this.d);
            if (this.d > 0) {
                parcel.writeIntArray(this.e);
            }
            parcel.writeInt(this.f);
            if (this.f > 0) {
                parcel.writeIntArray(this.g);
            }
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeInt(this.k ? 1 : 0);
            parcel.writeList(this.h);
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.q = -1;
        this.x = false;
        i iVar = new i();
        this.C = iVar;
        this.D = (byte) 2;
        this.H = new Rect();
        this.I = new e0x(this);
        this.J = true;
        this.L = new vd(this, (byte) 23);
        ujs ujsVarP = e.P(context, attributeSet, i, i2);
        int i3 = ujsVarP.a;
        if (i3 != 0 && i3 != 1) {
            k530.l("invalid orientation.");
            throw null;
        }
        m(null);
        if (i3 != this.u) {
            this.u = i3;
            nbo nboVar = this.s;
            this.s = this.t;
            this.t = nboVar;
            w0();
        }
        int i4 = ujsVarP.b;
        m(null);
        if (i4 != this.q) {
            iVar.a();
            w0();
            this.q = i4;
            this.z = new BitSet(this.q);
            this.r = new ujw[this.q];
            for (int i5 = 0; i5 < this.q; i5++) {
                this.r[i5] = new ujw(this, i5);
            }
            w0();
        }
        boolean z = ujsVarP.c;
        m(null);
        SavedState savedState = this.G;
        if (savedState != null && savedState.i != z) {
            savedState.i = z;
        }
        this.x = z;
        w0();
        svh svhVar = new svh();
        svhVar.a = true;
        svhVar.f = 0;
        svhVar.g = 0;
        this.w = svhVar;
        this.s = nbo.a(this, this.u);
        this.t = nbo.a(this, 1 - this.u);
    }

    public static int l1(int i, int i2, int i3) {
        int mode;
        return (!(i2 == 0 && i3 == 0) && ((mode = View.MeasureSpec.getMode(i)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    @Override // androidx.recyclerview.widget.e
    public final vjs C() {
        return this.u == 0 ? new f0x(-2, -1) : new f0x(-1, -2);
    }

    @Override // androidx.recyclerview.widget.e
    public final void C0(Rect rect, int i, int i2) {
        int iR;
        int iR2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i3 = this.u;
        int i4 = this.q;
        if (i3 == 1) {
            int iHeight = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.c;
            WeakHashMap weakHashMap = tj20.a;
            iR2 = e.r(i2, iHeight, recyclerView.getMinimumHeight());
            iR = e.r(i, (this.v * i4) + paddingRight, this.c.getMinimumWidth());
        } else {
            int iWidth = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.c;
            WeakHashMap weakHashMap2 = tj20.a;
            iR = e.r(i, iWidth, recyclerView2.getMinimumWidth());
            iR2 = e.r(i2, (this.v * i4) + paddingBottom, this.c.getMinimumHeight());
        }
        this.c.setMeasuredDimension(iR, iR2);
    }

    @Override // androidx.recyclerview.widget.e
    public final vjs D(Context context, AttributeSet attributeSet) {
        return new f0x(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.e
    public final vjs E(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f0x((ViewGroup.MarginLayoutParams) layoutParams) : new f0x(layoutParams);
    }

    @Override // androidx.recyclerview.widget.e
    public final void I0(RecyclerView recyclerView, int i) {
        wci wciVar = new wci(recyclerView.getContext());
        wciVar.a = i;
        J0(wciVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean K0() {
        return this.G == null;
    }

    public final boolean L0() {
        int iS0;
        if (G() != 0 && this.D != 0 && this.h) {
            if (this.y) {
                iS0 = T0();
                S0();
            } else {
                iS0 = S0();
                T0();
            }
            if (iS0 == 0 && X0() != null) {
                this.C.a();
                this.g = true;
                w0();
                return true;
            }
        }
        return false;
    }

    public final int M0(fks fksVar) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.J;
        return bb20.t(fksVar, this.s, P0(z), O0(z), this, this.J, this.y);
    }

    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    public final int N0(f fVar, svh svhVar, fks fksVar) {
        int i;
        int i2;
        ujw[] ujwVarArr;
        int iU0;
        BitSet bitSet;
        ujw[] ujwVarArr2;
        ujw ujwVar;
        ?? r5;
        int iK;
        int iC;
        int iC2;
        int iG;
        BitSet bitSet2;
        int i3;
        int i4;
        f fVar2 = fVar;
        BitSet bitSet3 = this.z;
        int i5 = this.q;
        bitSet3.set(0, i5, true);
        svh svhVar2 = this.w;
        if (svhVar2.i) {
            i = svhVar.e;
            i2 = i == 1 ? Integer.MAX_VALUE : Level.ALL_INT;
        } else {
            i = svhVar.e;
            i2 = i == 1 ? svhVar.g + svhVar.b : svhVar.f - svhVar.b;
        }
        int i6 = 0;
        while (true) {
            ujwVarArr = this.r;
            if (i6 >= i5) {
                break;
            }
            if (!((ArrayList) ujwVarArr[i6].a).isEmpty()) {
                k1(ujwVarArr[i6], i, i2);
            }
            i6++;
        }
        boolean z = this.y;
        nbo nboVar = this.s;
        int iG2 = z ? nboVar.g() : nboVar.j();
        boolean z2 = false;
        while (true) {
            int i7 = svhVar.c;
            if (i7 < 0 || i7 >= fksVar.b() || (!svhVar2.i && bitSet3.isEmpty())) {
                break;
            }
            View view = fVar2.k(svhVar.c, Long.MAX_VALUE).itemView;
            svhVar.c += svhVar.d;
            f0x f0xVar = (f0x) view.getLayoutParams();
            int layoutPosition = f0xVar.b.getLayoutPosition();
            i iVar = this.C;
            int[] iArr = iVar.a;
            int i8 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
            if (i8 == -1) {
                if (b1(svhVar.e)) {
                    i4 = i5 - 1;
                    i5 = -1;
                    i3 = -1;
                } else {
                    i3 = 1;
                    i4 = 0;
                }
                ujw ujwVar2 = null;
                int i9 = i3;
                if (svhVar.e == 1) {
                    int iJ = nboVar.j();
                    ujwVarArr2 = ujwVarArr;
                    int i10 = i4;
                    int i11 = Integer.MAX_VALUE;
                    while (i10 != i5) {
                        int i12 = i10;
                        ujw ujwVar3 = ujwVarArr2[i12];
                        BitSet bitSet4 = bitSet3;
                        int iH = ujwVar3.h(iJ);
                        if (iH < i11) {
                            i11 = iH;
                            ujwVar2 = ujwVar3;
                        }
                        i10 = i12 + i9;
                        bitSet3 = bitSet4;
                    }
                    bitSet = bitSet3;
                } else {
                    bitSet = bitSet3;
                    ujwVarArr2 = ujwVarArr;
                    int iG3 = nboVar.g();
                    int i13 = i4;
                    int i14 = Level.ALL_INT;
                    while (i13 != i5) {
                        ujw ujwVar4 = ujwVarArr2[i13];
                        int i15 = i5;
                        int iK2 = ujwVar4.k(iG3);
                        if (iK2 > i14) {
                            i14 = iK2;
                            ujwVar2 = ujwVar4;
                        }
                        i13 += i9;
                        i5 = i15;
                    }
                }
                ujwVar = ujwVar2;
                iVar.b(layoutPosition);
                iVar.a[layoutPosition] = ujwVar.e;
            } else {
                bitSet = bitSet3;
                i5 = i5;
                ujwVarArr2 = ujwVarArr;
                ujwVar = ujwVarArr2[i8];
            }
            f0xVar.f = ujwVar;
            if (svhVar.e == 1) {
                r5 = 0;
                l(view, -1, false);
            } else {
                r5 = 0;
                l(view, 0, false);
            }
            int i16 = this.u;
            if (i16 == 1) {
                Z0(view, e.H(this.v, this.m, r5, ((ViewGroup.MarginLayoutParams) f0xVar).width, r5), e.H(this.p, this.n, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) f0xVar).height, true));
            } else {
                Z0(view, e.H(this.o, this.m, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) f0xVar).width, true), e.H(this.v, this.n, 0, ((ViewGroup.MarginLayoutParams) f0xVar).height, false));
            }
            if (svhVar.e == 1) {
                iC = ujwVar.h(iG2);
                iK = nboVar.c(view) + iC;
            } else {
                iK = ujwVar.k(iG2);
                iC = iK - nboVar.c(view);
            }
            int i17 = svhVar.e;
            ujw ujwVar5 = f0xVar.f;
            if (i17 == 1) {
                ujwVar5.getClass();
                f0x f0xVar2 = (f0x) view.getLayoutParams();
                f0xVar2.f = ujwVar5;
                ArrayList arrayList = (ArrayList) ujwVar5.a;
                arrayList.add(view);
                ujwVar5.c = Level.ALL_INT;
                if (arrayList.size() == 1) {
                    ujwVar5.b = Level.ALL_INT;
                }
                if (f0xVar2.b.isRemoved() || f0xVar2.b.isUpdated()) {
                    ujwVar5.d = ((StaggeredGridLayoutManager) ujwVar5.f).s.c(view) + ujwVar5.d;
                }
            } else {
                ujwVar5.getClass();
                f0x f0xVar3 = (f0x) view.getLayoutParams();
                f0xVar3.f = ujwVar5;
                ArrayList arrayList2 = (ArrayList) ujwVar5.a;
                arrayList2.add(0, view);
                ujwVar5.b = Level.ALL_INT;
                if (arrayList2.size() == 1) {
                    ujwVar5.c = Level.ALL_INT;
                }
                if (f0xVar3.b.isRemoved() || f0xVar3.b.isUpdated()) {
                    ujwVar5.d = ((StaggeredGridLayoutManager) ujwVar5.f).s.c(view) + ujwVar5.d;
                }
            }
            boolean zY0 = Y0();
            nbo nboVar2 = this.t;
            if (zY0 && i16 == 1) {
                iG = nboVar2.g() - (((i5 - 1) - ujwVar.e) * this.v);
                iC2 = iG - nboVar2.c(view);
            } else {
                int iJ2 = (ujwVar.e * this.v) + nboVar2.j();
                int iC3 = nboVar2.c(view) + iJ2;
                iC2 = iJ2;
                iG = iC3;
            }
            z2 = true;
            if (i16 == 1) {
                e.U(view, iC2, iC, iG, iK);
            } else {
                e.U(view, iC, iC2, iK, iG);
            }
            k1(ujwVar, svhVar2.e, i2);
            fVar2 = fVar;
            d1(fVar2, svhVar2);
            if (svhVar2.h && view.hasFocusable()) {
                bitSet2 = bitSet;
                bitSet2.set(ujwVar.e, false);
            } else {
                bitSet2 = bitSet;
            }
            bitSet3 = bitSet2;
            i5 = i5;
            ujwVarArr = ujwVarArr2;
        }
        if (!z2) {
            d1(fVar2, svhVar2);
        }
        if (svhVar2.e == -1) {
            iU0 = nboVar.j() - V0(nboVar.j());
        } else {
            iU0 = U0(nboVar.g()) - nboVar.g();
        }
        if (iU0 > 0) {
            return Math.min(svhVar.b, iU0);
        }
        return 0;
    }

    public final View O0(boolean z) {
        nbo nboVar = this.s;
        int iJ = nboVar.j();
        int iG = nboVar.g();
        View view = null;
        for (int iG2 = G() - 1; iG2 >= 0; iG2--) {
            View viewF = F(iG2);
            int iE = nboVar.e(viewF);
            int iB = nboVar.b(viewF);
            if (iB > iJ && iE < iG) {
                if (iB <= iG || !z) {
                    return viewF;
                }
                if (view == null) {
                    view = viewF;
                }
            }
        }
        return view;
    }

    public final View P0(boolean z) {
        nbo nboVar = this.s;
        int iJ = nboVar.j();
        int iG = nboVar.g();
        int iG2 = G();
        View view = null;
        for (int i = 0; i < iG2; i++) {
            View viewF = F(i);
            int iE = nboVar.e(viewF);
            if (nboVar.b(viewF) > iJ && iE < iG) {
                if (iE >= iJ || !z) {
                    return viewF;
                }
                if (view == null) {
                    view = viewF;
                }
            }
        }
        return view;
    }

    public final void Q0(f fVar, fks fksVar, boolean z) {
        int iG;
        int iU0 = U0(Level.ALL_INT);
        if (iU0 != Integer.MIN_VALUE && (iG = this.s.g() - iU0) > 0) {
            int i = iG - (-h1(-iG, fksVar, fVar));
            if (!z || i <= 0) {
                return;
            }
            this.s.o(i);
        }
    }

    public final void R0(f fVar, fks fksVar, boolean z) {
        int iJ;
        int iV0 = V0(Integer.MAX_VALUE);
        if (iV0 != Integer.MAX_VALUE && (iJ = iV0 - this.s.j()) > 0) {
            int iH1 = iJ - h1(iJ, fksVar, fVar);
            if (!z || iH1 <= 0) {
                return;
            }
            this.s.o(-iH1);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean S() {
        return this.D != 0;
    }

    public final int S0() {
        if (G() == 0) {
            return 0;
        }
        return e.O(F(0));
    }

    public final int T0() {
        int iG = G();
        if (iG == 0) {
            return 0;
        }
        return e.O(F(iG - 1));
    }

    public final int U0(int i) {
        int iH = this.r[0].h(i);
        for (int i2 = 1; i2 < this.q; i2++) {
            int iH2 = this.r[i2].h(i);
            if (iH2 > iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // androidx.recyclerview.widget.e
    public final void V(int i) {
        super.V(i);
        for (int i2 = 0; i2 < this.q; i2++) {
            ujw ujwVar = this.r[i2];
            int i3 = ujwVar.b;
            if (i3 != Integer.MIN_VALUE) {
                ujwVar.b = i3 + i;
            }
            int i4 = ujwVar.c;
            if (i4 != Integer.MIN_VALUE) {
                ujwVar.c = i4 + i;
            }
        }
    }

    public final int V0(int i) {
        int iK = this.r[0].k(i);
        for (int i2 = 1; i2 < this.q; i2++) {
            int iK2 = this.r[i2].k(i);
            if (iK2 < iK) {
                iK = iK2;
            }
        }
        return iK;
    }

    @Override // androidx.recyclerview.widget.e
    public final void W(int i) {
        super.W(i);
        for (int i2 = 0; i2 < this.q; i2++) {
            ujw ujwVar = this.r[i2];
            int i3 = ujwVar.b;
            if (i3 != Integer.MIN_VALUE) {
                ujwVar.b = i3 + i;
            }
            int i4 = ujwVar.c;
            if (i4 != Integer.MIN_VALUE) {
                ujwVar.c = i4 + i;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0031  */
    /* JADX WARN: Code duplicated, block: B:22:0x0033  */
    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047 A[LOOP:0: B:23:0x0038->B:27:0x0047, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068 A[LOOP:1: B:32:0x0059->B:36:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x004a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x004b A[EDGE_INSN: B:62:0x004b->B:29:0x004b BREAK  A[LOOP:0: B:23:0x0038->B:27:0x0047], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x006c A[EDGE_INSN: B:64:0x006c->B:38:0x006c BREAK  A[LOOP:1: B:32:0x0059->B:36:0x0068], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public final void W0(int i, int i2, int i3) {
        int i4;
        int i5;
        i iVar;
        int[] iArr;
        int iT0;
        ArrayList arrayList;
        int size;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
        int size2;
        int i6;
        int i7;
        int[] iArr2;
        int iT1 = this.y ? T0() : S0();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            iVar = this.C;
            iArr = iVar.a;
            if (iArr != null && i5 < iArr.length) {
                arrayList = iVar.b;
                if (arrayList == null) {
                    i7 = -1;
                } else {
                    size = arrayList.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                            break;
                        }
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) iVar.b.get(size);
                        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.b == i5) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                        iVar.b.remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                    }
                    size2 = iVar.b.size();
                    i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            i6 = -1;
                            break;
                        } else if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) iVar.b.get(i6)).b >= i5) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    if (i6 != -1) {
                        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) iVar.b.get(i6);
                        iVar.b.remove(i6);
                        i7 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.b;
                    } else {
                        i7 = -1;
                    }
                }
                iArr2 = iVar.a;
                if (i7 == -1) {
                    Arrays.fill(iArr2, i5, iArr2.length, -1);
                    int length = iVar.a.length;
                } else {
                    Arrays.fill(iVar.a, i5, Math.min(i7 + 1, iArr2.length), -1);
                }
            }
            if (i3 != 1) {
                iVar.c(i, i2);
            } else if (i3 != 2) {
                iVar.d(i, i2);
            } else if (i3 == 8) {
                iVar.d(i, 1);
                iVar.c(i2, 1);
            }
            if (i4 <= iT1) {
                return;
            }
            if (this.y) {
                iT0 = S0();
            } else {
                iT0 = T0();
            }
            if (i5 <= iT0) {
                w0();
            }
        }
        i4 = i + i2;
        i5 = i;
        iVar = this.C;
        iArr = iVar.a;
        if (iArr != null) {
            arrayList = iVar.b;
            if (arrayList == null) {
                i7 = -1;
            } else {
                size = arrayList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                        break;
                    }
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) iVar.b.get(size);
                    if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.b == i5) {
                        break;
                        break;
                    }
                    size--;
                }
                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                    iVar.b.remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                }
                size2 = iVar.b.size();
                i6 = 0;
                while (true) {
                    if (i6 < size2) {
                        i6 = -1;
                        break;
                    } else {
                        if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) iVar.b.get(i6)).b >= i5) {
                            break;
                            break;
                        }
                        i6++;
                    }
                }
                if (i6 != -1) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) iVar.b.get(i6);
                    iVar.b.remove(i6);
                    i7 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3.b;
                } else {
                    i7 = -1;
                }
            }
            iArr2 = iVar.a;
            if (i7 == -1) {
                Arrays.fill(iArr2, i5, iArr2.length, -1);
                int length2 = iVar.a.length;
            } else {
                Arrays.fill(iVar.a, i5, Math.min(i7 + 1, iArr2.length), -1);
            }
        }
        if (i3 != 1) {
            iVar.c(i, i2);
        } else if (i3 != 2) {
            iVar.d(i, i2);
        } else if (i3 == 8) {
            iVar.d(i, 1);
            iVar.c(i2, 1);
        }
        if (i4 <= iT1) {
            return;
        }
        if (this.y) {
            iT0 = S0();
        } else {
            iT0 = T0();
        }
        if (i5 <= iT0) {
            w0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void X() {
        this.C.a();
        for (int i = 0; i < this.q; i++) {
            this.r[i].c();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002a A[SYNTHETIC] */
    public final View X0() {
        boolean z;
        boolean z2;
        int iG = G();
        int i = iG - 1;
        int i2 = this.q;
        BitSet bitSet = new BitSet(i2);
        bitSet.set(0, i2, true);
        byte b = (this.u == 1 && Y0()) ? (byte) 1 : (byte) -1;
        if (this.y) {
            iG = -1;
        } else {
            i = 0;
        }
        int i3 = i < iG ? 1 : -1;
        while (i != iG) {
            View viewF = F(i);
            f0x f0xVar = (f0x) viewF.getLayoutParams();
            boolean z3 = bitSet.get(f0xVar.f.e);
            nbo nboVar = this.s;
            if (z3) {
                ujw ujwVar = f0xVar.f;
                if (this.y) {
                    int i4 = ujwVar.c;
                    if (i4 == Integer.MIN_VALUE) {
                        ujwVar.b();
                        i4 = ujwVar.c;
                    }
                    if (i4 < nboVar.g()) {
                        ((f0x) ((View) u.f(1, (ArrayList) ujwVar.a)).getLayoutParams()).getClass();
                        return viewF;
                    }
                } else {
                    int i5 = ujwVar.b;
                    ArrayList arrayList = (ArrayList) ujwVar.a;
                    if (i5 == Integer.MIN_VALUE) {
                        View view = (View) arrayList.get(0);
                        f0x f0xVar2 = (f0x) view.getLayoutParams();
                        ujwVar.b = ((StaggeredGridLayoutManager) ujwVar.f).s.e(view);
                        f0xVar2.getClass();
                        i5 = ujwVar.b;
                    }
                    if (i5 > nboVar.j()) {
                        ((f0x) ((View) arrayList.get(0)).getLayoutParams()).getClass();
                        return viewF;
                    }
                }
                bitSet.clear(f0xVar.f.e);
            }
            i += i3;
            if (i != iG) {
                View viewF2 = F(i);
                if (this.y) {
                    int iB = nboVar.b(viewF);
                    int iB2 = nboVar.b(viewF2);
                    if (iB >= iB2) {
                        if (iB == iB2) {
                            if (f0xVar.f.e - ((f0x) viewF2.getLayoutParams()).f.e < 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (b < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z != z2) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return viewF;
                }
                int iE = nboVar.e(viewF);
                int iE2 = nboVar.e(viewF2);
                if (iE <= iE2) {
                    if (iE == iE2) {
                        if (f0xVar.f.e - ((f0x) viewF2.getLayoutParams()).f.e < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                        }
                    } else {
                        continue;
                    }
                }
                return viewF;
            }
        }
        return null;
    }

    public final boolean Y0() {
        return N() == 1;
    }

    @Override // androidx.recyclerview.widget.e
    public final void Z(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.L);
        }
        for (int i = 0; i < this.q; i++) {
            this.r[i].c();
        }
        recyclerView.requestLayout();
    }

    public final void Z0(View view, int i, int i2) {
        Rect rect = this.H;
        n(rect, view);
        f0x f0xVar = (f0x) view.getLayoutParams();
        int iL1 = l1(i, ((ViewGroup.MarginLayoutParams) f0xVar).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) f0xVar).rightMargin + rect.right);
        int iL2 = l1(i2, ((ViewGroup.MarginLayoutParams) f0xVar).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) f0xVar).bottomMargin + rect.bottom);
        if (F0(view, iL1, iL2, f0xVar)) {
            view.measure(iL1, iL2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // defpackage.eks
    public final PointF a(int i) {
        int i2 = -1;
        if (G() != 0) {
            if ((i < S0()) == this.y) {
                i2 = 1;
            }
        } else if (this.y) {
            i2 = 1;
        }
        PointF pointF = new PointF();
        if (i2 == 0) {
            return null;
        }
        if (this.u == 0) {
            pointF.x = i2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i2;
        return pointF;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0046  */
    /* JADX WARN: Code duplicated, block: B:34:0x004d  */
    @Override // androidx.recyclerview.widget.e
    public final View a0(View view, int i, f fVar, fks fksVar) {
        View viewE;
        int i2;
        if (G() != 0) {
            RecyclerView recyclerView = this.c;
            if (recyclerView == null || (viewE = recyclerView.E(view)) == null || this.b.c.contains(viewE)) {
                viewE = null;
            }
            if (viewE != null) {
                g1();
                int i3 = this.u;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 17) {
                            if (i != 33) {
                                if (i == 66 ? i3 == 0 : !(i != 130 || i3 != 1)) {
                                    i2 = 1;
                                }
                            } else if (i3 == 1) {
                                i2 = -1;
                            }
                            i2 = Integer.MIN_VALUE;
                        } else if (i3 == 0) {
                            i2 = -1;
                        } else {
                            i2 = Integer.MIN_VALUE;
                        }
                    } else if (i3 != 1 && Y0()) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                } else if (i3 != 1 && Y0()) {
                    i2 = 1;
                } else {
                    i2 = -1;
                }
                if (i2 != Integer.MIN_VALUE) {
                    f0x f0xVar = (f0x) viewE.getLayoutParams();
                    f0xVar.getClass();
                    ujw ujwVar = f0xVar.f;
                    int iT0 = i2 == 1 ? T0() : S0();
                    j1(iT0, fksVar);
                    i1(i2);
                    svh svhVar = this.w;
                    svhVar.c = svhVar.d + iT0;
                    svhVar.b = (int) (this.s.k() * 0.33333334f);
                    svhVar.h = true;
                    svhVar.a = false;
                    N0(fVar, svhVar, fksVar);
                    this.E = this.y;
                    View viewI = ujwVar.i(iT0, i2);
                    if (viewI != null && viewI != viewE) {
                        return viewI;
                    }
                    boolean zB1 = b1(i2);
                    ujw[] ujwVarArr = this.r;
                    int i4 = this.q;
                    if (zB1) {
                        for (int i5 = i4 - 1; i5 >= 0; i5--) {
                            View viewI2 = ujwVarArr[i5].i(iT0, i2);
                            if (viewI2 != null && viewI2 != viewE) {
                                return viewI2;
                            }
                        }
                    } else {
                        for (int i6 = 0; i6 < i4; i6++) {
                            View viewI3 = ujwVarArr[i6].i(iT0, i2);
                            if (viewI3 != null && viewI3 != viewE) {
                                return viewI3;
                            }
                        }
                    }
                    boolean z = (this.x ^ true) == (i2 == -1);
                    View viewB = B(z ? ujwVar.e() : ujwVar.f());
                    if (viewB != null && viewB != viewE) {
                        return viewB;
                    }
                    if (b1(i2)) {
                        for (int i7 = i4 - 1; i7 >= 0; i7--) {
                            if (i7 != ujwVar.e) {
                                View viewB2 = B(z ? ujwVarArr[i7].e() : ujwVarArr[i7].f());
                                if (viewB2 != null && viewB2 != viewE) {
                                    return viewB2;
                                }
                            }
                        }
                    } else {
                        for (int i8 = 0; i8 < i4; i8++) {
                            View viewB3 = B(z ? ujwVarArr[i8].e() : ujwVarArr[i8].f());
                            if (viewB3 != null && viewB3 != viewE) {
                                return viewB3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0189  */
    /* JADX WARN: Code duplicated, block: B:108:0x018b  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:254:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:265:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x01de A[SYNTHETIC] */
    public final void a1(f fVar, fks fksVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        SavedState savedState;
        int iG;
        int i2;
        int iO;
        int iO2;
        int iG2;
        boolean z4;
        int i3;
        boolean z5;
        SavedState savedState2 = this.G;
        e0x e0xVar = this.I;
        if (!(savedState2 == null && this.A == -1) && fksVar.b() == 0) {
            s0(fVar);
            e0xVar.a();
            return;
        }
        boolean z6 = e0xVar.e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = e0xVar.g;
        boolean z7 = (z6 && this.A == -1 && this.G == null) ? false : true;
        ujw[] ujwVarArr = this.r;
        int i4 = this.q;
        i iVar = this.C;
        if (z7) {
            e0xVar.a();
            SavedState savedState3 = this.G;
            nbo nboVar = this.s;
            if (savedState3 != null) {
                int i5 = savedState3.d;
                if (i5 > 0) {
                    if (i5 == i4) {
                        for (int i6 = 0; i6 < i4; i6++) {
                            ujwVarArr[i6].c();
                            SavedState savedState4 = this.G;
                            int iG3 = savedState4.e[i6];
                            if (iG3 != Integer.MIN_VALUE) {
                                iG3 += savedState4.j ? nboVar.g() : nboVar.j();
                            }
                            ujw ujwVar = ujwVarArr[i6];
                            ujwVar.b = iG3;
                            ujwVar.c = iG3;
                        }
                    } else {
                        savedState3.e = null;
                        savedState3.d = 0;
                        savedState3.f = 0;
                        savedState3.g = null;
                        savedState3.h = null;
                        savedState3.b = savedState3.c;
                    }
                }
                SavedState savedState5 = this.G;
                this.F = savedState5.k;
                boolean z8 = savedState5.i;
                m(null);
                SavedState savedState6 = this.G;
                if (savedState6 != null && savedState6.i != z8) {
                    savedState6.i = z8;
                }
                this.x = z8;
                w0();
                g1();
                SavedState savedState7 = this.G;
                int i7 = savedState7.b;
                if (i7 != -1) {
                    this.A = i7;
                    e0xVar.c = savedState7.j;
                } else {
                    e0xVar.c = this.y;
                }
                if (savedState7.f > 1) {
                    iVar.a = savedState7.g;
                    iVar.b = savedState7.h;
                }
            } else {
                g1();
                e0xVar.c = this.y;
            }
            if (fksVar.g || (i3 = this.A) == -1) {
                if (this.E) {
                    int iB = fksVar.b();
                    iG2 = G() - 1;
                    while (true) {
                        if (iG2 < 0) {
                            iO2 = 0;
                            break;
                        }
                        iO2 = e.O(F(iG2));
                        if (iO2 < 0 && iO2 < iB) {
                            break;
                        } else {
                            iG2--;
                        }
                    }
                } else {
                    int iB2 = fksVar.b();
                    iG = G();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iG) {
                            iO2 = 0;
                            break;
                        }
                        iO = e.O(F(i2));
                        if (iO < 0 && iO < iB2) {
                            iO2 = iO;
                            break;
                        }
                        i2++;
                    }
                }
                e0xVar.a = iO2;
                e0xVar.b = Level.ALL_INT;
                z4 = true;
            } else if (i3 < 0 || i3 >= fksVar.b()) {
                this.A = -1;
                this.B = Level.ALL_INT;
                if (this.E) {
                    int iB3 = fksVar.b();
                    iG2 = G() - 1;
                    while (true) {
                        if (iG2 < 0) {
                            iO2 = 0;
                            break;
                        } else {
                            iO2 = e.O(F(iG2));
                            if (iO2 < 0) {
                            }
                            iG2--;
                        }
                    }
                } else {
                    int iB4 = fksVar.b();
                    iG = G();
                    i2 = 0;
                    while (true) {
                        if (i2 >= iG) {
                            iO2 = 0;
                            break;
                        } else {
                            iO = e.O(F(i2));
                            if (iO < 0) {
                            }
                            i2++;
                        }
                    }
                }
                e0xVar.a = iO2;
                e0xVar.b = Level.ALL_INT;
                z4 = true;
            } else {
                SavedState savedState8 = this.G;
                if (savedState8 == null || savedState8.b == -1 || savedState8.d < 1) {
                    View viewB = B(this.A);
                    if (viewB != null) {
                        e0xVar.a = this.y ? T0() : S0();
                        if (this.B != Integer.MIN_VALUE) {
                            if (e0xVar.c) {
                                e0xVar.b = (nboVar.g() - this.B) - nboVar.b(viewB);
                            } else {
                                e0xVar.b = (nboVar.j() + this.B) - nboVar.e(viewB);
                            }
                        } else if (nboVar.c(viewB) > nboVar.k()) {
                            e0xVar.b = e0xVar.c ? nboVar.g() : nboVar.j();
                        } else {
                            int iE = nboVar.e(viewB) - nboVar.j();
                            if (iE < 0) {
                                e0xVar.b = -iE;
                            } else {
                                int iG4 = nboVar.g() - nboVar.b(viewB);
                                if (iG4 < 0) {
                                    e0xVar.b = iG4;
                                } else {
                                    e0xVar.b = Level.ALL_INT;
                                }
                            }
                        }
                    } else {
                        int i8 = this.A;
                        e0xVar.a = i8;
                        int i9 = this.B;
                        if (i9 == Integer.MIN_VALUE) {
                            if (G() != 0) {
                                if ((i8 < S0()) != this.y) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                            } else if (this.y) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            e0xVar.c = z5;
                            nbo nboVar2 = staggeredGridLayoutManager.s;
                            e0xVar.b = z5 ? nboVar2.g() : nboVar2.j();
                        } else {
                            boolean z9 = e0xVar.c;
                            nbo nboVar3 = staggeredGridLayoutManager.s;
                            if (z9) {
                                e0xVar.b = nboVar3.g() - i9;
                            } else {
                                e0xVar.b = nboVar3.j() + i9;
                            }
                        }
                        z4 = true;
                        e0xVar.d = true;
                    }
                } else {
                    e0xVar.b = Level.ALL_INT;
                    e0xVar.a = this.A;
                }
                z4 = true;
            }
            e0xVar.e = z4;
        }
        if (this.G == null && this.A == -1 && !(e0xVar.c == this.E && Y0() == this.F)) {
            iVar.a();
            i = 1;
            e0xVar.d = true;
        } else {
            i = 1;
        }
        if (G() > 0 && ((savedState = this.G) == null || savedState.d < i)) {
            if (e0xVar.d) {
                for (int i10 = 0; i10 < i4; i10++) {
                    ujwVarArr[i10].c();
                    int i11 = e0xVar.b;
                    if (i11 != Integer.MIN_VALUE) {
                        ujw ujwVar2 = ujwVarArr[i10];
                        ujwVar2.b = i11;
                        ujwVar2.c = i11;
                    }
                }
            } else if (z7 || e0xVar.f == null) {
                for (int i12 = 0; i12 < i4; i12++) {
                    ujw ujwVar3 = ujwVarArr[i12];
                    boolean z10 = this.y;
                    int i13 = e0xVar.b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) ujwVar3.f;
                    int iH = z10 ? ujwVar3.h(Level.ALL_INT) : ujwVar3.k(Level.ALL_INT);
                    ujwVar3.c();
                    if (iH != Integer.MIN_VALUE && ((!z10 || iH >= staggeredGridLayoutManager2.s.g()) && (z10 || iH <= staggeredGridLayoutManager2.s.j()))) {
                        if (i13 != Integer.MIN_VALUE) {
                            iH += i13;
                        }
                        ujwVar3.c = iH;
                        ujwVar3.b = iH;
                    }
                }
                int length = ujwVarArr.length;
                int[] iArr = e0xVar.f;
                if (iArr == null || iArr.length < length) {
                    e0xVar.f = new int[staggeredGridLayoutManager.r.length];
                }
                for (int i14 = 0; i14 < length; i14++) {
                    e0xVar.f[i14] = ujwVarArr[i14].k(Level.ALL_INT);
                }
            } else {
                for (int i15 = 0; i15 < i4; i15++) {
                    ujw ujwVar4 = ujwVarArr[i15];
                    ujwVar4.c();
                    int i16 = e0xVar.f[i15];
                    ujwVar4.b = i16;
                    ujwVar4.c = i16;
                }
            }
        }
        A(fVar);
        svh svhVar = this.w;
        svhVar.a = false;
        nbo nboVar4 = this.t;
        int iK = nboVar4.k();
        this.v = iK / i4;
        View.MeasureSpec.makeMeasureSpec(iK, nboVar4.i());
        j1(e0xVar.a, fksVar);
        if (e0xVar.c) {
            i1(-1);
            N0(fVar, svhVar, fksVar);
            i1(1);
            svhVar.c = e0xVar.a + svhVar.d;
            N0(fVar, svhVar, fksVar);
        } else {
            i1(1);
            N0(fVar, svhVar, fksVar);
            i1(-1);
            svhVar.c = e0xVar.a + svhVar.d;
            N0(fVar, svhVar, fksVar);
        }
        if (nboVar4.i() != 1073741824) {
            int iG5 = G();
            float fMax = 0.0f;
            for (int i17 = 0; i17 < iG5; i17++) {
                View viewF = F(i17);
                float fC = nboVar4.c(viewF);
                if (fC >= fMax) {
                    ((f0x) viewF.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i18 = this.v;
            int iRound = Math.round(fMax * i4);
            if (nboVar4.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, nboVar4.k());
            }
            this.v = iRound / i4;
            View.MeasureSpec.makeMeasureSpec(iRound, nboVar4.i());
            if (this.v != i18) {
                for (int i19 = 0; i19 < iG5; i19++) {
                    View viewF2 = F(i19);
                    f0x f0xVar = (f0x) viewF2.getLayoutParams();
                    f0xVar.getClass();
                    boolean zY0 = Y0();
                    int i20 = this.u;
                    if (zY0 && i20 == 1) {
                        int i21 = -((i4 - 1) - f0xVar.f.e);
                        viewF2.offsetLeftAndRight((this.v * i21) - (i21 * i18));
                    } else {
                        int i22 = f0xVar.f.e;
                        int i23 = this.v * i22;
                        int i24 = i22 * i18;
                        if (i20 == 1) {
                            viewF2.offsetLeftAndRight(i23 - i24);
                        } else {
                            viewF2.offsetTopAndBottom(i23 - i24);
                        }
                    }
                }
            }
        }
        if (G() <= 0) {
            z2 = true;
        } else if (this.y) {
            z2 = true;
            Q0(fVar, fksVar, true);
            R0(fVar, fksVar, false);
        } else {
            z2 = true;
            R0(fVar, fksVar, true);
            Q0(fVar, fksVar, false);
        }
        if (!z || fksVar.g || this.D == 0 || G() <= 0 || X0() == null) {
            z3 = false;
        } else {
            RecyclerView recyclerView = this.c;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.L);
            }
            if (L0()) {
                z3 = z2;
            } else {
                z3 = false;
            }
        }
        if (fksVar.g) {
            e0xVar.a();
        }
        this.E = e0xVar.c;
        this.F = Y0();
        if (z3) {
            e0xVar.a();
            a1(fVar, fksVar, false);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void b0(AccessibilityEvent accessibilityEvent) {
        super.b0(accessibilityEvent);
        if (G() > 0) {
            View viewP0 = P0(false);
            View viewO0 = O0(false);
            if (viewP0 == null || viewO0 == null) {
                return;
            }
            int iO = e.O(viewP0);
            int iO2 = e.O(viewO0);
            if (iO < iO2) {
                accessibilityEvent.setFromIndex(iO);
                accessibilityEvent.setToIndex(iO2);
            } else {
                accessibilityEvent.setFromIndex(iO2);
                accessibilityEvent.setToIndex(iO);
            }
        }
    }

    public final boolean b1(int i) {
        if (this.u == 0) {
            return (i == -1) != this.y;
        }
        return ((i == -1) == this.y) == Y0();
    }

    public final void c1(int i, fks fksVar) {
        int iS0;
        int i2;
        if (i > 0) {
            iS0 = T0();
            i2 = 1;
        } else {
            iS0 = S0();
            i2 = -1;
        }
        svh svhVar = this.w;
        svhVar.a = true;
        j1(iS0, fksVar);
        i1(i2);
        svhVar.c = iS0 + svhVar.d;
        svhVar.b = Math.abs(i);
    }

    public final void d1(f fVar, svh svhVar) {
        if (!svhVar.a || svhVar.i) {
            return;
        }
        int i = svhVar.b;
        int i2 = svhVar.e;
        if (i == 0) {
            if (i2 == -1) {
                e1(fVar, svhVar.g);
                return;
            } else {
                f1(fVar, svhVar.f);
                return;
            }
        }
        int i3 = this.q;
        ujw[] ujwVarArr = this.r;
        int i4 = 1;
        if (i2 == -1) {
            int i5 = svhVar.f;
            int iK = ujwVarArr[0].k(i5);
            while (i4 < i3) {
                int iK2 = ujwVarArr[i4].k(i5);
                if (iK2 > iK) {
                    iK = iK2;
                }
                i4++;
            }
            int i6 = i5 - iK;
            int iMin = svhVar.g;
            if (i6 >= 0) {
                iMin -= Math.min(i6, svhVar.b);
            }
            e1(fVar, iMin);
            return;
        }
        int i7 = svhVar.g;
        int iH = ujwVarArr[0].h(i7);
        while (i4 < i3) {
            int iH2 = ujwVarArr[i4].h(i7);
            if (iH2 < iH) {
                iH = iH2;
            }
            i4++;
        }
        int i8 = iH - svhVar.g;
        int iMin2 = svhVar.f;
        if (i8 >= 0) {
            iMin2 += Math.min(i8, svhVar.b);
        }
        f1(fVar, iMin2);
    }

    public final void e1(f fVar, int i) {
        for (int iG = G() - 1; iG >= 0; iG--) {
            View viewF = F(iG);
            nbo nboVar = this.s;
            if (nboVar.e(viewF) < i || nboVar.n(viewF) < i) {
                return;
            }
            f0x f0xVar = (f0x) viewF.getLayoutParams();
            f0xVar.getClass();
            if (((ArrayList) f0xVar.f.a).size() == 1) {
                return;
            }
            ujw ujwVar = f0xVar.f;
            ArrayList arrayList = (ArrayList) ujwVar.a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            f0x f0xVar2 = (f0x) view.getLayoutParams();
            f0xVar2.f = null;
            if (f0xVar2.b.isRemoved() || f0xVar2.b.isUpdated()) {
                ujwVar.d -= ((StaggeredGridLayoutManager) ujwVar.f).s.c(view);
            }
            if (size == 1) {
                ujwVar.b = Level.ALL_INT;
            }
            ujwVar.c = Level.ALL_INT;
            u0(viewF, fVar);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void f0(int i, int i2) {
        W0(i, i2, 1);
    }

    public final void f1(f fVar, int i) {
        while (G() > 0) {
            View viewF = F(0);
            nbo nboVar = this.s;
            if (nboVar.b(viewF) > i || nboVar.m(viewF) > i) {
                return;
            }
            f0x f0xVar = (f0x) viewF.getLayoutParams();
            f0xVar.getClass();
            if (((ArrayList) f0xVar.f.a).size() == 1) {
                return;
            }
            ujw ujwVar = f0xVar.f;
            ArrayList arrayList = (ArrayList) ujwVar.a;
            View view = (View) arrayList.remove(0);
            f0x f0xVar2 = (f0x) view.getLayoutParams();
            f0xVar2.f = null;
            if (arrayList.size() == 0) {
                ujwVar.c = Level.ALL_INT;
            }
            if (f0xVar2.b.isRemoved() || f0xVar2.b.isUpdated()) {
                ujwVar.d -= ((StaggeredGridLayoutManager) ujwVar.f).s.c(view);
            }
            ujwVar.b = Level.ALL_INT;
            u0(viewF, fVar);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void g0() {
        this.C.a();
        w0();
    }

    public final void g1() {
        if (this.u == 1 || !Y0()) {
            this.y = this.x;
        } else {
            this.y = !this.x;
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void h0(int i, int i2) {
        W0(i, i2, 8);
    }

    public final int h1(int i, fks fksVar, f fVar) {
        if (G() == 0 || i == 0) {
            return 0;
        }
        c1(i, fksVar);
        svh svhVar = this.w;
        int iN0 = N0(fVar, svhVar, fksVar);
        if (svhVar.b >= iN0) {
            i = i < 0 ? -iN0 : iN0;
        }
        this.s.o(-i);
        this.E = this.y;
        svhVar.b = 0;
        d1(fVar, svhVar);
        return i;
    }

    @Override // androidx.recyclerview.widget.e
    public final void i0(int i, int i2) {
        W0(i, i2, 2);
    }

    public final void i1(int i) {
        svh svhVar = this.w;
        svhVar.e = i;
        svhVar.d = this.y != (i == -1) ? -1 : 1;
    }

    public final void j1(int i, fks fksVar) {
        int iK;
        int iK2;
        int i2;
        svh svhVar = this.w;
        boolean z = false;
        svhVar.b = 0;
        svhVar.c = i;
        wci wciVar = this.f;
        nbo nboVar = this.s;
        if (wciVar == null || !wciVar.i() || (i2 = fksVar.a) == -1) {
            iK = 0;
            iK2 = 0;
        } else {
            if (this.y == (i2 < i)) {
                iK = nboVar.k();
                iK2 = 0;
            } else {
                iK2 = nboVar.k();
                iK = 0;
            }
        }
        RecyclerView recyclerView = this.c;
        if (recyclerView == null || !recyclerView.i) {
            svhVar.g = nboVar.f() + iK;
            svhVar.f = -iK2;
        } else {
            svhVar.f = nboVar.j() - iK2;
            svhVar.g = nboVar.g() + iK;
        }
        svhVar.h = false;
        svhVar.a = true;
        if (nboVar.i() == 0 && nboVar.f() == 0) {
            z = true;
        }
        svhVar.i = z;
    }

    @Override // androidx.recyclerview.widget.e
    public final void k0(RecyclerView recyclerView, int i, int i2) {
        W0(i, i2, 4);
    }

    public final void k1(ujw ujwVar, int i, int i2) {
        int i3 = ujwVar.d;
        int i4 = ujwVar.e;
        BitSet bitSet = this.z;
        if (i != -1) {
            int i5 = ujwVar.c;
            if (i5 == Integer.MIN_VALUE) {
                ujwVar.b();
                i5 = ujwVar.c;
            }
            if (i5 - i3 >= i2) {
                bitSet.set(i4, false);
                return;
            }
            return;
        }
        int i6 = ujwVar.b;
        if (i6 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) ujwVar.a).get(0);
            f0x f0xVar = (f0x) view.getLayoutParams();
            ujwVar.b = ((StaggeredGridLayoutManager) ujwVar.f).s.e(view);
            f0xVar.getClass();
            i6 = ujwVar.b;
        }
        if (i6 + i3 <= i2) {
            bitSet.set(i4, false);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void l0(f fVar, fks fksVar) {
        a1(fVar, fksVar, true);
    }

    @Override // androidx.recyclerview.widget.e
    public final void m(String str) {
        if (this.G == null) {
            super.m(str);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void m0(fks fksVar) {
        this.A = -1;
        this.B = Level.ALL_INT;
        this.G = null;
        this.I.a();
    }

    @Override // androidx.recyclerview.widget.e
    public final void n0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.G = savedState;
            if (this.A != -1) {
                savedState.b = -1;
                savedState.c = -1;
                savedState.e = null;
                savedState.d = 0;
                savedState.f = 0;
                savedState.g = null;
                savedState.h = null;
            }
            w0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean o() {
        return this.u == 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final Parcelable o0() {
        int iK;
        int iJ;
        int[] iArr;
        if (this.G != null) {
            SavedState savedState = this.G;
            SavedState savedState2 = new SavedState();
            savedState2.d = savedState.d;
            savedState2.b = savedState.b;
            savedState2.c = savedState.c;
            savedState2.e = savedState.e;
            savedState2.f = savedState.f;
            savedState2.g = savedState.g;
            savedState2.i = savedState.i;
            savedState2.j = savedState.j;
            savedState2.k = savedState.k;
            savedState2.h = savedState.h;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        savedState3.i = this.x;
        savedState3.j = this.E;
        savedState3.k = this.F;
        i iVar = this.C;
        if (iVar == null || (iArr = iVar.a) == null) {
            savedState3.f = 0;
        } else {
            savedState3.g = iArr;
            savedState3.f = iArr.length;
            savedState3.h = iVar.b;
        }
        if (G() <= 0) {
            savedState3.b = -1;
            savedState3.c = -1;
            savedState3.d = 0;
            return savedState3;
        }
        savedState3.b = this.E ? T0() : S0();
        View viewO0 = this.y ? O0(true) : P0(true);
        savedState3.c = viewO0 != null ? e.O(viewO0) : -1;
        int i = this.q;
        savedState3.d = i;
        savedState3.e = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            boolean z = this.E;
            nbo nboVar = this.s;
            ujw[] ujwVarArr = this.r;
            if (z) {
                iK = ujwVarArr[i2].h(Level.ALL_INT);
                if (iK != Integer.MIN_VALUE) {
                    iJ = nboVar.g();
                    iK -= iJ;
                }
            } else {
                iK = ujwVarArr[i2].k(Level.ALL_INT);
                if (iK != Integer.MIN_VALUE) {
                    iJ = nboVar.j();
                    iK -= iJ;
                }
            }
            savedState3.e[i2] = iK;
        }
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean p() {
        return this.u == 1;
    }

    @Override // androidx.recyclerview.widget.e
    public final void p0(int i) {
        if (i == 0) {
            L0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean q(vjs vjsVar) {
        return vjsVar instanceof f0x;
    }

    @Override // androidx.recyclerview.widget.e
    public final void s(int i, int i2, fks fksVar, sce sceVar) {
        svh svhVar;
        int iH;
        if (this.u != 0) {
            i = i2;
        }
        if (G() == 0 || i == 0) {
            return;
        }
        c1(i, fksVar);
        int[] iArr = this.K;
        int i3 = this.q;
        if (iArr == null || iArr.length < i3) {
            this.K = new int[i3];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            svhVar = this.w;
            if (i4 >= i3) {
                break;
            }
            int i6 = svhVar.d;
            ujw[] ujwVarArr = this.r;
            if (i6 == -1) {
                int i7 = svhVar.f;
                iH = i7 - ujwVarArr[i4].k(i7);
            } else {
                iH = ujwVarArr[i4].h(svhVar.g) - svhVar.g;
            }
            if (iH >= 0) {
                this.K[i5] = iH;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.K, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = svhVar.c;
            if (i9 < 0 || i9 >= fksVar.b()) {
                return;
            }
            sceVar.b(svhVar.c, this.K[i8]);
            svhVar.c += svhVar.d;
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final int u(fks fksVar) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.J;
        return bb20.s(fksVar, this.s, P0(z), O0(z), this, this.J);
    }

    @Override // androidx.recyclerview.widget.e
    public final int v(fks fksVar) {
        return M0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int w(fks fksVar) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.J;
        return bb20.u(fksVar, this.s, P0(z), O0(z), this, this.J);
    }

    @Override // androidx.recyclerview.widget.e
    public final int x(fks fksVar) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.J;
        return bb20.s(fksVar, this.s, P0(z), O0(z), this, this.J);
    }

    @Override // androidx.recyclerview.widget.e
    public final int x0(int i, fks fksVar, f fVar) {
        return h1(i, fksVar, fVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int y(fks fksVar) {
        return M0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final void y0(int i) {
        SavedState savedState = this.G;
        if (savedState != null && savedState.b != i) {
            savedState.e = null;
            savedState.d = 0;
            savedState.b = -1;
            savedState.c = -1;
        }
        this.A = i;
        this.B = Level.ALL_INT;
        w0();
    }

    @Override // androidx.recyclerview.widget.e
    public final int z(fks fksVar) {
        if (G() == 0) {
            return 0;
        }
        boolean z = !this.J;
        return bb20.u(fksVar, this.s, P0(z), O0(z), this, this.J);
    }

    @Override // androidx.recyclerview.widget.e
    public final int z0(int i, fks fksVar, f fVar) {
        return h1(i, fksVar, fVar);
    }
}
