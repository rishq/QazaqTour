package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import com.qazaqtour.qazaqtour.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rbl {
    public final MotionLayout a;
    public final q6x b;
    public qbl c;
    public final ArrayList d;
    public final qbl e;
    public final ArrayList f;
    public final SparseArray g;
    public final HashMap h;
    public final SparseIntArray i;
    public int j;
    public int k;
    public MotionEvent l;
    public boolean m;
    public boolean n;
    public xp30 o;
    public boolean p;
    public final f2w q;
    public float r;
    public float s;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public rbl(Context context, MotionLayout motionLayout, int i) {
        this.b = null;
        this.c = null;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = null;
        this.f = new ArrayList();
        this.g = new SparseArray();
        this.h = new HashMap();
        this.i = new SparseIntArray();
        this.j = 400;
        this.k = 0;
        this.m = false;
        this.n = false;
        this.a = motionLayout;
        this.q = new f2w(motionLayout);
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            qbl qblVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                h(context, xml);
                            }
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                lhh lhhVar = new lhh(context, xml);
                                if (qblVar != null) {
                                    qblVar.k.add(lhhVar);
                                }
                            }
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                j(context, xml);
                            }
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                on20 on20Var = new on20(context, xml);
                                f2w f2wVar = this.q;
                                ((ArrayList) f2wVar.d).add(on20Var);
                                f2wVar.e = null;
                                int i2 = on20Var.b;
                                if (i2 == 4) {
                                    f2w.y(on20Var);
                                } else if (i2 == 5) {
                                    f2w.y(on20Var);
                                }
                            }
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                qblVar = new qbl(this, context, xml);
                                boolean z = qblVar.b;
                                arrayList.add(qblVar);
                                if (this.c == null && !z) {
                                    this.c = qblVar;
                                    m7z m7zVar = qblVar.l;
                                    if (m7zVar != null) {
                                        m7zVar.c(this.p);
                                    }
                                }
                                if (z) {
                                    if (qblVar.c == -1) {
                                        this.e = qblVar;
                                    } else {
                                        this.f.add(qblVar);
                                    }
                                    arrayList.remove(qblVar);
                                }
                            }
                            break;
                        case 312750793:
                            if (name.equals("OnClick") && qblVar != null && !motionLayout.isInEditMode()) {
                                qblVar.m.add(new pbl(context, qblVar, xml));
                            }
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                if (qblVar == null) {
                                    Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i) + ".xml:" + xml.getLineNumber() + ")");
                                }
                                if (qblVar != null) {
                                    qblVar.l = new m7z(context, motionLayout, xml);
                                }
                            }
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                k(context, xml);
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                this.b = new q6x(context, xml);
                            }
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                j(context, xml);
                            }
                            break;
                    }
                }
            }
        } catch (IOException e) {
            Log.e("MotionScene", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            Log.e("MotionScene", "Error parsing resource: " + i, e2);
        }
        this.g.put(R.id.motion_base, new l86());
        this.h.put("motion_base", Integer.valueOf(R.id.motion_base));
    }

    public static int c(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        if (identifier == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return identifier;
    }

    public final boolean a(int i, MotionLayout motionLayout) throws Throwable {
        qbl qblVar;
        if (this.o != null) {
            return false;
        }
        for (qbl qblVar2 : this.d) {
            int i2 = qblVar2.n;
            if (i2 != 0 && ((qblVar = this.c) != qblVar2 || (qblVar.r & 2) == 0)) {
                if (i == qblVar2.d && (i2 == 4 || i2 == 2)) {
                    kbl kblVar = kbl.FINISHED;
                    motionLayout.setState(kblVar);
                    motionLayout.setTransition(qblVar2);
                    if (qblVar2.n == 4) {
                        motionLayout.p(1.0f);
                        motionLayout.M1 = null;
                        motionLayout.setState(kbl.SETUP);
                        motionLayout.setState(kbl.MOVING);
                        return true;
                    }
                    motionLayout.setProgress(1.0f);
                    motionLayout.r(true);
                    motionLayout.setState(kbl.SETUP);
                    motionLayout.setState(kbl.MOVING);
                    motionLayout.setState(kblVar);
                    motionLayout.v();
                    return true;
                }
                if (i == qblVar2.c && (i2 == 3 || i2 == 1)) {
                    kbl kblVar2 = kbl.FINISHED;
                    motionLayout.setState(kblVar2);
                    motionLayout.setTransition(qblVar2);
                    if (qblVar2.n == 3) {
                        motionLayout.p(0.0f);
                        motionLayout.setState(kbl.SETUP);
                        motionLayout.setState(kbl.MOVING);
                        return true;
                    }
                    motionLayout.setProgress(0.0f);
                    motionLayout.r(true);
                    motionLayout.setState(kbl.SETUP);
                    motionLayout.setState(kbl.MOVING);
                    motionLayout.setState(kblVar2);
                    motionLayout.v();
                    return true;
                }
            }
        }
        return false;
    }

    public final l86 b(int i) {
        int iA;
        q6x q6xVar = this.b;
        if (q6xVar != null && (iA = q6xVar.a(i)) != -1) {
            i = iA;
        }
        SparseArray sparseArray = this.g;
        if (sparseArray.get(i) != null) {
            return (l86) sparseArray.get(i);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + cvt.y(i, this.a.getContext()) + " In MotionScene");
        return (l86) sparseArray.get(sparseArray.keyAt(0));
    }

    public final Interpolator d() {
        qbl qblVar = this.c;
        int i = qblVar.e;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(this.a.getContext(), this.c.g);
        }
        if (i == -1) {
            return new xal(tx9.e(qblVar.f), (byte) 1);
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i == 5) {
            return new OvershootInterpolator();
        }
        if (i != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public final void e(yal yalVar) {
        qbl qblVar = this.c;
        if (qblVar != null) {
            Iterator it = qblVar.k.iterator();
            while (it.hasNext()) {
                ((lhh) it.next()).a(yalVar);
            }
        } else {
            qbl qblVar2 = this.e;
            if (qblVar2 != null) {
                Iterator it2 = qblVar2.k.iterator();
                while (it2.hasNext()) {
                    ((lhh) it2.next()).a(yalVar);
                }
            }
        }
    }

    public final float f() {
        m7z m7zVar;
        qbl qblVar = this.c;
        if (qblVar == null || (m7zVar = qblVar.l) == null) {
            return 0.0f;
        }
        return m7zVar.t;
    }

    public final int g() {
        qbl qblVar = this.c;
        if (qblVar == null) {
            return -1;
        }
        return qblVar.d;
    }

    public final int h(Context context, XmlResourceParser xmlResourceParser) {
        l86 l86Var = new l86();
        l86Var.f = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int iC = -1;
        int iC2 = -1;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlResourceParser.getAttributeName(i);
            String attributeValue = xmlResourceParser.getAttributeValue(i);
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iC2 = c(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        l86Var.d = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                l86Var.d = 4;
                                break;
                            case "left":
                                l86Var.d = 2;
                                break;
                            case "none":
                                l86Var.d = 0;
                                break;
                            case "right":
                                l86Var.d = 1;
                                break;
                            case "x_right":
                                l86Var.d = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iC = c(context, attributeValue);
                    int iIndexOf = attributeValue.indexOf(47);
                    if (iIndexOf >= 0) {
                        attributeValue = attributeValue.substring(iIndexOf + 1);
                    }
                    this.h.put(attributeValue, Integer.valueOf(iC));
                    l86Var.a = cvt.y(iC, context);
                    break;
                case "stateLabels":
                    l86Var.c = attributeValue.split(",");
                    int i2 = 0;
                    while (true) {
                        String[] strArr = l86Var.c;
                        if (i2 < strArr.length) {
                            strArr[i2] = strArr[i2].trim();
                            i2++;
                        }
                    }
                    break;
            }
        }
        if (iC != -1) {
            int i3 = this.a.K;
            l86Var.l(context, xmlResourceParser);
            if (iC2 != -1) {
                this.i.put(iC, iC2);
            }
            this.g.put(iC, l86Var);
        }
        return iC;
    }

    public final int i(int i, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return h(context, xml);
                }
            }
            return -1;
        } catch (IOException e) {
            Log.e("MotionScene", "Error parsing resource: " + i, e);
            return -1;
        } catch (XmlPullParserException e2) {
            Log.e("MotionScene", "Error parsing resource: " + i, e2);
            return -1;
        }
    }

    public final void j(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), dwr.x);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                i(typedArrayObtainStyledAttributes.getResourceId(index, -1), context);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void k(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), dwr.n);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                int i2 = typedArrayObtainStyledAttributes.getInt(index, this.j);
                this.j = i2;
                if (i2 < 8) {
                    this.j = 8;
                }
            } else if (index == 1) {
                this.k = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l(int i, MotionLayout motionLayout) {
        SparseArray sparseArray = this.g;
        l86 l86Var = (l86) sparseArray.get(i);
        String str = l86Var.a;
        HashMap map = l86Var.g;
        l86Var.b = str;
        int i2 = this.i.get(i);
        if (i2 > 0) {
            l(i2, motionLayout);
            l86 l86Var2 = (l86) sparseArray.get(i2);
            if (l86Var2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + cvt.y(i2, this.a.getContext()));
                return;
            }
            HashMap map2 = l86Var2.g;
            l86Var.b += "/" + l86Var2.b;
            for (Integer num : map2.keySet()) {
                num.getClass();
                g86 g86Var = (g86) map2.get(num);
                if (!map.containsKey(num)) {
                    map.put(num, new g86());
                }
                g86 g86Var2 = (g86) map.get(num);
                if (g86Var2 != null) {
                    h86 h86Var = g86Var2.e;
                    if (!h86Var.b) {
                        h86Var.a(g86Var.e);
                    }
                    j86 j86Var = g86Var2.c;
                    if (!j86Var.a) {
                        j86Var.a(g86Var.c);
                    }
                    k86 k86Var = g86Var2.f;
                    if (!k86Var.a) {
                        k86Var.a(g86Var.f);
                    }
                    i86 i86Var = g86Var2.d;
                    if (!i86Var.a) {
                        i86Var.a(g86Var.d);
                    }
                    for (String str2 : g86Var.g.keySet()) {
                        if (!g86Var2.g.containsKey(str2)) {
                            g86Var2.g.put(str2, (l76) g86Var.g.get(str2));
                        }
                    }
                }
            }
        } else {
            l86Var.b = u.p(new StringBuilder(), l86Var.b, "  layout");
            int childCount = motionLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = motionLayout.getChildAt(i3);
                r76 r76Var = (r76) childAt.getLayoutParams();
                int id = childAt.getId();
                if (l86Var.f && id == -1) {
                    k530.m("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (!map.containsKey(Integer.valueOf(id))) {
                    map.put(Integer.valueOf(id), new g86());
                }
                g86 g86Var3 = (g86) map.get(Integer.valueOf(id));
                if (g86Var3 != null) {
                    j86 j86Var2 = g86Var3.c;
                    h86 h86Var2 = g86Var3.e;
                    k86 k86Var2 = g86Var3.f;
                    if (!h86Var2.b) {
                        g86.a(g86Var3, id, r76Var);
                        if (childAt instanceof o76) {
                            h86Var2.j0 = ((o76) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                h86Var2.o0 = barrier.getAllowsGoneWidget();
                                h86Var2.g0 = barrier.getType();
                                h86Var2.h0 = barrier.getMargin();
                            }
                        }
                        h86Var2.b = true;
                    }
                    if (!j86Var2.a) {
                        j86Var2.b = childAt.getVisibility();
                        j86Var2.d = childAt.getAlpha();
                        j86Var2.a = true;
                    }
                    if (!k86Var2.a) {
                        k86Var2.a = true;
                        k86Var2.b = childAt.getRotation();
                        k86Var2.c = childAt.getRotationX();
                        k86Var2.d = childAt.getRotationY();
                        k86Var2.e = childAt.getScaleX();
                        k86Var2.f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (pivotX != 0.0d || pivotY != 0.0d) {
                            k86Var2.g = pivotX;
                            k86Var2.h = pivotY;
                        }
                        k86Var2.j = childAt.getTranslationX();
                        k86Var2.k = childAt.getTranslationY();
                        k86Var2.l = childAt.getTranslationZ();
                        if (k86Var2.m) {
                            k86Var2.n = childAt.getElevation();
                        }
                    }
                }
            }
        }
        for (g86 g86Var4 : map.values()) {
            if (g86Var4.h != null) {
                if (g86Var4.b == null) {
                    g86Var4.h.e(l86Var.j(g86Var4.a));
                } else {
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        g86 g86VarJ = l86Var.j(((Integer) it.next()).intValue());
                        String str3 = g86VarJ.e.l0;
                        if (str3 != null && g86Var4.b.matches(str3)) {
                            g86Var4.h.e(g86VarJ);
                            g86VarJ.g.putAll((HashMap) g86Var4.g.clone());
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0031  */
    /* JADX WARN: Code duplicated, block: B:32:0x004b  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public final void m(int i, int i2) {
        int iA;
        int iA2;
        qbl qblVar;
        ArrayList arrayList;
        Iterator it;
        qbl qblVar2;
        qbl qblVar3;
        qbl qblVar4;
        int i3;
        m7z m7zVar;
        q6x q6xVar = this.b;
        if (q6xVar != null) {
            iA = q6xVar.a(i);
            if (iA == -1) {
                iA = i;
            }
            iA2 = q6xVar.a(i2);
            if (iA2 == -1) {
            }
            qblVar = this.c;
            if (qblVar == null && qblVar.c == i2 && qblVar.d == i) {
                return;
            }
            arrayList = this.d;
            it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    qblVar2 = this.e;
                    for (qbl qblVar5 : this.f) {
                        if (qblVar5.c == i2) {
                            qblVar2 = qblVar5;
                        }
                    }
                    qblVar3 = new qbl(this, qblVar2);
                    qblVar3.d = iA;
                    qblVar3.c = iA2;
                    if (iA != -1) {
                        arrayList.add(qblVar3);
                    }
                    this.c = qblVar3;
                    return;
                }
                qblVar4 = (qbl) it.next();
                i3 = qblVar4.c;
                if ((i3 != iA2 && qblVar4.d == iA) || (i3 == i2 && qblVar4.d == i)) {
                    break;
                }
            }
            this.c = qblVar4;
            m7zVar = qblVar4.l;
            if (m7zVar != null) {
                m7zVar.c(this.p);
            }
        }
        iA = i;
        iA2 = i2;
        qblVar = this.c;
        if (qblVar == null) {
        }
        arrayList = this.d;
        it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                qblVar2 = this.e;
                while (r9.hasNext()) {
                    if (qblVar5.c == i2) {
                        qblVar2 = qblVar5;
                    }
                }
                qblVar3 = new qbl(this, qblVar2);
                qblVar3.d = iA;
                qblVar3.c = iA2;
                if (iA != -1) {
                    arrayList.add(qblVar3);
                }
                this.c = qblVar3;
                return;
            }
            qblVar4 = (qbl) it.next();
            i3 = qblVar4.c;
            if (i3 != iA2) {
            }
        }
        this.c = qblVar4;
        m7zVar = qblVar4.l;
        if (m7zVar != null) {
            m7zVar.c(this.p);
        }
    }

    public final boolean n() {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            if (((qbl) it.next()).l != null) {
                return true;
            }
        }
        qbl qblVar = this.c;
        return (qblVar == null || qblVar.l == null) ? false : true;
    }
}
