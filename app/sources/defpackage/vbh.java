package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.inputmethod.ExtractedText;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.components.DependencyCycleException;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.ScreenCoordinate;
import io.ktor.http.LinkHeader;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class vbh {
    public static final pq8 b;
    public static final pq8 c;
    public static boolean f = true;
    public static final Object[] a = new Object[0];
    public static final pk5 d = new pk5(23);
    public static final Type[] e = new Type[0];

    static {
        byte b2 = 4;
        b = new pq8("REMOVED_TASK", b2);
        c = new pq8("CLOSED_EMPTY", b2);
    }

    public static final ceh A(Annotation annotation) {
        annotation.getClass();
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        clsAnnotationType.getClass();
        return tos.a.b(clsAnnotationType);
    }

    public static final w7i B(m7i m7iVar) {
        w7i w7iVar;
        zhf zhfVar;
        m7iVar.getClass();
        b92 b92Var = m7iVar.a;
        do {
            w7i w7iVar2 = (w7i) b92Var.b();
            if (w7iVar2 != null) {
                return w7iVar2;
            }
            yrx yrxVarF = ln1.f();
            pi9 pi9Var = pi9.a;
            zhfVar = boj.a;
            w7iVar = new w7i(m7iVar, f.d(yrxVarF, zhfVar.e));
        } while (!b92Var.a(w7iVar));
        ln1.f0(w7iVar, zhfVar.e, null, new ya0((Object) w7iVar, (Continuation) null, (byte) 6), 2);
        return w7iVar;
    }

    public static Type D(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return D(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return D(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static final Class E(ceh cehVar) {
        cehVar.getClass();
        Class clsS = ((ym4) cehVar).s();
        clsS.getClass();
        return clsS;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class F(ceh cehVar) {
        cehVar.getClass();
        Class clsS = ((ym4) cehVar).s();
        if (clsS.isPrimitive()) {
            String name = clsS.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsS;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class G(ceh cehVar) {
        cehVar.getClass();
        Class clsS = ((ym4) cehVar).s();
        if (clsS.isPrimitive()) {
            return clsS;
        }
        String name = clsS.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final ceh H(Class cls) {
        cls.getClass();
        return tos.a.b(cls);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:76:0x0182  */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0182, please report this as an issue */
    public static final qrh I(MapboxStyleManager mapboxStyleManager, String str) {
        Object objD;
        qrh e57Var;
        qrh gm4Var;
        mapboxStyleManager.getClass();
        str.getClass();
        v2y v2yVarB = myh.b(new nc0(mapboxStyleManager, str, (byte) 9));
        try {
            objD = doy.d(mapboxStyleManager.getStyleLayerProperty(str, LinkHeader.Parameters.Type));
        } catch (RuntimeException unused) {
            objD = null;
        }
        String str2 = (String) objD;
        if (str2 != null) {
            switch (str2) {
                case "circle":
                    gm4Var = new gm4(str, (String) v2yVarB.getValue());
                    e57Var = gm4Var;
                    break;
                case "custom":
                    e57Var = new e57(str, new hw5());
                    break;
                case "background":
                    e57Var = new py2(str, (byte) 0);
                    break;
                case "fill-extrusion":
                    gm4Var = new py2(str, (String) v2yVarB.getValue(), (byte) 2);
                    e57Var = gm4Var;
                    break;
                case "raster":
                    gm4Var = new py2(str, (String) v2yVarB.getValue(), (byte) 6);
                    e57Var = gm4Var;
                    break;
                case "symbol":
                    gm4Var = new ayx(str, (String) v2yVarB.getValue());
                    e57Var = gm4Var;
                    break;
                case "hillshade":
                    gm4Var = new py2(str, (String) v2yVarB.getValue(), (byte) 4);
                    e57Var = gm4Var;
                    break;
                case "sky":
                    e57Var = new py2(str, (byte) 8);
                    break;
                case "clip":
                    gm4Var = new py2(str, (String) v2yVarB.getValue(), (byte) 1);
                    e57Var = gm4Var;
                    break;
                case "fill":
                    gm4Var = new gyc(str, (String) v2yVarB.getValue());
                    e57Var = gm4Var;
                    break;
                case "line":
                    gm4Var = new xbi(str, (String) v2yVarB.getValue());
                    e57Var = gm4Var;
                    break;
                case "slot":
                    e57Var = new py2(str, (byte) 9);
                    break;
                case "model":
                    gm4Var = new py2(str, (String) v2yVarB.getValue(), (byte) 5);
                    e57Var = gm4Var;
                    break;
                case "raster-particle":
                    gm4Var = new py2(str, (String) v2yVarB.getValue(), (byte) 7);
                    e57Var = gm4Var;
                    break;
                case "heatmap":
                    gm4Var = new py2(str, (String) v2yVarB.getValue(), (byte) 3);
                    e57Var = gm4Var;
                    break;
                case "location-indicator":
                    e57Var = new o9j(str);
                    break;
                default:
                    MapboxLogger.logW("Mbgl-LayerUtils", "Layer type: " + str2 + " unknown.");
                    e57Var = null;
                    break;
            }
        } else {
            MapboxLogger.logW("Mbgl-LayerUtils", "Layer type: " + str2 + " unknown.");
            e57Var = null;
        }
        if (e57Var == null) {
            return null;
        }
        e57Var.b = mapboxStyleManager;
        e57Var.c = mapboxStyleManager.getStyleLayerProperties(str).getValue();
        return e57Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    public static byte[] K(Context context, String str) {
        MessageDigest messageDigest;
        PackageInfo packageInfoC = va30.a(context).c(64, str);
        Signature[] signatureArr = packageInfoC.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            for (int i = 0; i < 2; i++) {
                try {
                    messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        if (messageDigest != null) {
                            return messageDigest.digest(packageInfoC.signatures[0].toByteArray());
                        }
                    }
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            messageDigest = null;
            if (messageDigest != null) {
                return messageDigest.digest(packageInfoC.signatures[0].toByteArray());
            }
        }
        return null;
    }

    public static Type L(int i, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i >= 0 && i < actualTypeArguments.length) {
            Type type = actualTypeArguments[i];
            return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
        }
        StringBuilder sbO = fbu.o(i, "Index ", " not in range [0,");
        sbO.append(actualTypeArguments.length);
        sbO.append(") for ");
        sbO.append(parameterizedType);
        throw new IllegalArgumentException(sbO.toString());
    }

    public static final int M(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                k530.l("Step is zero.");
                return 0;
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    public static Class N(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            qfu.e();
            return null;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) N(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return N(((WildcardType) type).getUpperBounds()[0]);
        }
        StringBuilder sb = new StringBuilder("Expected a Class, ParameterizedType, or GenericArrayType, but <");
        sb.append(type);
        ea20.m(sb, "> is of type ", type.getClass().getName());
        return null;
    }

    public static Type O(Type type, Class cls) {
        if (Map.class.isAssignableFrom(cls)) {
            return c0(type, cls, D(type, cls, Map.class));
        }
        qfu.e();
        return null;
    }

    public static boolean P(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof GenericArrayType) {
                return P(((GenericArrayType) type).getGenericComponentType());
            }
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            ea20.i("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
            return false;
        }
        for (Type type2 : ((ParameterizedType) type).getActualTypeArguments()) {
            if (P(type2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Q(Annotation[] annotationArr, Class cls) {
        for (Annotation annotation : annotationArr) {
            if (cls.isInstance(annotation)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0031  */
    /* JADX WARN: Code duplicated, block: B:26:0x003b  */
    public static boolean R(n6t n6tVar, kbt kbtVar) {
        String strF;
        n6tVar.getClass();
        int i = kbtVar.e;
        if (i != 200 && i != 410 && i != 414 && i != 501 && i != 203 && i != 204) {
            if (i == 307) {
                strF = kbtVar.g.f("Expires");
                if (strF == null) {
                    strF = null;
                }
                if (strF == null && kbtVar.a().c == -1 && !kbtVar.a().f && !kbtVar.a().e) {
                    return false;
                }
            } else if (i != 308 && i != 404 && i != 405) {
                switch (i) {
                    case 300:
                    case 301:
                        break;
                    case 302:
                        strF = kbtVar.g.f("Expires");
                        if (strF == null) {
                            strF = null;
                        }
                        if (strF == null) {
                            return false;
                        }
                        break;
                    default:
                        return false;
                }
            }
        }
        return (kbtVar.a().b || n6tVar.a().b) ? false : true;
    }

    public static final o7l S(o7l o7lVar, y3e y3eVar) {
        return o7lVar.d(new iuh(y3eVar));
    }

    public static final ymw T(ArrayList arrayList) {
        ymw ymwVar = new ymw();
        for (Object obj : arrayList) {
            kuk kukVar = (kuk) obj;
            if (kukVar != null && kukVar != juk.b) {
                ymwVar.add(obj);
            }
        }
        return ymwVar;
    }

    public static float U(float f2, float[] fArr, float[] fArr2) {
        float f3;
        float f4;
        float f5;
        float fAbs = Math.abs(f2);
        float fSignum = Math.signum(f2);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        int i2 = i - 1;
        float f6 = 0.0f;
        if (i2 >= fArr.length - 1) {
            float f7 = fArr[fArr.length - 1];
            float f8 = fArr2[fArr.length - 1];
            if (f7 == 0.0f) {
                return 0.0f;
            }
            return (f8 / f7) * f2;
        }
        if (i2 == -1) {
            f3 = fArr[0];
            f4 = fArr2[0];
            f5 = 0.0f;
        } else {
            float f9 = fArr[i2];
            f3 = fArr[i];
            f6 = fArr2[i2];
            f4 = fArr2[i];
            f5 = f9;
        }
        return b3j.v(f6, f4, f5, f3, fAbs) * fSignum;
    }

    public static IllegalArgumentException V(Method method, Exception exc, String str, Object... objArr) {
        StringBuilder sbV = d6e.v(String.format(str, objArr), "\n    for method ");
        sbV.append(method.getDeclaringClass().getSimpleName());
        sbV.append(".");
        sbV.append(method.getName());
        return new IllegalArgumentException(sbV.toString(), exc);
    }

    public static void W(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static vkf X(Map map) {
        map.getClass();
        String[] strArr = new String[map.size() * 2];
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String string = StringsKt.r0(str).toString();
            String string2 = StringsKt.r0(str2).toString();
            l(string);
            n(string2, string);
            strArr[i] = string;
            strArr[i + 1] = string2;
            i += 2;
        }
        return new vkf(strArr);
    }

    public static vkf Y(String... strArr) {
        if (strArr.length % 2 != 0) {
            k530.l("Expected alternating header names and values");
            return null;
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr2[i2];
            if (str == null) {
                k530.l("Headers cannot be null");
                return null;
            }
            strArr2[i2] = StringsKt.r0(str).toString();
        }
        int iM = M(0, strArr2.length - 1, 2);
        if (iM >= 0) {
            while (true) {
                String str2 = strArr2[i];
                String str3 = strArr2[i + 1];
                l(str2);
                n(str3, str2);
                if (i == iM) {
                    break;
                }
                i += 2;
            }
        }
        return new vkf(strArr2);
    }

    public static IllegalArgumentException Z(Method method, int i, String str, Object... objArr) {
        return V(method, null, u.j(str, " (", zeq.b.c(method, i), ")"), objArr);
    }

    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "returnType";
                break;
            case 3:
                objArr[0] = "valueParameters";
                break;
            case 4:
                objArr[0] = "typeParameters";
                break;
            case 5:
                objArr[0] = "descriptor";
                break;
            case 6:
                objArr[0] = "signatureErrors";
                break;
            default:
                objArr[0] = "method";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
        if (i == 5 || i == 6) {
            objArr[2] = "reportSignatureErrors";
        } else {
            objArr[2] = "resolvePropagatedSignature";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static IllegalArgumentException a0(Method method, Exception exc, int i, String str, Object... objArr) {
        return V(method, exc, u.j(str, " (", zeq.b.c(method, i), ")"), objArr);
    }

    public static final void b(MapboxStyleManager mapboxStyleManager, qrh qrhVar, String str) {
        qrhVar.c(mapboxStyleManager, new LayerPosition(str, null, null));
    }

    public static final tb3 b0(RecyclerView recyclerView) {
        recyclerView.getClass();
        y.a("HorizontalMarginDebug", "decorator count " + recyclerView.getItemDecorationCount());
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            sjs sjsVarQ = recyclerView.Q(i);
            sjsVarQ.getClass();
            if (sjsVarQ instanceof tb3) {
                recyclerView.g0(sjsVarQ);
                y.a("HorizontalMarginDebug", "found existing decorator");
                return (tb3) sjsVarQ;
            }
        }
        y.a("HorizontalMarginDebug", "creating new decorator");
        return new tb3(0, null, null);
    }

    public static final void c(MapboxStyleManager mapboxStyleManager, qrh qrhVar, String str) {
        mapboxStyleManager.getClass();
        qrhVar.c(mapboxStyleManager, new LayerPosition(null, str, null));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    public static Type c0(Type type, Class cls, Type type2) {
        Type type3;
        Type type4 = type2;
        while (true) {
            int i = 0;
            if (!(type4 instanceof TypeVariable)) {
                if (type4 instanceof Class) {
                    Class cls2 = (Class) type4;
                    if (cls2.isArray()) {
                        Class<?> componentType = cls2.getComponentType();
                        Type typeC0 = c0(type, cls, componentType);
                        return componentType == typeC0 ? cls2 : new cb20(typeC0);
                    }
                }
                if (type4 instanceof GenericArrayType) {
                    GenericArrayType genericArrayType = (GenericArrayType) type4;
                    Type genericComponentType = genericArrayType.getGenericComponentType();
                    Type typeC1 = c0(type, cls, genericComponentType);
                    return genericComponentType == typeC1 ? genericArrayType : new cb20(typeC1);
                }
                if (type4 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type4;
                    Type ownerType = parameterizedType.getOwnerType();
                    Type typeC2 = c0(type, cls, ownerType);
                    boolean z = typeC2 != ownerType;
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    int length = actualTypeArguments.length;
                    while (i < length) {
                        Type typeC3 = c0(type, cls, actualTypeArguments[i]);
                        if (typeC3 != actualTypeArguments[i]) {
                            if (!z) {
                                actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                z = true;
                            }
                            actualTypeArguments[i] = typeC3;
                        }
                        i++;
                    }
                    return z ? new db20(typeC2, parameterizedType.getRawType(), actualTypeArguments) : parameterizedType;
                }
                boolean z2 = type4 instanceof WildcardType;
                Type type5 = type4;
                if (z2) {
                    WildcardType wildcardType = (WildcardType) type4;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type typeC4 = c0(type, cls, lowerBounds[0]);
                        type5 = wildcardType;
                        if (typeC4 != lowerBounds[0]) {
                            return new eb20(new Type[]{Object.class}, new Type[]{typeC4});
                        }
                    } else {
                        type5 = wildcardType;
                        if (upperBounds.length == 1) {
                            Type typeC5 = c0(type, cls, upperBounds[0]);
                            type5 = wildcardType;
                            if (typeC5 != upperBounds[0]) {
                                return new eb20(new Type[]{typeC5}, e);
                            }
                        }
                    }
                }
                return type5;
            }
            TypeVariable typeVariable = (TypeVariable) type4;
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls3 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls3 == null) {
                type3 = typeVariable;
            } else {
                Type typeD = D(type, cls, cls3);
                if (typeD instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls3.getTypeParameters();
                    while (true) {
                        if (i >= typeParameters.length) {
                            ea20.f();
                            return null;
                        }
                        if (typeVariable.equals(typeParameters[i])) {
                            type3 = ((ParameterizedType) typeD).getActualTypeArguments()[i];
                            break;
                        }
                        i++;
                    }
                } else {
                    type3 = typeVariable;
                }
            }
            if (type3 == typeVariable) {
                return type3;
            }
            type4 = type3;
        }
    }

    public static final void d(MapboxMap mapboxMap, qrh qrhVar, LayerPosition layerPosition) {
        mapboxMap.getClass();
        qrhVar.getClass();
        qrhVar.b = mapboxMap;
        String str = (String) qrhVar.b(mapboxMap, layerPosition).getError();
        if (str != null) {
            throw new MapboxStyleException("Add persistent layer failed: ".concat(str));
        }
    }

    public static final Typeface d0(Typeface typeface, frd frdVar, Context context) {
        ThreadLocal threadLocal = d510.a;
        if (typeface == null) {
            return null;
        }
        if (frdVar.a.isEmpty()) {
            return typeface;
        }
        ThreadLocal threadLocal2 = d510.a;
        Paint paint = (Paint) threadLocal2.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal2.set(paint);
        }
        paint.setFontVariationSettings(null);
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(t41.u(frdVar, context));
        return paint.getTypeface();
    }

    public static final uhl e(boolean z, boolean z2, lgl lglVar, mr8 mr8Var, float f2, float f3, rk5 rk5Var, int i) {
        long j;
        w5x w5xVarN0;
        w5x w5xVarN1;
        uhl uhlVarT = jq6.t(lglVar, rk5Var, (i >> 6) & 14);
        wce wceVar = (wce) rk5Var;
        wceVar.F0(998675979);
        uhl uhlVarT2 = jq6.t(lglVar, wceVar, ((i & 8190) >> 6) & 14);
        if (!z) {
            j = mr8Var.h;
        } else if (z2) {
            j = mr8Var.g;
        } else {
            j = ((Boolean) uhlVarT2.getValue()).booleanValue() ? mr8Var.e : mr8Var.f;
        }
        long j2 = j;
        if (z) {
            wceVar.F0(318120148);
            w5xVarN0 = qgw.a(j2, uq50.o0(150, 0, null, 6), null, wceVar, 48, 12);
            wceVar.C();
        } else {
            wceVar.F0(318223006);
            w5xVarN0 = al6.N0(new vz4(j2), wceVar);
            wceVar.C();
        }
        wceVar.C();
        float f4 = ((Boolean) uhlVarT.getValue()).booleanValue() ? f2 : f3;
        if (z) {
            wceVar.F0(1361082574);
            w5xVarN1 = ub1.a(f4, uq50.o0(150, 0, null, 6), null, wceVar, 48, 12);
            wceVar.C();
        } else {
            wceVar.F0(1361186796);
            w5xVarN1 = al6.N0(new fp9(f3), wceVar);
            wceVar.C();
        }
        return al6.N0(new ug3(((fp9) w5xVarN1.getValue()).b, new wrw(((vz4) w5xVarN0.getValue()).a)), rk5Var);
    }

    public static void e0(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static final void f(RecyclerView recyclerView, float f2) {
        recyclerView.getClass();
        y.a("HorizontalMarginDebug", "setting end margin: " + f2);
        tb3 tb3VarB0 = b0(recyclerView);
        y.a("HorizontalMarginDebug", "decorator is " + tb3VarB0);
        tb3 tb3VarE = tb3.e(tb3VarB0, null, Integer.valueOf((int) f2), 0, 5);
        y.a("HorizontalMarginDebug", "decorator is now " + tb3VarE);
        recyclerView.i(tb3VarE);
        recyclerView.S();
    }

    public static final Object[] f0(Collection collection) {
        collection.getClass();
        int size = collection.size();
        Object[] objArr = a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i2);
            }
            i = i2;
        }
    }

    public static final void g(RecyclerView recyclerView, float f2) {
        recyclerView.getClass();
        y.a("HorizontalMarginDebug", "setting margin: " + f2);
        tb3 tb3VarB0 = b0(recyclerView);
        y.a("HorizontalMarginDebug", "decorator is " + tb3VarB0);
        tb3 tb3VarE = tb3.e(tb3VarB0, null, null, (int) f2, 3);
        y.a("HorizontalMarginDebug", "decorator is now " + tb3VarE);
        recyclerView.i(tb3VarE);
        recyclerView.S();
    }

    public static final Object[] g0(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        collection.getClass();
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static final void h(RecyclerView recyclerView, float f2) {
        recyclerView.getClass();
        y.a("HorizontalMarginDebug", "setting start margin: " + f2);
        tb3 tb3VarB0 = b0(recyclerView);
        y.a("HorizontalMarginDebug", "decorator is " + tb3VarB0);
        tb3 tb3VarE = tb3.e(tb3VarB0, Integer.valueOf((int) f2), null, 0, 6);
        y.a("HorizontalMarginDebug", "decorator is now " + tb3VarE);
        recyclerView.i(tb3VarE);
        recyclerView.S();
    }

    public static final ExtractedText h0(vly vlyVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = vlyVar.a.c;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = vlyVar.b;
        extractedText.selectionStart = tny.f(j);
        extractedText.selectionEnd = tny.e(j);
        extractedText.flags = !StringsKt.M(vlyVar.a.c, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final i1s i(ygw ygwVar) {
        ygwVar.getClass();
        return new i1s(ygwVar);
    }

    public static String i0(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static final j1s j(tsw tswVar) {
        tswVar.getClass();
        return new j1s(tswVar);
    }

    public static void j0(Context context, Executor executor, hdr hdrVar, boolean z) {
        boolean zP;
        boolean z2;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z3 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z2 = j == packageInfo.lastUpdateTime;
                            if (z2) {
                                hdrVar.i(2, null);
                            }
                        } catch (Throwable th) {
                            try {
                                dataInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (IOException unused) {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    ser.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            cf7 cf7Var = new cf7(assets, executor, hdrVar, name, new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof"));
            if (cf7Var.e()) {
                cf7 cf7VarK = cf7Var.k();
                cf7VarK.n();
                zP = cf7VarK.p();
                if (zP) {
                    W(packageInfo, filesDir);
                }
            } else {
                zP = false;
            }
            if (zP && z) {
                z3 = true;
            }
            ser.c(context, z3);
        } catch (PackageManager.NameNotFoundException e2) {
            hdrVar.i(7, e2);
            ser.c(context, false);
        }
    }

    public static final rie k(MapboxMap mapboxMap, eek eekVar) {
        eekVar.getClass();
        int i = eekVar.a;
        double d2 = eekVar.d;
        vie vieVarQ = tsi.Q(mapboxMap.coordinateForPixel(new ScreenCoordinate((((double) mapboxMap.getSize().getWidth()) - 1.0d) - d2, ((double) i) + 0.0d)));
        double d3 = ((double) eekVar.c) + 0.0d;
        vie vieVarQ2 = tsi.Q(mapboxMap.coordinateForPixel(new ScreenCoordinate(d3, ((double) i) + 0.0d)));
        double d4 = eekVar.b;
        return new rie(vieVarQ2, vieVarQ, tsi.Q(mapboxMap.coordinateForPixel(new ScreenCoordinate(d3, (((double) mapboxMap.getSize().getHeight()) - 1.0d) - d4))), tsi.Q(mapboxMap.coordinateForPixel(new ScreenCoordinate((((double) mapboxMap.getSize().getWidth()) - 1.0d) - d2, (((double) mapboxMap.getSize().getHeight()) - 1.0d) - d4))));
    }

    public static void l(String str) {
        if (str.length() <= 0) {
            k530.l("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                wg3.l(ua20.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                return;
            }
        }
    }

    public static void m(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            qfu.e();
        }
    }

    public static void n(String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                wg3.l(ua20.i("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i), str2).concat(ua20.q(str2) ? "" : ": ".concat(str)));
                return;
            }
        }
    }

    public static final void o(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                lza.a(th, th2);
            }
        }
    }

    public static final Collection p(Collection collection, Collection collection2) {
        collection2.getClass();
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    public static StaticLayout q(CharSequence charSequence, TextPaint textPaint, int i, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, boolean z, int i6, int i7, int i8, int i9) {
        if (i2 < 0) {
            hmg.a("invalid start value");
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            hmg.a("invalid end value");
        }
        if (i3 < 0) {
            hmg.a("invalid maxLines value");
        }
        if (i < 0) {
            hmg.a("invalid width value");
        }
        if (i4 < 0) {
            hmg.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i2, textPaint, i);
        builderObtain.setTextDirection(textDirectionHeuristic);
        builderObtain.setAlignment(alignment);
        builderObtain.setMaxLines(i3);
        builderObtain.setEllipsize(truncateAt);
        builderObtain.setEllipsizedWidth(i4);
        builderObtain.setLineSpacing(0.0f, 1.0f);
        builderObtain.setIncludePad(z);
        builderObtain.setBreakStrategy(i6);
        builderObtain.setHyphenationFrequency(i9);
        builderObtain.setIndents(null, null);
        builderObtain.setJustificationMode(i5);
        builderObtain.setUseLineSpacingFromFallbacks(true);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            q6c.v(builderObtain, i7, i8);
        }
        if (i10 >= 35) {
            vz9.a(builderObtain);
        }
        return builderObtain.build();
    }

    public static void r(ArrayList arrayList) {
        int i;
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            yf5 yf5Var = (yf5) it.next();
            nw7 nw7Var = new nw7(yf5Var);
            for (ftr ftrVar : yf5Var.b) {
                boolean z = yf5Var.e;
                ow7 ow7Var = new ow7(ftrVar, z);
                if (!map.containsKey(ow7Var)) {
                    map.put(ow7Var, new HashSet());
                }
                Set set = (Set) map.get(ow7Var);
                if (!set.isEmpty() && !z) {
                    i1f.w("Multiple components provide ", ftrVar, ".");
                    return;
                }
                set.add(nw7Var);
            }
        }
        Iterator it2 = map.values().iterator();
        while (true) {
            i = 0;
            if (!it2.hasNext()) {
                break;
            }
            for (nw7 nw7Var2 : (Set) it2.next()) {
                for (p39 p39Var : nw7Var2.a.c) {
                    if (p39Var.c == 0) {
                        Set<nw7> set2 = (Set) map.get(new ow7(p39Var.a, p39Var.b == 2));
                        if (set2 != null) {
                            for (nw7 nw7Var3 : set2) {
                                nw7Var2.b.add(nw7Var3);
                                nw7Var3.c.add(nw7Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet<nw7> hashSet = new HashSet();
        Iterator it3 = map.values().iterator();
        while (it3.hasNext()) {
            hashSet.addAll((Set) it3.next());
        }
        HashSet hashSet2 = new HashSet();
        for (nw7 nw7Var4 : hashSet) {
            if (nw7Var4.c.isEmpty()) {
                hashSet2.add(nw7Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            nw7 nw7Var5 = (nw7) hashSet2.iterator().next();
            hashSet2.remove(nw7Var5);
            i++;
            for (nw7 nw7Var6 : nw7Var5.b) {
                nw7Var6.c.remove(nw7Var5);
                if (nw7Var6.c.isEmpty()) {
                    hashSet2.add(nw7Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (nw7 nw7Var7 : hashSet) {
            if (!nw7Var7.c.isEmpty() && !nw7Var7.b.isEmpty()) {
                arrayList2.add(nw7Var7.a);
            }
        }
        throw new DependencyCycleException(arrayList2);
    }

    public static boolean s(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return s(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static final x9l t(z9l z9lVar, jn4 jn4Var) {
        z9lVar.getClass();
        jn4Var.getClass();
        do4 do4VarU = u(z9lVar, jn4Var);
        if (do4VarU instanceof x9l) {
            return (x9l) do4VarU;
        }
        return null;
    }

    public static final do4 u(z9l z9lVar, jn4 jn4Var) {
        z9lVar.getClass();
        jn4Var.getClass();
        if (z9lVar.q(a930.h) != null) {
            rbc.f();
            return null;
        }
        l1i l1iVarI = z9lVar.I(jn4Var.a);
        fvd fvdVar = jn4Var.b.a;
        fvdVar.getClass();
        List listF = fvd.f(fvdVar);
        do4 do4VarC = l1iVarI.i.c((ckl) CollectionsKt.U(listF), y3n.FROM_DESERIALIZATION);
        if (do4VarC != null) {
            for (ckl cklVar : listF.subList(1, listF.size())) {
                if (do4VarC instanceof x9l) {
                    do4 do4VarC2 = ((x9l) do4VarC).g0().c(cklVar, y3n.FROM_DESERIALIZATION);
                    do4VarC = do4VarC2 instanceof x9l ? (x9l) do4VarC2 : null;
                    if (do4VarC != null) {
                    }
                }
            }
            return do4VarC;
        }
        return null;
    }

    public static final x9l v(z9l z9lVar, jn4 jn4Var, q3y q3yVar) {
        z9lVar.getClass();
        jn4Var.getClass();
        q3yVar.getClass();
        x9l x9lVarT = t(z9lVar, jn4Var);
        return x9lVarT != null ? x9lVarT : q3yVar.B(jn4Var, zlv.r(zlv.o(vlv.e(jn4Var, s1d.b), a29.A)));
    }

    public static final int w(int i, List list) {
        int i2;
        byte b2;
        int i3 = ((j2p) CollectionsKt.d0(list)).c;
        if (i > ((j2p) CollectionsKt.d0(list)).c) {
            hmg.a("Index " + i + " should be less or equal than last line's end " + i3);
        }
        int size = list.size() - 1;
        int i4 = 0;
        while (true) {
            if (i4 > size) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + size) >>> 1;
            j2p j2pVar = (j2p) list.get(i2);
            if (j2pVar.b > i) {
                b2 = 1;
            } else {
                b2 = j2pVar.c <= i ? (byte) -1 : (byte) 0;
            }
            if (b2 >= 0) {
                if (b2 <= 0) {
                    break;
                }
                size = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 >= 0 && i2 < list.size()) {
            return i2;
        }
        StringBuilder sbO = fbu.o(i2, "Found paragraph index ", " should be in range [0, ");
        sbO.append(list.size());
        sbO.append(").\nDebug info: index=");
        sbO.append(i);
        sbO.append(", paragraphs=[");
        sbO.append(ioi.b(31, null, list, new j0b((byte) 17)));
        sbO.append(']');
        hmg.a(sbO.toString());
        return i2;
    }

    public static final int x(int i, List list) {
        byte b2;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            j2p j2pVar = (j2p) list.get(i3);
            if (j2pVar.d > i) {
                b2 = 1;
            } else {
                b2 = j2pVar.e <= i ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int y(ArrayList arrayList, float f2) {
        byte b2;
        if (f2 <= 0.0f) {
            return 0;
        }
        if (f2 >= ((j2p) CollectionsKt.d0(arrayList)).g) {
            return arrayList.size() - 1;
        }
        int size = arrayList.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            j2p j2pVar = (j2p) arrayList.get(i2);
            if (j2pVar.f > f2) {
                b2 = 1;
            } else {
                b2 = j2pVar.g <= f2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i = i2 + 1;
            } else {
                if (b2 <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final void z(ArrayList arrayList, long j, Function1 function1) {
        int size = arrayList.size();
        for (int iW = w(tny.f(j), arrayList); iW < size; iW++) {
            j2p j2pVar = (j2p) arrayList.get(iW);
            if (j2pVar.b >= tny.e(j)) {
                return;
            }
            if (j2pVar.b != j2pVar.c) {
                function1.invoke(j2pVar);
            }
        }
    }

    public String C() {
        return null;
    }

    public String J() {
        return null;
    }
}
