package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class f6 implements Function1 {
    public final /* synthetic */ byte b;
    public static final f6 c = new f6(0);
    public static final f6 d = new f6(1);
    public static final f6 e = new f6(2);
    public static final f6 f = new f6(3);
    public static final f6 g = new f6(4);
    public static final f6 h = new f6(5);
    public static final f6 i = new f6(6);
    public static final f6 j = new f6(7);
    public static final f6 k = new f6(8);
    public static final f6 l = new f6(9);
    public static final f6 m = new f6(10);
    public static final f6 n = new f6(11);
    public static final f6 o = new f6(12);
    public static final f6 p = new f6(HttpConstants.CR);
    public static final f6 q = new f6(14);
    public static final f6 r = new f6(15);
    public static final f6 s = new f6(16);
    public static final f6 t = new f6(17);
    public static final f6 u = new f6(18);
    public static final f6 v = new f6(19);
    public static final f6 w = new f6(20);
    public static final f6 x = new f6(21);
    public static final f6 y = new f6(22);
    public static final f6 z = new f6(23);
    public static final f6 A = new f6(24);
    public static final f6 B = new f6(25);
    public static final f6 C = new f6(26);
    public static final f6 D = new f6(27);
    public static final f6 E = new f6(28);
    public static final f6 F = new f6(29);

    public /* synthetic */ f6(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01b7  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String string;
        boolean z2;
        Class<?> declaringClass;
        switch (this.b) {
            case 0:
                ((Boolean) obj).getClass();
                return new g6(a.c(oua.d));
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof boolean[]) {
                    string = Arrays.toString((boolean[]) value);
                    string.getClass();
                } else if (value instanceof char[]) {
                    string = Arrays.toString((char[]) value);
                    string.getClass();
                } else if (value instanceof byte[]) {
                    string = Arrays.toString((byte[]) value);
                    string.getClass();
                } else if (value instanceof short[]) {
                    string = Arrays.toString((short[]) value);
                    string.getClass();
                } else if (value instanceof int[]) {
                    string = Arrays.toString((int[]) value);
                    string.getClass();
                } else if (value instanceof float[]) {
                    string = Arrays.toString((float[]) value);
                    string.getClass();
                } else if (value instanceof long[]) {
                    string = Arrays.toString((long[]) value);
                    string.getClass();
                } else if (value instanceof double[]) {
                    string = Arrays.toString((double[]) value);
                    string.getClass();
                } else if (value instanceof Object[]) {
                    string = Arrays.toString((Object[]) value);
                    string.getClass();
                } else {
                    string = value.toString();
                }
                return str + '=' + string;
            case 2:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                dgh[] dghVarArr = jiv.a;
                liv livVar = hiv.p;
                Unit unit = Unit.a;
                mivVar.d(livVar, unit);
                return unit;
            case 3:
                fw3 fw3Var = (fw3) obj;
                int i2 = dp3.l;
                fw3Var.getClass();
                return Boolean.valueOf(CollectionsKt.O(rzi.G(fw3Var), tww.f));
            case 4:
                fw3 fw3Var2 = (fw3) obj;
                int i3 = dp3.l;
                fw3Var2.getClass();
                if (fw3Var2 instanceof q4e) {
                    z2 = CollectionsKt.O(rzi.G(fw3Var2), tww.f);
                }
                return Boolean.valueOf(z2);
            case 5:
                Class cls = (Class) obj;
                dn5 dn5Var = jv3.a;
                cls.getClass();
                return new ieh(cls);
            case 6:
                Class cls2 = (Class) obj;
                dn5 dn5Var2 = jv3.a;
                cls2.getClass();
                return new tfh(cls2);
            case 7:
                Class cls3 = (Class) obj;
                dn5 dn5Var3 = jv3.a;
                cls3.getClass();
                ieh iehVarA = jv3.a(cls3);
                y9a y9aVar = y9a.b;
                return e78.v(iehVarA, y9aVar, false, y9aVar, 8);
            case 8:
                Class cls4 = (Class) obj;
                dn5 dn5Var4 = jv3.a;
                cls4.getClass();
                ieh iehVarA2 = jv3.a(cls4);
                y9a y9aVar2 = y9a.b;
                return e78.v(iehVarA2, y9aVar2, true, y9aVar2, 8);
            case 9:
                dn5 dn5Var5 = jv3.a;
                ((Class) obj).getClass();
                return new ConcurrentHashMap();
            case 10:
                ceh cehVar = (ceh) obj;
                cehVar.getClass();
                if (!cehVar.g() || (declaringClass = vbh.E(cehVar).getDeclaringClass()) == null) {
                    return null;
                }
                return tos.a.b(declaringClass);
            case 11:
                ceh cehVar2 = (ceh) obj;
                cehVar2.getClass();
                return cehVar2.getTypeParameters();
            case 12:
                od10 od10Var = (od10) obj;
                od10Var.getClass();
                return Boolean.valueOf(od10Var.c0() instanceof y84);
            case 13:
                ((q4e) obj).getClass();
                return null;
            case 14:
                ((q4e) obj).getClass();
                return null;
            case 15:
                ((q4e) obj).getClass();
                return null;
            case 16:
                fw3 fw3Var3 = (fw3) obj;
                fw3Var3.getClass();
                return Boolean.valueOf(b0f.u(fw3Var3));
            case 17:
                zg1 zg1Var = (zg1) obj;
                zg1Var.getClass();
                return new rz4(zg1Var, (byte) 0);
            case 18:
                return Boolean.valueOf(obj instanceof dk6);
            case 19:
                dfh dfhVar = (dfh) obj;
                dfhVar.getClass();
                return "  - " + dfhVar + " (" + d3j.L(dfhVar) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            case 20:
                TypeVariable typeVariable = (TypeVariable) obj;
                typeVariable.getClass();
                Type[] bounds = typeVariable.getBounds();
                bounds.getClass();
                Object objW = w52.w(bounds);
                if (objW instanceof TypeVariable) {
                    return (TypeVariable) objW;
                }
                return null;
            case 21:
                Class cls5 = (Class) obj;
                cls5.getClass();
                if (Modifier.isStatic(cls5.getModifiers())) {
                    return null;
                }
                return cls5.getDeclaringClass();
            case 22:
                Class cls6 = (Class) obj;
                cls6.getClass();
                TypeVariable[] typeParameters = cls6.getTypeParameters();
                typeParameters.getClass();
                return w52.s(typeParameters);
            case 23:
                ParameterizedType parameterizedType = (ParameterizedType) obj;
                parameterizedType.getClass();
                Type ownerType = parameterizedType.getOwnerType();
                if (ownerType instanceof ParameterizedType) {
                    return (ParameterizedType) ownerType;
                }
                return null;
            case 24:
                ParameterizedType parameterizedType2 = (ParameterizedType) obj;
                parameterizedType2.getClass();
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                actualTypeArguments.getClass();
                return w52.X(actualTypeArguments);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                dfh dfhVar2 = (dfh) obj;
                dfhVar2.getClass();
                return "  - " + dfhVar2 + " (" + d3j.J(dfhVar2) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                nkh nkhVar = (nkh) obj;
                nkhVar.getClass();
                return nkhVar.e;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                nkh nkhVar2 = (nkh) obj;
                nkhVar2.getClass();
                return nkhVar2.c;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                f76 f76Var = (f76) obj;
                f76Var.getClass();
                lng lngVar = f76Var.e;
                g76 g76Var = f76Var.c;
                lng.y(lngVar, g76Var.d, 0.0f, 6);
                i550.r(f76Var.f, g76Var.e, 0.0f, 6);
                return Unit.a;
            default:
                vz4 vz4Var = (vz4) ((sw8) obj).a.get("colorBackgroundAccent");
                long j2 = vz4Var.a;
                return vz4Var;
        }
    }
}
