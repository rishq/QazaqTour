package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uhe {
    public final s4 a;
    public final Object b;
    public final s4 c;
    public final the d;
    public final Method e;

    public uhe(s4 s4Var, Object obj, s4 s4Var2, the theVar, Class cls) {
        if (s4Var == null) {
            k530.l("Null containingTypeDefaultInstance");
            throw null;
        }
        if (theVar.c == c730.MESSAGE && s4Var2 == null) {
            k530.l("Null messageDefaultInstance");
            throw null;
        }
        this.a = s4Var;
        this.b = obj;
        this.c = s4Var2;
        this.d = theVar;
        if (!rvg.class.isAssignableFrom(cls)) {
            this.e = null;
            return;
        }
        try {
            this.e = cls.getMethod(CoreConstants.VALUE_OF, Integer.TYPE);
        } catch (NoSuchMethodException e) {
            String name = cls.getName();
            rbc.i(u.q(new StringBuilder(name.length() + 52), "Generated message class \"", name, "\" missing method \"valueOf\"."), e);
            throw null;
        }
    }

    public final Object a(Object obj) {
        if (this.d.c.getJavaType() != g730.ENUM) {
            return obj;
        }
        try {
            return this.e.invoke(null, (Integer) obj);
        } catch (IllegalAccessException e) {
            rbc.i("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            rbc.i("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public final Object b(Object obj) {
        return this.d.c.getJavaType() == g730.ENUM ? Integer.valueOf(((rvg) obj).getNumber()) : obj;
    }
}
