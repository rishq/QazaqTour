package defpackage;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.h;
import com.alltrails.alltrails.R;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f4h extends sjs implements wjs {
    public Rect A;
    public long B;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public final c4h m;
    public int o;
    public int q;
    public RecyclerView r;
    public VelocityTracker t;
    public ArrayList u;
    public ArrayList v;
    public mke x;
    public d4h y;
    public final ArrayList a = new ArrayList();
    public final float[] b = new float[2];
    public h c = null;
    public int l = -1;
    public byte n = 0;
    public final ArrayList p = new ArrayList();
    public final vd s = new vd(this, HttpConstants.CR);
    public View w = null;
    public final z3h z = new z3h(this);

    public f4h(c4h c4hVar) {
        this.m = c4hVar;
    }

    public static boolean l(View view, float f, float f2, float f3, float f4) {
        return f >= f3 && f <= f3 + ((float) view.getWidth()) && f2 >= f4 && f2 <= f4 + ((float) view.getHeight());
    }

    @Override // defpackage.wjs
    public final void a(View view) {
        if (view == this.w) {
            this.w = null;
        }
        h hVarM = this.r.M(view);
        if (hVarM == null) {
            return;
        }
        h hVar = this.c;
        if (hVar != null && hVarM == hVar) {
            n(null, 0);
            return;
        }
        i(hVarM, false);
        if (this.a.remove(hVarM.itemView)) {
            this.m.clearView(this.r, hVarM);
        }
    }

    public final void e(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        z3h z3hVar = this.z;
        if (recyclerView2 != null) {
            recyclerView2.g0(this);
            RecyclerView recyclerView3 = this.r;
            recyclerView3.r.remove(z3hVar);
            if (recyclerView3.s == z3hVar) {
                recyclerView3.s = null;
            }
            ArrayList arrayList = this.r.D;
            if (arrayList != null) {
                arrayList.remove(this);
            }
            ArrayList arrayList2 = this.p;
            int size = arrayList2.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                a4h a4hVar = (a4h) arrayList2.get(0);
                a4hVar.g.cancel();
                this.m.clearView(this.r, a4hVar.e);
            }
            arrayList2.clear();
            this.w = null;
            VelocityTracker velocityTracker = this.t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.t = null;
            }
            d4h d4hVar = this.y;
            if (d4hVar != null) {
                d4hVar.b = false;
                this.y = null;
            }
            if (this.x != null) {
                this.x = null;
            }
        }
        this.r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
            this.g = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
            this.q = ViewConfiguration.get(this.r.getContext()).getScaledTouchSlop();
            this.r.i(this);
            this.r.r.add(z3hVar);
            RecyclerView recyclerView4 = this.r;
            ArrayList arrayList3 = recyclerView4.D;
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                recyclerView4.D = arrayList3;
            }
            arrayList3.add(this);
            this.y = new d4h(this);
            this.x = new mke(this.r.getContext(), this.y);
        }
    }

    public final int f(h hVar, int i) {
        if ((i & 12) == 0) {
            return 0;
        }
        int i2 = this.h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.t;
        c4h c4hVar = this.m;
        if (velocityTracker != null && this.l > -1) {
            velocityTracker.computeCurrentVelocity(1000, c4hVar.getSwipeVelocityThreshold(this.g));
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            int i3 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i3 & i) != 0 && i2 == i3 && fAbs >= c4hVar.getSwipeEscapeVelocity(this.f) && fAbs > Math.abs(yVelocity)) {
                return i3;
            }
        }
        float swipeThreshold = c4hVar.getSwipeThreshold(hVar) * this.r.getWidth();
        if ((i & i2) == 0 || Math.abs(this.h) <= swipeThreshold) {
            return 0;
        }
        return i2;
    }

    public final void g(int i, int i2, MotionEvent motionEvent) {
        int absoluteMovementFlags;
        View viewJ;
        if (this.c == null && i == 2 && this.n != 2) {
            c4h c4hVar = this.m;
            if (c4hVar.isItemViewSwipeEnabled() && this.r.getScrollState() != 1) {
                e layoutManager = this.r.getLayoutManager();
                int i3 = this.l;
                h hVarM = null;
                if (i3 != -1) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i3);
                    float x = motionEvent.getX(iFindPointerIndex) - this.d;
                    float y = motionEvent.getY(iFindPointerIndex) - this.e;
                    float fAbs = Math.abs(x);
                    float fAbs2 = Math.abs(y);
                    float f = this.q;
                    if ((fAbs >= f || fAbs2 >= f) && ((fAbs <= fAbs2 || !layoutManager.o()) && ((fAbs2 <= fAbs || !layoutManager.p()) && (viewJ = j(motionEvent)) != null))) {
                        hVarM = this.r.M(viewJ);
                    }
                }
                if (hVarM == null || (absoluteMovementFlags = (c4hVar.getAbsoluteMovementFlags(this.r, hVarM) & 65280) >> 8) == 0) {
                    return;
                }
                float x2 = motionEvent.getX(i2);
                float y2 = motionEvent.getY(i2);
                float f2 = x2 - this.d;
                float f3 = y2 - this.e;
                float fAbs3 = Math.abs(f2);
                float fAbs4 = Math.abs(f3);
                float f4 = this.q;
                if (fAbs3 >= f4 || fAbs4 >= f4) {
                    if (fAbs3 > fAbs4) {
                        if (f2 < 0.0f && (absoluteMovementFlags & 4) == 0) {
                            return;
                        }
                        if (f2 > 0.0f && (absoluteMovementFlags & 8) == 0) {
                            return;
                        }
                    } else {
                        if (f3 < 0.0f && (absoluteMovementFlags & 1) == 0) {
                            return;
                        }
                        if (f3 > 0.0f && (absoluteMovementFlags & 2) == 0) {
                            return;
                        }
                    }
                    this.i = 0.0f;
                    this.h = 0.0f;
                    this.l = motionEvent.getPointerId(0);
                    n(hVarM, 1);
                }
            }
        }
    }

    @Override // defpackage.sjs
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, fks fksVar) {
        rect.setEmpty();
    }

    public final int h(h hVar, int i) {
        if ((i & 3) == 0) {
            return 0;
        }
        int i2 = this.i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.t;
        c4h c4hVar = this.m;
        if (velocityTracker != null && this.l > -1) {
            velocityTracker.computeCurrentVelocity(1000, c4hVar.getSwipeVelocityThreshold(this.g));
            float xVelocity = this.t.getXVelocity(this.l);
            float yVelocity = this.t.getYVelocity(this.l);
            int i3 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i3 & i) != 0 && i3 == i2 && fAbs >= c4hVar.getSwipeEscapeVelocity(this.f) && fAbs > Math.abs(xVelocity)) {
                return i3;
            }
        }
        float swipeThreshold = c4hVar.getSwipeThreshold(hVar) * this.r.getHeight();
        if ((i & i2) == 0 || Math.abs(this.i) <= swipeThreshold) {
            return 0;
        }
        return i2;
    }

    public final void i(h hVar, boolean z) {
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a4h a4hVar = (a4h) arrayList.get(size);
            if (a4hVar.e == hVar) {
                a4hVar.k |= z;
                if (!a4hVar.l) {
                    a4hVar.g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View j(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        h hVar = this.c;
        if (hVar != null) {
            View view = hVar.itemView;
            if (l(view, x, y, this.j + this.h, this.k + this.i)) {
                return view;
            }
        }
        ArrayList arrayList = this.p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a4h a4hVar = (a4h) arrayList.get(size);
            View view2 = a4hVar.e.itemView;
            if (l(view2, x, y, a4hVar.i, a4hVar.j)) {
                return view2;
            }
        }
        RecyclerView recyclerView = this.r;
        for (int iE = recyclerView.g.e() - 1; iE >= 0; iE--) {
            View viewD = recyclerView.g.d(iE);
            float translationX = viewD.getTranslationX();
            float translationY = viewD.getTranslationY();
            if (x >= viewD.getLeft() + translationX && x <= viewD.getRight() + translationX && y >= viewD.getTop() + translationY && y <= viewD.getBottom() + translationY) {
                return viewD;
            }
        }
        return null;
    }

    public final void k(float[] fArr) {
        if ((this.o & 12) != 0) {
            fArr[0] = (this.j + this.h) - this.c.itemView.getLeft();
        } else {
            fArr[0] = this.c.itemView.getTranslationX();
        }
        if ((this.o & 3) != 0) {
            fArr[1] = (this.k + this.i) - this.c.itemView.getTop();
        } else {
            fArr[1] = this.c.itemView.getTranslationY();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(h hVar) {
        int i;
        if (this.r.isLayoutRequested()) {
            return;
        }
        char c = 2;
        if (this.n != 2) {
            return;
        }
        c4h c4hVar = this.m;
        float moveThreshold = c4hVar.getMoveThreshold(hVar);
        int i2 = (int) (this.j + this.h);
        int i3 = (int) (this.k + this.i);
        if (Math.abs(i3 - hVar.itemView.getTop()) >= hVar.itemView.getHeight() * moveThreshold || Math.abs(i2 - hVar.itemView.getLeft()) >= hVar.itemView.getWidth() * moveThreshold) {
            ArrayList arrayList = this.u;
            if (arrayList == null) {
                this.u = new ArrayList();
                this.v = new ArrayList();
            } else {
                arrayList.clear();
                this.v.clear();
            }
            int boundingBoxMargin = c4hVar.getBoundingBoxMargin();
            int iRound = Math.round(this.j + this.h) - boundingBoxMargin;
            int iRound2 = Math.round(this.k + this.i) - boundingBoxMargin;
            int i4 = boundingBoxMargin * 2;
            int width = hVar.itemView.getWidth() + iRound + i4;
            int height = hVar.itemView.getHeight() + iRound2 + i4;
            int i5 = (iRound + width) / 2;
            int i6 = (iRound2 + height) / 2;
            e layoutManager = this.r.getLayoutManager();
            int iG = layoutManager.G();
            int i7 = 0;
            while (i7 < iG) {
                char c2 = c;
                View viewF = layoutManager.F(i7);
                if (viewF != hVar.itemView && viewF.getBottom() >= iRound2 && viewF.getTop() <= height && viewF.getRight() >= iRound && viewF.getLeft() <= width) {
                    h hVarM = this.r.M(viewF);
                    i = i5;
                    if (c4hVar.canDropOver(this.r, this.c, hVarM)) {
                        int iAbs = Math.abs(i - ((viewF.getRight() + viewF.getLeft()) / 2));
                        int iAbs2 = Math.abs(i6 - ((viewF.getBottom() + viewF.getTop()) / 2));
                        int i8 = (iAbs2 * iAbs2) + (iAbs * iAbs);
                        int size = this.u.size();
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < size) {
                            int i11 = size;
                            if (i8 <= ((Integer) this.v.get(i9)).intValue()) {
                                break;
                            }
                            i10++;
                            i9++;
                            size = i11;
                        }
                        this.u.add(i10, hVarM);
                        this.v.add(i10, Integer.valueOf(i8));
                    }
                    i7++;
                    c = c2;
                    iRound = iRound;
                    i5 = i;
                    iRound2 = iRound2;
                } else {
                    i = i5;
                }
                i7++;
                c = c2;
                iRound = iRound;
                i5 = i;
                iRound2 = iRound2;
            }
            ArrayList arrayList2 = this.u;
            if (arrayList2.size() == 0) {
                return;
            }
            h hVarChooseDropTarget = c4hVar.chooseDropTarget(hVar, arrayList2, i2, i3);
            if (hVarChooseDropTarget == null) {
                this.u.clear();
                this.v.clear();
                return;
            }
            int absoluteAdapterPosition = hVarChooseDropTarget.getAbsoluteAdapterPosition();
            int absoluteAdapterPosition2 = hVar.getAbsoluteAdapterPosition();
            if (c4hVar.onMove(this.r, hVar, hVarChooseDropTarget)) {
                c4hVar.onMoved(this.r, hVar, absoluteAdapterPosition2, hVarChooseDropTarget, absoluteAdapterPosition, i2, i3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [c4h] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [c4h] */
    /* JADX WARN: Type inference failed for: r13v3, types: [c4h] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [c4h] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r21v0, types: [f4h] */
    /* JADX WARN: Type inference failed for: r23v0, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.recyclerview.widget.h] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void n(h hVar, int i) {
        ?? r13;
        ?? r14;
        boolean z;
        ?? r15;
        h hVar2;
        ?? r16;
        int iH;
        char c;
        float fSignum;
        if (hVar == this.c && i == this.n) {
            return;
        }
        this.B = Long.MIN_VALUE;
        byte b = this.n;
        i(hVar, true);
        this.n = i;
        if (i == 2) {
            if (hVar == null) {
                k530.l("Must pass a ViewHolder when dragging");
                return;
            }
            this.w = hVar.itemView;
        }
        int i2 = (1 << ((i * 8) + 8)) - 1;
        ?? r2 = this.c;
        ?? r0 = this.m;
        if (r2 != 0) {
            if (r2.itemView.getParent() != null) {
                if (b == 2 || this.n == 2) {
                    iH = 0;
                } else {
                    int movementFlags = r0.getMovementFlags(this.r, r2);
                    RecyclerView recyclerView = this.r;
                    WeakHashMap weakHashMap = tj20.a;
                    int iConvertToAbsoluteDirection = (r0.convertToAbsoluteDirection(movementFlags, recyclerView.getLayoutDirection()) & 65280) >> 8;
                    if (iConvertToAbsoluteDirection == 0) {
                        iH = 0;
                    } else {
                        int i3 = (movementFlags & 65280) >> 8;
                        if (Math.abs(this.h) > Math.abs(this.i)) {
                            iH = f(r2, iConvertToAbsoluteDirection);
                            if (iH <= 0) {
                                iH = h(r2, iConvertToAbsoluteDirection);
                                if (iH <= 0) {
                                    iH = 0;
                                }
                            } else if ((i3 & iH) == 0) {
                                iH = c4h.convertToRelativeDirection(iH, this.r.getLayoutDirection());
                            }
                        } else {
                            iH = h(r2, iConvertToAbsoluteDirection);
                            if (iH <= 0) {
                                iH = f(r2, iConvertToAbsoluteDirection);
                                if (iH <= 0) {
                                    iH = 0;
                                } else if ((i3 & iH) == 0) {
                                    iH = c4h.convertToRelativeDirection(iH, this.r.getLayoutDirection());
                                }
                            }
                        }
                    }
                }
                VelocityTracker velocityTracker = this.t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.t = null;
                }
                int i4 = 4;
                float fSignum2 = 0.0f;
                if (iH == 1 || iH == 2) {
                    c = 0;
                    fSignum = Math.signum(this.i) * this.r.getHeight();
                } else if (iH == 4 || iH == 8 || iH == 16 || iH == 32) {
                    c = 0;
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.h) * this.r.getWidth();
                } else {
                    fSignum = 0.0f;
                    c = 0;
                }
                if (b == 2) {
                    i4 = 8;
                } else if (iH > 0) {
                    i4 = 2;
                }
                float[] fArr = this.b;
                k(fArr);
                float f = fSignum2;
                float f2 = fSignum;
                float f3 = fArr[c];
                float f4 = fArr[1];
                ?? r17 = c;
                ?? r18 = r0;
                a4h a4hVar = new a4h(this, r2, b, f3, f4, f, f2, iH, r2);
                long animationDuration = r18.getAnimationDuration(this.r, i4, f - f3, f2 - f4);
                ValueAnimator valueAnimator = a4hVar.g;
                valueAnimator.setDuration(animationDuration);
                this.p.add(a4hVar);
                r2.setIsRecyclable(r17);
                valueAnimator.start();
                hVar2 = null;
                z = true;
                r16 = r18;
                r15 = r17;
            } else {
                ?? r19 = r0;
                r15 = 0;
                if (r2.itemView == this.w) {
                    hVar2 = null;
                    this.w = null;
                } else {
                    hVar2 = null;
                }
                r19.clearView(this.r, r2);
                z = false;
                r16 = r19;
            }
            this.c = hVar2;
            r13 = r16;
            r14 = r15;
        } else {
            r13 = r0;
            r14 = 0;
            z = false;
        }
        if (hVar != null) {
            this.o = (r13.getAbsoluteMovementFlags(this.r, hVar) & i2) >> (this.n * 8);
            this.j = hVar.itemView.getLeft();
            this.k = hVar.itemView.getTop();
            this.c = hVar;
            if (i == 2) {
                hVar.itemView.performHapticFeedback(r14 == true ? 1 : 0);
            }
        }
        ?? parent = this.r.getParent();
        if (parent != 0) {
            ?? r110 = r14;
            if (this.c != null) {
                r110 = 1;
            }
            parent.requestDisallowInterceptTouchEvent(r110);
        }
        if (!z) {
            this.r.getLayoutManager().g = true;
        }
        r13.onSelectedChanged(this.c, this.n);
        this.r.invalidate();
    }

    public final void o(int i, int i2, MotionEvent motionEvent) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float fMax = x - this.d;
        this.h = fMax;
        this.i = y - this.e;
        if ((i & 4) == 0) {
            fMax = Math.max(0.0f, fMax);
            this.h = fMax;
        }
        if ((i & 8) == 0) {
            this.h = Math.min(0.0f, fMax);
        }
        if ((i & 1) == 0) {
            this.i = Math.max(0.0f, this.i);
        }
        if ((i & 2) == 0) {
            this.i = Math.min(0.0f, this.i);
        }
    }

    @Override // defpackage.sjs
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, fks fksVar) {
        float f;
        float f2;
        if (this.c != null) {
            float[] fArr = this.b;
            k(fArr);
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.m.onDraw(canvas, recyclerView, this.c, this.p, this.n, f, f2);
    }

    @Override // defpackage.sjs
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, fks fksVar) {
        float f;
        float f2;
        if (this.c != null) {
            float[] fArr = this.b;
            k(fArr);
            float f3 = fArr[0];
            f2 = fArr[1];
            f = f3;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.m.onDrawOver(canvas, recyclerView, this.c, this.p, this.n, f, f2);
    }

    @Override // defpackage.wjs
    public final void b(View view) {
    }
}
