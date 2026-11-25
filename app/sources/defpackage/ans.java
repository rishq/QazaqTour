package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ans extends pns {
    public final Annotation a;

    public ans(Annotation annotation) {
        annotation.getClass();
        this.a = annotation;
    }

    public final Annotation b() {
        return this.a;
    }

    public final ArrayList c() throws IllegalAccessException, InvocationTargetException {
        bns mnsVar;
        Annotation annotation = this.a;
        Method[] declaredMethods = vbh.E(vbh.A(annotation)).getDeclaredMethods();
        declaredMethods.getClass();
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object objInvoke = method.invoke(annotation, null);
            objInvoke.getClass();
            ckl cklVarE = ckl.e(method.getName());
            Class<?> cls = objInvoke.getClass();
            List list = zms.a;
            if (Enum.class.isAssignableFrom(cls)) {
                mnsVar = new qns(cklVarE, (Enum) objInvoke);
            } else if (objInvoke instanceof Annotation) {
                mnsVar = new cns(cklVarE, (Annotation) objInvoke);
            } else if (objInvoke instanceof Object[]) {
                mnsVar = new dns(cklVarE, (Object[]) objInvoke);
            } else {
                mnsVar = objInvoke instanceof Class ? new mns(cklVarE, (Class) objInvoke) : new sns(cklVarE, objInvoke);
            }
            arrayList.add(mnsVar);
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ans) {
            return this.a == ((ans) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.a);
    }

    public final String toString() {
        return ans.class.getName() + ": " + this.a;
    }
}
