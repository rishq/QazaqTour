package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qf20 {
    public final j52 a;
    public final j52 b;
    public final j52 c;

    public qf20(j52 j52Var, j52 j52Var2, j52 j52Var3) {
        this.a = j52Var;
        this.b = j52Var2;
        this.c = j52Var3;
    }

    public abstract rf20 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        j52 j52Var = this.c;
        Class cls2 = (Class) j52Var.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(fbu.j(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        j52Var.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        j52 j52Var = this.a;
        Method method = (Method) j52Var.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, qf20.class.getClassLoader()).getDeclaredMethod("read", qf20.class);
        j52Var.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        j52 j52Var = this.b;
        Method method = (Method) j52Var.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, qf20.class);
        j52Var.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((rf20) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((rf20) this).e.readParcelable(rf20.class.getClassLoader());
    }

    public final sf20 h() {
        String string = ((rf20) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (sf20) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            rbc.i("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            rbc.i("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            rbc.i("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            rbc.i("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((rf20) this).e.writeInt(i);
    }

    public final void k(sf20 sf20Var) {
        if (sf20Var == null) {
            ((rf20) this).e.writeString(null);
            return;
        }
        try {
            ((rf20) this).e.writeString(b(sf20Var.getClass()).getName());
            rf20 rf20VarA = a();
            try {
                d(sf20Var.getClass()).invoke(null, sf20Var, rf20VarA);
                Parcel parcel = rf20VarA.e;
                int i = rf20VarA.i;
                if (i >= 0) {
                    int i2 = rf20VarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                rbc.i("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                rbc.i("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                rbc.i("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                rbc.i("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            rbc.i(sf20Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
