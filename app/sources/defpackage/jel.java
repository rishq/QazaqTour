package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jel extends h33 {
    public final float i;
    public float j;
    public final c66 k;
    public final ArrayList l;
    public final HashMap m;
    public PointF n;
    public DisplayMetrics o;

    public jel(Context context, dr5 dr5Var) {
        super(context, dr5Var);
        this.k = new c66((byte) 21);
        this.l = new ArrayList();
        this.m = new HashMap();
        this.n = new PointF();
        this.i = ViewConfiguration.get(context).getScaledEdgeSlop();
        f();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:82:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[LOOP:3: B:28:0x005d->B:84:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.h33
    public boolean a(MotionEvent motionEvent) {
        long j;
        boolean z;
        Iterator it;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            f();
        }
        int pointerCount = motionEvent.getPointerCount();
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        this.k.getClass();
        if (size == 0) {
            j = 0;
        } else if (Math.abs(pointerCount - size) > 1) {
            j = 255;
        } else if (pointerCount > size) {
            j = 5;
        } else if (pointerCount < size) {
            j = 255;
        } else {
            j = ((pointerCount == 1 ? 1L : 6L) << 8) + 2;
        }
        long j2 = actionMasked;
        if (j2 == j) {
            if (actionMasked == 2) {
                it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (motionEvent.findPointerIndex(((Integer) it.next()).intValue()) == -1) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        } else {
            while (true) {
                if (j != 0) {
                    if (j2 == (j & 255)) {
                        if (actionMasked == 2) {
                            it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (motionEvent.findPointerIndex(((Integer) it.next()).intValue()) == -1) {
                                    }
                                }
                            }
                        }
                        z = false;
                    } else {
                        j >>= 8;
                    }
                }
                z = true;
            }
        }
        HashMap map = this.m;
        if (z) {
            if (this instanceof mir) {
                mir mirVar = (mir) this;
                if (mirVar.q) {
                    mirVar.i();
                }
            }
            arrayList.clear();
            map.clear();
        }
        if (!z || actionMasked == 0) {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 0 || actionMasked2 == 5) {
                arrayList.add(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
            } else if (actionMasked2 == 1 || actionMasked2 == 6) {
                arrayList.remove(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
            }
        }
        this.n = aij.w(motionEvent);
        if (z) {
            Log.w("MultiFingerGesture", "Some MotionEvents were not passed to the library or events from different view trees are merged.");
            return false;
        }
        if (actionMasked == 2 && arrayList.size() >= d() && this.d.getPressure() / this.e.getPressure() > 0.67f) {
            map.clear();
            int i = 0;
            while (i < arrayList.size() - 1) {
                int i2 = i + 1;
                for (int i3 = i2; i3 < arrayList.size(); i3++) {
                    Integer num = (Integer) arrayList.get(i);
                    int iIntValue = num.intValue();
                    Integer num2 = (Integer) arrayList.get(i3);
                    int iIntValue2 = num2.intValue();
                    MotionEvent motionEvent2 = this.e;
                    float x = motionEvent2.getX(motionEvent2.findPointerIndex(iIntValue));
                    MotionEvent motionEvent3 = this.e;
                    float y = motionEvent3.getY(motionEvent3.findPointerIndex(iIntValue));
                    MotionEvent motionEvent4 = this.e;
                    float x2 = motionEvent4.getX(motionEvent4.findPointerIndex(iIntValue2));
                    MotionEvent motionEvent5 = this.e;
                    float f = x2 - x;
                    float y2 = motionEvent5.getY(motionEvent5.findPointerIndex(iIntValue2)) - y;
                    MotionEvent motionEvent6 = this.d;
                    float x3 = motionEvent6.getX(motionEvent6.findPointerIndex(iIntValue));
                    MotionEvent motionEvent7 = this.d;
                    float y3 = motionEvent7.getY(motionEvent7.findPointerIndex(iIntValue));
                    MotionEvent motionEvent8 = this.d;
                    float x4 = motionEvent8.getX(motionEvent8.findPointerIndex(iIntValue2));
                    MotionEvent motionEvent9 = this.d;
                    map.put(new lsq(num, num2), new iel(f, y2, x4 - x3, motionEvent9.getY(motionEvent9.findPointerIndex(iIntValue2)) - y3));
                }
                i = i2;
            }
            if (!e()) {
                return c();
            }
        }
        return false;
    }

    @Override // defpackage.h33
    public boolean b(int i) {
        return super.b(i) && !e();
    }

    public boolean c() {
        return false;
    }

    public int d() {
        return 2;
    }

    public boolean e() {
        DisplayMetrics displayMetrics = this.o;
        float f = displayMetrics.widthPixels;
        float f2 = this.i;
        float f3 = f - f2;
        float f4 = displayMetrics.heightPixels - f2;
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            int iFindPointerIndex = this.d.findPointerIndex(((Integer) it.next()).intValue());
            float fB = aij.B(this.d, iFindPointerIndex);
            float fC = aij.C(this.d, iFindPointerIndex);
            if (fB < f2 || fC < f2 || fB > f3 || fC > f4) {
                return true;
            }
        }
        Iterator it2 = this.m.values().iterator();
        while (it2.hasNext()) {
            if (((iel) it2.next()).b() < this.j) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        WindowManager windowManager = this.b;
        if (windowManager == null) {
            this.o = this.a.getResources().getDisplayMetrics();
        } else {
            this.o = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(this.o);
        }
    }

    public void g() {
    }
}
