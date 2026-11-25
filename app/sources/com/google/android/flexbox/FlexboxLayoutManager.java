package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.f;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.eks;
import defpackage.fks;
import defpackage.hs8;
import defpackage.i1f;
import defpackage.k530;
import defpackage.nbo;
import defpackage.rr4;
import defpackage.t6d;
import defpackage.ujs;
import defpackage.vjs;
import defpackage.wad;
import defpackage.wci;
import defpackage.xad;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class FlexboxLayoutManager extends e implements t6d, eks {
    public static final Rect P = new Rect();
    public fks A;
    public xad B;
    public final wad C;
    public nbo D;
    public nbo E;
    public SavedState F;
    public int G;
    public int H;
    public int I;
    public int J;
    public final SparseArray K;
    public final Context L;
    public View M;
    public int N;
    public final hs8 O;
    public byte q;
    public boolean r;
    public byte s;
    public final byte t;
    public boolean v;
    public boolean w;
    public f z;
    public final int u = -1;
    public List x = new ArrayList();
    public final b y = new b(this);

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class LayoutParams extends vjs implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();
        public float f;
        public float g;
        public int h;
        public float i;
        public int j;
        public int k;
        public int l;
        public int m;
        public boolean n;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.Creator<LayoutParams> {
            @Override // android.os.Parcelable.Creator
            public final LayoutParams createFromParcel(Parcel parcel) {
                LayoutParams layoutParams = new LayoutParams(-2, -2);
                layoutParams.f = 0.0f;
                layoutParams.g = 1.0f;
                layoutParams.h = -1;
                layoutParams.i = -1.0f;
                layoutParams.l = 16777215;
                layoutParams.m = 16777215;
                layoutParams.f = parcel.readFloat();
                layoutParams.g = parcel.readFloat();
                layoutParams.h = parcel.readInt();
                layoutParams.i = parcel.readFloat();
                layoutParams.j = parcel.readInt();
                layoutParams.k = parcel.readInt();
                layoutParams.l = parcel.readInt();
                layoutParams.m = parcel.readInt();
                layoutParams.n = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) layoutParams).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) layoutParams).width = parcel.readInt();
                return layoutParams;
            }

            @Override // android.os.Parcelable.Creator
            public final LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int B() {
            return this.h;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float E() {
            return this.g;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final void E0(int i) {
            this.j = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int F0() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int H() {
            return this.j;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int H0() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int P() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final void Q(int i) {
            this.k = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float R() {
            return this.f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float T() {
            return this.i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int Y0() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int Z0() {
            return this.k;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final boolean c0() {
            return this.n;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int c1() {
            return this.m;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int d() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int i0() {
            return this.l;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.f);
            parcel.writeFloat(this.g);
            parcel.writeInt(this.h);
            parcel.writeFloat(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            parcel.writeInt(this.m);
            parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int b;
        public int c;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState();
                savedState.b = parcel.readInt();
                savedState.c = parcel.readInt();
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

        public final String toString() {
            StringBuilder sb = new StringBuilder("SavedState{mAnchorPosition=");
            sb.append(this.b);
            sb.append(", mAnchorOffset=");
            return rr4.p(sb, this.c, CoreConstants.CURLY_RIGHT);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        wad wadVar = new wad(this);
        this.C = wadVar;
        this.G = -1;
        this.H = Level.ALL_INT;
        this.I = Level.ALL_INT;
        this.J = Level.ALL_INT;
        this.K = new SparseArray();
        this.N = -1;
        this.O = new hs8();
        ujs ujsVarP = e.P(context, attributeSet, i, i2);
        int i3 = ujsVarP.a;
        if (i3 != 0) {
            if (i3 == 1) {
                if (ujsVarP.c) {
                    b1(3);
                } else {
                    b1(2);
                }
            }
        } else if (ujsVarP.c) {
            b1(1);
        } else {
            b1(0);
        }
        c1(1);
        if (this.t != 4) {
            r0();
            this.x.clear();
            wadVar.b();
            wadVar.d = 0;
            this.t = (byte) 4;
            w0();
        }
        this.L = context;
    }

    public static boolean T(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.e
    public final vjs C() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        layoutParams.f = 0.0f;
        layoutParams.g = 1.0f;
        layoutParams.h = -1;
        layoutParams.i = -1.0f;
        layoutParams.l = 16777215;
        layoutParams.m = 16777215;
        return layoutParams;
    }

    @Override // androidx.recyclerview.widget.e
    public final vjs D(Context context, AttributeSet attributeSet) {
        LayoutParams layoutParams = new LayoutParams(context, attributeSet);
        layoutParams.f = 0.0f;
        layoutParams.g = 1.0f;
        layoutParams.h = -1;
        layoutParams.i = -1.0f;
        layoutParams.l = 16777215;
        layoutParams.m = 16777215;
        return layoutParams;
    }

    @Override // androidx.recyclerview.widget.e
    public final void I0(RecyclerView recyclerView, int i) {
        wci wciVar = new wci(recyclerView.getContext());
        wciVar.a = i;
        J0(wciVar);
    }

    public final int L0(fks fksVar) {
        if (G() == 0) {
            return 0;
        }
        int iB = fksVar.b();
        O0();
        View viewQ0 = Q0(iB);
        View viewS0 = S0(iB);
        if (fksVar.b() == 0 || viewQ0 == null || viewS0 == null) {
            return 0;
        }
        return Math.min(this.D.k(), this.D.b(viewS0) - this.D.e(viewQ0));
    }

    public final int M0(fks fksVar) {
        if (G() == 0) {
            return 0;
        }
        int iB = fksVar.b();
        View viewQ0 = Q0(iB);
        View viewS0 = S0(iB);
        if (fksVar.b() == 0 || viewQ0 == null || viewS0 == null) {
            return 0;
        }
        int iO = e.O(viewQ0);
        int iO2 = e.O(viewS0);
        int iAbs = Math.abs(this.D.b(viewS0) - this.D.e(viewQ0));
        int[] iArr = this.y.c;
        int i = iArr[iO];
        if (i == 0 || i == -1) {
            return 0;
        }
        return Math.round((i * (iAbs / ((iArr[iO2] - i) + 1))) + (this.D.j() - this.D.e(viewQ0)));
    }

    public final int N0(fks fksVar) {
        if (G() != 0) {
            int iB = fksVar.b();
            View viewQ0 = Q0(iB);
            View viewS0 = S0(iB);
            if (fksVar.b() != 0 && viewQ0 != null && viewS0 != null) {
                View viewU0 = U0(0, G());
                int iO = viewU0 == null ? -1 : e.O(viewU0);
                View viewU1 = U0(G() - 1, -1);
                return (int) ((Math.abs(this.D.b(viewS0) - this.D.e(viewQ0)) / (((viewU1 != null ? e.O(viewU1) : -1) - iO) + 1)) * fksVar.b());
            }
        }
        return 0;
    }

    public final void O0() {
        if (this.D != null) {
            return;
        }
        boolean zK = k();
        boolean z = this.r;
        if (zK) {
            if (z) {
                this.D = new nbo(this, (byte) 1);
                this.E = new nbo(this, (byte) 0);
                return;
            } else {
                this.D = new nbo(this, (byte) 0);
                this.E = new nbo(this, (byte) 1);
                return;
            }
        }
        if (z) {
            this.D = new nbo(this, (byte) 0);
            this.E = new nbo(this, (byte) 1);
        } else {
            this.D = new nbo(this, (byte) 1);
            this.E = new nbo(this, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02df  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:127:0x030c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0332  */
    /* JADX WARN: Code duplicated, block: B:132:0x0343  */
    /* JADX WARN: Code duplicated, block: B:135:0x0379 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x037b  */
    /* JADX WARN: Code duplicated, block: B:137:0x039a  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:140:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:141:0x03da  */
    /* JADX WARN: Code duplicated, block: B:63:0x0116  */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0129  */
    /* JADX WARN: Code duplicated, block: B:68:0x0132  */
    /* JADX WARN: Code duplicated, block: B:70:0x013d  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0197  */
    /* JADX WARN: Code duplicated, block: B:77:0x01be  */
    public final int P0(f fVar, fks fksVar, xad xadVar) {
        int i;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float fMax;
        int i4;
        int i5;
        int i6;
        int i7;
        View viewD;
        float f6;
        int i8;
        int i9;
        LayoutParams layoutParams;
        float f7;
        float f8;
        Rect rect;
        int i10;
        int i11;
        boolean z3;
        boolean z4;
        int i12;
        b bVar;
        View view;
        boolean z5;
        int i13;
        float measuredHeight;
        float measuredHeight2;
        int i14;
        float f9;
        float f10;
        float f11;
        float f12;
        float measuredWidth;
        float fMax2;
        int i15;
        int i16;
        int i17;
        View viewD2;
        int i18;
        int i19;
        LayoutParams layoutParams2;
        float f13;
        float f14;
        int i20;
        boolean z6;
        b bVar2;
        int i21;
        View view2;
        int i22 = xadVar.f;
        if (i22 != Integer.MIN_VALUE) {
            int i23 = xadVar.a;
            if (i23 < 0) {
                xadVar.f = i22 + i23;
            }
            a1(fVar, xadVar);
        }
        int i24 = xadVar.a;
        boolean zK = k();
        int i25 = i24;
        int i26 = 0;
        while (true) {
            if (i25 <= 0 && !this.B.b) {
                break;
            }
            List list = this.x;
            int i27 = xadVar.d;
            if (i27 < 0 || i27 >= fksVar.b() || (i = xadVar.c) < 0 || i >= list.size()) {
                break;
            }
            a aVar = (a) this.x.get(xadVar.c);
            xadVar.d = aVar.o;
            boolean zK2 = k();
            wad wadVar = this.C;
            boolean z7 = false;
            Rect rect2 = P;
            b bVar3 = this.y;
            if (zK2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i28 = this.o;
                int i29 = xadVar.e;
                if (xadVar.h == -1) {
                    i29 -= aVar.g;
                }
                int i30 = i29;
                int i31 = xadVar.d;
                byte b = this.s;
                if (b != 0) {
                    i14 = i30;
                    if (b != 1) {
                        if (b == 2) {
                            float f15 = paddingLeft;
                            float f16 = (i28 - aVar.e) / 2.0f;
                            f10 = (i28 - paddingRight) - f16;
                            f9 = f15 + f16;
                        } else if (b == 3) {
                            f9 = paddingLeft;
                            int i32 = aVar.h;
                            f11 = (i28 - aVar.e) / (i32 != 1 ? i32 - 1 : 1.0f);
                            f10 = i28 - paddingRight;
                        } else if (b == 4) {
                            int i33 = aVar.h;
                            f11 = i33 != 0 ? (i28 - aVar.e) / i33 : 0.0f;
                            float f17 = f11 / 2.0f;
                            f9 = paddingLeft + f17;
                            f10 = (i28 - paddingRight) - f17;
                        } else {
                            if (b != 5) {
                                i1f.s(this.s, "Invalid justifyContent is set: ");
                                return 0;
                            }
                            int i34 = aVar.h;
                            f11 = i34 != 0 ? (i28 - aVar.e) / (i34 + 1) : 0.0f;
                            f9 = paddingLeft + f11;
                            f10 = (i28 - paddingRight) - f11;
                        }
                        float f18 = wadVar.d;
                        f12 = f9 - f18;
                        measuredWidth = f10 - f18;
                        fMax2 = Math.max(f11, 0.0f);
                        i15 = aVar.h;
                        i16 = i31;
                        i17 = 0;
                        while (i16 < i31 + i15) {
                            viewD2 = d(i16);
                            if (viewD2 == null) {
                                rect2 = rect2;
                                i21 = i16;
                                i31 = i31;
                            } else {
                                float f19 = measuredWidth;
                                if (xadVar.h == 1) {
                                    n(rect2, viewD2);
                                    l(viewD2, -1, z7);
                                } else {
                                    n(rect2, viewD2);
                                    l(viewD2, i17, z7);
                                    i17++;
                                }
                                int i35 = i17;
                                long j = bVar3.d[i16];
                                i18 = (int) j;
                                i19 = (int) (j >> 32);
                                layoutParams2 = (LayoutParams) viewD2.getLayoutParams();
                                if (d1(viewD2, i18, i19, layoutParams2)) {
                                    viewD2.measure(i18, i19);
                                }
                                f13 = f12 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((vjs) viewD2.getLayoutParams()).c.left;
                                f14 = f19 - (((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + ((vjs) viewD2.getLayoutParams()).c.right);
                                i20 = i14 + ((vjs) viewD2.getLayoutParams()).c.top;
                                z6 = this.v;
                                bVar2 = this.y;
                                if (z6) {
                                    int iRound = Math.round(f14) - viewD2.getMeasuredWidth();
                                    int iRound2 = Math.round(f14);
                                    int measuredHeight3 = viewD2.getMeasuredHeight() + i20;
                                    view2 = viewD2;
                                    i21 = i16;
                                    bVar2.o(view2, aVar, iRound, i20, iRound2, measuredHeight3);
                                } else {
                                    i21 = i16;
                                    view2 = viewD2;
                                    bVar2.o(view2, aVar, Math.round(f13), i20, view2.getMeasuredWidth() + Math.round(f13), view2.getMeasuredHeight() + i20);
                                }
                                float measuredWidth2 = view2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + ((vjs) view2.getLayoutParams()).c.right + fMax2 + f13;
                                measuredWidth = f14 - (((view2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) + ((vjs) view2.getLayoutParams()).c.left) + fMax2);
                                f12 = measuredWidth2;
                                i17 = i35;
                            }
                            i16 = i21 + 1;
                            i15 = i15;
                            i31 = i31;
                            zK = zK;
                            rect2 = rect2;
                            z7 = false;
                        }
                        z = zK;
                        xadVar.c += this.B.h;
                        i7 = aVar.g;
                    } else {
                        int i36 = aVar.e;
                        float f20 = (i28 - i36) + paddingRight;
                        float f21 = i36 - paddingLeft;
                        f9 = f20;
                        f10 = f21;
                    }
                } else {
                    i14 = i30;
                    f9 = paddingLeft;
                    f10 = i28 - paddingRight;
                }
                f11 = 0.0f;
                float f110 = wadVar.d;
                f12 = f9 - f110;
                measuredWidth = f10 - f110;
                fMax2 = Math.max(f11, 0.0f);
                i15 = aVar.h;
                i16 = i31;
                i17 = 0;
                while (i16 < i31 + i15) {
                    viewD2 = d(i16);
                    if (viewD2 == null) {
                        rect2 = rect2;
                        i21 = i16;
                        i31 = i31;
                    } else {
                        float f111 = measuredWidth;
                        if (xadVar.h == 1) {
                            n(rect2, viewD2);
                            l(viewD2, -1, z7);
                        } else {
                            n(rect2, viewD2);
                            l(viewD2, i17, z7);
                            i17++;
                        }
                        int i37 = i17;
                        long j2 = bVar3.d[i16];
                        i18 = (int) j2;
                        i19 = (int) (j2 >> 32);
                        layoutParams2 = (LayoutParams) viewD2.getLayoutParams();
                        if (d1(viewD2, i18, i19, layoutParams2)) {
                            viewD2.measure(i18, i19);
                        }
                        f13 = f12 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((vjs) viewD2.getLayoutParams()).c.left;
                        f14 = f111 - (((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + ((vjs) viewD2.getLayoutParams()).c.right);
                        i20 = i14 + ((vjs) viewD2.getLayoutParams()).c.top;
                        z6 = this.v;
                        bVar2 = this.y;
                        if (z6) {
                            int iRound3 = Math.round(f14) - viewD2.getMeasuredWidth();
                            int iRound4 = Math.round(f14);
                            int measuredHeight4 = viewD2.getMeasuredHeight() + i20;
                            view2 = viewD2;
                            i21 = i16;
                            bVar2.o(view2, aVar, iRound3, i20, iRound4, measuredHeight4);
                        } else {
                            i21 = i16;
                            view2 = viewD2;
                            bVar2.o(view2, aVar, Math.round(f13), i20, view2.getMeasuredWidth() + Math.round(f13), view2.getMeasuredHeight() + i20);
                        }
                        float measuredWidth3 = view2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin + ((vjs) view2.getLayoutParams()).c.right + fMax2 + f13;
                        measuredWidth = f14 - (((view2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin) + ((vjs) view2.getLayoutParams()).c.left) + fMax2);
                        f12 = measuredWidth3;
                        i17 = i37;
                    }
                    i16 = i21 + 1;
                    i15 = i15;
                    i31 = i31;
                    zK = zK;
                    rect2 = rect2;
                    z7 = false;
                }
                z = zK;
                xadVar.c += this.B.h;
                i7 = aVar.g;
            } else {
                z = zK;
                Rect rect3 = rect2;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int i38 = this.p;
                int i39 = xadVar.e;
                if (xadVar.h == -1) {
                    int i40 = aVar.g;
                    i3 = i39 + i40;
                    i2 = i39 - i40;
                } else {
                    i2 = i39;
                    i3 = i2;
                }
                int i41 = xadVar.d;
                byte b2 = this.s;
                if (b2 != 0) {
                    z2 = true;
                    if (b2 != 1) {
                        if (b2 == 2) {
                            float f22 = paddingTop;
                            float f23 = (i38 - aVar.e) / 2.0f;
                            f2 = (i38 - paddingBottom) - f23;
                            f = f22 + f23;
                        } else if (b2 == 3) {
                            f = paddingTop;
                            int i42 = aVar.h;
                            f3 = (i38 - aVar.e) / (i42 != 1 ? i42 - 1 : 1.0f);
                            f2 = i38 - paddingBottom;
                        } else if (b2 == 4) {
                            int i43 = aVar.h;
                            f3 = i43 != 0 ? (i38 - aVar.e) / i43 : 0.0f;
                            float f24 = f3 / 2.0f;
                            f = paddingTop + f24;
                            f2 = (i38 - paddingBottom) - f24;
                        } else {
                            if (b2 != 5) {
                                i1f.s(this.s, "Invalid justifyContent is set: ");
                                return 0;
                            }
                            int i44 = aVar.h;
                            f3 = i44 != 0 ? (i38 - aVar.e) / (i44 + 1) : 0.0f;
                            f = paddingTop + f3;
                            f2 = (i38 - paddingBottom) - f3;
                        }
                        float f25 = wadVar.d;
                        f4 = f - f25;
                        f5 = f2 - f25;
                        fMax = Math.max(f3, 0.0f);
                        i4 = aVar.h;
                        i5 = i41;
                        i6 = 0;
                        while (i5 < i41 + i4) {
                            viewD = d(i5);
                            if (viewD == null) {
                                f6 = fMax;
                                measuredHeight2 = f5;
                                i13 = i41;
                                rect = rect3;
                                measuredHeight = f4;
                                z5 = z2;
                            } else {
                                f6 = fMax;
                                long j3 = bVar3.d[i5];
                                i8 = (int) j3;
                                i9 = (int) (j3 >> 32);
                                layoutParams = (LayoutParams) viewD.getLayoutParams();
                                if (d1(viewD, i8, i9, layoutParams)) {
                                    viewD.measure(i8, i9);
                                }
                                f7 = f4 + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((vjs) viewD.getLayoutParams()).c.top;
                                f8 = f5 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + ((vjs) viewD.getLayoutParams()).c.bottom);
                                if (xadVar.h == 1) {
                                    rect = rect3;
                                    n(rect, viewD);
                                    l(viewD, -1, false);
                                } else {
                                    rect = rect3;
                                    n(rect, viewD);
                                    l(viewD, i6, false);
                                    i6++;
                                }
                                int i45 = i6;
                                i10 = i2 + ((vjs) viewD.getLayoutParams()).c.left;
                                i11 = i3 - ((vjs) viewD.getLayoutParams()).c.right;
                                z3 = this.v;
                                z4 = this.w;
                                i12 = i41;
                                bVar = this.y;
                                if (z3) {
                                    view = viewD;
                                    z5 = true;
                                    i13 = i12;
                                    if (z4) {
                                        bVar.p(view, aVar, z3, i10, Math.round(f8) - view.getMeasuredHeight(), view.getMeasuredWidth() + i10, Math.round(f8));
                                    } else {
                                        bVar.p(view, aVar, z3, i10, Math.round(f7), view.getMeasuredWidth() + i10, view.getMeasuredHeight() + Math.round(f7));
                                    }
                                } else if (z4) {
                                    i13 = i12;
                                    z5 = true;
                                    view = viewD;
                                    bVar.p(view, aVar, z3, i11 - viewD.getMeasuredWidth(), Math.round(f8) - viewD.getMeasuredHeight(), i11, Math.round(f8));
                                } else {
                                    view = viewD;
                                    z5 = true;
                                    i13 = i12;
                                    bVar.p(view, aVar, z3, i11 - view.getMeasuredWidth(), Math.round(f7), i11, view.getMeasuredHeight() + Math.round(f7));
                                }
                                measuredHeight = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((vjs) view.getLayoutParams()).c.bottom + f6 + f7;
                                measuredHeight2 = f8 - (((view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + ((vjs) view.getLayoutParams()).c.top) + f6);
                                i6 = i45;
                            }
                            i5++;
                            f4 = measuredHeight;
                            i41 = i13;
                            z2 = z5;
                            rect3 = rect;
                            f5 = measuredHeight2;
                            bVar3 = bVar3;
                            fMax = f6;
                        }
                        xadVar.c += this.B.h;
                        i7 = aVar.g;
                    } else {
                        int i46 = aVar.e;
                        float f26 = (i38 - i46) + paddingBottom;
                        float f27 = i46 - paddingTop;
                        f = f26;
                        f2 = f27;
                    }
                } else {
                    z2 = true;
                    f = paddingTop;
                    f2 = i38 - paddingBottom;
                }
                f3 = 0.0f;
                float f28 = wadVar.d;
                f4 = f - f28;
                f5 = f2 - f28;
                fMax = Math.max(f3, 0.0f);
                i4 = aVar.h;
                i5 = i41;
                i6 = 0;
                while (i5 < i41 + i4) {
                    viewD = d(i5);
                    if (viewD == null) {
                        f6 = fMax;
                        measuredHeight2 = f5;
                        i13 = i41;
                        rect = rect3;
                        measuredHeight = f4;
                        z5 = z2;
                    } else {
                        f6 = fMax;
                        long j4 = bVar3.d[i5];
                        i8 = (int) j4;
                        i9 = (int) (j4 >> 32);
                        layoutParams = (LayoutParams) viewD.getLayoutParams();
                        if (d1(viewD, i8, i9, layoutParams)) {
                            viewD.measure(i8, i9);
                        }
                        f7 = f4 + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((vjs) viewD.getLayoutParams()).c.top;
                        f8 = f5 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + ((vjs) viewD.getLayoutParams()).c.bottom);
                        if (xadVar.h == 1) {
                            rect = rect3;
                            n(rect, viewD);
                            l(viewD, -1, false);
                        } else {
                            rect = rect3;
                            n(rect, viewD);
                            l(viewD, i6, false);
                            i6++;
                        }
                        int i47 = i6;
                        i10 = i2 + ((vjs) viewD.getLayoutParams()).c.left;
                        i11 = i3 - ((vjs) viewD.getLayoutParams()).c.right;
                        z3 = this.v;
                        z4 = this.w;
                        i12 = i41;
                        bVar = this.y;
                        if (z3) {
                            view = viewD;
                            z5 = true;
                            i13 = i12;
                            if (z4) {
                                bVar.p(view, aVar, z3, i10, Math.round(f8) - view.getMeasuredHeight(), view.getMeasuredWidth() + i10, Math.round(f8));
                            } else {
                                bVar.p(view, aVar, z3, i10, Math.round(f7), view.getMeasuredWidth() + i10, view.getMeasuredHeight() + Math.round(f7));
                            }
                        } else if (z4) {
                            i13 = i12;
                            z5 = true;
                            view = viewD;
                            bVar.p(view, aVar, z3, i11 - viewD.getMeasuredWidth(), Math.round(f8) - viewD.getMeasuredHeight(), i11, Math.round(f8));
                        } else {
                            view = viewD;
                            z5 = true;
                            i13 = i12;
                            bVar.p(view, aVar, z3, i11 - view.getMeasuredWidth(), Math.round(f7), i11, view.getMeasuredHeight() + Math.round(f7));
                        }
                        measuredHeight = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((vjs) view.getLayoutParams()).c.bottom + f6 + f7;
                        measuredHeight2 = f8 - (((view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + ((vjs) view.getLayoutParams()).c.top) + f6);
                        i6 = i47;
                    }
                    i5++;
                    f4 = measuredHeight;
                    i41 = i13;
                    z2 = z5;
                    rect3 = rect;
                    f5 = measuredHeight2;
                    bVar3 = bVar3;
                    fMax = f6;
                }
                xadVar.c += this.B.h;
                i7 = aVar.g;
            }
            int i48 = i7;
            i26 += i7;
            if (z || !this.v) {
                xadVar.e += xadVar.h * i48;
            } else {
                xadVar.e -= xadVar.h * i48;
            }
            i25 -= i48;
            zK = z;
            i24 = i24;
        }
        int i49 = i24;
        int i50 = xadVar.a - i26;
        xadVar.a = i50;
        int i51 = xadVar.f;
        if (i51 != Integer.MIN_VALUE) {
            int i52 = i51 + i26;
            xadVar.f = i52;
            if (i50 < 0) {
                xadVar.f = i52 + i50;
            }
            a1(fVar, xadVar);
        }
        return i49 - xadVar.a;
    }

    public final View Q0(int i) {
        View viewV0 = V0(0, G(), i);
        if (viewV0 == null) {
            return null;
        }
        int i2 = this.y.c[e.O(viewV0)];
        if (i2 == -1) {
            return null;
        }
        return R0(viewV0, (a) this.x.get(i2));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public final View R0(View view, a aVar) {
        boolean zK = k();
        int i = aVar.h;
        for (int i2 = 1; i2 < i; i2++) {
            View viewF = F(i2);
            if (viewF != null && viewF.getVisibility() != 8) {
                if (!this.v || zK) {
                    if (this.D.e(view) > this.D.e(viewF)) {
                        view = viewF;
                    }
                } else if (this.D.b(view) < this.D.b(viewF)) {
                    view = viewF;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean S() {
        return true;
    }

    public final View S0(int i) {
        View viewV0 = V0(G() - 1, -1, i);
        if (viewV0 == null) {
            return null;
        }
        return T0(viewV0, (a) this.x.get(this.y.c[e.O(viewV0)]));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    public final View T0(View view, a aVar) {
        boolean zK = k();
        int iG = (G() - aVar.h) - 1;
        for (int iG2 = G() - 2; iG2 > iG; iG2--) {
            View viewF = F(iG2);
            if (viewF != null && viewF.getVisibility() != 8) {
                if (!this.v || zK) {
                    if (this.D.b(view) < this.D.b(viewF)) {
                        view = viewF;
                    }
                } else if (this.D.e(view) > this.D.e(viewF)) {
                    view = viewF;
                }
            }
        }
        return view;
    }

    public final View U0(int i, int i2) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View viewF = F(i);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.o - getPaddingRight();
            int paddingBottom = this.p - getPaddingBottom();
            int iK = e.K(viewF) - ((ViewGroup.MarginLayoutParams) ((vjs) viewF.getLayoutParams())).leftMargin;
            int iM = e.M(viewF) - ((ViewGroup.MarginLayoutParams) ((vjs) viewF.getLayoutParams())).topMargin;
            int iL = e.L(viewF) + ((ViewGroup.MarginLayoutParams) ((vjs) viewF.getLayoutParams())).rightMargin;
            int iJ = e.J(viewF) + ((ViewGroup.MarginLayoutParams) ((vjs) viewF.getLayoutParams())).bottomMargin;
            boolean z = iK >= paddingRight || iL >= paddingLeft;
            boolean z2 = iM >= paddingBottom || iJ >= paddingTop;
            if (z && z2) {
                return viewF;
            }
            i += i3;
        }
        return null;
    }

    public final View V0(int i, int i2, int i3) {
        int iO;
        O0();
        if (this.B == null) {
            xad xadVar = new xad();
            xadVar.h = 1;
            this.B = xadVar;
        }
        int iJ = this.D.j();
        int iG = this.D.g();
        int i4 = i2 <= i ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewF = F(i);
            if (viewF != null && (iO = e.O(viewF)) >= 0 && iO < i3) {
                if (((vjs) viewF.getLayoutParams()).b.isRemoved()) {
                    if (view2 == null) {
                        view2 = viewF;
                    }
                } else {
                    if (this.D.e(viewF) >= iJ && this.D.b(viewF) <= iG) {
                        return viewF;
                    }
                    if (view == null) {
                        view = viewF;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    public final int W0(int i, f fVar, fks fksVar, boolean z) {
        int iY0;
        int iG;
        if (k() || !this.v) {
            int iG2 = this.D.g() - i;
            if (iG2 <= 0) {
                return 0;
            }
            iY0 = -Y0(-iG2, fksVar, fVar);
        } else {
            int iJ = i - this.D.j();
            if (iJ <= 0) {
                return 0;
            }
            iY0 = Y0(iJ, fksVar, fVar);
        }
        int i2 = i + iY0;
        if (!z || (iG = this.D.g() - i2) <= 0) {
            return iY0;
        }
        this.D.o(iG);
        return iG + iY0;
    }

    @Override // androidx.recyclerview.widget.e
    public final void X() {
        r0();
    }

    public final int X0(int i, f fVar, fks fksVar, boolean z) {
        int iY0;
        int iJ;
        if (k() || !this.v) {
            int iJ2 = i - this.D.j();
            if (iJ2 <= 0) {
                return 0;
            }
            iY0 = -Y0(iJ2, fksVar, fVar);
        } else {
            int iG = this.D.g() - i;
            if (iG <= 0) {
                return 0;
            }
            iY0 = Y0(-iG, fksVar, fVar);
        }
        int i2 = i + iY0;
        if (!z || (iJ = i2 - this.D.j()) <= 0) {
            return iY0;
        }
        this.D.o(-iJ);
        return iY0 - iJ;
    }

    @Override // androidx.recyclerview.widget.e
    public final void Y(RecyclerView recyclerView) {
        this.M = (View) recyclerView.getParent();
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01e5  */
    public final int Y0(int i, fks fksVar, f fVar) {
        int i2;
        if (G() != 0 && i != 0) {
            O0();
            this.B.i = true;
            boolean z = !k() && this.v;
            int i3 = (!z ? i > 0 : i < 0) ? -1 : 1;
            int iAbs = Math.abs(i);
            this.B.h = i3;
            boolean zK = k();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.o, this.m);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.p, this.n);
            boolean z2 = !zK && this.v;
            b bVar = this.y;
            if (i3 == 1) {
                View viewF = F(G() - 1);
                if (viewF != null) {
                    this.B.e = this.D.b(viewF);
                    int iO = e.O(viewF);
                    View viewT0 = T0(viewF, (a) this.x.get(bVar.c[iO]));
                    xad xadVar = this.B;
                    xadVar.getClass();
                    int i4 = iO + 1;
                    xadVar.d = i4;
                    int[] iArr = bVar.c;
                    if (iArr.length <= i4) {
                        xadVar.c = -1;
                    } else {
                        xadVar.c = iArr[i4];
                    }
                    nbo nboVar = this.D;
                    if (z2) {
                        xadVar.e = nboVar.e(viewT0);
                        this.B.f = this.D.j() + (-this.D.e(viewT0));
                        xad xadVar2 = this.B;
                        xadVar2.f = Math.max(xadVar2.f, 0);
                    } else {
                        xadVar.e = nboVar.b(viewT0);
                        this.B.f = this.D.b(viewT0) - this.D.g();
                    }
                    int i5 = this.B.c;
                    if ((i5 == -1 || i5 > this.x.size() - 1) && this.B.d <= this.A.b()) {
                        xad xadVar3 = this.B;
                        int i6 = iAbs - xadVar3.f;
                        hs8 hs8Var = this.O;
                        hs8Var.a = null;
                        hs8Var.b = 0;
                        if (i6 > 0) {
                            b bVar2 = this.y;
                            if (zK) {
                                bVar2.b(hs8Var, iMakeMeasureSpec, iMakeMeasureSpec2, i6, xadVar3.d, -1, this.x);
                            } else {
                                bVar2.b(hs8Var, iMakeMeasureSpec2, iMakeMeasureSpec, i6, xadVar3.d, -1, this.x);
                                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                                iMakeMeasureSpec = iMakeMeasureSpec;
                            }
                            bVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, this.B.d);
                            bVar.u(this.B.d);
                        }
                    }
                    xad xadVar4 = this.B;
                    xadVar4.a = iAbs - xadVar4.f;
                }
            } else {
                View viewF2 = F(0);
                if (viewF2 != null) {
                    this.B.e = this.D.e(viewF2);
                    int iO2 = e.O(viewF2);
                    View viewR0 = R0(viewF2, (a) this.x.get(bVar.c[iO2]));
                    xad xadVar5 = this.B;
                    xadVar5.getClass();
                    int i7 = bVar.c[iO2];
                    if (i7 == -1) {
                        i7 = 0;
                    }
                    if (i7 > 0) {
                        a aVar = (a) this.x.get(i7 - 1);
                        xadVar5 = this.B;
                        xadVar5.d = iO2 - aVar.h;
                    } else {
                        xadVar5.d = -1;
                    }
                    xadVar5.c = i7 > 0 ? i7 - 1 : 0;
                    nbo nboVar2 = this.D;
                    if (z2) {
                        xadVar5.e = nboVar2.b(viewR0);
                        this.B.f = this.D.b(viewR0) - this.D.g();
                        xad xadVar6 = this.B;
                        xadVar6.f = Math.max(xadVar6.f, 0);
                    } else {
                        xadVar5.e = nboVar2.e(viewR0);
                        this.B.f = this.D.j() + (-this.D.e(viewR0));
                    }
                    xad xadVar7 = this.B;
                    xadVar7.a = iAbs - xadVar7.f;
                }
            }
            xad xadVar8 = this.B;
            int iP0 = P0(fVar, fksVar, xadVar8) + xadVar8.f;
            if (iP0 >= 0) {
                if (z) {
                    if (iAbs > iP0) {
                        i2 = (-i3) * iP0;
                    } else {
                        i2 = i;
                    }
                } else if (iAbs > iP0) {
                    i2 = i3 * iP0;
                } else {
                    i2 = i;
                }
                this.D.o(-i2);
                this.B.g = i2;
                return i2;
            }
        }
        return 0;
    }

    public final int Z0(int i) {
        if (G() == 0 || i == 0) {
            return 0;
        }
        O0();
        boolean zK = k();
        View view = this.M;
        int width = zK ? view.getWidth() : view.getHeight();
        int i2 = zK ? this.o : this.p;
        int iN = N();
        wad wadVar = this.C;
        if (iN == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                return -Math.min((i2 + wadVar.d) - width, iAbs);
            }
            int i3 = wadVar.d;
            if (i3 + i > 0) {
                return -i3;
            }
        } else {
            if (i > 0) {
                return Math.min((i2 - wadVar.d) - width, i);
            }
            int i4 = wadVar.d;
            if (i4 + i < 0) {
                return -i4;
            }
        }
        return i;
    }

    @Override // defpackage.eks
    public final PointF a(int i) {
        View viewF;
        if (G() == 0 || (viewF = F(0)) == null) {
            return null;
        }
        int i2 = i < e.O(viewF) ? -1 : 1;
        return k() ? new PointF(0.0f, i2) : new PointF(i2, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x0103  */
    /* JADX WARN: Code duplicated, block: B:82:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0114 A[EDGE_INSN: B:95:0x0114->B:103:? BREAK  A[LOOP:2: B:55:0x00c3->B:74:0x0110], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0110 A[SYNTHETIC] */
    public final void a1(f fVar, xad xadVar) {
        int iG;
        int i;
        int iG2;
        int i2;
        View viewF;
        int i3;
        if (xadVar.i) {
            int i4 = xadVar.h;
            int i5 = xadVar.f;
            b bVar = this.y;
            int i6 = -1;
            if (i4 == -1) {
                if (i5 < 0 || (iG2 = G()) == 0 || (viewF = F((i2 = iG2 - 1))) == null || (i3 = bVar.c[e.O(viewF)]) == -1) {
                    return;
                }
                a aVar = (a) this.x.get(i3);
                for (int i7 = i2; i7 >= 0; i7--) {
                    View viewF2 = F(i7);
                    if (viewF2 != null) {
                        int i8 = xadVar.f;
                        if (!k() && this.v) {
                            if (this.D.b(viewF2) > i8) {
                                break;
                            }
                            if (aVar.o != e.O(viewF2)) {
                                continue;
                            } else if (i3 <= 0) {
                                iG2 = i7;
                                break;
                            } else {
                                i3 += xadVar.h;
                                aVar = (a) this.x.get(i3);
                                iG2 = i7;
                            }
                        } else {
                            if (this.D.e(viewF2) < this.D.f() - i8) {
                                break;
                            }
                            if (aVar.o != e.O(viewF2)) {
                                continue;
                            } else if (i3 <= 0) {
                                iG2 = i7;
                                break;
                            } else {
                                i3 += xadVar.h;
                                aVar = (a) this.x.get(i3);
                                iG2 = i7;
                            }
                        }
                    }
                }
                while (i2 >= iG2) {
                    View viewF3 = F(i2);
                    if (F(i2) != null) {
                        this.b.j(i2);
                    }
                    fVar.h(viewF3);
                    i2--;
                }
                return;
            }
            if (i5 >= 0 && (iG = G()) != 0) {
                int i9 = 0;
                View viewF4 = F(0);
                if (viewF4 == null || (i = bVar.c[e.O(viewF4)]) == -1) {
                    return;
                }
                a aVar2 = (a) this.x.get(i);
                while (true) {
                    if (i9 < iG) {
                        View viewF5 = F(i9);
                        if (viewF5 != null) {
                            int i10 = xadVar.f;
                            if (k() || !this.v) {
                                if (this.D.b(viewF5) <= i10) {
                                    if (aVar2.p != e.O(viewF5)) {
                                        continue;
                                    } else {
                                        if (i >= this.x.size() - 1) {
                                            break;
                                        }
                                        i += xadVar.h;
                                        aVar2 = (a) this.x.get(i);
                                        i6 = i9;
                                    }
                                }
                            } else if (this.D.f() - this.D.e(viewF5) <= i10) {
                                if (aVar2.p != e.O(viewF5)) {
                                    continue;
                                } else if (i >= this.x.size() - 1) {
                                    break;
                                    break;
                                } else {
                                    i += xadVar.h;
                                    aVar2 = (a) this.x.get(i);
                                    i6 = i9;
                                }
                            }
                        }
                        i9++;
                    }
                    i9 = i6;
                    break;
                }
                while (i9 >= 0) {
                    View viewF6 = F(i9);
                    if (F(i9) != null) {
                        this.b.j(i9);
                    }
                    fVar.h(viewF6);
                    i9--;
                }
            }
        }
    }

    @Override // defpackage.t6d
    public final void b(View view, int i, int i2, a aVar) {
        n(P, view);
        if (k()) {
            int i3 = ((vjs) view.getLayoutParams()).c.left + ((vjs) view.getLayoutParams()).c.right;
            aVar.e += i3;
            aVar.f += i3;
        } else {
            int i4 = ((vjs) view.getLayoutParams()).c.top + ((vjs) view.getLayoutParams()).c.bottom;
            aVar.e += i4;
            aVar.f += i4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b1(int i) {
        if (this.q != i) {
            r0();
            this.q = i;
            this.D = null;
            this.E = null;
            this.x.clear();
            wad wadVar = this.C;
            wadVar.b();
            wadVar.d = 0;
            w0();
        }
    }

    @Override // defpackage.t6d
    public final int c(int i, int i2, int i3) {
        return e.H(this.o, this.m, i2, i3, o());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c1(int i) {
        if (i == 2) {
            k530.o("wrap_reverse is not supported in FlexboxLayoutManager");
            return;
        }
        boolean z = this.r;
        if (z != i) {
            if (!z || i == 0) {
                r0();
                this.x.clear();
                wad wadVar = this.C;
                wadVar.b();
                wadVar.d = 0;
            }
            this.r = i;
            this.D = null;
            this.E = null;
            w0();
        }
    }

    @Override // defpackage.t6d
    public final View d(int i) {
        View view = (View) this.K.get(i);
        return view != null ? view : this.z.k(i, Long.MAX_VALUE).itemView;
    }

    public final boolean d1(View view, int i, int i2, LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && this.i && T(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && T(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    @Override // defpackage.t6d
    public final int e(int i, int i2, int i3) {
        return e.H(this.p, this.n, i2, i3, p());
    }

    public final void e1(int i) {
        View viewU0 = U0(G() - 1, -1);
        if (i >= (viewU0 != null ? e.O(viewU0) : -1)) {
            return;
        }
        int iG = G();
        b bVar = this.y;
        bVar.j(iG);
        bVar.k(iG);
        bVar.i(iG);
        if (i >= bVar.c.length) {
            return;
        }
        this.N = i;
        View viewF = F(0);
        if (viewF == null) {
            return;
        }
        this.G = e.O(viewF);
        if (k() || !this.v) {
            this.H = this.D.e(viewF) - this.D.j();
        } else {
            this.H = this.D.h() + this.D.b(viewF);
        }
    }

    @Override // defpackage.t6d
    public final void f(View view, int i) {
        this.K.put(i, view);
    }

    @Override // androidx.recyclerview.widget.e
    public final void f0(int i, int i2) {
        e1(i);
    }

    public final void f1(wad wadVar, boolean z, boolean z2) {
        int i;
        if (z2) {
            int i2 = k() ? this.n : this.m;
            this.B.b = i2 == 0 || i2 == Integer.MIN_VALUE;
        } else {
            this.B.b = false;
        }
        if (k() || !this.v) {
            this.B.a = this.D.g() - wadVar.c;
        } else {
            this.B.a = wadVar.c - getPaddingRight();
        }
        xad xadVar = this.B;
        xadVar.d = wadVar.a;
        xadVar.h = 1;
        xadVar.e = wadVar.c;
        xadVar.f = Level.ALL_INT;
        xadVar.c = wadVar.b;
        if (!z || this.x.size() <= 1 || (i = wadVar.b) < 0 || i >= this.x.size() - 1) {
            return;
        }
        a aVar = (a) this.x.get(wadVar.b);
        xad xadVar2 = this.B;
        xadVar2.c++;
        xadVar2.d += aVar.h;
    }

    @Override // defpackage.t6d
    public final int g(View view) {
        int i;
        int i2;
        if (k()) {
            i = ((vjs) view.getLayoutParams()).c.top;
            i2 = ((vjs) view.getLayoutParams()).c.bottom;
        } else {
            i = ((vjs) view.getLayoutParams()).c.left;
            i2 = ((vjs) view.getLayoutParams()).c.right;
        }
        return i + i2;
    }

    public final void g1(wad wadVar, boolean z, boolean z2) {
        if (z2) {
            int i = k() ? this.n : this.m;
            this.B.b = i == 0 || i == Integer.MIN_VALUE;
        } else {
            this.B.b = false;
        }
        if (k() || !this.v) {
            this.B.a = wadVar.c - this.D.j();
        } else {
            this.B.a = (this.M.getWidth() - wadVar.c) - this.D.j();
        }
        xad xadVar = this.B;
        xadVar.d = wadVar.a;
        xadVar.h = -1;
        xadVar.e = wadVar.c;
        xadVar.f = Level.ALL_INT;
        int i2 = wadVar.b;
        xadVar.c = i2;
        if (!z || i2 <= 0) {
            return;
        }
        int size = this.x.size();
        int i3 = wadVar.b;
        if (size > i3) {
            a aVar = (a) this.x.get(i3);
            xad xadVar2 = this.B;
            xadVar2.c--;
            xadVar2.d -= aVar.h;
        }
    }

    @Override // defpackage.t6d
    public final int getAlignContent() {
        return 5;
    }

    @Override // defpackage.t6d
    public final int getAlignItems() {
        return this.t;
    }

    @Override // defpackage.t6d
    public final int getFlexDirection() {
        return this.q;
    }

    @Override // defpackage.t6d
    public final int getFlexItemCount() {
        return this.A.b();
    }

    @Override // defpackage.t6d
    public final List getFlexLinesInternal() {
        return this.x;
    }

    @Override // defpackage.t6d
    public final int getFlexWrap() {
        return this.r ? 1 : 0;
    }

    @Override // defpackage.t6d
    public final int getLargestMainSize() {
        if (this.x.size() == 0) {
            return 0;
        }
        int size = this.x.size();
        int iMax = Level.ALL_INT;
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, ((a) this.x.get(i)).e);
        }
        return iMax;
    }

    @Override // defpackage.t6d
    public final int getMaxLine() {
        return this.u;
    }

    @Override // defpackage.t6d
    public final int getSumOfCrossSize() {
        int size = this.x.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((a) this.x.get(i2)).g;
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.e
    public final void h0(int i, int i2) {
        e1(Math.min(i, i2));
    }

    @Override // defpackage.t6d
    public final View i(int i) {
        return d(i);
    }

    @Override // androidx.recyclerview.widget.e
    public final void i0(int i, int i2) {
        e1(i);
    }

    @Override // defpackage.t6d
    public final int j(View view, int i, int i2) {
        int i3;
        int i4;
        if (k()) {
            i3 = ((vjs) view.getLayoutParams()).c.left;
            i4 = ((vjs) view.getLayoutParams()).c.right;
        } else {
            i3 = ((vjs) view.getLayoutParams()).c.top;
            i4 = ((vjs) view.getLayoutParams()).c.bottom;
        }
        return i3 + i4;
    }

    @Override // androidx.recyclerview.widget.e
    public final void j0(int i) {
        e1(i);
    }

    @Override // defpackage.t6d
    public final boolean k() {
        byte b = this.q;
        return b == 0 || b == 1;
    }

    @Override // androidx.recyclerview.widget.e
    public final void k0(RecyclerView recyclerView, int i, int i2) {
        e1(i);
        e1(i);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0177  */
    /* JADX WARN: Code duplicated, block: B:106:0x018e  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01be  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:135:0x020f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0215  */
    /* JADX WARN: Code duplicated, block: B:142:0x0222  */
    /* JADX WARN: Code duplicated, block: B:143:0x022f  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:79:0x0106  */
    /* JADX WARN: Code duplicated, block: B:80:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0126  */
    /* JADX WARN: Code duplicated, block: B:85:0x0133  */
    /* JADX WARN: Code duplicated, block: B:86:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0145  */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:91:0x0159  */
    /* JADX WARN: Code duplicated, block: B:97:0x016d  */
    /* JADX WARN: Code duplicated, block: B:98:0x016f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.e
    public final void l0(f fVar, fks fksVar) {
        View viewQ0;
        FlexboxLayoutManager flexboxLayoutManager;
        nbo nboVar;
        int iO;
        int i;
        int size;
        int i2;
        int i3;
        View viewB;
        View viewF;
        boolean z;
        int iE;
        nbo nboVar2;
        boolean z2;
        nbo nboVar3;
        int iE2;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        int i7;
        this.z = fVar;
        this.A = fksVar;
        int iB = fksVar.b();
        if (iB == 0 && fksVar.g) {
            return;
        }
        int iN = N();
        byte b = this.q;
        if (b == 0) {
            this.v = iN == 1;
            this.w = this.r == 2;
        } else if (b == 1) {
            this.v = iN != 1;
            this.w = this.r == 2;
        } else if (b == 2) {
            boolean z5 = iN == 1;
            this.v = z5;
            if (this.r == 2) {
                this.v = !z5;
            }
            this.w = false;
        } else if (b != 3) {
            this.v = false;
            this.w = false;
        } else {
            boolean z6 = iN == 1;
            this.v = z6;
            if (this.r == 2) {
                this.v = !z6;
            }
            this.w = true;
        }
        O0();
        if (this.B == null) {
            xad xadVar = new xad();
            xadVar.h = 1;
            this.B = xadVar;
        }
        b bVar = this.y;
        bVar.j(iB);
        bVar.k(iB);
        bVar.i(iB);
        this.B.i = false;
        SavedState savedState = this.F;
        if (savedState != null && (i7 = savedState.b) >= 0 && i7 < iB) {
            this.G = i7;
        }
        wad wadVar = this.C;
        if (!wadVar.f || this.G != -1 || savedState != null) {
            wadVar.b();
            SavedState savedState2 = this.F;
            if (fksVar.g || (i3 = this.G) == -1) {
                if (G() != 0) {
                    if (wadVar.e) {
                        viewQ0 = S0(fksVar.b());
                    } else {
                        viewQ0 = Q0(fksVar.b());
                    }
                    if (viewQ0 != null) {
                        flexboxLayoutManager = wadVar.h;
                        if (flexboxLayoutManager.r) {
                            nboVar = flexboxLayoutManager.D;
                        } else {
                            nboVar = flexboxLayoutManager.E;
                        }
                        if (flexboxLayoutManager.k() && flexboxLayoutManager.v) {
                            if (wadVar.e) {
                                wadVar.c = nboVar.l() + nboVar.e(viewQ0);
                            } else {
                                wadVar.c = nboVar.b(viewQ0);
                            }
                        } else if (wadVar.e) {
                            wadVar.c = nboVar.l() + nboVar.b(viewQ0);
                        } else {
                            wadVar.c = nboVar.e(viewQ0);
                        }
                        iO = e.O(viewQ0);
                        wadVar.a = iO;
                        wadVar.g = false;
                        int[] iArr = flexboxLayoutManager.y.c;
                        if (iO == -1) {
                            iO = 0;
                        }
                        i = iArr[iO];
                        if (i == -1) {
                            i = 0;
                        }
                        wadVar.b = i;
                        size = flexboxLayoutManager.x.size();
                        i2 = wadVar.b;
                        if (size > i2) {
                            wadVar.a = ((a) flexboxLayoutManager.x.get(i2)).o;
                        }
                    } else {
                        wadVar.a();
                        wadVar.a = 0;
                        wadVar.b = 0;
                    }
                } else {
                    wadVar.a();
                    wadVar.a = 0;
                    wadVar.b = 0;
                }
            } else if (i3 < 0 || i3 >= fksVar.b()) {
                this.G = -1;
                this.H = Level.ALL_INT;
                if (G() != 0) {
                    if (wadVar.e) {
                        viewQ0 = S0(fksVar.b());
                    } else {
                        viewQ0 = Q0(fksVar.b());
                    }
                    if (viewQ0 != null) {
                        flexboxLayoutManager = wadVar.h;
                        if (flexboxLayoutManager.r) {
                            nboVar = flexboxLayoutManager.E;
                        } else {
                            nboVar = flexboxLayoutManager.D;
                        }
                        if (flexboxLayoutManager.k()) {
                            if (wadVar.e) {
                                wadVar.c = nboVar.l() + nboVar.b(viewQ0);
                            } else {
                                wadVar.c = nboVar.e(viewQ0);
                            }
                        } else if (wadVar.e) {
                            wadVar.c = nboVar.l() + nboVar.b(viewQ0);
                        } else {
                            wadVar.c = nboVar.e(viewQ0);
                        }
                        iO = e.O(viewQ0);
                        wadVar.a = iO;
                        wadVar.g = false;
                        int[] iArr2 = flexboxLayoutManager.y.c;
                        if (iO == -1) {
                            iO = 0;
                        }
                        i = iArr2[iO];
                        if (i == -1) {
                            i = 0;
                        }
                        wadVar.b = i;
                        size = flexboxLayoutManager.x.size();
                        i2 = wadVar.b;
                        if (size > i2) {
                            wadVar.a = ((a) flexboxLayoutManager.x.get(i2)).o;
                        }
                    } else {
                        wadVar.a();
                        wadVar.a = 0;
                        wadVar.b = 0;
                    }
                } else {
                    wadVar.a();
                    wadVar.a = 0;
                    wadVar.b = 0;
                }
            } else {
                int i8 = this.G;
                wadVar.a = i8;
                wadVar.b = bVar.c[i8];
                SavedState savedState3 = this.F;
                if (savedState3 != null) {
                    int iB2 = fksVar.b();
                    int i9 = savedState3.b;
                    if (i9 >= 0 && i9 < iB2) {
                        wadVar.c = this.D.j() + savedState2.c;
                        wadVar.g = true;
                        wadVar.b = -1;
                    } else if (this.H == Integer.MIN_VALUE) {
                        viewB = B(this.G);
                        if (viewB != null) {
                            if (G() > 0 && (viewF = F(0)) != null) {
                                if (this.G < e.O(viewF)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                wadVar.e = z;
                            }
                            wadVar.a();
                        } else if (this.D.c(viewB) > this.D.k()) {
                            wadVar.a();
                        } else {
                            iE = this.D.e(viewB) - this.D.j();
                            nboVar2 = this.D;
                            if (iE < 0) {
                                wadVar.c = nboVar2.j();
                                wadVar.e = false;
                            } else if (nboVar2.g() - this.D.b(viewB) < 0) {
                                wadVar.c = this.D.g();
                                wadVar.e = true;
                            } else {
                                z2 = wadVar.e;
                                nboVar3 = this.D;
                                if (z2) {
                                    iE2 = this.D.l() + nboVar3.b(viewB);
                                } else {
                                    iE2 = nboVar3.e(viewB);
                                }
                                wadVar.c = iE2;
                            }
                        }
                    } else if (k() && this.v) {
                        wadVar.c = this.H - this.D.h();
                    } else {
                        wadVar.c = this.D.j() + this.H;
                    }
                } else if (this.H == Integer.MIN_VALUE) {
                    viewB = B(this.G);
                    if (viewB != null) {
                        if (G() > 0) {
                            if (this.G < e.O(viewF)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            wadVar.e = z;
                        }
                        wadVar.a();
                    } else if (this.D.c(viewB) > this.D.k()) {
                        wadVar.a();
                    } else {
                        iE = this.D.e(viewB) - this.D.j();
                        nboVar2 = this.D;
                        if (iE < 0) {
                            wadVar.c = nboVar2.j();
                            wadVar.e = false;
                        } else if (nboVar2.g() - this.D.b(viewB) < 0) {
                            wadVar.c = this.D.g();
                            wadVar.e = true;
                        } else {
                            z2 = wadVar.e;
                            nboVar3 = this.D;
                            if (z2) {
                                iE2 = this.D.l() + nboVar3.b(viewB);
                            } else {
                                iE2 = nboVar3.e(viewB);
                            }
                            wadVar.c = iE2;
                        }
                    }
                } else if (k()) {
                    wadVar.c = this.D.j() + this.H;
                } else {
                    wadVar.c = this.D.j() + this.H;
                }
            }
            wadVar.f = true;
        }
        A(fVar);
        if (wadVar.e) {
            g1(wadVar, false, true);
        } else {
            f1(wadVar, false, true);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.o, this.m);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.p, this.n);
        int i10 = this.o;
        int i11 = this.p;
        boolean zK = k();
        Context context = this.L;
        if (zK) {
            int i12 = this.I;
            z3 = (i12 == Integer.MIN_VALUE || i12 == i10) ? false : true;
            xad xadVar2 = this.B;
            i4 = xadVar2.b ? context.getResources().getDisplayMetrics().heightPixels : xadVar2.a;
        } else {
            int i13 = this.J;
            z3 = (i13 == Integer.MIN_VALUE || i13 == i11) ? false : true;
            xad xadVar3 = this.B;
            i4 = xadVar3.b ? context.getResources().getDisplayMetrics().widthPixels : xadVar3.a;
        }
        int i14 = i4;
        this.I = i10;
        this.J = i11;
        int i15 = this.N;
        hs8 hs8Var = this.O;
        if (i15 != -1 || (this.G == -1 && !z3)) {
            int iMin = wadVar.a;
            if (i15 != -1) {
                iMin = Math.min(i15, iMin);
            }
            hs8Var.a = null;
            hs8Var.b = 0;
            boolean zK2 = k();
            List list = this.x;
            if (zK2) {
                if (list.size() > 0) {
                    bVar.d(iMin, this.x);
                    this.y.b(this.O, iMakeMeasureSpec, iMakeMeasureSpec2, i14, iMin, wadVar.a, this.x);
                } else {
                    bVar.i(iB);
                    this.y.b(this.O, iMakeMeasureSpec, iMakeMeasureSpec2, i14, 0, -1, this.x);
                }
            } else if (list.size() > 0) {
                bVar.d(iMin, this.x);
                int i16 = iMin;
                this.y.b(this.O, iMakeMeasureSpec2, iMakeMeasureSpec, i14, i16, wadVar.a, this.x);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                iMin = i16;
            } else {
                bVar.i(iB);
                this.y.b(this.O, iMakeMeasureSpec2, iMakeMeasureSpec, i14, 0, -1, this.x);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.x = hs8Var.a;
            bVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
            bVar.u(iMin);
        } else if (!wadVar.e) {
            this.x.clear();
            hs8Var.a = null;
            hs8Var.b = 0;
            boolean zK3 = k();
            int i17 = wadVar.a;
            b bVar2 = this.y;
            hs8 hs8Var2 = this.O;
            if (zK3) {
                bVar2.b(hs8Var2, iMakeMeasureSpec, iMakeMeasureSpec2, i14, 0, i17, this.x);
            } else {
                bVar2.b(hs8Var2, iMakeMeasureSpec2, iMakeMeasureSpec, i14, 0, i17, this.x);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.x = hs8Var.a;
            bVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, 0);
            bVar.u(0);
            int i18 = bVar.c[wadVar.a];
            wadVar.b = i18;
            this.B.c = i18;
        }
        P0(fVar, fksVar, this.B);
        boolean z7 = wadVar.e;
        xad xadVar4 = this.B;
        if (z7) {
            i6 = xadVar4.e;
            z4 = true;
            f1(wadVar, true, false);
            P0(fVar, fksVar, this.B);
            i5 = this.B.e;
        } else {
            z4 = true;
            i5 = xadVar4.e;
            g1(wadVar, true, false);
            P0(fVar, fksVar, this.B);
            i6 = this.B.e;
        }
        if (G() > 0) {
            if (wadVar.e) {
                X0(W0(i5, fVar, fksVar, z4) + i6, fVar, fksVar, false);
            } else {
                W0(X0(i6, fVar, fksVar, z4) + i5, fVar, fksVar, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void m0(fks fksVar) {
        this.F = null;
        this.G = -1;
        this.H = Level.ALL_INT;
        this.N = -1;
        this.C.b();
        this.K.clear();
    }

    @Override // androidx.recyclerview.widget.e
    public final void n0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.F = (SavedState) parcelable;
            w0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean o() {
        if (!this.r) {
            return k();
        }
        if (!k()) {
            return true;
        }
        int i = this.o;
        View view = this.M;
        return i > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.e
    public final Parcelable o0() {
        if (this.F != null) {
            SavedState savedState = this.F;
            SavedState savedState2 = new SavedState();
            savedState2.b = savedState.b;
            savedState2.c = savedState.c;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (G() <= 0) {
            savedState3.b = -1;
            return savedState3;
        }
        View viewF = F(0);
        savedState3.b = e.O(viewF);
        savedState3.c = this.D.e(viewF) - this.D.j();
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean p() {
        if (!this.r) {
            return !k();
        }
        if (!k()) {
            int i = this.p;
            View view = this.M;
            if (i <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean q(vjs vjsVar) {
        return vjsVar instanceof LayoutParams;
    }

    @Override // defpackage.t6d
    public final void setFlexLines(List list) {
        this.x = list;
    }

    @Override // androidx.recyclerview.widget.e
    public final int u(fks fksVar) {
        return L0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int v(fks fksVar) {
        return M0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int w(fks fksVar) {
        return N0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int x(fks fksVar) {
        return L0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int x0(int i, fks fksVar, f fVar) {
        if (!k() || !this.r) {
            int iY0 = Y0(i, fksVar, fVar);
            this.K.clear();
            return iY0;
        }
        int iZ0 = Z0(i);
        this.C.d += iZ0;
        this.E.o(-iZ0);
        return iZ0;
    }

    @Override // androidx.recyclerview.widget.e
    public final int y(fks fksVar) {
        return M0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final void y0(int i) {
        this.G = i;
        this.H = Level.ALL_INT;
        SavedState savedState = this.F;
        if (savedState != null) {
            savedState.b = -1;
        }
        w0();
    }

    @Override // androidx.recyclerview.widget.e
    public final int z(fks fksVar) {
        return N0(fksVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int z0(int i, fks fksVar, f fVar) {
        if (k() || !(this.r || k())) {
            int iY0 = Y0(i, fksVar, fVar);
            this.K.clear();
            return iY0;
        }
        int iZ0 = Z0(i);
        this.C.d += iZ0;
        this.E.o(-iZ0);
        return iZ0;
    }

    @Override // androidx.recyclerview.widget.e
    public final void Z(RecyclerView recyclerView) {
    }

    @Override // defpackage.t6d
    public final void h(a aVar) {
    }

    public FlexboxLayoutManager(Context context) {
        wad wadVar = new wad(this);
        this.C = wadVar;
        this.G = -1;
        this.H = Level.ALL_INT;
        this.I = Level.ALL_INT;
        this.J = Level.ALL_INT;
        this.K = new SparseArray();
        this.N = -1;
        this.O = new hs8();
        b1(0);
        c1(1);
        if (this.t != 4) {
            r0();
            this.x.clear();
            wadVar.b();
            wadVar.d = 0;
            this.t = (byte) 4;
            w0();
        }
        this.L = context;
    }
}
