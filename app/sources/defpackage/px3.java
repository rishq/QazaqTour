package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class px3 implements yw3 {
    public final /* synthetic */ byte a = 0;
    public final List b;
    public final Member c;
    public final Type d;

    public px3(Method method, List list) {
        this.c = method;
        this.b = list;
        Class<?> returnType = method.getReturnType();
        returnType.getClass();
        this.d = returnType;
    }

    @Override // defpackage.yw3
    public final List a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.yw3
    public final Member b() {
        switch (this.a) {
            case 0:
                return this.c;
            default:
                return null;
        }
    }

    @Override // defpackage.yw3
    public final boolean c() {
        switch (this.a) {
        }
        return false;
    }

    public void d(int i) {
        if (a().size() == i) {
            return;
        }
        r82.h(a().size(), i);
    }

    public void e(Object[] objArr) {
        objArr.getClass();
        d(objArr.length);
    }

    public void f(Object obj) {
        if (obj == null || !this.c.getDeclaringClass().isInstance(obj)) {
            k530.l("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // defpackage.yw3
    public final Type getReturnType() {
        switch (this.a) {
            case 0:
                return this.d;
            default:
                return (Class) this.d;
        }
    }

    public px3(Member member, Type type, Type[] typeArr) {
        this.c = member;
        this.d = type;
        this.b = w52.X(typeArr);
    }
}
