package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.net.Uri;
import android.text.format.DateFormat;
import android.util.Range;
import android.view.Surface;
import android.view.Window;
import androidx.compose.foundation.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.y;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.internal.measurement.zzjc$zzb;
import com.google.android.material.timepicker.MaterialTimePicker;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.impl.km.InconsistentKotlinMetadataException;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ml6 {
    public static final fzq e;
    public static final fzq f;
    public static final fzq g;
    public static final fzq h;
    public static final fzq i;
    public static final gh5 a = new gh5(false, 901682702, new rh5(21));
    public static final gh5 b = new gh5(false, -68553390, new zh5(24));
    public static final gh5 c = new gh5(false, -1291325615, new hi5(26));
    public static final jcw d = new jcw(null);
    public static final v540 j = new v540((byte) 12);

    static {
        byte b2 = 19;
        e = new fzq(new lus((byte) 12), new gru((byte) 2), b2);
        f = new fzq(new lus(HttpConstants.CR), new gru((byte) 3), b2);
        g = new fzq(new lus((byte) 14), new gru((byte) 4), b2);
        h = new fzq(new lus((byte) 15), new gru((byte) 5), b2);
        i = new fzq(new lus((byte) 16), new gru((byte) 6), b2);
    }

    public static kcw A(Type type, peh pehVar, List list, boolean z) {
        return new kcw(pehVar, list, z, new hlg(y9a.b), null, false, false, false, null, new kl6(type, (byte) 3));
    }

    public static final kcw B(kcw kcwVar, Type type) {
        cgl cglVarA;
        peh pehVar = kcwVar.c;
        ceh cehVar = pehVar instanceof ceh ? (ceh) pehVar : null;
        if (cehVar == null || (cglVarA = fp3.a(cehVar)) == null) {
            return null;
        }
        return new kcw(kcwVar.c, kcwVar.d, kcwVar.e, new hlg(y9a.b), null, false, false, false, cglVarA, new kl6(type, (byte) 3));
    }

    public static String C(long j2, String str, String str2, int i2) {
        return new oeg(str, "maps/" + j2 + "/photos/carousel/" + i2, beg.c, tdg.b, str2, false, null, false, false, false, null, null, null, null, null, 64992).p;
    }

    public static Object D(Class cls, Object obj) {
        if (obj instanceof dhe) {
            return cls.cast(obj);
        }
        if (obj instanceof ehe) {
            return D(cls, ((ehe) obj).C());
        }
        throw new IllegalStateException("Given component holder " + obj.getClass() + " does not implement " + dhe.class + " or " + ehe.class);
    }

    public static final grd E() {
        grd grdVar = grd.c;
        return grd.e;
    }

    public static final int F(int i2, grd grdVar) {
        grd grdVar2 = grd.c;
        boolean z = grdVar.compareTo(grd.e) >= 0;
        boolean z2 = i2 == 1;
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    public static final xk4 G(t60 t60Var) {
        xk4 xk4Var;
        t60Var.getClass();
        Iterator it = t60Var.m.iterator();
        do {
            xk4Var = null;
            if (!it.hasNext()) {
                break;
            }
            b80 b80Var = (b80) it.next();
            if (b80Var instanceof xk4) {
                xk4Var = (xk4) b80Var;
            }
        } while (xk4Var == null);
        return xk4Var;
    }

    public static final lgh I(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (ieh) tos.a.b((Class) genericDeclaration);
        }
        boolean z = false;
        Object obj = null;
        if (genericDeclaration instanceof Constructor) {
            Class declaringClass = ((Constructor) genericDeclaration).getDeclaringClass();
            declaringClass.getClass();
            ieh iehVar = (ieh) tos.a.b(declaringClass);
            Iterator it = iehVar.h().iterator();
            Object obj2 = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z) {
                        break;
                    }
                    obj = obj2;
                    break;
                }
                Object next = it.next();
                if (Intrinsics.f(d3j.J((dfh) next), genericDeclaration)) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next;
                }
            }
            x5h x5hVar = (x5h) obj;
            if (x5hVar != null) {
                return x5hVar;
            }
            StringBuilder sb = new StringBuilder("Constructor ");
            sb.append(genericDeclaration);
            sb.append(" is not found in ");
            sb.append(iehVar);
            String strB0 = CollectionsKt.b0(iehVar.h(), "\n", null, null, f6.B, 30);
            sb.append(":\n");
            sb.append(strB0);
            throw new zo6(sb.toString());
        }
        if (!(genericDeclaration instanceof Method)) {
            oa6.h("Unsupported container of a type parameter: ", genericDeclaration, " (", typeVariable);
            return null;
        }
        Class<?> declaringClass2 = ((Method) genericDeclaration).getDeclaringClass();
        declaringClass2.getClass();
        ieh iehVar2 = (ieh) tos.a.b(declaringClass2);
        Iterator it2 = cvt.v(iehVar2).iterator();
        Object obj3 = null;
        while (true) {
            if (!it2.hasNext()) {
                if (!z) {
                    break;
                }
                obj = obj3;
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.f(d3j.L((dfh) next2), genericDeclaration)) {
                if (z) {
                    break;
                }
                z = true;
                obj3 = next2;
            }
        }
        z5h z5hVar = (z5h) obj;
        if (z5hVar != null) {
            return z5hVar;
        }
        StringBuilder sb2 = new StringBuilder("Method ");
        sb2.append(genericDeclaration);
        sb2.append(" is not found in ");
        sb2.append(iehVar2);
        String strB1 = CollectionsKt.b0(cvt.v(iehVar2), "\n", null, null, f6.v, 30);
        sb2.append(":\n");
        sb2.append(strB1);
        throw new zo6(sb2.toString());
    }

    public static final boolean J(Member member) {
        member.getClass();
        if (!(member instanceof Method)) {
            return false;
        }
        Method method = (Method) member;
        if (!method.getDeclaringClass().isEnum() || !Modifier.isStatic(method.getModifiers())) {
            return false;
        }
        if (Intrinsics.f(method.getName(), "values") && method.getParameterTypes().length == 0) {
            return true;
        }
        if (!Intrinsics.f(method.getName(), CoreConstants.VALUE_OF)) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        parameterTypes.getClass();
        return Intrinsics.f(w52.N(parameterTypes), String.class);
    }

    public static final boolean K(ceh cehVar) {
        cehVar.getClass();
        return !Intrinsics.f(vbh.E(cehVar).getCanonicalName(), cehVar.t());
    }

    public static wuc L(JSONObject jSONObject) {
        jSONObject.getClass();
        String strOptString = jSONObject.optString("name");
        if (bb20.c0(strOptString)) {
            return null;
        }
        strOptString.getClass();
        List listSplit$default = StringsKt__StringsKt.split$default(strOptString, new String[]{"|"}, false, 0, 6, null);
        if (listSplit$default.size() != 2) {
            return null;
        }
        String str = (String) CollectionsKt.U(listSplit$default);
        String str2 = (String) CollectionsKt.d0(listSplit$default);
        if (bb20.c0(str) || bb20.c0(str2)) {
            return null;
        }
        String strOptString2 = jSONObject.optString(RtspHeaders.Values.URL);
        if (!bb20.c0(strOptString2)) {
            Uri.parse(strOptString2);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("versions");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            int[] iArr = new int[length];
            if (length > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    int i4 = -1;
                    int iOptInt = jSONArrayOptJSONArray.optInt(i2, -1);
                    if (iOptInt == -1) {
                        String strOptString3 = jSONArrayOptJSONArray.optString(i2);
                        if (!bb20.c0(strOptString3)) {
                            try {
                                strOptString3.getClass();
                                i4 = Integer.parseInt(strOptString3);
                            } catch (NumberFormatException unused) {
                                y8c y8cVar = y8c.a;
                            }
                            iOptInt = i4;
                        }
                    }
                    iArr[i2] = iOptInt;
                    if (i3 >= length) {
                        break;
                    }
                    i2 = i3;
                }
            }
        }
        return new wuc(str, str2, false);
    }

    public static nie M(Metadata metadata) {
        String string;
        if (metadata.mv().length == 0) {
            k530.l("Provided Metadata instance does not have metadataVersion in it and therefore is malformed and cannot be read.");
            return null;
        }
        b3l b3lVar = new b3l(metadata.mv(), (metadata.xi() & 8) != 0);
        boolean zA = b3lVar.a(1, 1, 0);
        if (!zA) {
            if (zA) {
                StringBuilder sb = new StringBuilder("while maximum supported version is ");
                sb.append(b3lVar.f ? b3l.g : b3l.h);
                sb.append(". To support newer versions, update the kotlin-metadata-jvm library.");
                string = sb.toString();
            } else {
                string = "while minimum supported version is 1.1.0 (Kotlin 1.0).";
            }
            ea20.i("Provided Metadata instance has version ", b3lVar, ", ", string);
            return null;
        }
        try {
            int iK = metadata.k();
            if (iK == 1) {
                return new clh(metadata);
            }
            if (iK == 2) {
                return new dlh(metadata);
            }
            if (iK == 3) {
                return new glh(metadata);
            }
            if (iK != 4) {
                if (iK == 5) {
                    return new flh(metadata);
                }
                glh glhVar = new glh();
                new nch(metadata.mv());
                metadata.xi();
                return glhVar;
            }
            List listC = t52.c(metadata.d1());
            new nch(metadata.mv());
            metadata.xi();
            listC.getClass();
            elh elhVar = new elh();
            elhVar.j = listC;
            return elhVar;
        } catch (Throwable th) {
            if ((th instanceof IllegalArgumentException) || (th instanceof VirtualMachineError) || (th instanceof ThreadDeath)) {
                throw th;
            }
            throw new InconsistentKotlinMetadataException("Exception occurred when reading Kotlin metadata", th);
        }
    }

    public static final q3i N(muo muoVar, String str) {
        return new q3i(muoVar.a, muoVar.b, new dn10(str, muoVar.c, muoVar.d));
    }

    public static final p3 O(kcw kcwVar, Type type, s310 s310Var, boolean z) {
        if (z) {
            return kcwVar;
        }
        peh pehVar = kcwVar.c;
        List<KTypeProjection> list = kcwVar.d;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (KTypeProjection kTypeProjection : list) {
            fgh fghVar = kTypeProjection.b;
            if (fghVar != null) {
                KTypeProjection.c.getClass();
                kTypeProjection = new KTypeProjection(fghVar, rgh.OUT);
            }
            arrayList.add(kTypeProjection);
        }
        kcw kcwVarA = A(type, pehVar, arrayList, s310Var != s310.NOT_NULL);
        kl6 kl6Var = new kl6(type, (byte) 1);
        boolean zEquals = kcwVar.equals(kcwVarA);
        Object yadVar = kcwVar;
        if (!zEquals) {
            yadVar = new yad(kcwVar, kcwVarA, false, kl6Var);
        }
        return (yad) yadVar;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0339  */
    /* JADX WARN: Code duplicated, block: B:130:0x033b A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    public static fgh P(Type type, Map map, s310 s310Var, boolean z, boolean z2, r410 r410Var, int i2) {
        fgh fghVar;
        kcw kcwVarA;
        ArrayList arrayList;
        s310 s310Var2;
        f6 f6Var = f6.A;
        f6 f6Var2 = f6.z;
        s310 s310Var3 = (i2 & 2) != 0 ? s310.FLEXIBLE : s310Var;
        boolean z3 = (i2 & 4) != 0 ? false : z;
        boolean z4 = (i2 & 8) != 0 ? false : z2;
        r410 r410Var2 = (i2 & 16) != 0 ? r410.COMMON : r410Var;
        type.getClass();
        map.getClass();
        s310Var3.getClass();
        r410Var2.getClass();
        if (type.equals(Void.TYPE)) {
            return h2x.e;
        }
        boolean z5 = type instanceof Class;
        KTypeProjection kTypeProjectionR = null;
        if (z5) {
            Class cls = (Class) type;
            if (!s(cls).isEmpty() && !z4) {
                ceh cehVarB = (z3 && cls.equals(Class.class)) ? tos.a.b(ceh.class) : tos.a.b(cls);
                List listS = s(cls);
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listS));
                int i3 = 0;
                for (Object obj : listS) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    Type[] bounds = ((TypeVariable) zlv.n(vlv.e((TypeVariable) obj, f6.w))).getBounds();
                    bounds.getClass();
                    Type type2 = (Type) w52.w(bounds);
                    if (z3) {
                        s310Var2 = s310.NOT_NULL;
                    } else if (K(cehVarB)) {
                        s310Var2 = cb60.E(e78.t((peh) u84.s(cehVarB).get(i3), null, 7), h2x.a) ? s310.NOT_NULL : s310.NULLABLE;
                    } else {
                        s310Var2 = s310.FLEXIBLE;
                    }
                    s310 s310Var4 = s310Var2;
                    mgh mghVar = KTypeProjection.c;
                    type2.getClass();
                    fgh fghVarP = P(type2, map, s310Var4, false, true, null, 20);
                    mghVar.getClass();
                    arrayList2.add(mgh.a(fghVarP));
                    i3 = i4;
                }
                kcw kcwVarA2 = A(cls, cehVarB, arrayList2, false);
                kcw kcwVarB = B(kcwVarA2, cls);
                if (kcwVarB != null) {
                    kcwVarA2 = kcwVarB;
                }
                List<TypeVariable> listS2 = s(cls);
                ArrayList arrayList3 = new ArrayList(jz4.q(10, listS2));
                for (TypeVariable typeVariable : listS2) {
                    KTypeProjection.c.getClass();
                    arrayList3.add(KTypeProjection.d);
                }
                kcw kcwVarA3 = A(cls, cehVarB, arrayList3, true);
                return kcwVarA2.equals(kcwVarA3) ? kcwVarA2 : new yad(kcwVarA2, kcwVarA3, true, new e6(cls, (byte) 9));
            }
            if (cls.isArray()) {
                if (!cls.getComponentType().isPrimitive()) {
                    Class<?> componentType = cls.getComponentType();
                    componentType.getClass();
                    kTypeProjectionR = R(componentType, map, z3);
                }
                return O(A(type, tos.a.b(cls), iz4.k(kTypeProjectionR), false), type, s310Var3, z3);
            }
            ceh cehVarB2 = tos.a.b(cls);
            List<TypeVariable> listS3 = s(cls);
            ArrayList arrayList4 = new ArrayList(jz4.q(10, listS3));
            for (TypeVariable typeVariable2 : listS3) {
                KTypeProjection.c.getClass();
                arrayList4.add(KTypeProjection.d);
            }
            kcwVarA = A(type, cehVarB2, arrayList4, false);
            fghVar = null;
        } else {
            if (type instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                genericComponentType.getClass();
                KTypeProjection kTypeProjectionR2 = R(genericComponentType, map, z3);
                fgh fghVar2 = kTypeProjectionR2.b;
                fghVar2.getClass();
                return O(A(type, tos.a.b(xa20.e(vbh.E(kf60.E(fghVar2)))), a.c(kTypeProjectionR2), false), type, s310Var3, z3);
            }
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type rawType = parameterizedType.getRawType();
                rawType.getClass();
                fghVar = null;
                Class cls2 = (Class) rawType;
                ceh cehVarB3 = (z3 && cls2.equals(Class.class)) ? tos.a.b(ceh.class) : tos.a.b(cls2);
                if (z4) {
                    List<Type> listR = zlv.r(zlv.l(vlv.e(parameterizedType, f6Var2), f6Var));
                    arrayList = new ArrayList(jz4.q(10, listR));
                    for (Type type3 : listR) {
                        KTypeProjection.c.getClass();
                        arrayList.add(KTypeProjection.d);
                    }
                } else {
                    List listR2 = zlv.r(zlv.l(vlv.e(parameterizedType, f6Var2), f6Var));
                    arrayList = new ArrayList(jz4.q(10, listR2));
                    Iterator it = listR2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(R((Type) it.next(), map, z3));
                    }
                }
                kcwVarA = A(type, cehVarB3, arrayList, false);
            } else {
                fghVar = null;
                if (!(type instanceof TypeVariable)) {
                    if (type instanceof WildcardType) {
                        ktg.o(type, "Wildcard type is not possible here: ");
                        return null;
                    }
                    StringBuilder sb = new StringBuilder("Type is not supported: ");
                    sb.append(type);
                    Class<?> cls3 = type.getClass();
                    sb.append(" (");
                    sb.append(cls3);
                    sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
                    throw new zo6(sb.toString());
                }
                TypeVariable typeVariable3 = (TypeVariable) type;
                igh ighVar = (igh) map.get(typeVariable3);
                if (ighVar == null) {
                    List typeParameters = I(typeVariable3).getTypeParameters();
                    TypeVariable<?>[] typeParameters2 = typeVariable3.getGenericDeclaration().getTypeParameters();
                    typeParameters2.getClass();
                    ighVar = (igh) CollectionsKt.W(w52.D(typeParameters2, typeVariable3), typeParameters);
                    if (ighVar == null) {
                        throw new zo6("Type parameter " + typeVariable3.getName() + " is not found in " + I(typeVariable3));
                    }
                }
                kcwVarA = A(type, ighVar, y9a.b, false);
            }
        }
        if (!z3) {
            kcw kcwVarB2 = B(kcwVarA, type);
            if (r410Var2 != r410.SUPERTYPE) {
                if (type instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                    actualTypeArguments.getClass();
                    Type type4 = (Type) w52.K(actualTypeArguments);
                    if ((type4 instanceof WildcardType) && ((WildcardType) type4).getLowerBounds().length == 1 && kcwVarB2 != 0) {
                        peh pehVar = kcwVarB2.c;
                        pehVar.getClass();
                        if (((igh) CollectionsKt.d0(((ceh) pehVar).getTypeParameters())).k() == rgh.OUT) {
                            if (kcwVarB2 == 0) {
                                kcwVarB2 = kcwVarA;
                            }
                        }
                    }
                }
                if (kcwVarB2 != 0) {
                    kl6 kl6Var = new kl6(type, (byte) 0);
                    if (!kcwVarB2.equals(kcwVarA)) {
                        kcwVarB2 = new yad(kcwVarB2, kcwVarA, false, kl6Var);
                    }
                } else {
                    kcwVarB2 = kcwVarA;
                }
            } else if (kcwVarB2 == 0) {
                kcwVarB2 = kcwVarA;
            }
            int i5 = ll6.a[s310Var3.ordinal()];
            if (i5 == 1) {
                return kcwVarB2;
            }
            if (i5 == 2) {
                return kcwVarB2.L(true);
            }
            if (i5 != 3) {
                k530.a();
                return fghVar;
            }
            if (!z5 || !((Class) type).isPrimitive()) {
                p3 p3VarJ = kcwVarB2.J();
                p3 p3Var = p3VarJ;
                if (p3VarJ == null) {
                    p3Var = kcwVarB2;
                }
                p3 p3VarM = kcwVarB2.M();
                p3 p3Var2 = kcwVarB2;
                if (p3VarM != null) {
                    p3Var2 = p3VarM;
                }
                p3 p3VarL = p3Var2.L(true);
                kl6 kl6Var2 = new kl6(type, (byte) 2);
                p3VarL.getClass();
                return p3Var.equals(p3VarL) ? p3Var : new yad(p3Var, p3VarL, false, kl6Var2);
            }
        }
        return kcwVarA;
    }

    public static final List Q(TypeVariable[] typeVariableArr, lgh lghVar) {
        lgh lghVarU;
        typeVariableArr.getClass();
        int iA = rjk.a(typeVariableArr.length);
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (TypeVariable typeVariable : typeVariableArr) {
            dos dosVar = lghVar instanceof dos ? (dos) lghVar : null;
            if (dosVar == null || (lghVarU = fos.U(dosVar)) == null) {
                lghVarU = lghVar;
            }
            String name = typeVariable.getName();
            name.getClass();
            linkedHashMap.put(typeVariable, new jgh(lghVarU, name, rgh.INVARIANT));
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            TypeVariable typeVariable2 = (TypeVariable) entry.getKey();
            jgh jghVar = (jgh) entry.getValue();
            Type[] bounds = typeVariable2.getBounds();
            bounds.getClass();
            ArrayList arrayList = new ArrayList(bounds.length);
            for (Type type : bounds) {
                type.getClass();
                arrayList.add(P(type, linkedHashMap, null, false, false, null, 30));
            }
            jghVar.getClass();
            jghVar.h = arrayList;
        }
        return CollectionsKt.M0(linkedHashMap.values());
    }

    public static final KTypeProjection R(Type type, Map map, boolean z) {
        if (!(type instanceof WildcardType)) {
            mgh mghVar = KTypeProjection.c;
            fgh fghVarP = P(type, map, null, z, false, null, 26);
            mghVar.getClass();
            return mgh.a(fghVarP);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            ktg.o(type, "Wildcard types with many bounds are not supported: ");
            return null;
        }
        if (lowerBounds.length == 1) {
            mgh mghVar2 = KTypeProjection.c;
            Object objM = w52.M(lowerBounds);
            objM.getClass();
            fgh fghVarP2 = P((Type) objM, map, null, z, false, null, 26);
            mghVar2.getClass();
            fghVarP2.getClass();
            return new KTypeProjection(fghVarP2, rgh.IN);
        }
        if (upperBounds.length != 1) {
            KTypeProjection.c.getClass();
            return KTypeProjection.d;
        }
        if (Intrinsics.f((Type) w52.M(upperBounds), Object.class)) {
            KTypeProjection.c.getClass();
            return KTypeProjection.d;
        }
        mgh mghVar3 = KTypeProjection.c;
        Object objM2 = w52.M(upperBounds);
        objM2.getClass();
        fgh fghVarP3 = P((Type) objM2, map, null, z, false, null, 26);
        mghVar3.getClass();
        fghVarP3.getClass();
        return new KTypeProjection(fghVarP3, rgh.OUT);
    }

    public static String S(String str) {
        return d6e.B("Description(value=", str, ")");
    }

    public static void T(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        if (list instanceof mo60) {
            rbc.f();
            return;
        }
        if (!z) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                boolean zBooleanValue = ((Boolean) list.get(i3)).booleanValue();
                rp60Var.o(i2, 0);
                rp60Var.a(zBooleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        rp60Var.o(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Boolean) list.get(i5)).getClass();
            i4++;
        }
        rp60Var.n(i4);
        for (int i6 = 0; i6 < list.size(); i6++) {
            rp60Var.a(((Boolean) list.get(i6)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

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
    public static void U(Object obj, Object obj2) {
        dr60 dr60Var = (dr60) obj;
        dv60 dv60Var = dr60Var.zzb;
        dv60 dv60Var2 = ((dr60) obj2).zzb;
        dv60 dv60Var3 = dv60.f;
        if (!dv60Var3.equals(dv60Var2)) {
            if (dv60Var3.equals(dv60Var)) {
                int i2 = dv60Var.a + dv60Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(dv60Var.b, i2);
                System.arraycopy(dv60Var2.b, 0, iArrCopyOf, dv60Var.a, dv60Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(dv60Var.c, i2);
                System.arraycopy(dv60Var2.c, 0, objArrCopyOf, dv60Var.a, dv60Var2.a);
                dv60Var = new dv60(i2, iArrCopyOf, objArrCopyOf, true);
            } else {
                dv60Var.getClass();
                if (!dv60Var2.equals(dv60Var3)) {
                    if (!dv60Var.e) {
                        lr6.p();
                        return;
                    }
                    int i3 = dv60Var.a + dv60Var2.a;
                    dv60Var.b(i3);
                    System.arraycopy(dv60Var2.b, 0, dv60Var.b, dv60Var.a, dv60Var2.a);
                    System.arraycopy(dv60Var2.c, 0, dv60Var.c, dv60Var.a, dv60Var2.a);
                    dv60Var.a = i3;
                }
            }
        }
        dr60Var.zzb = dv60Var;
    }

    public static boolean V(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int W(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof jr60)) {
            int iR = 0;
            while (i2 < size) {
                iR += rp60.r(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iR;
        }
        jr60 jr60Var = (jr60) list;
        int iR2 = 0;
        while (i2 < size) {
            iR2 += rp60.r(jr60Var.d(i2));
            i2++;
        }
        return iR2;
    }

    public static void X(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        if (list instanceof yp60) {
            rbc.f();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                rp60Var.d(i2, Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Double) list.get(i5)).getClass();
            i4 += 8;
        }
        rp60Var.n(i4);
        while (i3 < list.size()) {
            rp60Var.e(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
            i3++;
        }
    }

    public static void Y(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof jr60)) {
            if (!z) {
                while (i3 < list.size()) {
                    rp60Var.j(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int iR = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iR += rp60.r(((Integer) list.get(i4)).intValue());
            }
            rp60Var.n(iR);
            while (i3 < list.size()) {
                rp60Var.i(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        jr60 jr60Var = (jr60) list;
        if (!z) {
            while (i3 < jr60Var.d) {
                rp60Var.j(i2, jr60Var.d(i3));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int iR2 = 0;
        for (int i5 = 0; i5 < jr60Var.d; i5++) {
            iR2 += rp60.r(jr60Var.d(i5));
        }
        rp60Var.n(iR2);
        while (i3 < jr60Var.d) {
            rp60Var.i(jr60Var.d(i3));
            i3++;
        }
    }

    public static void Z(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof jr60)) {
            if (!z) {
                while (i3 < list.size()) {
                    rp60Var.c(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            rp60Var.n(i4);
            while (i3 < list.size()) {
                rp60Var.b(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        jr60 jr60Var = (jr60) list;
        if (!z) {
            while (i3 < jr60Var.d) {
                rp60Var.c(i2, jr60Var.d(i3));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < jr60Var.d; i7++) {
            jr60Var.d(i7);
            i6 += 4;
        }
        rp60Var.n(i6);
        while (i3 < jr60Var.d) {
            rp60Var.b(jr60Var.d(i3));
            i3++;
        }
    }

    public static final void a(jnq jnqVar, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        int i3;
        Function0 function2;
        jnqVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1118199685);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(jnqVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function2 = function0;
            i3 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            ejs ejsVar = bb20.k;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(yg8.n(l7lVar, jD, ejsVar), y29.G, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            int i4 = i3;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ka3 ka3Var = jy9.f;
            fk3 fk3Var = fk3.a;
            hj30.b(dpy.f(jnqVar.a), fk3Var.a(l7lVar, ka3Var), riy.Size400, null, 0, wceVar, 384, 24);
            vlf vlfVar = vlf.j;
            o7l o7lVarA = fk3Var.a(l7lVar, jy9.e);
            mx8 mx8Var2 = mx8.a;
            vlfVar.r(bx8.D, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), o7lVarA, false, a8g.SMALL, null, null, function1, wceVar, ((i4 << 18) & 234881024) | 196608, 208);
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, 4.0f));
            String str = jnqVar.b;
            if (str == null) {
                str = "";
            }
            q(new apy(str), null, function2, null, wceVar, (i4 << 3) & 896, 8);
            e78.d(wceVar, phw.g(l7lVar, 16.0f));
            wceVar.F0(1987959859);
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) jnqVar, (Object) function0, (Object) function1, i2, (byte) 12);
        }
    }

    public static int a0(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof jr60)) {
            int iR = 0;
            while (i2 < size) {
                iR += rp60.r(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iR;
        }
        jr60 jr60Var = (jr60) list;
        int iR2 = 0;
        while (i2 < size) {
            iR2 += rp60.r(jr60Var.d(i2));
            i2++;
        }
        return iR2;
    }

    public static final ll3 b() {
        return new ll3();
    }

    public static void b0(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof vs60)) {
            if (!z) {
                while (i3 < list.size()) {
                    rp60Var.d(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            rp60Var.n(i4);
            while (i3 < list.size()) {
                rp60Var.e(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        vs60 vs60Var = (vs60) list;
        if (!z) {
            while (i3 < vs60Var.d) {
                rp60Var.d(i2, vs60Var.f(i3));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < vs60Var.d; i7++) {
            vs60Var.f(i7);
            i6 += 8;
        }
        rp60Var.n(i6);
        while (i3 < vs60Var.d) {
            rp60Var.e(vs60Var.f(i3));
            i3++;
        }
    }

    public static final void c(Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1870421419);
        int i3 = (wceVar.j(function1) ? 4 : 2) | i2;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            chg.y.C(new apy("ArFinder Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(1104917262, wceVar, new zt1(function1, b2)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new de(function1, i2, (byte) 5);
        }
    }

    public static int c0(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vs60)) {
            int iR = 0;
            while (i2 < size) {
                iR += rp60.r(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iR;
        }
        vs60 vs60Var = (vs60) list;
        int iR2 = 0;
        while (i2 < size) {
            iR2 += rp60.r(vs60Var.f(i2));
            i2++;
        }
        return iR2;
    }

    public static final void d(foq foqVar, zd8 zd8Var, Function0 function0, Function1 function1, rk5 rk5Var, int i2) {
        foqVar.getClass();
        zd8Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-241523242);
        int i3 = i2 | (wceVar.h(foqVar) ? 4 : 2) | (wceVar.j(zd8Var) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & 896) == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new hua(function0, (byte) 12);
                wceVar.R0(objO0);
            }
            yg8.b(0, 1, wceVar, (Function0) objO0, false);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            eoq eoqVar = foqVar instanceof eoq ? (eoq) foqVar : null;
            mnq mnqVarB = eoqVar != null ? eoqVar.b() : null;
            if (mnqVarB == null) {
                wceVar.F0(-675734361);
                wceVar.w(false);
            } else {
                wceVar.F0(-675734360);
                String strA = mnqVarB.a(wceVar);
                mpq mpqVar = mnqVarB.b;
                String str = mpqVar != null ? mpqVar.c : null;
                nqq nqqVar = mpqVar != null ? mpqVar.a : null;
                String str2 = mpqVar != null ? mpqVar.b : null;
                boolean z2 = (i3 & 7168) == 2048;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new k5a(function1, (byte) 8);
                    wceVar.R0(objO1);
                }
                j61.f(strA, str, nqqVar, str2, zd8Var, function0, (Function1) objO1, wceVar, (i3 << 9) & 516096);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) foqVar, (Object) zd8Var, function0, function1, i2, (byte) 21);
        }
    }

    public static void d0(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        if (list instanceof br60) {
            rbc.f();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                rp60Var.c(i2, Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((Float) list.get(i5)).getClass();
            i4 += 4;
        }
        rp60Var.n(i4);
        while (i3 < list.size()) {
            rp60Var.b(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x009a  */
    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX WARN: Code duplicated, block: B:51:0x015a  */
    /* JADX WARN: Code duplicated, block: B:52:0x015e  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x022f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0233  */
    /* JADX WARN: Code duplicated, block: B:64:0x0246  */
    /* JADX WARN: Code duplicated, block: B:66:0x0273  */
    /* JADX WARN: Code duplicated, block: B:69:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x0313  */
    /* JADX WARN: Code duplicated, block: B:75:0x031d  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void e(String str, String str2, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar4;
        vuh vuhVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        qa0 qa0Var;
        wa1 wa1Var4;
        fk3 fk3Var;
        Object objO0;
        l7l l7lVar2;
        wa1 wa1Var5;
        wa1 wa1Var6;
        fk3 fk3Var2;
        wa1 wa1Var7;
        float f2;
        boolean z2;
        wa1 wa1Var8;
        e19 e19Var;
        wa1 wa1Var9;
        e19 e19Var2;
        boolean z3;
        yh6 yh6Var = ofj.g;
        ka3 ka3Var = jy9.c;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1739097860);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(str2) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i4;
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i5 & 1, z)) {
                l7lVar = l7l.b;
                if (i6 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                o7l o7lVarG = phw.g(phw.e(o7lVar4, 1.0f), 80.0f);
                ka3 ka3Var2 = jy9.g;
                mok mokVarC = rj3.c(ka3Var2, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarG);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar, mokVarC, wa1Var);
                wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var3);
                qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                o7l o7lVar5 = o7lVar4;
                wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var4);
                fk3Var = fk3.a;
                if (str == null) {
                    wceVar.F0(-1308989600);
                    wceVar.w(false);
                    wa1Var6 = wa1Var4;
                    wa1Var7 = wa1Var;
                    fk3Var2 = fk3Var;
                    wa1Var5 = wa1Var2;
                    z2 = false;
                    l7lVar2 = l7lVar;
                    f2 = 64.0f;
                } else {
                    wceVar.F0(-1308989599);
                    o7l o7lVarP0 = ln1.p0(fk3Var.a(phw.n(l7lVar, 64.0f), jy9.j), -26.0f, -14.0f);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new y89((byte) 6);
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarX = isg.X(ln1.Z(o7lVarP0, (Function1) objO0), 4.0f, pwt.b(8.0f), false, 28);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarI = hzg.i(uq50.m(o7lVarX, 2.0f, e19.d.d(wceVar), pwt.b(8.0f)), pwt.b(8.0f));
                    mok mokVarC2 = rj3.c(ka3Var, false);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarI);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC2, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    l7lVar2 = l7lVar;
                    wa1Var5 = wa1Var2;
                    yh6Var = yh6Var;
                    wa1Var6 = wa1Var4;
                    fk3Var2 = fk3Var;
                    wa1Var7 = wa1Var;
                    f2 = 64.0f;
                    p45.c(str, null, phw.d(l7lVar2, 1.0f), null, yh6Var, wceVar, 1573296, 4024);
                    wceVar.w(true);
                    Unit unit = Unit.a;
                    z2 = false;
                    wceVar.w(false);
                }
                fk3 fk3Var3 = fk3Var2;
                o7l o7lVarA = fk3Var3.a(ln1.q0(phw.n(l7lVar2, f2), 4.0f, 0.0f, 2), r20);
                mok mokVarC3 = rj3.c(ka3Var, z2);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarA);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC3, wa1Var7);
                h7z.f(wceVar, q2qVarP3, wa1Var5);
                u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                wa1Var8 = wa1Var6;
                h7z.f(wceVar, o7lVarF3, wa1Var8);
                o7l o7lVarX2 = isg.X(phw.d(l7lVar2, 1.0f), 8.0f, pwt.b(8.0f), false, 28);
                mx8 mx8Var2 = zfx.a;
                e19Var = e19.d;
                o7l o7lVarI2 = hzg.i(uq50.m(o7lVarX2, 2.0f, e19Var.d(wceVar), pwt.b(8.0f)), pwt.b(8.0f));
                mok mokVarC4 = rj3.c(ka3Var, false);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarI2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC4, wa1Var7);
                h7z.f(wceVar, q2qVarP4, wa1Var5);
                u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF4, wa1Var8);
                if (str2 != null) {
                    wceVar.F0(367603671);
                    e19Var2 = e19Var;
                    wa1Var9 = wa1Var8;
                    p45.c(str2, null, phw.d(l7lVar2, 1.0f), null, yh6Var, wceVar, 1573296 | ((i5 >> 3) & 14), 4024);
                    z3 = false;
                    wceVar.w(false);
                } else {
                    wa1Var9 = wa1Var8;
                    e19Var2 = e19Var;
                    z3 = false;
                    wceVar.F0(367878393);
                    rj3.a(yg8.n(phw.d(l7lVar2, 1.0f), ry8.d.d(wceVar), bb20.k), wceVar, 0);
                    wceVar.w(false);
                }
                wceVar.w(true);
                o7l o7lVarN = phw.n(ln1.q0(fk3Var3.a(l7lVar2, jy9.h), 16.0f, 0.0f, 2), 32.0f);
                owt owtVar = pwt.a;
                o7l o7lVarN2 = yg8.n(isg.X(o7lVarN, 8.0f, owtVar, z3, 28), e19Var2.d(wceVar), owtVar);
                mok mokVarC5 = rj3.c(ka3Var2, z3);
                int iHashCode5 = Long.hashCode(wceVar.T);
                q2q q2qVarP5 = wceVar.p();
                o7l o7lVarF5 = e78.F(wceVar, o7lVarN2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC5, wa1Var7);
                h7z.f(wceVar, q2qVarP5, wa1Var5);
                u.A(iHashCode5, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF5, wa1Var9);
                ofj ofjVar = ofj.p;
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                ofjVar.o(dx8.r, null, null, m8g.Small, b29.d, wceVar, 3120, 4);
                jwo.r(wceVar, true, true, true);
                o7lVar3 = o7lVar5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ga1((byte) 3, i2, i3, o7lVar3, (Object) str, (Object) str2);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i4;
        if ((i5 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i5 & 1, z)) {
            l7lVar = l7l.b;
            if (i6 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            o7l o7lVarG2 = phw.g(phw.e(o7lVar4, 1.0f), 80.0f);
            ka3 ka3Var3 = jy9.g;
            mok mokVarC6 = rj3.c(ka3Var3, false);
            int iHashCode6 = Long.hashCode(wceVar.T);
            q2q q2qVarP6 = wceVar.p();
            o7l o7lVarF6 = e78.F(wceVar, o7lVarG2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC6, wa1Var);
            wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP6, wa1Var2);
            Integer numValueOf2 = Integer.valueOf(iHashCode6);
            wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var3);
            qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            o7l o7lVar6 = o7lVar4;
            wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF6, wa1Var4);
            fk3Var = fk3.a;
            if (str == null) {
                wceVar.F0(-1308989600);
                wceVar.w(false);
                wa1Var6 = wa1Var4;
                wa1Var7 = wa1Var;
                fk3Var2 = fk3Var;
                wa1Var5 = wa1Var2;
                z2 = false;
                l7lVar2 = l7lVar;
                f2 = 64.0f;
            } else {
                wceVar.F0(-1308989599);
                o7l o7lVarP1 = ln1.p0(fk3Var.a(phw.n(l7lVar, 64.0f), jy9.j), -26.0f, -14.0f);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new y89((byte) 6);
                    wceVar.R0(objO0);
                }
                o7l o7lVarX3 = isg.X(ln1.Z(o7lVarP1, (Function1) objO0), 4.0f, pwt.b(8.0f), false, 28);
                mx8 mx8Var4 = zfx.a;
                o7l o7lVarI3 = hzg.i(uq50.m(o7lVarX3, 2.0f, e19.d.d(wceVar), pwt.b(8.0f)), pwt.b(8.0f));
                mok mokVarC7 = rj3.c(ka3Var, false);
                int iHashCode7 = Long.hashCode(wceVar.T);
                q2q q2qVarP7 = wceVar.p();
                o7l o7lVarF7 = e78.F(wceVar, o7lVarI3);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC7, wa1Var);
                h7z.f(wceVar, q2qVarP7, wa1Var2);
                u.A(iHashCode7, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF7, wa1Var4);
                l7lVar2 = l7lVar;
                wa1Var5 = wa1Var2;
                yh6Var = yh6Var;
                wa1Var6 = wa1Var4;
                fk3Var2 = fk3Var;
                wa1Var7 = wa1Var;
                f2 = 64.0f;
                p45.c(str, null, phw.d(l7lVar2, 1.0f), null, yh6Var, wceVar, 1573296, 4024);
                wceVar.w(true);
                Unit unit2 = Unit.a;
                z2 = false;
                wceVar.w(false);
            }
            fk3 fk3Var4 = fk3Var2;
            o7l o7lVarA2 = fk3Var4.a(ln1.q0(phw.n(l7lVar2, f2), 4.0f, 0.0f, 2), r20);
            mok mokVarC8 = rj3.c(ka3Var, z2);
            int iHashCode8 = Long.hashCode(wceVar.T);
            q2q q2qVarP8 = wceVar.p();
            o7l o7lVarF8 = e78.F(wceVar, o7lVarA2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC8, wa1Var7);
            h7z.f(wceVar, q2qVarP8, wa1Var5);
            u.A(iHashCode8, wceVar, wa1Var3, wceVar, qa0Var);
            wa1Var8 = wa1Var6;
            h7z.f(wceVar, o7lVarF8, wa1Var8);
            o7l o7lVarX4 = isg.X(phw.d(l7lVar2, 1.0f), 8.0f, pwt.b(8.0f), false, 28);
            mx8 mx8Var5 = zfx.a;
            e19Var = e19.d;
            o7l o7lVarI4 = hzg.i(uq50.m(o7lVarX4, 2.0f, e19Var.d(wceVar), pwt.b(8.0f)), pwt.b(8.0f));
            mok mokVarC9 = rj3.c(ka3Var, false);
            int iHashCode9 = Long.hashCode(wceVar.T);
            q2q q2qVarP9 = wceVar.p();
            o7l o7lVarF9 = e78.F(wceVar, o7lVarI4);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC9, wa1Var7);
            h7z.f(wceVar, q2qVarP9, wa1Var5);
            u.A(iHashCode9, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF9, wa1Var8);
            if (str2 != null) {
                wceVar.F0(367603671);
                e19Var2 = e19Var;
                wa1Var9 = wa1Var8;
                p45.c(str2, null, phw.d(l7lVar2, 1.0f), null, yh6Var, wceVar, 1573296 | ((i5 >> 3) & 14), 4024);
                z3 = false;
                wceVar.w(false);
            } else {
                wa1Var9 = wa1Var8;
                e19Var2 = e19Var;
                z3 = false;
                wceVar.F0(367878393);
                rj3.a(yg8.n(phw.d(l7lVar2, 1.0f), ry8.d.d(wceVar), bb20.k), wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7l o7lVarN3 = phw.n(ln1.q0(fk3Var4.a(l7lVar2, jy9.h), 16.0f, 0.0f, 2), 32.0f);
            owt owtVar2 = pwt.a;
            o7l o7lVarN4 = yg8.n(isg.X(o7lVarN3, 8.0f, owtVar2, z3, 28), e19Var2.d(wceVar), owtVar2);
            mok mokVarC10 = rj3.c(ka3Var3, z3);
            int iHashCode10 = Long.hashCode(wceVar.T);
            q2q q2qVarP10 = wceVar.p();
            o7l o7lVarF10 = e78.F(wceVar, o7lVarN4);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC10, wa1Var7);
            h7z.f(wceVar, q2qVarP10, wa1Var5);
            u.A(iHashCode10, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF10, wa1Var9);
            ofj ofjVar2 = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var6 = mx8.a;
            ofjVar2.o(dx8.r, null, null, m8g.Small, b29.d, wceVar, 3120, 4);
            jwo.r(wceVar, true, true, true);
            o7lVar3 = o7lVar6;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1((byte) 3, i2, i3, o7lVar3, (Object) str, (Object) str2);
        }
    }

    public static int e0(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof jr60)) {
            int iT = 0;
            while (i2 < size) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                iT += rp60.t((iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return iT;
        }
        jr60 jr60Var = (jr60) list;
        int iT2 = 0;
        while (i2 < size) {
            int iD = jr60Var.d(i2);
            iT2 += rp60.t((iD >> 31) ^ (iD << 1));
            i2++;
        }
        return iT2;
    }

    public static final void f(r3c r3cVar, acb acbVar, vi7 vi7Var, rk5 rk5Var, int i2) {
        int i3;
        r3cVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(187097774);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(r3cVar) : wceVar.j(r3cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(acbVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(vi7Var) ? 256 : 128;
        }
        if (!wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.w0();
        } else if (r3cVar.r) {
            wceVar.F0(-1037535727);
            u2j.n(r3cVar.s, acbVar, vi7Var, wceVar, i3 & 1008);
            wceVar.w(false);
        } else {
            wceVar.F0(-1037317580);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) r3cVar, (Object) acbVar, (Object) vi7Var, i2, (byte) 5);
        }
    }

    public static void f0(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof jr60)) {
            if (!z) {
                while (i3 < list.size()) {
                    rp60Var.j(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int iR = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iR += rp60.r(((Integer) list.get(i4)).intValue());
            }
            rp60Var.n(iR);
            while (i3 < list.size()) {
                rp60Var.i(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        jr60 jr60Var = (jr60) list;
        if (!z) {
            while (i3 < jr60Var.d) {
                rp60Var.j(i2, jr60Var.d(i3));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int iR2 = 0;
        for (int i5 = 0; i5 < jr60Var.d; i5++) {
            iR2 += rp60.r(jr60Var.d(i5));
        }
        rp60Var.n(iR2);
        while (i3 < jr60Var.d) {
            rp60Var.i(jr60Var.d(i3));
            i3++;
        }
    }

    public static final void g(w5x w5xVar, boolean z, lf7 lf7Var, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        bpy bpyVar;
        w5xVar.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(304430922);
        int i3 = i2 | (wceVar.h(w5xVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.h(lf7Var) ? 256 : 128) | 3072;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar).e, wceVar).a();
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = pqw.b(new rd1(w5xVar, (byte) 17));
                wceVar.R0(objO0);
            }
            w5x w5xVar2 = (w5x) objO0;
            jy9 jy9Var = jy9.r;
            bpy bpyVar2 = new bpy(R.string.button_save);
            xp3 xp3Var = xp3.MEDIUM;
            boolean z2 = (i3 & 896) == 256;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                bpyVar = bpyVar2;
                ui7 ui7Var = new ui7(0, lf7Var, lf7.class, "onSaveClick", "onSaveClick()V", 0, (byte) 20);
                wceVar.R0(ui7Var);
                objO1 = ui7Var;
            } else {
                bpyVar = bpyVar2;
            }
            dfh dfhVar = (dfh) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new u03(w5xVar2, (byte) 10);
                wceVar.R0(objO2);
            }
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(ln1.o0(l7lVar, (Function1) objO2), 0.0f, 0.0f, 0.0f, fA + y29.C, 7);
            owt owtVar = pwt.a;
            o7lVarJ0.getClass();
            owtVar.getClass();
            jy9Var.t(bpyVar, null, (Function0) dfhVar, u2j.C(isg.X(o7lVarJ0, 8.0f, owtVar, false, 28), "custom_route_save_button", wceVar), xp3Var, z, false, null, null, 0, 0, wceVar, ((i3 << 12) & 458752) | 24624, 0, 4032);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) w5xVar, z, (Object) lf7Var, (Object) o7lVar2, i2, (byte) 5);
        }
    }

    public static int g0(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vs60)) {
            int iR = 0;
            while (i2 < size) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                iR += rp60.r((jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return iR;
        }
        vs60 vs60Var = (vs60) list;
        int iR2 = 0;
        while (i2 < size) {
            long jF = vs60Var.f(i2);
            iR2 += rp60.r((jF >> 63) ^ (jF << 1));
            i2++;
        }
        return iR2;
    }

    public static final void h(knq knqVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2090136853);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(knqVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            float f2 = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, f2, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, y29.E, 0.0f, 0.0f, 13);
            idu iduVarA = hdu.a(al6.h, jy9.l, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            a8g a8gVar = a8g.SMALL;
            vlfVar.r(bx8Var, "Close", "Close POI details", null, false, a8gVar, null, null, function2, wceVar, ((i3 << 15) & 234881024) | 197040, 216);
            wce wceVar2 = wceVar;
            if (knqVar.d) {
                wceVar2.F0(-942864992);
                vlfVar.r(new w8g(R.drawable.ic_share), "Share", "Share POI details", null, false, a8gVar, null, null, function0, wceVar2, (234881024 & (i3 << 21)) | 197040, 216);
                wceVar2 = wceVar2;
                wceVar2.w(false);
            } else {
                wceVar2.F0(-942527247);
                wceVar2.w(false);
            }
            wceVar2.w(true);
            wce wceVar3 = wceVar2;
            hj30.b(knqVar.a, ut3.J0(l7lVar, 0.0f, y29.I, 0.0f, 0.0f, 13), riy.Size400, null, 0, wceVar3, 384, 24);
            wceVar = wceVar3;
            q(knqVar.b, knqVar.c, function1, ut3.J0(l7lVar, 0.0f, y29.A, 0.0f, y29.C, 5), wceVar, i3 & 896, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) knqVar, (Object) function0, (Object) function1, (Object) function2, i2, (byte) 25);
        }
    }

    public static void h0(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof vs60)) {
            if (!z) {
                while (i3 < list.size()) {
                    rp60Var.k(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int iR = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iR += rp60.r(((Long) list.get(i4)).longValue());
            }
            rp60Var.n(iR);
            while (i3 < list.size()) {
                rp60Var.l(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        vs60 vs60Var = (vs60) list;
        if (!z) {
            while (i3 < vs60Var.d) {
                rp60Var.k(i2, vs60Var.f(i3));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int iR2 = 0;
        for (int i5 = 0; i5 < vs60Var.d; i5++) {
            iR2 += rp60.r(vs60Var.f(i5));
        }
        rp60Var.n(iR2);
        while (i3 < vs60Var.d) {
            rp60Var.l(vs60Var.f(i3));
            i3++;
        }
    }

    public static final void i(z2f z2fVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        int i3;
        x8g x8gVar;
        z2fVar.getClass();
        m2f m2fVar = z2fVar.a;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-74184513);
        int i4 = i2 | (wceVar.h(z2fVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            y8x y8xVar = y8x.a;
            int[] iArr = o2f.a;
            int i5 = iArr[m2fVar.ordinal()];
            if (i5 == 1 || i5 == 2) {
                i3 = R.string.navigator_gps_badge_acquiring;
            } else if (i5 == 3) {
                i3 = R.string.navigator_gps_badge_strong;
            } else if (i5 == 4) {
                i3 = R.string.navigator_gps_badge_weak;
            } else {
                if (i5 != 5) {
                    k530.a();
                    return;
                }
                i3 = R.string.navigator_gps_badge_no;
            }
            bpy bpyVar = new bpy(i3);
            l7l l7lVar = l7l.b;
            o7l o7lVarC = b.c(l7lVar, false, null, null, function0, 15);
            j8x j8xVar = j8x.Mid;
            m8x m8xVar = m8x.Sm;
            int i6 = iArr[m2fVar.ordinal()];
            if (i6 == 1 || i6 == 2) {
                mx8 mx8Var = mx8.a;
                x8gVar = dx8.I;
            } else if (i6 == 3) {
                mx8 mx8Var2 = mx8.a;
                x8gVar = fx8.f;
            } else if (i6 != 4) {
                if (i6 != 5) {
                    k530.a();
                    return;
                }
                mx8 mx8Var3 = mx8.a;
                x8gVar = dx8.I;
            } else {
                mx8 mx8Var4 = mx8.a;
                x8gVar = fx8.g;
            }
            y8xVar.a(bpyVar, s8x.a, o7lVarC, j8xVar, m8xVar, x8gVar, false, wceVar, 12610608, 64);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g2f(z2fVar, function0, o7lVar2, i2, (byte) 1);
        }
    }

    public static int i0(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof jr60)) {
            int iT = 0;
            while (i2 < size) {
                iT += rp60.t(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iT;
        }
        jr60 jr60Var = (jr60) list;
        int iT2 = 0;
        while (i2 < size) {
            iT2 += rp60.t(jr60Var.d(i2));
            i2++;
        }
        return iT2;
    }

    public static final void j(z2f z2fVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        z2fVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-744582897);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(z2fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, y29.E, 0.0f, 2);
            mok mokVarC = rj3.c(jy9.e, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            boolean z = z2fVar.b;
            byte b4 = 3;
            ipa ipaVarF = bpa.f(null, 3);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new bxe(b2);
                wceVar.R0(objO0);
            }
            ipa ipaVarA = ipaVarF.a(bpa.p(1, (Function1) objO0));
            w1b w1bVarG = bpa.g(null, 3);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new bxe(b4);
                wceVar.R0(objO1);
            }
            j740.g(z, null, ipaVarA, w1bVarG.a(bpa.t(1, (Function1) objO1)), null, szr.K(-847174159, wceVar, new sbe(z2fVar, function0, b3)), wceVar, 200064, 18);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) z2fVar, (Object) function0, (Object) o7lVar, i2, (byte) 10);
        }
    }

    public static void j0(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof jr60)) {
            if (!z) {
                while (i3 < list.size()) {
                    rp60Var.c(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Integer) list.get(i5)).getClass();
                i4 += 4;
            }
            rp60Var.n(i4);
            while (i3 < list.size()) {
                rp60Var.b(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        jr60 jr60Var = (jr60) list;
        if (!z) {
            while (i3 < jr60Var.d) {
                rp60Var.c(i2, jr60Var.d(i3));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < jr60Var.d; i7++) {
            jr60Var.d(i7);
            i6 += 4;
        }
        rp60Var.n(i6);
        while (i3 < jr60Var.d) {
            rp60Var.b(jr60Var.d(i3));
            i3++;
        }
    }

    public static final void k(fs6 fs6Var, o7l o7lVar, rk5 rk5Var, int i2) {
        fs6 fs6Var2;
        fs6Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1112801975);
        int i3 = (wceVar.j(fs6Var) ? 4 : 2) | i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            is6 is6Var = (is6) hvo.u(fs6Var.g, wceVar, 0).getValue();
            hs6 hs6Var = is6Var instanceof hs6 ? (hs6) is6Var : null;
            if (hs6Var == null) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new r0(fs6Var, i2, (byte) 28);
                    return;
                }
                return;
            }
            boolean z = (i3 & 14) == 4 || wceVar.j(fs6Var);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                fs6Var2 = fs6Var;
                ft4 ft4Var = new ft4(1, fs6Var2, fs6.class, "onEvent", "onEvent(Lcom/qazaqtour/shared/hike/together/ui/CreateHikeTogetherInviteEvent;)V", 0, (byte) 15);
                wceVar.R0(ft4Var);
                objO0 = ft4Var;
            } else {
                fs6Var2 = fs6Var;
            }
            m(hs6Var, (Function1) ((dfh) objO0), wceVar, 384);
            o7lVar = l7l.b;
        } else {
            fs6Var2 = fs6Var;
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new hk3(fs6Var2, o7lVar, i2, (byte) 21);
        }
    }

    public static int k0(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vs60)) {
            int iR = 0;
            while (i2 < size) {
                iR += rp60.r(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iR;
        }
        vs60 vs60Var = (vs60) list;
        int iR2 = 0;
        while (i2 < size) {
            iR2 += rp60.r(vs60Var.f(i2));
            i2++;
        }
        return iR2;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x043f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0441  */
    /* JADX WARN: Code duplicated, block: B:113:0x044a  */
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
    public static final void l(final hs6 hs6Var, final Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        Object t03Var;
        float f2;
        final boolean z;
        hs6 hs6Var2;
        Function1 function2;
        wa1 wa1Var;
        l7l l7lVar;
        wa1 wa1Var2;
        pk5 pk5Var;
        int i3;
        int i4;
        pk5 pk5Var2;
        boolean z2;
        Object objO0;
        hs6 hs6Var3 = hs6Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1353393845);
        int i5 = i2 | (wceVar.h(hs6Var3) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i5 & 1, (i5 & 147) != 146)) {
            final Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            final kmd kmdVar = (kmd) wceVar.n(lm5.i);
            boolean zIs24HourFormat = DateFormat.is24HourFormat(context);
            boolean z3 = hs6Var3.h;
            LocalDate localDate = hs6Var3.e;
            osf osfVar = hs6Var3.a;
            boolean z4 = !z3;
            mx8 mx8Var = zfx.a;
            float fD = vz4.d(x19.d.d(wceVar));
            boolean zJ = wceVar.j(kmdVar) | wceVar.j(context);
            int i6 = i5 & SyslogConstants.LOG_ALERT;
            int i7 = i5 & 14;
            boolean zE = zJ | (i6 == 32) | (i7 == 4) | wceVar.e(fD);
            Object objO1 = wceVar.o0();
            pk5 pk5Var3 = qk5.a;
            if (zE || objO1 == pk5Var3) {
                f2 = fD;
                t03Var = new t03((byte) 1, f2, kmdVar, context, hs6Var, function1);
                wceVar.R0(t03Var);
            } else {
                t03Var = objO1;
                f2 = fD;
            }
            Function0 function0 = (Function0) t03Var;
            boolean zJ2 = wceVar.j(kmdVar) | wceVar.i(zIs24HourFormat) | (i7 == 4) | (i6 == 32) | wceVar.j(context) | wceVar.e(f2);
            Object objO2 = wceVar.o0();
            if (zJ2 || objO2 == pk5Var3) {
                final float f3 = f2;
                z = zIs24HourFormat;
                Function0 function3 = new Function0() { // from class: ds6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Window window;
                        ((omd) kmdVar).c(8, true, true);
                        com.google.android.material.timepicker.a aVar = new com.google.android.material.timepicker.a();
                        aVar.c(z ? 1 : 0);
                        LocalTime localTime = hs6Var.f;
                        aVar.a(localTime.getHour());
                        aVar.b(localTime.getMinute());
                        MaterialTimePicker materialTimePickerE0 = MaterialTimePicker.e0(aVar);
                        materialTimePickerE0.r.add(new eu(function1, materialTimePickerE0, (byte) 4));
                        mk1 mk1VarA = p0n.a(context);
                        if (mk1VarA != null) {
                            y supportFragmentManager = mk1VarA.getSupportFragmentManager();
                            materialTimePickerE0.o = false;
                            materialTimePickerE0.p = true;
                            androidx.fragment.app.a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
                            aVarD.p = true;
                            aVarD.j(0, materialTimePickerE0, "HikeTogetherTimePicker", 1);
                            aVarD.i();
                            Dialog dialog = materialTimePickerE0.m;
                            if (dialog != null && (window = dialog.getWindow()) != null) {
                                window.addFlags(2);
                                window.setDimAmount(f3);
                            }
                        }
                        return Unit.a;
                    }
                };
                hs6Var2 = hs6Var;
                function2 = function1;
                wceVar.R0(function3);
                objO2 = function3;
            } else {
                hs6Var2 = hs6Var;
                function2 = function1;
                z = zIs24HourFormat;
            }
            Function0 function4 = (Function0) objO2;
            zfx.b.getClass();
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            py8 py8Var = py8.d;
            o7l o7lVarH0 = ut3.H0(o41.O(yg8.n(o7lVarE, py8Var.d(wceVar), bb20.k)), y29.G, 0.0f, 2);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var3 = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var3);
            wa1 wa1Var4 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var5 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var5);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var6 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var6);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(osfVar.b());
            riy riyVar = riy.Size400;
            float f4 = y29.C;
            l7l l7lVar2 = l7l.b;
            boolean z5 = z;
            vlfVar.y(bpyVar, ut3.H0(l7lVar2, 0.0f, f4, 1), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            yhz yhzVar = hs6Var2.b;
            if (yhzVar == null) {
                wceVar.F0(-1542698248);
                wceVar.w(false);
                i3 = 0;
                wa1Var2 = wa1Var3;
                wa1Var = wa1Var5;
                pk5Var = pk5Var3;
                l7lVar = l7lVar2;
                i4 = 1;
            } else {
                wceVar.F0(-1542698247);
                float f5 = y29.m;
                o7l o7lVarF0 = ut3.F0(yg8.n(isg.X(l7lVar2, 12.0f, pwt.b(f5), false, 28), py8Var.d(wceVar), pwt.b(f5)), y29.D);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, wa1Var3);
                h7z.f(wceVar, q2qVarP2, wa1Var4);
                u.A(iHashCode2, wceVar, wa1Var5, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var6);
                wa1Var = wa1Var5;
                l7lVar = l7lVar2;
                wa1Var2 = wa1Var3;
                waj.C(yhzVar, null, null, null, null, wceVar, 0, 30);
                o7l o7lVarB = fk3.a.b(l7lVar);
                Unit unit = Unit.a;
                Object objO3 = wceVar.o0();
                pk5Var = pk5Var3;
                if (objO3 == pk5Var) {
                    objO3 = es6.c;
                    wceVar.R0(objO3);
                }
                i3 = 0;
                rj3.a(owx.a(o7lVarB, unit, (PointerInputEventHandler) objO3), wceVar, 0);
                i4 = 1;
                wceVar.w(true);
                wceVar.w(false);
            }
            vlf vlfVar2 = vlf.v;
            String str = hs6Var2.d;
            bpy bpyVar2 = new bpy(R.string.hike_together_title_label);
            tiy tiyVar = tiy.Size200;
            l7l l7lVar3 = l7lVar;
            fih fihVar = new fih(i3, i4, 6, 115);
            o7l o7lVarJ0 = ut3.J0(l7lVar3, 0.0f, f4, 0.0f, 0.0f, 13);
            int i8 = i6 == 32 ? i4 : 0;
            Object objO4 = wceVar.o0();
            if (i8 != 0 || objO4 == pk5Var) {
                objO4 = new qq(function2, (byte) 19);
                wceVar.R0(objO4);
            }
            pk5 pk5Var4 = pk5Var;
            vlfVar2.M(o7lVarJ0, str, null, null, bpyVar2, tiyVar, z4, null, fihVar, null, null, (Function1) objO4, null, null, wceVar, 196608, 0, 13964);
            j42 j42Var2 = new j42(y29.D, true, new b31((byte) 25));
            o7l o7lVarE2 = phw.e(l7lVar3, 1.0f);
            idu iduVarA = hdu.a(j42Var2, jy9.l, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var2);
            h7z.f(wceVar, q2qVarP3, wa1Var4);
            u.A(iHashCode3, wceVar, wa1Var, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var6);
            String strW = p9q.w(localDate);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            Function1 function5 = function2;
            o(0, wceVar, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), strW, function0, z4);
            String strX = p9q.x(hs6Var.f, localDate, hs6Var.c, z5);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o(0, wceVar, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), strX, function4, z4);
            wceVar.w(true);
            String str2 = hs6Var.g;
            bpy bpyVar3 = new bpy(R.string.hike_together_notes_placeholder);
            fih fihVar2 = new fih(0, 1, 1, 115);
            boolean z6 = i6 == 32;
            Object objO5 = wceVar.o0();
            if (z6) {
                pk5Var2 = pk5Var4;
            } else {
                pk5Var2 = pk5Var4;
                if (objO5 == pk5Var2) {
                }
                hs6Var3 = hs6Var;
                vlfVar2.L(null, null, str2, bpyVar3, fihVar2, null, 5, tiyVar, z4, (Function1) objO5, null, null, wceVar, 113246208, 0, 6219);
                int iC = osfVar.c();
                jy9 jy9Var = jy9.r;
                bpy bpyVar4 = new bpy(iC);
                bpy bpyVar5 = new bpy(iC);
                boolean z7 = hs6Var3.h;
                boolean z8 = hs6Var3.i;
                o7l o7lVarJ1 = ut3.J0(phw.e(l7lVar3, 1.0f), 0.0f, f4, 0.0f, 0.0f, 13);
                if (i6 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var2) {
                    objO0 = new kp5(function5, (byte) 1);
                    wceVar.R0(objO0);
                }
                jy9Var.E(bpyVar4, bpyVar5, (Function0) objO0, o7lVarJ1, null, z8, z7, null, null, 0, 0, wceVar, 0, 3984);
                wceVar = wceVar;
                wceVar.w(true);
            }
            objO5 = new qq(function5, (byte) 20);
            wceVar.R0(objO5);
            hs6Var3 = hs6Var;
            vlfVar2.L(null, null, str2, bpyVar3, fihVar2, null, 5, tiyVar, z4, (Function1) objO5, null, null, wceVar, 113246208, 0, 6219);
            int iC2 = osfVar.c();
            jy9 jy9Var2 = jy9.r;
            bpy bpyVar6 = new bpy(iC2);
            bpy bpyVar7 = new bpy(iC2);
            boolean z9 = hs6Var3.h;
            boolean z10 = hs6Var3.i;
            o7l o7lVarJ2 = ut3.J0(phw.e(l7lVar3, 1.0f), 0.0f, f4, 0.0f, 0.0f, 13);
            if (i6 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO0 = wceVar.o0();
            if (z2) {
                objO0 = new kp5(function5, (byte) 1);
                wceVar.R0(objO0);
            } else {
                objO0 = new kp5(function5, (byte) 1);
                wceVar.R0(objO0);
            }
            jy9Var2.E(bpyVar6, bpyVar7, (Function0) objO0, o7lVarJ2, null, z10, z9, null, null, 0, 0, wceVar, 0, 3984);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) hs6Var3, (Object) function1, (Object) o7lVar, i2, (byte) 24);
        }
    }

    public static void l0(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof vs60)) {
            if (!z) {
                while (i3 < list.size()) {
                    rp60Var.d(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                ((Long) list.get(i5)).getClass();
                i4 += 8;
            }
            rp60Var.n(i4);
            while (i3 < list.size()) {
                rp60Var.e(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        vs60 vs60Var = (vs60) list;
        if (!z) {
            while (i3 < vs60Var.d) {
                rp60Var.d(i2, vs60Var.f(i3));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < vs60Var.d; i7++) {
            vs60Var.f(i7);
            i6 += 8;
        }
        rp60Var.n(i6);
        while (i3 < vs60Var.d) {
            rp60Var.e(vs60Var.f(i3));
            i3++;
        }
    }

    public static final void m(hs6 hs6Var, final Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        final hs6 hs6Var2 = hs6Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1847280219);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(hs6Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function1) ? 32 : 16;
        }
        int i4 = i2 & 384;
        l7l l7lVar = l7l.b;
        if (i4 == 0) {
            i3 |= wceVar2.h(l7lVar) ? 256 : 128;
        }
        int i5 = i3;
        if (wceVar2.t0(i5 & 1, (i5 & 147) != 146)) {
            final j39 j39Var = (j39) wceVar2.n(lm5.h);
            wceVar2.F0(1414805015);
            WeakHashMap weakHashMap = p530.x;
            float fP0 = j39Var.p0(wsy.a(wceVar2).c.e().d);
            wceVar2.w(false);
            final float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.b(0);
                wceVar2.R0(objO0);
            }
            final hqw hqwVar = (hqw) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO1);
            }
            final uhl uhlVar = (uhl) objO1;
            int i6 = i5 & SyslogConstants.LOG_ALERT;
            boolean z = i6 == 32;
            Object objO2 = wceVar2.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new kp5(function1, b2);
                wceVar2.R0(objO2);
            }
            yg8.b(0, 1, wceVar2, (Function0) objO2, false);
            egc egcVar = egc.w;
            f7w f7wVar = f7w.Expanded;
            Map mapE = sjk.e(new Pair(f7wVar, new l6w(ln1.s0(wceVar2, hqwVar.g()) + fP0)), new Pair(f7w.Hidden, m6w.b));
            hs6Var2 = hs6Var;
            gh5 gh5VarK = szr.K(19494719, wceVar2, new y3e() { // from class: bs6
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    s6w s6wVar = (s6w) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    s6wVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var2).h(s6wVar) : ((wce) rk5Var2).j(s6wVar) ? 4 : 2;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        hqw hqwVar2 = hqwVar;
                        if (hqwVar2.g() == 0) {
                            hqwVar2.h((int) s6wVar.e());
                        }
                        j39 j39Var2 = j39Var;
                        boolean zH = wceVar3.h(j39Var2);
                        boolean z2 = true;
                        float f2 = fA;
                        boolean zE = zH | wceVar3.e(f2);
                        if ((iIntValue & 14) != 4 && ((iIntValue & 8) == 0 || !wceVar3.j(s6wVar))) {
                            z2 = false;
                        }
                        boolean z3 = zE | z2;
                        Object objO3 = wceVar3.o0();
                        if (z3 || objO3 == qk5.a) {
                            cs6 cs6Var = new cs6((byte) 0, f2, j39Var2, s6wVar, uhlVar, hqwVar2);
                            wceVar3.R0(cs6Var);
                            objO3 = cs6Var;
                        }
                        ml6.l(hs6Var2, function1, eo1.F(l7l.b, (Function1) objO3), wceVar3, 0);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            });
            boolean z2 = i6 == 32;
            Object objO3 = wceVar2.o0();
            if (z2 || objO3 == pk5Var) {
                objO3 = new qq(function1, (byte) 21);
                wceVar2.R0(objO3);
            }
            Function1 function2 = (Function1) objO3;
            boolean z3 = i6 == 32;
            Object objO4 = wceVar2.o0();
            if (z3 || objO4 == pk5Var) {
                objO4 = new kp5(function1, (byte) 3);
                wceVar2.R0(objO4);
            }
            wceVar = wceVar2;
            egcVar.j(l7lVar, gh5VarK, mapE, false, f7wVar, null, null, function2, null, null, (Function0) objO4, null, null, wceVar, ((i5 >> 6) & 14) | 24624, 0, 7016);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(hs6Var2, function1, i2);
        }
    }

    public static void m0(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof jr60)) {
            if (!z) {
                while (i3 < list.size()) {
                    int iIntValue = ((Integer) list.get(i3)).intValue();
                    rp60Var.q(i2, (iIntValue >> 31) ^ (iIntValue << 1));
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int iT = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int iIntValue2 = ((Integer) list.get(i4)).intValue();
                iT += rp60.t((iIntValue2 >> 31) ^ (iIntValue2 << 1));
            }
            rp60Var.n(iT);
            while (i3 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i3)).intValue();
                rp60Var.n((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                i3++;
            }
            return;
        }
        jr60 jr60Var = (jr60) list;
        if (!z) {
            while (i3 < jr60Var.d) {
                int iD = jr60Var.d(i3);
                rp60Var.q(i2, (iD >> 31) ^ (iD << 1));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int iT2 = 0;
        for (int i5 = 0; i5 < jr60Var.d; i5++) {
            int iD2 = jr60Var.d(i5);
            iT2 += rp60.t((iD2 >> 31) ^ (iD2 << 1));
        }
        rp60Var.n(iT2);
        while (i3 < jr60Var.d) {
            int iD3 = jr60Var.d(i3);
            rp60Var.n((iD3 >> 31) ^ (iD3 << 1));
            i3++;
        }
    }

    public static final void n(gh5 gh5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1808874659);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = b39.d;
            isg.b(bx9Var.a(zw8.a((zw8) wceVar.n(bx9Var))), szr.K(-961792355, wceVar, new ux(gh5Var, (byte) 17)), wceVar, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ux(gh5Var, i2, (byte) 18);
        }
    }

    public static void n0(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof vs60)) {
            if (!z) {
                while (i3 < list.size()) {
                    long jLongValue = ((Long) list.get(i3)).longValue();
                    rp60Var.k(i2, (jLongValue >> 63) ^ (jLongValue << 1));
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int iR = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                long jLongValue2 = ((Long) list.get(i4)).longValue();
                iR += rp60.r((jLongValue2 >> 63) ^ (jLongValue2 << 1));
            }
            rp60Var.n(iR);
            while (i3 < list.size()) {
                long jLongValue3 = ((Long) list.get(i3)).longValue();
                rp60Var.l((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                i3++;
            }
            return;
        }
        vs60 vs60Var = (vs60) list;
        if (!z) {
            while (i3 < vs60Var.d) {
                long jF = vs60Var.f(i3);
                rp60Var.k(i2, (jF >> 63) ^ (jF << 1));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int iR2 = 0;
        for (int i5 = 0; i5 < vs60Var.d; i5++) {
            long jF2 = vs60Var.f(i5);
            iR2 += rp60.r((jF2 >> 63) ^ (jF2 << 1));
        }
        rp60Var.n(iR2);
        while (i3 < vs60Var.d) {
            long jF3 = vs60Var.f(i3);
            rp60Var.l((jF3 >> 63) ^ (jF3 << 1));
            i3++;
        }
    }

    public static final void o(int i2, rk5 rk5Var, o7l o7lVar, String str, Function0 function0, boolean z) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(962962834);
        int i3 = i2 | (wceVar2.h(str) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            bbt bbtVar = z ? gz8.d : dz8.d;
            ufx ufxVar = z ? l29.d : c29.d;
            bbt bbtVar2 = z ? py8.d : ry8.d;
            zfx.b.getClass();
            j42 j42Var = new j42(y29.C, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            o7l o7lVarG = phw.g(o7lVar, y29.J);
            float f2 = y29.l;
            o7l o7lVarH0 = ut3.H0(b.c(uq50.m(yg8.n(hzg.i(o7lVarG, pwt.b(f2)), bbtVar2.a(wceVar2, 0).a, bb20.k), 1.0f, bbtVar.a(wceVar2, 0).a, pwt.b(f2)), z, null, null, function0, 14), y29.E, 0.0f, 2);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            wceVar = wceVar2;
            vlf.u.C(dpy.f(str), tiy.Size200, new uvh(1.0f, true), null, null, ufxVar, 2, 1, null, wceVar, 14155824, 0, 792);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(bx8.x, null, null, m8g.ExtraSmall, ufxVar, wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr6(str, z, function0, o7lVar, i2);
        }
    }

    public static void o0(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof jr60)) {
            if (!z) {
                while (i3 < list.size()) {
                    rp60Var.q(i2, ((Integer) list.get(i3)).intValue());
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int iT = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iT += rp60.t(((Integer) list.get(i4)).intValue());
            }
            rp60Var.n(iT);
            while (i3 < list.size()) {
                rp60Var.n(((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        jr60 jr60Var = (jr60) list;
        if (!z) {
            while (i3 < jr60Var.d) {
                rp60Var.q(i2, jr60Var.d(i3));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int iT2 = 0;
        for (int i5 = 0; i5 < jr60Var.d; i5++) {
            iT2 += rp60.t(jr60Var.d(i5));
        }
        rp60Var.n(iT2);
        while (i3 < jr60Var.d) {
            rp60Var.n(jr60Var.d(i3));
            i3++;
        }
    }

    public static final void p(lnq lnqVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        int i3;
        lnqVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(329093452);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(lnqVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if (!wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.w0();
        } else if (lnqVar instanceof jnq) {
            wceVar.F0(-1568765337);
            a((jnq) lnqVar, function0, function1, wceVar, i3 & 1022);
            wceVar.w(false);
        } else {
            if (!(lnqVar instanceof knq)) {
                throw yjx.p(wceVar, -1568766508, false);
            }
            wceVar.F0(-1568762453);
            int i4 = (i3 & 14) | ((i3 >> 6) & SyslogConstants.LOG_ALERT);
            int i5 = i3 << 3;
            h((knq) lnqVar, function2, function0, function1, wceVar, i4 | (i5 & 896) | (i5 & 7168));
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) lnqVar, (Object) function0, (Object) function1, (Object) function2, i2, (byte) 26);
        }
    }

    public static void p0(int i2, List list, w030 w030Var, boolean z) throws zzjc$zzb {
        if (list == null || list.isEmpty()) {
            return;
        }
        rp60 rp60Var = (rp60) w030Var.c;
        int i3 = 0;
        if (!(list instanceof vs60)) {
            if (!z) {
                while (i3 < list.size()) {
                    rp60Var.k(i2, ((Long) list.get(i3)).longValue());
                    i3++;
                }
                return;
            }
            rp60Var.o(i2, 2);
            int iR = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                iR += rp60.r(((Long) list.get(i4)).longValue());
            }
            rp60Var.n(iR);
            while (i3 < list.size()) {
                rp60Var.l(((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        vs60 vs60Var = (vs60) list;
        if (!z) {
            while (i3 < vs60Var.d) {
                rp60Var.k(i2, vs60Var.f(i3));
                i3++;
            }
            return;
        }
        rp60Var.o(i2, 2);
        int iR2 = 0;
        for (int i5 = 0; i5 < vs60Var.d; i5++) {
            iR2 += rp60.r(vs60Var.f(i5));
        }
        rp60Var.n(iR2);
        while (i3 < vs60Var.d) {
            rp60Var.l(vs60Var.f(i3));
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x0159  */
    /* JADX WARN: Code duplicated, block: B:57:0x0162  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public static final void q(apy apyVar, cpy cpyVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        boolean z;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar3;
        vuh vuhVar;
        vlf vlfVar;
        riy riyVar;
        o7l o7lVar4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-858118963);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(apyVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(cpyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function0) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                l7lVar = l7l.b;
                if (i5 != 0) {
                    o7lVar3 = l7lVar;
                } else {
                    o7lVar3 = o7lVar2;
                }
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVar3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                vlfVar = vlf.u;
                riyVar = riy.Size100;
                vlfVar.t(apyVar, riyVar, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, (i4 & 14) | 48, 0, 32764);
                if (cpyVar == null) {
                    wceVar.F0(608286997);
                    wceVar.w(false);
                    o7lVar4 = o7lVar3;
                } else {
                    wceVar.F0(608286998);
                    e78.d(wceVar, phw.r(l7lVar, 4.0f));
                    vlfVar.t(new bpy(R.string.list_item_separator_dot), riyVar, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32764);
                    e78.d(wceVar, phw.r(l7lVar, 4.0f));
                    o7lVar4 = o7lVar3;
                    egc.p.u(cpyVar, null, null, null, function0, 0, 0, wceVar, (i4 << 6) & 57344, 110);
                    wceVar.w(false);
                }
                wceVar.w(true);
                o7lVar2 = o7lVar4;
            } else {
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq4((Object) apyVar, (Object) cpyVar, (Object) function0, o7lVar2, i2, i3, (byte) 3);
            }
        }
        i4 |= 3072;
        o7lVar2 = o7lVar;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar3 = l7lVar;
            } else {
                o7lVar3 = o7lVar2;
            }
            idu iduVarA2 = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVar3);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            vlfVar = vlf.u;
            riyVar = riy.Size100;
            vlfVar.t(apyVar, riyVar, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, (i4 & 14) | 48, 0, 32764);
            if (cpyVar == null) {
                wceVar.F0(608286997);
                wceVar.w(false);
                o7lVar4 = o7lVar3;
            } else {
                wceVar.F0(608286998);
                e78.d(wceVar, phw.r(l7lVar, 4.0f));
                vlfVar.t(new bpy(R.string.list_item_separator_dot), riyVar, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32764);
                e78.d(wceVar, phw.r(l7lVar, 4.0f));
                o7lVar4 = o7lVar3;
                egc.p.u(cpyVar, null, null, null, function0, 0, 0, wceVar, (i4 << 6) & 57344, 110);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = o7lVar4;
        } else {
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((Object) apyVar, (Object) cpyVar, (Object) function0, o7lVar2, i2, i3, (byte) 3);
        }
    }

    public static xn r(to6 to6Var, CoroutineContext coroutineContext, Function2 function2, int i2) {
        xn xnVar;
        if ((i2 & 1) != 0) {
            coroutineContext = h.b;
        }
        int i3 = (i2 & 2) != 0 ? 0 : Integer.MAX_VALUE;
        yo6 yo6Var = yo6.DEFAULT;
        CoroutineContext coroutineContextB = go6.b(to6Var, coroutineContext);
        sm3 sm3VarI = ut3.I(i3, null, null, 6);
        if (yo6Var.isLazy()) {
            zvh zvhVar = new zvh(coroutineContextB, sm3VarI, false);
            zvhVar.g = ozg.a(function2, zvhVar, zvhVar);
            xnVar = zvhVar;
        } else {
            xnVar = new xn(coroutineContextB, sm3VarI, true);
        }
        yo6Var.invoke(function2, xnVar, xnVar);
        return xnVar;
    }

    public static final List s(Class cls) {
        return zlv.r(zlv.k(vlv.e(cls, f6.x), f6.y));
    }

    public static void t(y74 y74Var, CaptureRequest.Builder builder) {
        Range rangeA = y74Var.a();
        if (!rangeA.equals(ev2.h)) {
            builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeA);
        }
        chj.D("Camera2CaptureRequestBuilder", "applyAeFpsRange: expectedFrameRateRange = " + rangeA);
    }

    public static void u(CaptureRequest.Builder builder, ebo eboVar) {
        owm owmVarE = mpd.k(eboVar).e();
        for (er2 er2Var : owmVarE.c()) {
            CaptureRequest.Key key = (CaptureRequest.Key) er2Var.c;
            try {
                builder.set(key, owmVarE.g(er2Var));
            } catch (IllegalArgumentException unused) {
                chj.F("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static void v(CaptureRequest.Builder builder, int i2, qop qopVar) {
        Map mapUnmodifiableMap;
        if (i2 == 3 && qopVar.b) {
            HashMap map = new HashMap();
            map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            mapUnmodifiableMap = Collections.unmodifiableMap(map);
        } else {
            if (i2 != 4) {
                qopVar.getClass();
            } else if (qopVar.c) {
                HashMap map2 = new HashMap();
                map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
                mapUnmodifiableMap = Collections.unmodifiableMap(map2);
            }
            mapUnmodifiableMap = Collections.EMPTY_MAP;
        }
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }

    public static final o7l w(o7l o7lVar, ll3 ll3Var) {
        return o7lVar.d(new jl3(ll3Var));
    }

    public static CaptureRequest x(y74 y74Var, CameraDevice cameraDevice, HashMap map, boolean z, qop qopVar) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        Integer num = null;
        if (cameraDevice != null) {
            ArrayList arrayList = y74Var.a;
            int i2 = y74Var.c;
            ebo eboVar = y74Var.b;
            TreeMap treeMap = eboVar.b;
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                Surface surface = (Surface) map.get((bt8) it.next());
                if (surface == null) {
                    k530.l("DeferrableSurface not in configuredSurfaceMap");
                    return null;
                }
                arrayList2.add(surface);
            }
            if (!arrayList2.isEmpty()) {
                b24 b24Var = y74Var.h;
                if (i2 == 5 && b24Var != null && (b24Var.l() instanceof TotalCaptureResult)) {
                    chj.D("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
                    builderCreateCaptureRequest = cameraDevice.createReprocessCaptureRequest((TotalCaptureResult) b24Var.l());
                } else {
                    chj.D("Camera2CaptureRequestBuilder", "createCaptureRequest");
                    if (i2 == 5) {
                        builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z ? 1 : 2);
                    } else {
                        builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i2);
                    }
                }
                v(builderCreateCaptureRequest, i2, qopVar);
                t(y74Var, builderCreateCaptureRequest);
                if (y74Var.c() == 1 || y74Var.d() == 1) {
                    num = 0;
                } else if (y74Var.c() == 2) {
                    num = 2;
                } else if (y74Var.d() == 2) {
                    num = 1;
                }
                if (num != null) {
                    builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, num);
                }
                chj.D("Camera2CaptureRequestBuilder", "applyVideoStabilization: mode = " + num);
                er2 er2Var = y74.i;
                if (treeMap.containsKey(er2Var)) {
                    builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) eboVar.g(er2Var));
                }
                er2 er2Var2 = y74.j;
                if (treeMap.containsKey(er2Var2)) {
                    builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) eboVar.g(er2Var2)).byteValue()));
                }
                u(builderCreateCaptureRequest, eboVar);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    builderCreateCaptureRequest.addTarget((Surface) it2.next());
                }
                builderCreateCaptureRequest.setTag(y74Var.g);
                return builderCreateCaptureRequest.build();
            }
        }
        return null;
    }

    public static CaptureRequest y(y74 y74Var, CameraDevice cameraDevice, qop qopVar) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("template type = ");
        int i2 = y74Var.c;
        sb.append(i2);
        chj.D("Camera2CaptureRequestBuilder", sb.toString());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i2);
        v(builderCreateCaptureRequest, i2, qopVar);
        t(y74Var, builderCreateCaptureRequest);
        u(builderCreateCaptureRequest, y74Var.b);
        return builderCreateCaptureRequest.build();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    public static final vei z(z5h z5hVar) {
        boolean z;
        ArrayList arrayList;
        String strF;
        z5h z5hVar2 = z5hVar;
        vei veiVarB = a.b();
        Member member = z5hVar2.e;
        beh behVar = z5hVar2.b;
        if (member instanceof Constructor) {
            Class declaringClass = ((Constructor) member).getDeclaringClass();
            declaringClass.getClass();
            if (declaringClass.getDeclaringClass() == null || Modifier.isStatic(declaringClass.getModifiers())) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        Map mapL = sjk.l(w52.d0(z5hVar2.getTypeParameters(), z5hVar2.H()));
        boolean zC = behVar.c();
        List list = behVar.f;
        if (zC && list.size() == 1) {
            List parameters = ((dos) CollectionsKt.x0(list)).getParameters();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : parameters) {
                if (((vfh) obj).b() == ufh.VALUE) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(jz4.q(10, arrayList2));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((vfh) it.next()).getType());
            }
        } else {
            Type[] typeArrE = z5hVar2.E();
            ArrayList arrayList3 = new ArrayList(typeArrE.length);
            for (Type type : typeArrE) {
                arrayList3.add(P(type, mapL, J(member) ? s310.NOT_NULL : s310.FLEXIBLE, false, false, null, 28));
            }
            arrayList = arrayList3;
        }
        ArrayList<fgh> arrayList4 = new ArrayList(jz4.q(10, arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(fos.Q(z5hVar2, (fgh) it2.next()));
        }
        if (z) {
            Class<?> declaringClass2 = ((Constructor) member).getDeclaringClass().getDeclaringClass();
            declaringClass2.getClass();
            veiVarB.add(new nsg(z5hVar2, tos.a.b(declaringClass2)));
        } else if ((member instanceof Method) && !Modifier.isStatic(((Method) member).getModifiers())) {
            cfh cfhVar = z5hVar2.d;
            cfhVar.getClass();
            veiVarB.add(new nsg(z5hVar2, (ieh) cfhVar));
        }
        ArrayList arrayListD = chg.k.D(member);
        int size = arrayListD != null ? arrayListD.size() - arrayList4.size() : 0;
        int i2 = 0;
        for (fgh fghVar : arrayList4) {
            int i3 = i2 + 1;
            if ((i2 != 0 || !z || arrayList4.size() != z5hVar2.I().length) && (i2 >= 2 || !member.getDeclaringClass().isEnum() || !(member instanceof Constructor) || arrayList4.size() != z5hVar2.I().length)) {
                if (arrayListD != null) {
                    strF = (String) CollectionsKt.W(i2 + size, arrayListD);
                    if (strF == null) {
                        ktg.c(i2, size, z5hVar2.getName(), fghVar, member);
                        return null;
                    }
                } else {
                    strF = fbu.f(i2, "arg");
                }
                veiVarB.add(new g6h(z5hVar2, strF, fghVar, veiVarB.d(), ufh.VALUE, i2 == arrayList4.size() - 1 && z5hVar2.D()));
            }
            z5hVar2 = z5hVar;
            i2 = i3;
        }
        return a.a(veiVarB);
    }

    public abstract File H();
}
