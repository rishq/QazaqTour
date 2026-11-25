package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import ch.qos.logback.classic.Level;
import defpackage.fbu;
import defpackage.hs8;
import defpackage.k530;
import defpackage.t6d;
import defpackage.vad;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final t6d a;
    public boolean[] b;
    public int[] c;
    public long[] d;
    public long[] e;

    public b(t6d t6dVar) {
        this.a = t6dVar;
    }

    public static ArrayList e(int i, int i2, List list) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        a aVar = new a();
        aVar.g = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(aVar);
            }
            arrayList.add((a) list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public static int[] r(int i, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            vad vadVar = (vad) it.next();
            int i3 = vadVar.b;
            iArr[i2] = i3;
            sparseIntArray.append(i3, vadVar.c);
            i2++;
        }
        return iArr;
    }

    public final void a(List list, a aVar, int i, int i2) {
        aVar.m = i2;
        this.a.h(aVar);
        aVar.p = i;
        list.add(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01cb  */
    public final void b(hs8 hs8Var, int i, int i2, int i3, int i4, int i5, List list) {
        int iE;
        FlexItem flexItem;
        int i6;
        boolean z;
        int i7 = i;
        t6d t6dVar = this.a;
        boolean zK = t6dVar.k();
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        List arrayList = list == null ? new ArrayList() : list;
        hs8Var.a = arrayList;
        boolean z2 = i5 == -1;
        int paddingStart = zK ? t6dVar.getPaddingStart() : t6dVar.getPaddingTop();
        int paddingEnd = zK ? t6dVar.getPaddingEnd() : t6dVar.getPaddingBottom();
        int paddingTop = zK ? t6dVar.getPaddingTop() : t6dVar.getPaddingStart();
        int paddingBottom = zK ? t6dVar.getPaddingBottom() : t6dVar.getPaddingEnd();
        a aVar = new a();
        int i8 = i4;
        int i9 = 1;
        aVar.o = i8;
        int i10 = paddingStart + paddingEnd;
        aVar.e = i10;
        int flexItemCount = t6dVar.getFlexItemCount();
        boolean z3 = z2;
        int i11 = Integer.MIN_VALUE;
        int iCombineMeasuredStates = 0;
        int i12 = 0;
        int i13 = 0;
        while (i8 < flexItemCount) {
            int i14 = flexItemCount;
            View viewI = t6dVar.i(i8);
            if (viewI != null) {
                if (viewI.getVisibility() == 8) {
                    aVar.i++;
                    aVar.h++;
                    if (i8 == i14 - 1 && aVar.a() != 0) {
                        a(arrayList, aVar, i8, i12);
                    }
                } else {
                    if (viewI instanceof CompoundButton) {
                        CompoundButton compoundButton = (CompoundButton) viewI;
                        FlexItem flexItem2 = (FlexItem) compoundButton.getLayoutParams();
                        int iH = flexItem2.H();
                        int iZ0 = flexItem2.Z0();
                        Drawable buttonDrawable = compoundButton.getButtonDrawable();
                        int minimumWidth = buttonDrawable == null ? 0 : buttonDrawable.getMinimumWidth();
                        int minimumHeight = buttonDrawable == null ? 0 : buttonDrawable.getMinimumHeight();
                        if (iH == -1) {
                            iH = minimumWidth;
                        }
                        flexItem2.E0(iH);
                        if (iZ0 == -1) {
                            iZ0 = minimumHeight;
                        }
                        flexItem2.Q(iZ0);
                    }
                    FlexItem flexItem3 = (FlexItem) viewI.getLayoutParams();
                    if (flexItem3.B() == 4) {
                        aVar.n.add(Integer.valueOf(i8));
                    }
                    int width = zK ? flexItem3.getWidth() : flexItem3.d();
                    if (flexItem3.T() != -1.0f && mode == 1073741824) {
                        width = Math.round(size * flexItem3.T());
                    }
                    if (zK) {
                        iE = t6dVar.c(i7, i10 + flexItem3.H0() + flexItem3.Y0(), width);
                        int iE2 = t6dVar.e(i2, paddingTop + paddingBottom + flexItem3.P() + flexItem3.F0() + i12, flexItem3.d());
                        viewI.measure(iE, iE2);
                        v(i8, iE, iE2, viewI);
                    } else {
                        int iC = t6dVar.c(i2, paddingTop + paddingBottom + flexItem3.H0() + flexItem3.Y0() + i12, flexItem3.getWidth());
                        iE = t6dVar.e(i7, i10 + flexItem3.P() + flexItem3.F0(), width);
                        viewI.measure(iC, iE);
                        v(i8, iC, iE, viewI);
                    }
                    t6dVar.f(viewI, i8);
                    c(viewI, i8);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewI.getMeasuredState());
                    int i15 = aVar.e;
                    int measuredWidth = (zK ? viewI.getMeasuredWidth() : viewI.getMeasuredHeight()) + (zK ? flexItem3.H0() : flexItem3.P()) + (zK ? flexItem3.Y0() : flexItem3.F0());
                    int size2 = arrayList.size();
                    if (t6dVar.getFlexWrap() != 0) {
                        if (flexItem3.c0()) {
                            flexItem = flexItem3;
                        } else {
                            if (mode == 0) {
                                flexItem = flexItem3;
                            } else {
                                flexItem = flexItem3;
                                int maxLine = t6dVar.getMaxLine();
                                if (maxLine == -1 || maxLine > size2 + 1) {
                                    int iJ = t6dVar.j(viewI, i8, i13);
                                    if (iJ > 0) {
                                        measuredWidth += iJ;
                                    }
                                    if (size < i15 + measuredWidth) {
                                    }
                                }
                            }
                            i10 = i10;
                            arrayList = arrayList;
                            aVar.h += i9;
                            i13++;
                            i6 = i11;
                        }
                        if (aVar.a() > 0) {
                            arrayList = arrayList;
                            a(arrayList, aVar, i8 > 0 ? i8 - 1 : 0, i12);
                            i12 += aVar.g;
                        } else {
                            arrayList = arrayList;
                        }
                        if (zK) {
                            if (flexItem.d() == -1) {
                                viewI.measure(iE, t6dVar.e(i2, t6dVar.getPaddingBottom() + t6dVar.getPaddingTop() + flexItem.P() + flexItem.F0() + i12, flexItem.d()));
                                c(viewI, i8);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            viewI.measure(t6dVar.c(i2, t6dVar.getPaddingRight() + t6dVar.getPaddingLeft() + flexItem.H0() + flexItem.Y0() + i12, flexItem.getWidth()), iE);
                            c(viewI, i8);
                        }
                        aVar = new a();
                        aVar.h = i9;
                        i10 = i10;
                        aVar.e = i10;
                        aVar.o = i8;
                        i6 = Integer.MIN_VALUE;
                        i13 = 0;
                    } else {
                        flexItem = flexItem3;
                        i10 = i10;
                        arrayList = arrayList;
                        aVar.h += i9;
                        i13++;
                        i6 = i11;
                    }
                    aVar.q |= flexItem.R() != 0.0f;
                    aVar.r |= flexItem.E() != 0.0f;
                    int[] iArr = this.c;
                    if (iArr != null) {
                        iArr[i8] = arrayList.size();
                    }
                    aVar.e = (zK ? viewI.getMeasuredWidth() : viewI.getMeasuredHeight()) + (zK ? flexItem.H0() : flexItem.P()) + (zK ? flexItem.Y0() : flexItem.F0()) + aVar.e;
                    aVar.j += flexItem.R();
                    aVar.k += flexItem.E();
                    t6dVar.b(viewI, i8, i13, aVar);
                    int iMax = Math.max(i6, t6dVar.g(viewI) + (zK ? viewI.getMeasuredHeight() : viewI.getMeasuredWidth()) + (zK ? flexItem.P() : flexItem.H0()) + (zK ? flexItem.F0() : flexItem.Y0()));
                    aVar.g = Math.max(aVar.g, iMax);
                    if (zK) {
                        int flexWrap = t6dVar.getFlexWrap();
                        int i16 = aVar.l;
                        i11 = iMax;
                        if (flexWrap != 2) {
                            aVar.l = Math.max(i16, viewI.getBaseline() + flexItem.P());
                        } else {
                            aVar.l = Math.max(i16, (viewI.getMeasuredHeight() - viewI.getBaseline()) + flexItem.F0());
                        }
                    } else {
                        i11 = iMax;
                    }
                    if (i8 == i14 - 1 && aVar.a() != 0) {
                        a(arrayList, aVar, i8, i12);
                        i12 += aVar.g;
                    }
                    if (i5 != -1 && arrayList.size() > 0) {
                        i9 = 1;
                        if (((a) arrayList.get(arrayList.size() - 1)).p >= i5 && i8 >= i5 && !z3) {
                            i12 = -aVar.g;
                            z = true;
                        }
                        if (i12 > i3 && z) {
                            break;
                        }
                    } else {
                        i9 = 1;
                    }
                    z = z3;
                    if (i12 > i3) {
                        continue;
                    }
                }
                i8++;
                i7 = i;
                z3 = z;
                flexItemCount = i14;
            } else if (i8 == i14 - 1 && aVar.a() != 0) {
                a(arrayList, aVar, i8, i12);
            }
            z = z3;
            i8++;
            i7 = i;
            z3 = z;
            flexItemCount = i14;
        }
        hs8Var.b = iCombineMeasuredStates;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public final void c(View view, int i) {
        boolean z;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth >= flexItem.H()) {
            if (measuredWidth > flexItem.i0()) {
                measuredWidth = flexItem.i0();
            } else {
                z = false;
            }
            if (measuredHeight < flexItem.Z0()) {
                measuredHeight = flexItem.Z0();
            } else if (measuredHeight > flexItem.c1()) {
                measuredHeight = flexItem.c1();
            } else {
                z2 = z;
            }
            if (z2) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, Pow2.MAX_POW2);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, Pow2.MAX_POW2);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                v(i, iMakeMeasureSpec, iMakeMeasureSpec2, view);
                this.a.f(view, i);
            }
        }
        measuredWidth = flexItem.H();
        z = true;
        if (measuredHeight < flexItem.Z0()) {
            measuredHeight = flexItem.Z0();
        } else if (measuredHeight > flexItem.c1()) {
            measuredHeight = flexItem.c1();
        } else {
            z2 = z;
        }
        if (z2) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, Pow2.MAX_POW2);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, Pow2.MAX_POW2);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            v(i, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
            this.a.f(view, i);
        }
    }

    public final void d(int i, List list) {
        int i2 = this.c[i];
        if (i2 == -1) {
            i2 = 0;
        }
        if (list.size() > i2) {
            list.subList(i2, list.size()).clear();
        }
        int[] iArr = this.c;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.d;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    public final ArrayList f(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            FlexItem flexItem = (FlexItem) this.a.d(i2).getLayoutParams();
            vad vadVar = new vad();
            vadVar.c = flexItem.getOrder();
            vadVar.b = i2;
            arrayList.add(vadVar);
        }
        return arrayList;
    }

    public final void g(int i, int i2, int i3) {
        int mode;
        int size;
        int iRound;
        t6d t6dVar = this.a;
        int flexDirection = t6dVar.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        } else if (flexDirection != 2 && flexDirection != 3) {
            k530.l(fbu.f(flexDirection, "Invalid flex direction: "));
            return;
        } else {
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        }
        List<a> flexLinesInternal = t6dVar.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = t6dVar.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                ((a) flexLinesInternal.get(0)).g = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = t6dVar.getAlignContent();
                if (alignContent == 1) {
                    a aVar = new a();
                    aVar.g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, aVar);
                    return;
                }
                if (alignContent == 2) {
                    t6dVar.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f = 0.0f;
                    while (i4 < size4) {
                        arrayList.add((a) flexLinesInternal.get(i4));
                        if (i4 != flexLinesInternal.size() - 1) {
                            a aVar2 = new a();
                            if (i4 == flexLinesInternal.size() - 2) {
                                int iRound2 = Math.round(f + size3);
                                aVar2.g = iRound2;
                                iRound = iRound2;
                                f = 0.0f;
                            } else {
                                iRound = Math.round(size3);
                                aVar2.g = iRound;
                            }
                            float f2 = (size3 - iRound) + f;
                            if (f2 > 1.0f) {
                                aVar2.g = iRound + 1;
                                f2 -= 1.0f;
                            } else if (f2 < -1.0f) {
                                aVar2.g = iRound - 1;
                                f2 += 1.0f;
                            }
                            f = f2;
                            arrayList.add(aVar2);
                        }
                        i4++;
                    }
                    t6dVar.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        t6dVar.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    a aVar3 = new a();
                    aVar3.g = size5;
                    for (a aVar4 : flexLinesInternal) {
                        arrayList2.add(aVar3);
                        arrayList2.add(aVar4);
                        arrayList2.add(aVar3);
                    }
                    t6dVar.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f3 = 0.0f;
                    while (i4 < size7) {
                        a aVar5 = (a) flexLinesInternal.get(i4);
                        float f4 = aVar5.g + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f4 += f3;
                            f3 = 0.0f;
                        }
                        int iRound3 = Math.round(f4);
                        float f5 = (f4 - iRound3) + f3;
                        if (f5 > 1.0f) {
                            iRound3++;
                            f5 -= 1.0f;
                        } else if (f5 < -1.0f) {
                            iRound3--;
                            f5 += 1.0f;
                        }
                        f3 = f5;
                        aVar5.g = iRound3;
                        i4++;
                    }
                }
            }
        }
    }

    public final void h(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        b bVar;
        int i4;
        int i5;
        t6d t6dVar = this.a;
        int flexItemCount = t6dVar.getFlexItemCount();
        boolean[] zArr = this.b;
        if (zArr == null) {
            this.b = new boolean[Math.max(flexItemCount, 10)];
        } else if (zArr.length < flexItemCount) {
            this.b = new boolean[Math.max(zArr.length * 2, flexItemCount)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i3 >= t6dVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = t6dVar.getFlexDirection();
        int flexDirection2 = t6dVar.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = t6dVar.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = t6dVar.getPaddingLeft();
            paddingRight = t6dVar.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                k530.l(fbu.f(flexDirection, "Invalid flex direction: "));
                return;
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = t6dVar.getLargestMainSize();
            }
            paddingLeft = t6dVar.getPaddingTop();
            paddingRight = t6dVar.getPaddingBottom();
        }
        int i6 = paddingRight + paddingLeft;
        int i7 = size;
        int[] iArr = this.c;
        int i8 = iArr != null ? iArr[i3] : 0;
        List flexLinesInternal = t6dVar.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i8 < size2) {
            a aVar = (a) flexLinesInternal.get(i8);
            int i9 = aVar.e;
            if (i9 >= i7 || !aVar.q) {
                bVar = this;
                i4 = i;
                i5 = i2;
                if (i9 > i7 && aVar.r) {
                    bVar.q(i4, i5, aVar, i7, i6, false);
                }
            } else {
                bVar = this;
                i4 = i;
                i5 = i2;
                bVar.l(i4, i5, aVar, i7, i6, false);
            }
            i8++;
            this = bVar;
            i = i4;
            i2 = i5;
        }
    }

    public final void i(int i) {
        int[] iArr = this.c;
        if (iArr == null) {
            this.c = new int[Math.max(i, 10)];
        } else if (iArr.length < i) {
            this.c = Arrays.copyOf(this.c, Math.max(iArr.length * 2, i));
        }
    }

    public final void j(int i) {
        long[] jArr = this.d;
        if (jArr == null) {
            this.d = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.d = Arrays.copyOf(this.d, Math.max(jArr.length * 2, i));
        }
    }

    public final void k(int i) {
        long[] jArr = this.e;
        if (jArr == null) {
            this.e = new long[Math.max(i, 10)];
        } else if (jArr.length < i) {
            this.e = Arrays.copyOf(this.e, Math.max(jArr.length * 2, i));
        }
    }

    public final void l(int i, int i2, a aVar, int i3, int i4, boolean z) {
        int i5;
        float f;
        float f2;
        boolean z2;
        int i6;
        int iMax;
        double d;
        boolean z3;
        double d2;
        float f3 = aVar.j;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 < (i5 = aVar.e)) {
            return;
        }
        float f5 = (i3 - i5) / f3;
        aVar.e = i4 + aVar.f;
        if (!z) {
            aVar.g = Level.ALL_INT;
        }
        int i7 = 0;
        boolean z4 = false;
        int i8 = 0;
        float f6 = 0.0f;
        while (i7 < aVar.h) {
            int i9 = aVar.o + i7;
            t6d t6dVar = this.a;
            View viewI = t6dVar.i(i9);
            if (viewI == null || viewI.getVisibility() == 8) {
                f = f4;
                i5 = i5;
                f2 = f5;
                z2 = z4;
                i6 = i7;
            } else {
                FlexItem flexItem = (FlexItem) viewI.getLayoutParams();
                int flexDirection = t6dVar.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    i5 = i5;
                    float f7 = f5;
                    z2 = z4;
                    int measuredWidth = viewI.getMeasuredWidth();
                    long[] jArr = this.e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i9];
                    }
                    int measuredHeight = viewI.getMeasuredHeight();
                    long[] jArr2 = this.e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i9] >> 32);
                    }
                    if (this.b[i9] || flexItem.R() <= f) {
                        i6 = i7;
                        f2 = f7;
                    } else {
                        float fR = (flexItem.R() * f7) + measuredWidth;
                        if (i7 == aVar.h - 1) {
                            fR += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fR);
                        if (iRound > flexItem.i0()) {
                            iRound = flexItem.i0();
                            this.b[i9] = true;
                            aVar.j -= flexItem.R();
                            z2 = true;
                            i6 = i7;
                            f2 = f7;
                        } else {
                            float f8 = (fR - iRound) + f6;
                            i6 = i7;
                            f2 = f7;
                            double d3 = f8;
                            if (d3 > 1.0d) {
                                iRound++;
                                d = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                iRound--;
                                d = d3 + 1.0d;
                            } else {
                                f6 = f8;
                            }
                            f6 = (float) d;
                        }
                        int iM = m(i2, flexItem, aVar.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, Pow2.MAX_POW2);
                        viewI.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = viewI.getMeasuredWidth();
                        int measuredHeight2 = viewI.getMeasuredHeight();
                        v(i9, iMakeMeasureSpec, iM, viewI);
                        t6dVar.f(viewI, i9);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i8, t6dVar.g(viewI) + measuredHeight + flexItem.P() + flexItem.F0());
                    aVar.e = measuredWidth + flexItem.H0() + flexItem.Y0() + aVar.e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewI.getMeasuredHeight();
                    long[] jArr3 = this.e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i9] >> 32);
                    }
                    int measuredWidth3 = viewI.getMeasuredWidth();
                    long[] jArr4 = this.e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i9];
                    }
                    if (this.b[i9] || flexItem.R() <= f) {
                        i5 = i5;
                        z3 = z4;
                    } else {
                        float fR2 = (flexItem.R() * f5) + measuredHeight3;
                        if (i7 == aVar.h - 1) {
                            fR2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fR2);
                        if (iRound2 > flexItem.c1()) {
                            iRound2 = flexItem.c1();
                            this.b[i9] = true;
                            aVar.j -= flexItem.R();
                            z3 = true;
                        } else {
                            float f9 = (fR2 - iRound2) + f6;
                            double d4 = f9;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d2 = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    iRound2--;
                                    d2 = d4 + 1.0d;
                                } else {
                                    f6 = f9;
                                }
                                z3 = z4;
                            }
                            f6 = (float) d2;
                            z3 = z4;
                        }
                        int iN = n(i, flexItem, aVar.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, Pow2.MAX_POW2);
                        viewI.measure(iN, iMakeMeasureSpec2);
                        int measuredWidth4 = viewI.getMeasuredWidth();
                        int measuredHeight4 = viewI.getMeasuredHeight();
                        v(i9, iN, iMakeMeasureSpec2, viewI);
                        t6dVar.f(viewI, i9);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i8, t6dVar.g(viewI) + measuredWidth3 + flexItem.H0() + flexItem.Y0());
                    aVar.e = measuredHeight3 + flexItem.P() + flexItem.F0() + aVar.e;
                    f2 = f5;
                    z2 = z3;
                    i6 = i7;
                }
                aVar.g = Math.max(aVar.g, iMax);
                i8 = iMax;
            }
            i7 = i6 + 1;
            f5 = f2;
            f4 = f;
            i5 = i5;
            z4 = z2;
        }
        int i10 = i5;
        if (!z4 || i10 == aVar.e) {
            return;
        }
        l(i, i2, aVar, i3, i4, true);
    }

    public final int m(int i, FlexItem flexItem, int i2) {
        t6d t6dVar = this.a;
        int iE = t6dVar.e(i, t6dVar.getPaddingBottom() + t6dVar.getPaddingTop() + flexItem.P() + flexItem.F0() + i2, flexItem.d());
        int size = View.MeasureSpec.getSize(iE);
        if (size > flexItem.c1()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.c1(), View.MeasureSpec.getMode(iE));
        }
        return size < flexItem.Z0() ? View.MeasureSpec.makeMeasureSpec(flexItem.Z0(), View.MeasureSpec.getMode(iE)) : iE;
    }

    public final int n(int i, FlexItem flexItem, int i2) {
        t6d t6dVar = this.a;
        int iC = t6dVar.c(i, t6dVar.getPaddingRight() + t6dVar.getPaddingLeft() + flexItem.H0() + flexItem.Y0() + i2, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(iC);
        if (size > flexItem.i0()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.i0(), View.MeasureSpec.getMode(iC));
        }
        return size < flexItem.H() ? View.MeasureSpec.makeMeasureSpec(flexItem.H(), View.MeasureSpec.getMode(iC)) : iC;
    }

    public final void o(View view, a aVar, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        t6d t6dVar = this.a;
        int alignItems = t6dVar.getAlignItems();
        if (flexItem.B() != -1) {
            alignItems = flexItem.B();
        }
        int i5 = aVar.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (t6dVar.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - flexItem.F0(), i3, i6 - flexItem.F0());
                    return;
                } else {
                    view.layout(i, view.getMeasuredHeight() + (i2 - i5) + flexItem.P(), i3, view.getMeasuredHeight() + (i4 - i5) + flexItem.P());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + flexItem.P()) - flexItem.F0()) / 2;
                if (t6dVar.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                int flexWrap = t6dVar.getFlexWrap();
                int i9 = aVar.l;
                if (flexWrap != 2) {
                    int iMax = Math.max(i9 - view.getBaseline(), flexItem.P());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (i9 - view.getMeasuredHeight()), flexItem.F0());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (t6dVar.getFlexWrap() != 2) {
            view.layout(i, i2 + flexItem.P(), i3, i4 + flexItem.P());
        } else {
            view.layout(i, i2 - flexItem.F0(), i3, i4 - flexItem.F0());
        }
    }

    public final void p(View view, a aVar, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.a.getAlignItems();
        if (flexItem.B() != -1) {
            alignItems = flexItem.B();
        }
        int i5 = aVar.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - flexItem.Y0(), i2, ((i3 + i5) - view.getMeasuredWidth()) - flexItem.Y0(), i4);
                    return;
                }
                view.layout(view.getMeasuredWidth() + (i - i5) + flexItem.H0(), i2, view.getMeasuredWidth() + (i3 - i5) + flexItem.H0(), i4);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int marginStart = ((marginLayoutParams.getMarginStart() + (i5 - view.getMeasuredWidth())) - marginLayoutParams.getMarginEnd()) / 2;
                if (z) {
                    view.layout(i - marginStart, i2, i3 - marginStart, i4);
                    return;
                } else {
                    view.layout(i + marginStart, i2, i3 + marginStart, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z) {
            view.layout(i - flexItem.Y0(), i2, i3 - flexItem.Y0(), i4);
        } else {
            view.layout(i + flexItem.H0(), i2, i3 + flexItem.H0(), i4);
        }
    }

    public final void q(int i, int i2, a aVar, int i3, int i4, boolean z) {
        float f;
        int iMax;
        int iH;
        int iZ0;
        int i5 = aVar.e;
        float f2 = aVar.k;
        float f3 = 0.0f;
        if (f2 <= 0.0f || i3 > i5) {
            return;
        }
        float f4 = (i5 - i3) / f2;
        aVar.e = i4 + aVar.f;
        if (!z) {
            aVar.g = Level.ALL_INT;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f5 = 0.0f;
        while (i6 < aVar.h) {
            int i8 = aVar.o + i6;
            t6d t6dVar = this.a;
            View viewI = t6dVar.i(i8);
            if (viewI == null || viewI.getVisibility() == 8) {
                f = f3;
                f4 = f4;
            } else {
                FlexItem flexItem = (FlexItem) viewI.getLayoutParams();
                int flexDirection = t6dVar.getFlexDirection();
                f = f3;
                if (flexDirection == 0 || flexDirection == 1) {
                    f4 = f4;
                    int measuredWidth = viewI.getMeasuredWidth();
                    long[] jArr = this.e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i8];
                    }
                    int measuredHeight = viewI.getMeasuredHeight();
                    long[] jArr2 = this.e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i8] >> 32);
                    }
                    if (!this.b[i8] && flexItem.E() > f) {
                        float fE = measuredWidth - (f4 * flexItem.E());
                        if (i6 == aVar.h - 1) {
                            fE += f5;
                            f5 = f;
                        }
                        int iRound = Math.round(fE);
                        if (iRound < flexItem.H()) {
                            iH = flexItem.H();
                            this.b[i8] = true;
                            aVar.k -= flexItem.E();
                            z2 = true;
                        } else {
                            float f6 = (fE - iRound) + f5;
                            double d = f6;
                            if (d > 1.0d) {
                                iH = iRound + 1;
                                f6 -= 1.0f;
                            } else if (d < -1.0d) {
                                iH = iRound - 1;
                                f6 += 1.0f;
                            } else {
                                iH = iRound;
                            }
                            f5 = f6;
                        }
                        int iM = m(i2, flexItem, aVar.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iH, Pow2.MAX_POW2);
                        viewI.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = viewI.getMeasuredWidth();
                        int measuredHeight2 = viewI.getMeasuredHeight();
                        v(i8, iMakeMeasureSpec, iM, viewI);
                        t6dVar.f(viewI, i8);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i7, t6dVar.g(viewI) + measuredHeight + flexItem.P() + flexItem.F0());
                    aVar.e = measuredWidth + flexItem.H0() + flexItem.Y0() + aVar.e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewI.getMeasuredHeight();
                    long[] jArr3 = this.e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i8] >> 32);
                    }
                    int measuredWidth3 = viewI.getMeasuredWidth();
                    long[] jArr4 = this.e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i8];
                    }
                    if (this.b[i8] || flexItem.E() <= f) {
                        f4 = f4;
                    } else {
                        float fE2 = measuredHeight3 - (flexItem.E() * f4);
                        if (i6 == aVar.h - 1) {
                            fE2 += f5;
                            f5 = f;
                        }
                        int iRound2 = Math.round(fE2);
                        if (iRound2 < flexItem.Z0()) {
                            iZ0 = flexItem.Z0();
                            this.b[i8] = true;
                            aVar.k -= flexItem.E();
                            z2 = true;
                        } else {
                            float f7 = (fE2 - iRound2) + f5;
                            double d2 = f7;
                            if (d2 > 1.0d) {
                                iZ0 = iRound2 + 1;
                                f7 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iZ0 = iRound2 - 1;
                                f7 += 1.0f;
                            } else {
                                iZ0 = iRound2;
                            }
                            f5 = f7;
                        }
                        int iN = n(i, flexItem, aVar.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iZ0, Pow2.MAX_POW2);
                        viewI.measure(iN, iMakeMeasureSpec2);
                        int measuredWidth4 = viewI.getMeasuredWidth();
                        int measuredHeight4 = viewI.getMeasuredHeight();
                        v(i8, iN, iMakeMeasureSpec2, viewI);
                        t6dVar.f(viewI, i8);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i7, t6dVar.g(viewI) + measuredWidth3 + flexItem.H0() + flexItem.Y0());
                    aVar.e = measuredHeight3 + flexItem.P() + flexItem.F0() + aVar.e;
                }
                aVar.g = Math.max(aVar.g, iMax);
                i7 = iMax;
            }
            i6++;
            f3 = f;
            f4 = f4;
        }
        if (!z2 || i5 == aVar.e) {
            return;
        }
        q(i, i2, aVar, i3, i4, true);
    }

    public final void s(View view, int i, int i2) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iH0 = (i - flexItem.H0()) - flexItem.Y0();
        t6d t6dVar = this.a;
        int iMin = Math.min(Math.max(iH0 - t6dVar.g(view), flexItem.H()), flexItem.i0());
        long[] jArr = this.e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i2] >> 32) : view.getMeasuredHeight(), Pow2.MAX_POW2);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, Pow2.MAX_POW2);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        v(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        t6dVar.f(view, i2);
    }

    public final void t(View view, int i, int i2) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iP = (i - flexItem.P()) - flexItem.F0();
        t6d t6dVar = this.a;
        int iMin = Math.min(Math.max(iP - t6dVar.g(view), flexItem.Z0()), flexItem.c1());
        long[] jArr = this.e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i2] : view.getMeasuredWidth(), Pow2.MAX_POW2);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, Pow2.MAX_POW2);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        v(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        t6dVar.f(view, i2);
    }

    public final void u(int i) {
        View viewI;
        t6d t6dVar = this.a;
        if (i >= t6dVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = t6dVar.getFlexDirection();
        if (t6dVar.getAlignItems() != 4) {
            for (a aVar : t6dVar.getFlexLinesInternal()) {
                for (Integer num : aVar.n) {
                    View viewI2 = t6dVar.i(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        t(viewI2, aVar.g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            k530.l(fbu.f(flexDirection, "Invalid flex direction: "));
                            return;
                        }
                        s(viewI2, aVar.g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.c;
        List flexLinesInternal = t6dVar.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
            a aVar2 = (a) flexLinesInternal.get(i2);
            int i3 = aVar2.h;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = aVar2.o + i4;
                if (i4 < t6dVar.getFlexItemCount() && (viewI = t6dVar.i(i5)) != null && viewI.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewI.getLayoutParams();
                    if (flexItem.B() == -1 || flexItem.B() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            t(viewI, aVar2.g, i5);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                k530.l(fbu.f(flexDirection, "Invalid flex direction: "));
                                return;
                            }
                            s(viewI, aVar2.g, i5);
                        }
                    }
                }
            }
        }
    }

    public final void v(int i, int i2, int i3, View view) {
        long[] jArr = this.d;
        if (jArr != null) {
            jArr[i] = (((long) i2) & 4294967295L) | (((long) i3) << 32);
        }
        long[] jArr2 = this.e;
        if (jArr2 != null) {
            jArr2[i] = (((long) view.getMeasuredHeight()) << 32) | (((long) view.getMeasuredWidth()) & 4294967295L);
        }
    }
}
