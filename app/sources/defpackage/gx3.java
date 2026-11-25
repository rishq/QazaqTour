package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class gx3 extends px3 {
    public final boolean e;

    public gx3(Method method, boolean z, Type[] typeArr) {
        Type genericReturnType = method.getGenericReturnType();
        genericReturnType.getClass();
        if (z) {
            lb1 lb1Var = new lb1(2);
            lb1Var.c(method.getDeclaringClass());
            lb1Var.g(typeArr);
            ArrayList arrayList = lb1Var.b;
            typeArr = (Type[]) arrayList.toArray(new Type[arrayList.size()]);
        }
        super(method, genericReturnType, typeArr);
        this.e = genericReturnType.equals(Void.TYPE);
    }

    @Override // defpackage.yw3
    public Object call(Object[] objArr) {
        objArr.getClass();
        e(objArr);
        return ((Field) this.c).get(this.e ? w52.w(objArr) : null);
    }

    public Object g(Object obj, Object[] objArr) {
        objArr.getClass();
        return this.e ? Unit.a : ((Method) this.c).invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ gx3(Method method, boolean z, int i) {
        z = (i & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        this(method, z, genericParameterTypes);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public gx3(Field field, boolean z) {
        Type genericType = field.getGenericType();
        genericType.getClass();
        super(field, genericType, z ? new Type[]{field.getDeclaringClass()} : new Type[0]);
        this.e = z;
    }
}
