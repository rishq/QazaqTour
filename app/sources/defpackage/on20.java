package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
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
import com.alltrails.alltrails.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class on20 {
    public int a;
    public int e;
    public final lhh f;
    public final g86 g;
    public int j;
    public String k;
    public final Context o;
    public int b = -1;
    public boolean c = false;
    public int d = 0;
    public int h = -1;
    public int i = -1;
    public int l = 0;
    public String m = null;
    public int n = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = -1;

    /* JADX WARN: Code duplicated, block: B:36:0x0097 A[Catch: IOException -> 0x0043, XmlPullParserException -> 0x0046, TryCatch #2 {IOException -> 0x0043, XmlPullParserException -> 0x0046, blocks: (B:3:0x0028, B:37:0x00ca, B:11:0x0037, B:18:0x0049, B:19:0x0051, B:36:0x0097, B:21:0x0055, B:26:0x0066, B:24:0x005e, B:27:0x006e, B:29:0x0074, B:30:0x0078, B:32:0x0080, B:33:0x0088, B:35:0x0090), top: B:42:0x0028 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0097, please report this as an issue */
    public on20(Context context, XmlResourceParser xmlResourceParser) {
        this.o = context;
        try {
            int eventType = xmlResourceParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                Log.e("ViewTransition", cvt.w() + " unknown tag " + name);
                                StringBuilder sb = new StringBuilder();
                                sb.append(".xml:");
                                sb.append(xmlResourceParser.getLineNumber());
                                Log.e("ViewTransition", sb.toString());
                            } else {
                                this.g = l86.d(context, xmlResourceParser);
                            }
                            break;
                        case -1239391468:
                            if (!name.equals("KeyFrameSet")) {
                                Log.e("ViewTransition", cvt.w() + " unknown tag " + name);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(".xml:");
                                sb2.append(xmlResourceParser.getLineNumber());
                                Log.e("ViewTransition", sb2.toString());
                            } else {
                                this.f = new lhh(context, xmlResourceParser);
                            }
                            break;
                        case 61998586:
                            if (!name.equals("ViewTransition")) {
                                Log.e("ViewTransition", cvt.w() + " unknown tag " + name);
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(".xml:");
                                sb3.append(xmlResourceParser.getLineNumber());
                                Log.e("ViewTransition", sb3.toString());
                            } else {
                                d(context, xmlResourceParser);
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                Log.e("ViewTransition", cvt.w() + " unknown tag " + name);
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(".xml:");
                                sb4.append(xmlResourceParser.getLineNumber());
                                Log.e("ViewTransition", sb4.toString());
                            } else {
                                l76.e(context, xmlResourceParser, this.g.g);
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                Log.e("ViewTransition", cvt.w() + " unknown tag " + name);
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append(".xml:");
                                sb5.append(xmlResourceParser.getLineNumber());
                                Log.e("ViewTransition", sb5.toString());
                            } else {
                                l76.e(context, xmlResourceParser, this.g.g);
                            }
                            break;
                        default:
                            Log.e("ViewTransition", cvt.w() + " unknown tag " + name);
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(".xml:");
                            sb6.append(xmlResourceParser.getLineNumber());
                            Log.e("ViewTransition", sb6.toString());
                            break;
                    }
                } else if (eventType == 3 && "ViewTransition".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e) {
            Log.e("ViewTransition", "Error parsing XML resource", e);
        } catch (XmlPullParserException e2) {
            Log.e("ViewTransition", "Error parsing XML resource", e2);
        }
    }

    public final void a(f2w f2wVar, MotionLayout motionLayout, int i, l86 l86Var, View... viewArr) {
        Interpolator interpolatorLoadInterpolator;
        Interpolator interpolator;
        if (this.c) {
            return;
        }
        int i2 = this.e;
        lhh lhhVar = this.f;
        int i3 = 0;
        if (i2 != 2) {
            g86 g86Var = this.g;
            if (i2 == 1) {
                int[] constraintSetIds = motionLayout.getConstraintSetIds();
                int i4 = 0;
                while (i4 < constraintSetIds.length) {
                    int i5 = constraintSetIds[i4];
                    if (i5 != i) {
                        rbl rblVar = motionLayout.r;
                        l86 l86VarB = rblVar == null ? null : rblVar.b(i5);
                        int length = viewArr.length;
                        for (int i6 = i3; i6 < length; i6++) {
                            g86 g86VarJ = l86VarB.j(viewArr[i6].getId());
                            if (g86Var != null) {
                                f86 f86Var = g86Var.h;
                                if (f86Var != null) {
                                    f86Var.e(g86VarJ);
                                }
                                g86VarJ.g.putAll(g86Var.g);
                            }
                        }
                    }
                    i4++;
                    i3 = 0;
                }
            }
            l86 l86Var2 = new l86();
            HashMap map = l86Var2.g;
            map.clear();
            for (Integer num : l86Var.g.keySet()) {
                g86 g86Var2 = (g86) l86Var.g.get(num);
                if (g86Var2 != null) {
                    map.put(num, g86Var2.clone());
                }
            }
            for (View view : viewArr) {
                g86 g86VarJ2 = l86Var2.j(view.getId());
                if (g86Var != null) {
                    f86 f86Var2 = g86Var.h;
                    if (f86Var2 != null) {
                        f86Var2.e(g86VarJ2);
                    }
                    g86VarJ2.g.putAll(g86Var.g);
                }
            }
            motionLayout.C(i, l86Var2);
            motionLayout.C(R.id.view_transition, l86Var);
            motionLayout.x(R.id.view_transition);
            qbl qblVar = new qbl(motionLayout.r, i);
            for (View view2 : viewArr) {
                int i7 = this.h;
                if (i7 != -1) {
                    qblVar.h = Math.max(i7, 8);
                }
                qblVar.p = this.d;
                int i8 = this.l;
                String str = this.m;
                int i9 = this.n;
                qblVar.e = i8;
                qblVar.f = str;
                qblVar.g = i9;
                int id = view2.getId();
                if (lhhVar != null) {
                    ArrayList arrayList = (ArrayList) lhhVar.a.get(-1);
                    lhh lhhVar2 = new lhh();
                    lhhVar2.a = new HashMap();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        vgh vghVarB = ((vgh) it.next()).clone();
                        vghVarB.b = id;
                        lhhVar2.b(vghVarB);
                    }
                    qblVar.k.add(lhhVar2);
                }
            }
            motionLayout.setTransition(qblVar);
            w0v w0vVar = new w0v(this, viewArr, (byte) 20);
            motionLayout.p(1.0f);
            motionLayout.M1 = w0vVar;
            return;
        }
        View view3 = viewArr[0];
        yal yalVar = new yal(view3);
        lbl lblVar = yalVar.f;
        lblVar.d = 0.0f;
        lblVar.e = 0.0f;
        yalVar.H = true;
        lblVar.d(view3.getX(), view3.getY(), view3.getWidth(), view3.getHeight());
        yalVar.g.d(view3.getX(), view3.getY(), view3.getWidth(), view3.getHeight());
        view3.getX();
        view3.getY();
        view3.getWidth();
        view3.getHeight();
        int visibility = view3.getVisibility();
        wal walVar = yalVar.h;
        walVar.d = visibility;
        walVar.f = view3.getVisibility() != 0 ? 0.0f : view3.getAlpha();
        walVar.g = view3.getElevation();
        walVar.h = view3.getRotation();
        walVar.i = view3.getRotationX();
        walVar.b = view3.getRotationY();
        walVar.j = view3.getScaleX();
        walVar.k = view3.getScaleY();
        walVar.l = view3.getPivotX();
        walVar.m = view3.getPivotY();
        walVar.n = view3.getTranslationX();
        walVar.o = view3.getTranslationY();
        walVar.p = view3.getTranslationZ();
        view3.getX();
        view3.getY();
        view3.getWidth();
        view3.getHeight();
        int visibility2 = view3.getVisibility();
        wal walVar2 = yalVar.i;
        walVar2.d = visibility2;
        walVar2.f = view3.getVisibility() == 0 ? view3.getAlpha() : 0.0f;
        walVar2.g = view3.getElevation();
        walVar2.h = view3.getRotation();
        walVar2.i = view3.getRotationX();
        walVar2.b = view3.getRotationY();
        walVar2.j = view3.getScaleX();
        walVar2.k = view3.getScaleY();
        walVar2.l = view3.getPivotX();
        walVar2.m = view3.getPivotY();
        walVar2.n = view3.getTranslationX();
        walVar2.o = view3.getTranslationY();
        walVar2.p = view3.getTranslationZ();
        ArrayList arrayList2 = (ArrayList) lhhVar.a.get(-1);
        if (arrayList2 != null) {
            yalVar.w.addAll(arrayList2);
        }
        yalVar.g(motionLayout.getWidth(), motionLayout.getHeight(), System.nanoTime());
        int i10 = this.h;
        int i11 = this.i;
        int i12 = this.b;
        Context context = motionLayout.getContext();
        int i13 = this.l;
        if (i13 == -2) {
            interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, this.n);
        } else if (i13 == -1) {
            interpolatorLoadInterpolator = new xal(tx9.e(this.m), (byte) 2);
        } else if (i13 == 0) {
            interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
        } else if (i13 == 1) {
            interpolatorLoadInterpolator = new AccelerateInterpolator();
        } else if (i13 == 2) {
            interpolatorLoadInterpolator = new DecelerateInterpolator();
        } else if (i13 == 4) {
            interpolatorLoadInterpolator = new BounceInterpolator();
        } else {
            if (i13 != 5) {
                if (i13 != 6) {
                    interpolator = null;
                } else {
                    interpolatorLoadInterpolator = new AnticipateInterpolator();
                }
                new nn20(f2wVar, yalVar, i10, i11, i12, interpolator, this.p, this.q);
            }
            interpolatorLoadInterpolator = new OvershootInterpolator();
        }
        interpolator = interpolatorLoadInterpolator;
        new nn20(f2wVar, yalVar, i10, i11, i12, interpolator, this.p, this.q);
    }

    public final boolean b(View view) {
        int i = this.r;
        boolean z = i == -1 || view.getTag(i) != null;
        int i2 = this.s;
        return z && (i2 == -1 || view.getTag(i2) == null);
    }

    public final boolean c(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.j == -1 && this.k == null) || !b(view)) {
            return false;
        }
        if (view.getId() == this.j) {
            return true;
        }
        return this.k != null && (view.getLayoutParams() instanceof r76) && (str = ((r76) view.getLayoutParams()).Y) != null && str.matches(this.k);
    }

    public final void d(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), dwr.w);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.a = typedArrayObtainStyledAttributes.getResourceId(index, this.a);
            } else if (index == 8) {
                if (MotionLayout.V1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.j);
                    this.j = resourceId;
                    if (resourceId == -1) {
                        this.k = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.k = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.j = typedArrayObtainStyledAttributes.getResourceId(index, this.j);
                }
            } else if (index == 9) {
                this.b = typedArrayObtainStyledAttributes.getInt(index, this.b);
            } else if (index == 12) {
                this.c = typedArrayObtainStyledAttributes.getBoolean(index, this.c);
            } else if (index == 10) {
                this.d = typedArrayObtainStyledAttributes.getInt(index, this.d);
            } else if (index == 4) {
                this.h = typedArrayObtainStyledAttributes.getInt(index, this.h);
            } else if (index == 13) {
                this.i = typedArrayObtainStyledAttributes.getInt(index, this.i);
            } else if (index == 14) {
                this.e = typedArrayObtainStyledAttributes.getInt(index, this.e);
            } else if (index == 7) {
                int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i2 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.n = resourceId2;
                    if (resourceId2 != -1) {
                        this.l = -2;
                    }
                } else if (i2 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.l = -1;
                    } else {
                        this.n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.l = -2;
                    }
                } else {
                    this.l = typedArrayObtainStyledAttributes.getInteger(index, this.l);
                }
            } else if (index == 11) {
                this.p = typedArrayObtainStyledAttributes.getResourceId(index, this.p);
            } else if (index == 3) {
                this.q = typedArrayObtainStyledAttributes.getResourceId(index, this.q);
            } else if (index == 6) {
                this.r = typedArrayObtainStyledAttributes.getResourceId(index, this.r);
            } else if (index == 5) {
                this.s = typedArrayObtainStyledAttributes.getResourceId(index, this.s);
            } else if (index == 2) {
                this.u = typedArrayObtainStyledAttributes.getResourceId(index, this.u);
            } else if (index == 1) {
                this.t = typedArrayObtainStyledAttributes.getInteger(index, this.t);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final String toString() {
        return "ViewTransition(" + cvt.y(this.a, this.o) + ")";
    }
}
