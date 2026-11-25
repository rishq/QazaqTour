package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class qpy {
    public static final void a(l8i l8iVar, q810 q810Var, HashSet hashSet, Function1 function1) {
        q810Var.getClass();
        un8 un8Var = new un8(l8iVar);
        oh4 oh4VarB = q810Var.b(CollectionsKt.b0(hashSet, null, null, null, null, 63), new hny((Object) q810Var, (Object) CollectionsKt.K0(hashSet), (byte) 24));
        ln1.f0(vbh.B(l8iVar.getLifecycle()), null, null, new lo00(un8Var, k7i.RESUMED, (ycd) oh4VarB, (Continuation) null, (Object) function1, (byte) 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0322  */
    /* JADX WARN: Code duplicated, block: B:144:0x0396  */
    /* JADX WARN: Code duplicated, block: B:145:0x039b  */
    /* JADX WARN: Code duplicated, block: B:150:0x03b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:158:0x03df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:161:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:164:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:166:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x0104  */
    /* JADX WARN: Code duplicated, block: B:66:0x0176  */
    public static final seg e(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i) throws XmlPullParserException, IOException {
        long jB;
        int i2;
        float f;
        float f2;
        int i3;
        TypedArray typedArrayObtainStyledAttributes;
        int i4;
        TypedArray typedArrayObtainStyledAttributes2;
        int i5;
        int i6;
        int i7;
        Shader shader;
        int i8;
        yl3 wrwVar;
        Shader shader2;
        int i9;
        yl3 wrwVar2;
        yl3 yl3Var;
        int i10;
        ColorStateList colorStateListA;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser2);
        fa1 fa1Var = new fa1(xmlResourceParser2);
        int[] iArr = ln1.a;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
        fa1Var.c(typedArrayObtainAttributes.getChangingConfigurations());
        boolean z = !koy.c(xmlResourceParser2, "autoMirrored") ? false : typedArrayObtainAttributes.getBoolean(5, false);
        fa1Var.c(typedArrayObtainAttributes.getChangingConfigurations());
        float fB = fa1Var.b(typedArrayObtainAttributes, "viewportWidth", 7, 0.0f);
        float fB2 = fa1Var.b(typedArrayObtainAttributes, "viewportHeight", 8, 0.0f);
        if (fB <= 0.0f) {
            throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (fB2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayObtainAttributes.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float dimension = typedArrayObtainAttributes.getDimension(3, 0.0f);
        fa1Var.c(typedArrayObtainAttributes.getChangingConfigurations());
        float dimension2 = typedArrayObtainAttributes.getDimension(2, 0.0f);
        fa1Var.c(typedArrayObtainAttributes.getChangingConfigurations());
        int i11 = 1;
        if (typedArrayObtainAttributes.hasValue(1)) {
            TypedValue typedValue = new TypedValue();
            typedArrayObtainAttributes.getValue(1, typedValue);
            if (typedValue.type == 2) {
                jB = vz4.j;
            } else {
                if (xmlResourceParser2.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
                    TypedValue typedValue2 = new TypedValue();
                    typedArrayObtainAttributes.getValue(1, typedValue2);
                    int i12 = typedValue2.type;
                    if (i12 == 2) {
                        qfu.k(typedValue2, "Failed to resolve attribute at index 1: ");
                        return null;
                    }
                    if (i12 < 28 || i12 > 31) {
                        Resources resources2 = typedArrayObtainAttributes.getResources();
                        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
                        ThreadLocal threadLocal = k05.a;
                        try {
                            colorStateListA = k05.a(resources2, resources2.getXml(resourceId), theme);
                        } catch (Exception e) {
                            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                            colorStateListA = null;
                        }
                    } else {
                        colorStateListA = ColorStateList.valueOf(typedValue2.data);
                    }
                } else {
                    colorStateListA = null;
                }
                fa1Var.c(typedArrayObtainAttributes.getChangingConfigurations());
                jB = colorStateListA != null ? uq50.b(colorStateListA.getDefaultColor()) : vz4.j;
            }
        } else {
            jB = vz4.j;
        }
        int i13 = typedArrayObtainAttributes.getInt(6, -1);
        fa1Var.c(typedArrayObtainAttributes.getChangingConfigurations());
        if (i13 == -1) {
            i2 = 5;
        } else if (i13 == 3) {
            i2 = 3;
        } else if (i13 == 5) {
            i2 = 5;
        } else if (i13 != 9) {
            switch (i13) {
                case 14:
                    i2 = 13;
                    break;
                case 15:
                    i2 = 14;
                    break;
                case 16:
                    i2 = 12;
                    break;
                default:
                    i2 = 5;
                    break;
            }
        } else {
            i2 = 9;
        }
        float f3 = dimension / resources.getDisplayMetrics().density;
        float f4 = dimension2 / resources.getDisplayMetrics().density;
        typedArrayObtainAttributes.recycle();
        ArrayList arrayList = new ArrayList();
        qeg qegVar = new qeg(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        arrayList.add(qegVar);
        int i14 = 0;
        for (int i15 = 3; xmlResourceParser2.getEventType() != i11 && (xmlResourceParser2.getDepth() >= i11 || xmlResourceParser2.getEventType() != i15); i15 = 3) {
            XmlPullParser xmlPullParser = fa1Var.a;
            int i16 = i11;
            int eventType = xmlPullParser.getEventType();
            int i17 = i2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name != null) {
                    int iHashCode = name.hashCode();
                    f = f4;
                    wp wpVar = fa1Var.c;
                    if (iHashCode != -1649314686) {
                        f2 = fB;
                        if (iHashCode != 3433509) {
                            if (iHashCode == 98629247 && name.equals("group")) {
                                int[] iArr2 = ln1.b;
                                TypedArray typedArrayObtainAttributes2 = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr2) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                                fa1Var.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                float fB3 = fa1Var.b(typedArrayObtainAttributes2, "rotation", 5, 0.0f);
                                float f5 = typedArrayObtainAttributes2.getFloat(1, 0.0f);
                                fa1Var.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                float f6 = typedArrayObtainAttributes2.getFloat(2, 0.0f);
                                fa1Var.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                float fB4 = fa1Var.b(typedArrayObtainAttributes2, "scaleX", 3, 1.0f);
                                float fB5 = fa1Var.b(typedArrayObtainAttributes2, "scaleY", 4, 1.0f);
                                float fB6 = fa1Var.b(typedArrayObtainAttributes2, "translateX", 6, 0.0f);
                                float fB7 = fa1Var.b(typedArrayObtainAttributes2, "translateY", 7, 0.0f);
                                String string = typedArrayObtainAttributes2.getString(0);
                                fa1Var.c(typedArrayObtainAttributes2.getChangingConfigurations());
                                String str = string == null ? "" : string;
                                typedArrayObtainAttributes2.recycle();
                                arrayList.add(new qeg(str, fB3, f5, f6, fB4, fB5, fB6, fB7, qd20.a, 512));
                            }
                        } else if (name.equals("path")) {
                            int[] iArr3 = ln1.c;
                            if (theme == null) {
                                typedArrayObtainStyledAttributes2 = resources.obtainAttributes(attributeSetAsAttributeSet, iArr3);
                                i4 = 0;
                            } else {
                                i4 = 0;
                                typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr3, 0, 0);
                            }
                            fa1Var.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                                k530.l("No path data available");
                                return null;
                            }
                            String string2 = typedArrayObtainStyledAttributes2.getString(i4);
                            fa1Var.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            String str2 = string2 == null ? "" : string2;
                            String string3 = typedArrayObtainStyledAttributes2.getString(2);
                            fa1Var.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            List listA = string3 == null ? qd20.a : wp.a(wpVar, string3);
                            ih3 ih3VarA = fa1Var.a(typedArrayObtainStyledAttributes2, theme, "fillColor", 1);
                            float fB8 = fa1Var.b(typedArrayObtainStyledAttributes2, "fillAlpha", 12, 1.0f);
                            int i18 = !koy.c(xmlPullParser, "strokeLineCap") ? -1 : typedArrayObtainStyledAttributes2.getInt(8, -1);
                            fa1Var.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            if (i18 == 0) {
                                i5 = 0;
                            } else if (i18 == 1) {
                                i5 = 1;
                            } else if (i18 != 2) {
                                i5 = 0;
                            } else {
                                i5 = 2;
                            }
                            int i19 = !koy.c(xmlPullParser, "strokeLineJoin") ? -1 : typedArrayObtainStyledAttributes2.getInt(9, -1);
                            fa1Var.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            if (i19 != 0) {
                                if (i19 == 1) {
                                    i6 = 1;
                                } else if (i19 == 2) {
                                    i6 = 2;
                                }
                                float fB9 = fa1Var.b(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 4.0f);
                                ih3 ih3VarA2 = fa1Var.a(typedArrayObtainStyledAttributes2, theme, "strokeColor", 3);
                                float fB10 = fa1Var.b(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                                float fB11 = fa1Var.b(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                                float fB12 = fa1Var.b(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                                float fB13 = fa1Var.b(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                                float fB14 = fa1Var.b(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                                if (koy.c(xmlPullParser, "fillType")) {
                                    i7 = typedArrayObtainStyledAttributes2.getInt(13, 0);
                                } else {
                                    i7 = 0;
                                }
                                fa1Var.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                                typedArrayObtainStyledAttributes2.recycle();
                                shader = (Shader) ih3VarA.c;
                                i8 = ih3VarA.b;
                                if (shader == null && i8 == 0) {
                                    wrwVar = null;
                                } else if (shader != null) {
                                    wrwVar = nh60.j(shader);
                                } else {
                                    wrwVar = new wrw(uq50.b(i8));
                                }
                                shader2 = (Shader) ih3VarA2.c;
                                i9 = ih3VarA2.b;
                                if (shader2 != null && i9 == 0) {
                                    yl3Var = null;
                                } else {
                                    if (shader2 != null) {
                                        wrwVar2 = nh60.j(shader2);
                                    } else {
                                        wrwVar2 = new wrw(uq50.b(i9));
                                    }
                                    yl3Var = wrwVar2;
                                }
                                if (i7 == 0) {
                                    i10 = 0;
                                } else {
                                    i10 = 1;
                                }
                                ((qeg) u.f(1, arrayList)).j.add(new td20(str2, listA, i10, wrwVar, fB8, yl3Var, fB10, fB11, i5, i6, fB9, fB14, fB12, fB13));
                            }
                            i6 = 0;
                            float fB15 = fa1Var.b(typedArrayObtainStyledAttributes2, "strokeMiterLimit", 10, 4.0f);
                            ih3 ih3VarA3 = fa1Var.a(typedArrayObtainStyledAttributes2, theme, "strokeColor", 3);
                            float fB16 = fa1Var.b(typedArrayObtainStyledAttributes2, "strokeAlpha", 11, 1.0f);
                            float fB17 = fa1Var.b(typedArrayObtainStyledAttributes2, "strokeWidth", 4, 1.0f);
                            float fB18 = fa1Var.b(typedArrayObtainStyledAttributes2, "trimPathEnd", 6, 1.0f);
                            float fB19 = fa1Var.b(typedArrayObtainStyledAttributes2, "trimPathOffset", 7, 0.0f);
                            float fB110 = fa1Var.b(typedArrayObtainStyledAttributes2, "trimPathStart", 5, 0.0f);
                            if (koy.c(xmlPullParser, "fillType")) {
                                i7 = 0;
                            } else {
                                i7 = typedArrayObtainStyledAttributes2.getInt(13, 0);
                            }
                            fa1Var.c(typedArrayObtainStyledAttributes2.getChangingConfigurations());
                            typedArrayObtainStyledAttributes2.recycle();
                            shader = (Shader) ih3VarA.c;
                            i8 = ih3VarA.b;
                            if (shader == null) {
                                wrwVar = null;
                            } else if (shader != null) {
                                wrwVar = nh60.j(shader);
                            } else {
                                wrwVar = new wrw(uq50.b(i8));
                            }
                            shader2 = (Shader) ih3VarA3.c;
                            i9 = ih3VarA3.b;
                            if (shader2 != null) {
                                if (shader2 != null) {
                                    wrwVar2 = nh60.j(shader2);
                                } else {
                                    wrwVar2 = new wrw(uq50.b(i9));
                                }
                                yl3Var = wrwVar2;
                            } else {
                                yl3Var = null;
                            }
                            if (i7 == 0) {
                                i10 = 0;
                            } else {
                                i10 = 1;
                            }
                            ((qeg) u.f(1, arrayList)).j.add(new td20(str2, listA, i10, wrwVar, fB8, yl3Var, fB16, fB17, i5, i6, fB15, fB110, fB18, fB19));
                        }
                    } else {
                        f2 = fB;
                        fB2 = fB2;
                        if (name.equals("clip-path")) {
                            int[] iArr4 = ln1.d;
                            if (theme == null) {
                                typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr4);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr4, 0, 0);
                            }
                            fa1Var.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                            String string4 = typedArrayObtainStyledAttributes.getString(i3);
                            fa1Var.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                            String str3 = string4 == null ? "" : string4;
                            String string5 = typedArrayObtainStyledAttributes.getString(1);
                            fa1Var.c(typedArrayObtainStyledAttributes.getChangingConfigurations());
                            List listA2 = string5 == null ? qd20.a : wp.a(wpVar, string5);
                            typedArrayObtainStyledAttributes.recycle();
                            arrayList.add(new qeg(str3, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, listA2, 512));
                            i14++;
                        }
                    }
                } else {
                    f = f4;
                    f2 = fB;
                }
                fB2 = fB2;
            } else if (eventType == i15 && "group".equals(xmlPullParser.getName())) {
                int i20 = i14 + 1;
                int i21 = 0;
                while (i21 < i20) {
                    qeg qegVar2 = (qeg) arrayList.remove(arrayList.size() - 1);
                    ((qeg) u.f(i16, arrayList)).j.add(new pd20(qegVar2.a, qegVar2.b, qegVar2.c, qegVar2.d, qegVar2.e, qegVar2.f, qegVar2.g, qegVar2.h, qegVar2.i, qegVar2.j));
                    i21++;
                    i20 = i20;
                    i16 = 1;
                }
                f = f4;
                f2 = fB;
                fB2 = fB2;
                i14 = 0;
            } else {
                f = f4;
                f2 = fB;
                fB2 = fB2;
            }
            xmlResourceParser.next();
            xmlResourceParser2 = xmlResourceParser;
            fB2 = fB2;
            i2 = i17;
            f4 = f;
            fB = f2;
            i11 = 1;
        }
        int i22 = i2;
        float f7 = f4;
        float f8 = fB;
        float f9 = fB2;
        int i23 = i | fa1Var.b;
        while (arrayList.size() > 1) {
            qeg qegVar3 = (qeg) arrayList.remove(arrayList.size() - 1);
            ((qeg) u.f(1, arrayList)).j.add(new pd20(qegVar3.a, qegVar3.b, qegVar3.c, qegVar3.d, qegVar3.e, qegVar3.f, qegVar3.g, qegVar3.h, qegVar3.i, qegVar3.j));
        }
        return new seg(new reg(f3, f7, f8, f9, new pd20(qegVar.a, qegVar.b, qegVar.c, qegVar.d, qegVar.e, qegVar.f, qegVar.g, qegVar.h, qegVar.i, qegVar.j), jB, i22, z), i23);
    }

    public abstract void b();

    public abstract boolean c();

    public abstract boolean d();

    public abstract void f(boolean z);

    public abstract void g(boolean z);

    public abstract void h();

    public abstract void i();

    public CharSequence j(Context context) {
        context.getClass();
        if (this instanceof opy) {
            return "";
        }
        if (!(this instanceof ppy)) {
            k530.a();
            return null;
        }
        String string = context.getString(((ppy) this).a);
        string.getClass();
        return string;
    }
}
