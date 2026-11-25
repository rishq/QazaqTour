package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hl20 extends jl20 {
    public static hl20 c;
    public static final w5u d = new w5u(9);
    public final Application b;

    public hl20(Application application) {
        this.b = application;
    }

    @Override // defpackage.jl20, defpackage.il20
    public final bl20 a(Class cls, fgl fglVar) {
        if (this.b != null) {
            return c(cls);
        }
        Application application = (Application) fglVar.a.get(d);
        if (application != null) {
            return d(cls, application);
        }
        if (!ta1.class.isAssignableFrom(cls)) {
            return c5q.v(cls);
        }
        k530.l("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override // defpackage.jl20, defpackage.il20
    public final bl20 c(Class cls) {
        Application application = this.b;
        if (application != null) {
            return d(cls, application);
        }
        k530.o("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final bl20 d(Class cls, Application application) {
        if (!ta1.class.isAssignableFrom(cls)) {
            return c5q.v(cls);
        }
        try {
            bl20 bl20Var = (bl20) cls.getConstructor(Application.class).newInstance(application);
            bl20Var.getClass();
            return bl20Var;
        } catch (IllegalAccessException e) {
            rbc.i(fbu.i(cls, "Cannot create an instance of "), e);
            return null;
        } catch (InstantiationException e2) {
            rbc.i(fbu.i(cls, "Cannot create an instance of "), e2);
            return null;
        } catch (NoSuchMethodException e3) {
            rbc.i(fbu.i(cls, "Cannot create an instance of "), e3);
            return null;
        } catch (InvocationTargetException e4) {
            rbc.i(fbu.i(cls, "Cannot create an instance of "), e4);
            return null;
        }
    }
}
