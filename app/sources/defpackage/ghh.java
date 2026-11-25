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
public final class ghh extends vgh {
    public int f = 0;
    public int g = -1;
    public String h = null;
    public float i = Float.NaN;
    public float j = 0.0f;
    public float k = 0.0f;
    public float l = Float.NaN;
    public int m = -1;
    public float n = Float.NaN;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public float r = Float.NaN;
    public float s = Float.NaN;
    public float t = Float.NaN;
    public float u = Float.NaN;
    public float v = Float.NaN;
    public float w = Float.NaN;
    public float x = Float.NaN;

    public ghh() {
        this.d = (byte) 4;
        this.e = new HashMap();
    }

    @Override // defpackage.vgh
    /* JADX INFO: renamed from: b */
    public final vgh clone() {
        ghh ghhVar = new ghh();
        super.c(this);
        ghhVar.f = this.f;
        ghhVar.g = this.g;
        ghhVar.h = this.h;
        ghhVar.i = this.i;
        ghhVar.j = this.j;
        ghhVar.k = this.k;
        ghhVar.l = this.l;
        ghhVar.m = this.m;
        ghhVar.n = this.n;
        ghhVar.o = this.o;
        ghhVar.p = this.p;
        ghhVar.q = this.q;
        ghhVar.r = this.r;
        ghhVar.s = this.s;
        ghhVar.t = this.t;
        ghhVar.u = this.u;
        ghhVar.v = this.v;
        ghhVar.w = this.w;
        ghhVar.x = this.x;
        return ghhVar;
    }

    @Override // defpackage.vgh
    public final void d(HashSet hashSet) {
        if (!Float.isNaN(this.n)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.o)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.p)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.r)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.s)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.t)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.u)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.v)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.w)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.x)) {
            hashSet.add("translationZ");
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dwr.g);
        SparseIntArray sparseIntArray = fhh.a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            SparseIntArray sparseIntArray2 = fhh.a;
            switch (sparseIntArray2.get(index)) {
                case 1:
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
                case 2:
                    this.a = typedArrayObtainStyledAttributes.getInt(index, this.a);
                    break;
                case 3:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.f = typedArrayObtainStyledAttributes.getInteger(index, this.f);
                    break;
                case 5:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.h = typedArrayObtainStyledAttributes.getString(index);
                        this.g = 7;
                    } else {
                        this.g = typedArrayObtainStyledAttributes.getInt(index, this.g);
                    }
                    break;
                case 6:
                    this.i = typedArrayObtainStyledAttributes.getFloat(index, this.i);
                    break;
                case 7:
                    int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    float f = this.j;
                    if (i2 == 5) {
                        this.j = typedArrayObtainStyledAttributes.getDimension(index, f);
                    } else {
                        this.j = typedArrayObtainStyledAttributes.getFloat(index, f);
                    }
                    break;
                case 8:
                    this.m = typedArrayObtainStyledAttributes.getInt(index, this.m);
                    break;
                case 9:
                    this.n = typedArrayObtainStyledAttributes.getFloat(index, this.n);
                    break;
                case 10:
                    this.o = typedArrayObtainStyledAttributes.getDimension(index, this.o);
                    break;
                case 11:
                    this.p = typedArrayObtainStyledAttributes.getFloat(index, this.p);
                    break;
                case 12:
                    this.r = typedArrayObtainStyledAttributes.getFloat(index, this.r);
                    break;
                case 13:
                    this.s = typedArrayObtainStyledAttributes.getFloat(index, this.s);
                    break;
                case 14:
                    this.q = typedArrayObtainStyledAttributes.getFloat(index, this.q);
                    break;
                case 15:
                    this.t = typedArrayObtainStyledAttributes.getFloat(index, this.t);
                    break;
                case 16:
                    this.u = typedArrayObtainStyledAttributes.getFloat(index, this.u);
                    break;
                case 17:
                    this.v = typedArrayObtainStyledAttributes.getDimension(index, this.v);
                    break;
                case 18:
                    this.w = typedArrayObtainStyledAttributes.getDimension(index, this.w);
                    break;
                case 19:
                    this.x = typedArrayObtainStyledAttributes.getDimension(index, this.x);
                    break;
                case 20:
                    this.l = typedArrayObtainStyledAttributes.getFloat(index, this.l);
                    break;
                case 21:
                    this.k = typedArrayObtainStyledAttributes.getFloat(index, this.k) / 360.0f;
                    break;
                default:
                    Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void g(HashMap map) {
        yl20 yl20Var;
        float f;
        yl20 yl20Var2;
        for (String str : map.keySet()) {
            byte b = 7;
            if (str.startsWith("CUSTOM")) {
                l76 l76Var = (l76) this.e.get(str.substring(7));
                if (l76Var != null && l76Var.c == k76.FLOAT_TYPE && (yl20Var = (yl20) map.get(str)) != null) {
                    int i = this.a;
                    int i2 = this.g;
                    String str2 = this.h;
                    int i3 = this.m;
                    yl20Var.f.add(new hhh(this.i, this.j, this.k, l76Var.b(), i));
                    if (i3 != -1) {
                        yl20Var.e = i3;
                    }
                    yl20Var.c = i2;
                    yl20Var.c(l76Var);
                    yl20Var.d = str2;
                }
            } else {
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
                    case -40300674:
                        b = str.equals("rotation") ? (byte) 8 : (byte) -1;
                        break;
                    case -4379043:
                        b = str.equals("elevation") ? (byte) 9 : (byte) -1;
                        break;
                    case 37232917:
                        b = str.equals("transitionPathRotate") ? (byte) 10 : (byte) -1;
                        break;
                    case 92909918:
                        b = str.equals("alpha") ? (byte) 11 : (byte) -1;
                        break;
                    case 156108012:
                        b = str.equals("waveOffset") ? (byte) 12 : (byte) -1;
                        break;
                    case 1530034690:
                        b = str.equals("wavePhase") ? HttpConstants.CR : (byte) -1;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        f = this.r;
                        break;
                    case 1:
                        f = this.s;
                        break;
                    case 2:
                        f = this.v;
                        break;
                    case 3:
                        f = this.w;
                        break;
                    case 4:
                        f = this.x;
                        break;
                    case 5:
                        f = this.l;
                        break;
                    case 6:
                        f = this.t;
                        break;
                    case 7:
                        f = this.u;
                        break;
                    case 8:
                        f = this.p;
                        break;
                    case 9:
                        f = this.o;
                        break;
                    case 10:
                        f = this.q;
                        break;
                    case 11:
                        f = this.n;
                        break;
                    case 12:
                        f = this.j;
                        break;
                    case 13:
                        f = this.k;
                        break;
                    default:
                        if (!str.startsWith("CUSTOM")) {
                            Log.v("WARNING! KeyCycle", "  UNKNOWN  ".concat(str));
                        }
                        f = Float.NaN;
                        break;
                }
                float f2 = f;
                if (!Float.isNaN(f2) && (yl20Var2 = (yl20) map.get(str)) != null) {
                    int i4 = this.a;
                    int i5 = this.g;
                    String str3 = this.h;
                    int i6 = this.m;
                    yl20Var2.f.add(new hhh(this.i, this.j, this.k, f2, i4));
                    if (i6 != -1) {
                        yl20Var2.e = i6;
                    }
                    yl20Var2.c = i5;
                    yl20Var2.d = str3;
                }
            }
        }
    }
}
