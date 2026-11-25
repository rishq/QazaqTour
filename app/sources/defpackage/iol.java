package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.text.c;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iol {
    public static final ThreadLocal c = new ThreadLocal();
    public final Context a;
    public final pjm b;

    public iol(Context context, pjm pjmVar) {
        context.getClass();
        pjmVar.getClass();
        this.a = context;
        this.b = pjmVar;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x02be  */
    /* JADX WARN: Code duplicated, block: B:162:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:88:0x0173  */
    /* JADX WARN: Code duplicated, block: B:89:0x0174 A[Catch: ClassNotFoundException -> 0x0112, TryCatch #1 {ClassNotFoundException -> 0x0112, blocks: (B:60:0x0100, B:63:0x010d, B:67:0x0116, B:69:0x011f, B:71:0x012e, B:74:0x013c, B:89:0x0174, B:90:0x0181, B:76:0x0143, B:77:0x0149, B:80:0x0153, B:81:0x0159, B:84:0x0163, B:85:0x0169), top: B:165:0x0100 }] */
    public static mml c(TypedArray typedArray, Resources resources, int i) throws XmlPullParserException {
        yol yolVar;
        Object obj;
        int iValueOf;
        yol wolVar;
        lml lmlVar = new lml();
        lmlVar.a = typedArray.getBoolean(3, false);
        ThreadLocal threadLocal = c;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = typedArray.getString(2);
        yol yolVarB = yol.c;
        bg3 bg3Var = yol.f;
        bg3 bg3Var2 = yol.l;
        bg3 bg3Var3 = yol.o;
        bg3 bg3Var4 = yol.i;
        bg3 bg3Var5 = yol.b;
        Object objF = null;
        if (string != null) {
            String resourcePackageName = resources.getResourcePackageName(i);
            if ("integer".equals(string)) {
                yolVar = bg3Var5;
            } else if ("integer[]".equals(string)) {
                yolVar = yol.d;
            } else if ("List<Int>".equals(string)) {
                yolVar = yol.e;
            } else if ("long".equals(string)) {
                yolVar = bg3Var;
            } else if ("long[]".equals(string)) {
                yolVar = yol.g;
            } else if ("List<Long>".equals(string)) {
                yolVar = yol.h;
            } else if ("boolean".equals(string)) {
                yolVar = bg3Var2;
            } else if ("boolean[]".equals(string)) {
                yolVar = yol.m;
            } else if ("List<Boolean>".equals(string)) {
                yolVar = yol.n;
            } else if ("string".equals(string)) {
                yolVar = bg3Var3;
            } else if ("string[]".equals(string)) {
                yolVar = yol.p;
            } else if ("List<String>".equals(string)) {
                yolVar = yol.q;
            } else if ("float".equals(string)) {
                yolVar = bg3Var4;
            } else if ("float[]".equals(string)) {
                yolVar = yol.j;
            } else {
                yolVar = "List<Float>".equals(string) ? yol.k : null;
            }
            if (yolVar == null) {
                if ("reference".equals(string)) {
                    yolVar = yolVarB;
                } else if (string.length() == 0) {
                    yolVar = bg3Var3;
                } else {
                    try {
                        String strConcat = (!c.t(string, ".", false) || resourcePackageName == null) ? string : resourcePackageName.concat(string);
                        boolean zM = c.m(string, "[]", false);
                        if (zM) {
                            strConcat = strConcat.substring(0, strConcat.length() - 2);
                        }
                        Class<?> cls = Class.forName(strConcat);
                        if (Parcelable.class.isAssignableFrom(cls)) {
                            wolVar = zM ? new uol(cls) : new vol(cls);
                        } else if (Enum.class.isAssignableFrom(cls) && zM == 0) {
                            wolVar = new tol(cls);
                        } else {
                            if (Serializable.class.isAssignableFrom(cls)) {
                                wolVar = zM != 0 ? new wol(cls) : new xol(cls);
                            } else {
                                yolVar = null;
                            }
                            if (yolVar != null) {
                                throw new IllegalArgumentException(strConcat.concat(" is not Serializable or Parcelable.").toString());
                            }
                        }
                        yolVar = wolVar;
                        if (yolVar != null) {
                            throw new IllegalArgumentException(strConcat.concat(" is not Serializable or Parcelable.").toString());
                        }
                    } catch (ClassNotFoundException e) {
                        i1f.q(e);
                        return null;
                    }
                }
            }
        } else {
            yolVar = null;
        }
        if (typedArray.getValue(1, typedValue)) {
            int i2 = typedValue.resourceId;
            if (yolVar == yolVarB) {
                if (i2 != 0) {
                    iValueOf = Integer.valueOf(i2);
                } else {
                    if (typedValue.type != 16 || typedValue.data != 0) {
                        StringBuilder sb = new StringBuilder("unsupported value '");
                        sb.append((Object) typedValue.string);
                        String strB = yolVar.b();
                        sb.append("' for ");
                        sb.append(strB);
                        sb.append(". Must be a reference to a resource.");
                        throw new XmlPullParserException(sb.toString());
                    }
                    iValueOf = 0;
                }
                objF = iValueOf;
            } else if (i2 != 0) {
                if (yolVar != null) {
                    StringBuilder sb2 = new StringBuilder("unsupported value '");
                    sb2.append((Object) typedValue.string);
                    String strB2 = yolVar.b();
                    sb2.append("' for ");
                    sb2.append(strB2);
                    sb2.append(". You must use a \"reference\" type to reference other resources.");
                    throw new XmlPullParserException(sb2.toString());
                }
                objF = Integer.valueOf(i2);
            } else if (yolVar == bg3Var3) {
                objF = typedArray.getString(1);
            } else {
                int i3 = typedValue.type;
                if (i3 == 3) {
                    String string2 = typedValue.string.toString();
                    if (yolVar == null) {
                        string2.getClass();
                        try {
                            try {
                                try {
                                    try {
                                        bg3Var5.f(string2);
                                    } catch (IllegalArgumentException unused) {
                                        bg3Var4.f(string2);
                                        bg3Var = bg3Var4;
                                        bg3Var5 = bg3Var;
                                        yolVarB = bg3Var5;
                                        objF = yolVarB.f(string2);
                                        obj = objF;
                                        if (obj != null) {
                                            lmlVar.b(obj);
                                        }
                                        if (yolVarB != null) {
                                            lmlVar.d = yolVarB;
                                        }
                                        return lmlVar.a();
                                    }
                                } catch (IllegalArgumentException unused2) {
                                    bg3Var = bg3Var3;
                                    bg3Var5 = bg3Var;
                                }
                            } catch (IllegalArgumentException unused3) {
                                bg3Var.f(string2);
                                bg3Var5 = bg3Var;
                                yolVarB = bg3Var5;
                                objF = yolVarB.f(string2);
                                obj = objF;
                                if (obj != null) {
                                    lmlVar.b(obj);
                                }
                                if (yolVarB != null) {
                                    lmlVar.d = yolVarB;
                                }
                                return lmlVar.a();
                            }
                        } catch (IllegalArgumentException unused4) {
                            bg3Var2.f(string2);
                            bg3Var = bg3Var2;
                            bg3Var5 = bg3Var;
                            yolVarB = bg3Var5;
                            objF = yolVarB.f(string2);
                            obj = objF;
                            if (obj != null) {
                                lmlVar.b(obj);
                            }
                            if (yolVarB != null) {
                                lmlVar.d = yolVarB;
                            }
                            return lmlVar.a();
                        }
                        yolVarB = bg3Var5;
                    } else {
                        yolVarB = yolVar;
                    }
                    objF = yolVarB.f(string2);
                } else if (i3 == 4) {
                    yolVarB = thj.B(typedValue, yolVar, bg3Var4, string, "float");
                    objF = Float.valueOf(typedValue.getFloat());
                } else if (i3 == 5) {
                    yolVarB = thj.B(typedValue, yolVar, bg3Var5, string, "dimension");
                    objF = Integer.valueOf((int) typedValue.getDimension(resources.getDisplayMetrics()));
                } else if (i3 == 18) {
                    yolVarB = thj.B(typedValue, yolVar, bg3Var2, string, "boolean");
                    objF = Boolean.valueOf(typedValue.data != 0);
                } else {
                    if (i3 < 16 || i3 > 31) {
                        throw new XmlPullParserException("unsupported argument type " + typedValue.type);
                    }
                    if (yolVar == bg3Var4) {
                        yolVarB = thj.B(typedValue, yolVar, bg3Var4, string, "float");
                        objF = Float.valueOf(typedValue.data);
                    } else {
                        yolVarB = thj.B(typedValue, yolVar, bg3Var5, string, "integer");
                        objF = Integer.valueOf(typedValue.data);
                    }
                }
            }
            yolVarB = yolVar;
        } else {
            yolVarB = yolVar;
        }
        obj = objF;
        if (obj != null) {
            lmlVar.b(obj);
        }
        if (yolVarB != null) {
            lmlVar.d = yolVarB;
        }
        return lmlVar.a();
    }

    public final enl a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i) throws XmlPullParserException, IOException {
        int depth;
        String strQ;
        String strQ2;
        String strQ3;
        Context context;
        m050 m050Var;
        int i2;
        Object obj;
        int i3 = i;
        String name = xmlResourceParser.getName();
        name.getClass();
        enl enlVarA = this.b.b(name).a();
        Context context2 = this.a;
        enlVarA.l(context2, attributeSet);
        m050 m050Var2 = enlVarA.c;
        int i4 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == i4 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                boolean zEquals = "argument".equals(name2);
                int[] iArr = yur.b;
                if (zEquals) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, iArr);
                    typedArrayObtainAttributes.getClass();
                    String string = typedArrayObtainAttributes.getString(0);
                    if (string == null) {
                        throw new XmlPullParserException("Arguments must have a name");
                    }
                    m050Var2.a(string, c(typedArrayObtainAttributes, resources, i3));
                    Unit unit = Unit.a;
                    typedArrayObtainAttributes.recycle();
                } else if ("deepLink".equals(name2)) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(attributeSet, yur.c);
                    typedArrayObtainAttributes2.getClass();
                    String string2 = typedArrayObtainAttributes2.getString(3);
                    String string3 = typedArrayObtainAttributes2.getString(i4);
                    String string4 = typedArrayObtainAttributes2.getString(2);
                    if ((string2 == null || string2.length() == 0) && ((string3 == null || string3.length() == 0) && (string4 == null || string4.length() == 0))) {
                        throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
                    }
                    if (string2 != null) {
                        String packageName = context2.getPackageName();
                        packageName.getClass();
                        strQ = c.q(string2, "${applicationId}", packageName, false);
                    } else {
                        strQ = null;
                    }
                    if (string3 == null || string3.length() == 0) {
                        strQ2 = null;
                    } else {
                        String packageName2 = context2.getPackageName();
                        packageName2.getClass();
                        strQ2 = c.q(string3, "${applicationId}", packageName2, false);
                        if (strQ2.length() <= 0) {
                            k530.l("The NavDeepLink cannot have an empty action.");
                            return null;
                        }
                    }
                    if (string4 != null) {
                        String packageName3 = context2.getPackageName();
                        packageName3.getClass();
                        strQ3 = c.q(string4, "${applicationId}", packageName3, false);
                    } else {
                        strQ3 = null;
                    }
                    m050Var2.b(new bnl(strQ, strQ2, strQ3));
                    Unit unit2 = Unit.a;
                    typedArrayObtainAttributes2.recycle();
                } else {
                    if ("action".equals(name2)) {
                        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, yur.a, 0, 0);
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                        int i5 = i4;
                        kml kmlVar = new kml(typedArrayObtainStyledAttributes.getResourceId(i4, 0));
                        kmlVar.b = new nol(typedArrayObtainStyledAttributes.getBoolean(4, false), typedArrayObtainStyledAttributes.getBoolean(10, false), typedArrayObtainStyledAttributes.getResourceId(7, -1), typedArrayObtainStyledAttributes.getBoolean(8, false), typedArrayObtainStyledAttributes.getBoolean(9, false), typedArrayObtainStyledAttributes.getResourceId(2, -1), typedArrayObtainStyledAttributes.getResourceId(3, -1), typedArrayObtainStyledAttributes.getResourceId(5, -1), typedArrayObtainStyledAttributes.getResourceId(6, -1));
                        aaa.b.getClass();
                        Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        int depth3 = xmlResourceParser.getDepth() + 1;
                        context = context2;
                        while (true) {
                            int next2 = xmlResourceParser.next();
                            m050Var = m050Var2;
                            if (next2 == i5) {
                                i2 = depth2;
                                break;
                            }
                            int depth4 = xmlResourceParser.getDepth();
                            i2 = depth2;
                            if (depth4 < depth3 && next2 == 3) {
                                break;
                            }
                            if (next2 == 2 && depth4 <= depth3) {
                                if ("argument".equals(xmlResourceParser.getName())) {
                                    TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(attributeSet, iArr);
                                    typedArrayObtainAttributes3.getClass();
                                    String string5 = typedArrayObtainAttributes3.getString(0);
                                    if (string5 == null) {
                                        throw new XmlPullParserException("Arguments must have a name");
                                    }
                                    mml mmlVarC = c(typedArrayObtainAttributes3, resources, i3);
                                    boolean z = mmlVarC.c;
                                    if (z && z && (obj = mmlVarC.e) != null) {
                                        mmlVarC.a.g(bundleX, string5, obj);
                                    }
                                    Unit unit3 = Unit.a;
                                    typedArrayObtainAttributes3.recycle();
                                }
                                i3 = i;
                            }
                            m050Var2 = m050Var;
                            depth2 = i2;
                            i5 = 1;
                        }
                        if (!bundleX.isEmpty()) {
                            kmlVar.c = bundleX;
                        }
                        enlVarA.n(resourceId, kmlVar);
                        typedArrayObtainStyledAttributes.recycle();
                    } else {
                        context = context2;
                        m050Var = m050Var2;
                        i2 = depth2;
                        if ("include".equals(name2) && (enlVarA instanceof unl)) {
                            TypedArray typedArrayObtainAttributes4 = resources.obtainAttributes(attributeSet, jwr.c);
                            typedArrayObtainAttributes4.getClass();
                            ((unl) enlVarA).h.c(b(typedArrayObtainAttributes4.getResourceId(0, 0)));
                            Unit unit4 = Unit.a;
                            typedArrayObtainAttributes4.recycle();
                        } else if (enlVarA instanceof unl) {
                            ((unl) enlVarA).h.c(a(resources, xmlResourceParser, attributeSet, i));
                        }
                    }
                    i3 = i;
                    context2 = context;
                    m050Var2 = m050Var;
                    depth2 = i2;
                    i4 = 1;
                }
            }
        }
        return enlVarA;
    }

    public final unl b(int i) {
        int next;
        Resources resources = this.a.getResources();
        XmlResourceParser xml = resources.getXml(i);
        xml.getClass();
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i) + " line " + xml.getLineNumber(), e);
                }
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        attributeSetAsAttributeSet.getClass();
        enl enlVarA = a(resources, xml, attributeSetAsAttributeSet, i);
        if (enlVarA instanceof unl) {
            unl unlVar = (unl) enlVarA;
            xml.close();
            return unlVar;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
