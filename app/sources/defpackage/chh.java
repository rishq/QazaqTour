package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import io.netty.handler.codec.http.HttpConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class chh extends vgh {
    public int f = -1;
    public float g = Float.NaN;
    public float h = Float.NaN;
    public float i = Float.NaN;
    public float j = Float.NaN;
    public float k = Float.NaN;
    public float l = Float.NaN;
    public float m = Float.NaN;
    public float n = Float.NaN;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public float r = Float.NaN;
    public float s = Float.NaN;
    public float t = Float.NaN;

    public chh() {
        this.d = (byte) 1;
        this.e = new HashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.vgh
    public final void a(HashMap map) {
        for (String str : map.keySet()) {
            zm20 zm20Var = (zm20) map.get(str);
            if (zm20Var != null) {
                byte b = 7;
                if (!str.startsWith("CUSTOM")) {
                    switch (str.hashCode()) {
                        case -1249320806:
                            b = str.equals("rotationX") ? (byte) 0 : (byte) -1;
                            break;
                        case -1249320805:
                            b = str.equals("rotationY") ? (byte) 1 : (byte) -1;
                            break;
                        case -1225497657:
                            b = str.equals("translationX") ? (byte) 2 : (byte) -1;
                            break;
                        case -1225497656:
                            b = str.equals("translationY") ? (byte) 3 : (byte) -1;
                            break;
                        case -1225497655:
                            b = str.equals("translationZ") ? (byte) 4 : (byte) -1;
                            break;
                        case -1001078227:
                            b = str.equals("progress") ? (byte) 5 : (byte) -1;
                            break;
                        case -908189618:
                            b = str.equals("scaleX") ? (byte) 6 : (byte) -1;
                            break;
                        case -908189617:
                            if (!str.equals("scaleY")) {
                                b = -1;
                            }
                            break;
                        case -760884510:
                            b = str.equals("transformPivotX") ? (byte) 8 : (byte) -1;
                            break;
                        case -760884509:
                            b = str.equals("transformPivotY") ? (byte) 9 : (byte) -1;
                            break;
                        case -40300674:
                            b = str.equals("rotation") ? (byte) 10 : (byte) -1;
                            break;
                        case -4379043:
                            b = str.equals("elevation") ? (byte) 11 : (byte) -1;
                            break;
                        case 37232917:
                            b = str.equals("transitionPathRotate") ? (byte) 12 : (byte) -1;
                            break;
                        case 92909918:
                            b = str.equals("alpha") ? HttpConstants.CR : (byte) -1;
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    switch (b) {
                        case 0:
                            if (!Float.isNaN(this.j)) {
                                zm20Var.b(this.a, this.j);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.k)) {
                                zm20Var.b(this.a, this.k);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.q)) {
                                zm20Var.b(this.a, this.q);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.r)) {
                                zm20Var.b(this.a, this.r);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.s)) {
                                zm20Var.b(this.a, this.s);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.t)) {
                                zm20Var.b(this.a, this.t);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.o)) {
                                zm20Var.b(this.a, this.o);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.p)) {
                                zm20Var.b(this.a, this.p);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.j)) {
                                zm20Var.b(this.a, this.l);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.k)) {
                                zm20Var.b(this.a, this.m);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.i)) {
                                zm20Var.b(this.a, this.i);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.h)) {
                                zm20Var.b(this.a, this.h);
                            }
                            break;
                        case 12:
                            if (!Float.isNaN(this.n)) {
                                zm20Var.b(this.a, this.n);
                            }
                            break;
                        case 13:
                            if (!Float.isNaN(this.g)) {
                                zm20Var.b(this.a, this.g);
                            }
                            break;
                    }
                } else {
                    l76 l76Var = (l76) this.e.get(str.substring(7));
                    if (l76Var != null) {
                        ((wm20) zm20Var).f.append(this.a, l76Var);
                    }
                }
            }
        }
    }

    @Override // defpackage.vgh
    /* JADX INFO: renamed from: b */
    public final vgh clone() {
        chh chhVar = new chh();
        super.c(this);
        chhVar.f = this.f;
        chhVar.g = this.g;
        chhVar.h = this.h;
        chhVar.i = this.i;
        chhVar.j = this.j;
        chhVar.k = this.k;
        chhVar.l = this.l;
        chhVar.m = this.m;
        chhVar.n = this.n;
        chhVar.o = this.o;
        chhVar.p = this.p;
        chhVar.q = this.q;
        chhVar.r = this.r;
        chhVar.s = this.s;
        chhVar.t = this.t;
        return chhVar;
    }

    @Override // defpackage.vgh
    public final void d(HashSet hashSet) {
        if (!Float.isNaN(this.g)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.h)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.i)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.j)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.k)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.l)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.m)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.t)) {
            hashSet.add("progress");
        }
        if (this.e.size() > 0) {
            Iterator it = this.e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // defpackage.vgh
    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dwr.f);
        SparseIntArray sparseIntArray = bhh.a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            SparseIntArray sparseIntArray2 = bhh.a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.g = typedArrayObtainStyledAttributes.getFloat(index, this.g);
                    break;
                case 2:
                    this.h = typedArrayObtainStyledAttributes.getDimension(index, this.h);
                    break;
                case 3:
                case 11:
                default:
                    Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
                case 4:
                    this.i = typedArrayObtainStyledAttributes.getFloat(index, this.i);
                    break;
                case 5:
                    this.j = typedArrayObtainStyledAttributes.getFloat(index, this.j);
                    break;
                case 6:
                    this.k = typedArrayObtainStyledAttributes.getFloat(index, this.k);
                    break;
                case 7:
                    this.o = typedArrayObtainStyledAttributes.getFloat(index, this.o);
                    break;
                case 8:
                    this.n = typedArrayObtainStyledAttributes.getFloat(index, this.n);
                    break;
                case 9:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 10:
                    if (MotionLayout.V1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                        this.b = resourceId;
                        if (resourceId == -1) {
                            this.c = typedArrayObtainStyledAttributes.getString(index);
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                    }
                    break;
                case 12:
                    this.a = typedArrayObtainStyledAttributes.getInt(index, this.a);
                    break;
                case 13:
                    this.f = typedArrayObtainStyledAttributes.getInteger(index, this.f);
                    break;
                case 14:
                    this.p = typedArrayObtainStyledAttributes.getFloat(index, this.p);
                    break;
                case 15:
                    this.q = typedArrayObtainStyledAttributes.getDimension(index, this.q);
                    break;
                case 16:
                    this.r = typedArrayObtainStyledAttributes.getDimension(index, this.r);
                    break;
                case 17:
                    this.s = typedArrayObtainStyledAttributes.getDimension(index, this.s);
                    break;
                case 18:
                    this.t = typedArrayObtainStyledAttributes.getFloat(index, this.t);
                    break;
                case 19:
                    this.l = typedArrayObtainStyledAttributes.getDimension(index, this.l);
                    break;
                case 20:
                    this.m = typedArrayObtainStyledAttributes.getDimension(index, this.m);
                    break;
            }
        }
    }

    @Override // defpackage.vgh
    public final void f(HashMap map) {
        if (this.f == -1) {
            return;
        }
        if (!Float.isNaN(this.g)) {
            map.put("alpha", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.h)) {
            map.put("elevation", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.i)) {
            map.put("rotation", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.j)) {
            map.put("rotationX", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.k)) {
            map.put("rotationY", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.l)) {
            map.put("transformPivotX", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.m)) {
            map.put("transformPivotY", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.q)) {
            map.put("translationX", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.r)) {
            map.put("translationY", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.s)) {
            map.put("translationZ", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.n)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.o)) {
            map.put("scaleX", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.p)) {
            map.put("scaleY", Integer.valueOf(this.f));
        }
        if (!Float.isNaN(this.t)) {
            map.put("progress", Integer.valueOf(this.f));
        }
        if (this.e.size() > 0) {
            Iterator it = this.e.keySet().iterator();
            while (it.hasNext()) {
                map.put(rr4.l("CUSTOM,", (String) it.next()), Integer.valueOf(this.f));
            }
        }
    }
}
