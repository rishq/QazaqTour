package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bw2 implements Function0 {
    public static final bw2 c = new bw2(0);
    public static final bw2 d = new bw2(1);
    public static final bw2 e = new bw2(2);
    public static final bw2 f = new bw2(3);
    public static final bw2 g = new bw2(4);
    public static final bw2 h = new bw2(5);
    public static final bw2 i = new bw2(6);
    public static final bw2 j = new bw2(7);
    public static final bw2 k = new bw2(8);
    public static final bw2 l = new bw2(9);
    public static final bw2 m = new bw2(10);
    public static final bw2 n = new bw2(11);
    public static final bw2 o = new bw2(12);
    public static final bw2 p = new bw2(HttpConstants.CR);
    public static final bw2 q = new bw2(14);
    public static final bw2 r = new bw2(15);
    public final /* synthetic */ byte b;

    public /* synthetic */ bw2(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException {
        f69 f69Var;
        f69 f69Var2;
        byte b = this.b;
        Class cls = Void.TYPE;
        int i2 = 0;
        switch (b) {
            case 0:
                return new vz4(uq50.b(1308617531));
            case 1:
                vo3 vo3Var = vo3.a;
                ServiceLoader serviceLoaderLoad = ServiceLoader.load(wo3.class, wo3.class.getClassLoader());
                serviceLoaderLoad.getClass();
                wo3 wo3Var = (wo3) CollectionsKt.V(serviceLoaderLoad);
                if (wo3Var != null) {
                    return wo3Var;
                }
                k530.f("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
                return null;
            case 2:
                return Unit.a;
            case 3:
                ol8 ol8Var = new ol8(new fcj("DefaultBuiltIns"));
                ol8Var.c(false);
                return ol8Var;
            case 4:
                dgh[] dghVarArr = m59.k;
                cls.getClass();
                return cls;
            case 5:
                nv5 nv5Var = g69.c;
                Field[] fields = g69.class.getFields();
                fields.getClass();
                ArrayList<Field> arrayList = new ArrayList();
                int length = fields.length;
                while (i2 < length) {
                    Field field = fields[i2];
                    if (Modifier.isStatic(field.getModifiers())) {
                        arrayList.add(field);
                    }
                    i2++;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Field field2 : arrayList) {
                    Object obj = field2.get(null);
                    g69 g69Var = obj instanceof g69 ? (g69) obj : null;
                    if (g69Var != null) {
                        int i3 = g69Var.b;
                        String name = field2.getName();
                        name.getClass();
                        f69Var = new f69(i3, name);
                    } else {
                        f69Var = null;
                    }
                    if (f69Var != null) {
                        arrayList2.add(f69Var);
                    }
                }
                return arrayList2;
            case 6:
                nv5 nv5Var2 = g69.c;
                Field[] fields2 = g69.class.getFields();
                fields2.getClass();
                ArrayList arrayList3 = new ArrayList();
                int length2 = fields2.length;
                while (i2 < length2) {
                    Field field3 = fields2[i2];
                    if (Modifier.isStatic(field3.getModifiers())) {
                        arrayList3.add(field3);
                    }
                    i2++;
                }
                ArrayList<Field> arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (Intrinsics.f(((Field) obj2).getType(), Integer.TYPE)) {
                        arrayList4.add(obj2);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                for (Field field4 : arrayList4) {
                    Object obj3 = field4.get(null);
                    obj3.getClass();
                    int iIntValue = ((Integer) obj3).intValue();
                    if (iIntValue == ((-iIntValue) & iIntValue)) {
                        String name2 = field4.getName();
                        name2.getClass();
                        f69Var2 = new f69(iIntValue, name2);
                    } else {
                        f69Var2 = null;
                    }
                    if (f69Var2 != null) {
                        arrayList5.add(f69Var2);
                    }
                }
                return arrayList5;
            case 7:
                int i4 = k79.h;
                return y9a.b;
            case 8:
                Set set = r79.b;
                return y9a.b;
            case 9:
                uta utaVar = uta.b;
                v2y v2yVar = ol8.f;
                return gn1.I();
            case 10:
                return Unit.a;
            case 11:
                return null;
            case 12:
                dgh[] dghVarArr2 = k5h.g;
                return rjk.b(new Pair(b5h.a, new idx((Object) "Deprecated in Java")));
            case 13:
                p2l p2lVar = p2l.a;
                ServiceLoader serviceLoaderLoad2 = ServiceLoader.load(q2l.class, q2l.class.getClassLoader());
                serviceLoaderLoad2.getClass();
                List listM0 = CollectionsKt.M0(serviceLoaderLoad2);
                if (!listM0.isEmpty()) {
                    return listM0;
                }
                k530.f("No MetadataExtensions instances found in the classpath. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
                return null;
            case 14:
                return null;
            case 15:
                fgh fghVar = h2x.a;
                cls.getClass();
                return cls;
            case 16:
                return new Object[10];
            case 17:
                return new Float[9];
            case 18:
                return new Object[7];
            case 19:
                return new Object[7];
            case 20:
                return new Object[6];
            case 21:
                throw null;
            case 22:
                return new Object[8];
            case 23:
                return new Object[13];
            case 24:
                return new Object[7];
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new Object[7];
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new Object[7];
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new Object[7];
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new Object[6];
            default:
                return new Object[5];
        }
    }

    public /* synthetic */ bw2(Object obj, byte b) {
        this.b = b;
    }
}
