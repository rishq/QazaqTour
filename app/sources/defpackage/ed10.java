package defpackage;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ed10 {
    public final /* synthetic */ byte a;
    public final Unsafe b;

    public /* synthetic */ ed10(Unsafe unsafe, byte b) {
        this.a = b;
        this.b = unsafe;
    }

    public boolean a(long j, Object obj) {
        if (gd10.g) {
            return gd10.f(j, obj) != 0;
        }
        return gd10.g(j, obj) != 0;
    }

    public byte b(long j, Object obj) {
        return gd10.g ? gd10.f(j, obj) : gd10.g(j, obj);
    }

    public double c(long j, Object obj) {
        return Double.longBitsToDouble(this.b.getLong(obj, j));
    }

    public float d(long j, Object obj) {
        return Float.intBitsToFloat(this.b.getInt(obj, j));
    }

    public void e(Object obj, long j, boolean z) {
        if (gd10.g) {
            gd10.m(j, obj, z ? (byte) 1 : (byte) 0);
        } else {
            gd10.n(j, obj, z ? (byte) 1 : (byte) 0);
        }
    }

    public void f(Object obj, long j, byte b) {
        if (gd10.g) {
            gd10.m(j, obj, b);
        } else {
            gd10.n(j, obj, b);
        }
    }

    public void g(Object obj, long j, double d) {
        this.b.putLong(obj, j, Double.doubleToLongBits(d));
    }

    public void h(Object obj, long j, float f) {
        this.b.putInt(obj, j, Float.floatToIntBits(f));
    }

    public boolean i() {
        byte b = this.a;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        Unsafe unsafe = this.b;
        switch (b) {
            case 0:
                if (unsafe != null) {
                    try {
                        Class<?> cls3 = unsafe.getClass();
                        cls3.getMethod("objectFieldOffset", Field.class);
                        cls3.getMethod("arrayBaseOffset", Class.class);
                        cls3.getMethod("arrayIndexScale", Class.class);
                        cls3.getMethod("getInt", Object.class, cls2);
                        cls3.getMethod("putInt", Object.class, cls2, cls);
                        cls3.getMethod("getLong", Object.class, cls2);
                        cls3.getMethod("putLong", Object.class, cls2, cls2);
                        cls3.getMethod("getObject", Object.class, cls2);
                        cls3.getMethod("putObject", Object.class, cls2, Object.class);
                        return true;
                    } catch (Throwable th) {
                        gd10.k(th);
                    }
                }
                return false;
            default:
                if (unsafe != null) {
                    try {
                        Class<?> cls4 = unsafe.getClass();
                        cls4.getMethod("objectFieldOffset", Field.class);
                        cls4.getMethod("arrayBaseOffset", Class.class);
                        cls4.getMethod("arrayIndexScale", Class.class);
                        cls4.getMethod("getInt", Object.class, cls2);
                        cls4.getMethod("putInt", Object.class, cls2, cls);
                        cls4.getMethod("getLong", Object.class, cls2);
                        cls4.getMethod("putLong", Object.class, cls2, cls2);
                        cls4.getMethod("getObject", Object.class, cls2);
                        cls4.getMethod("putObject", Object.class, cls2, Object.class);
                        return true;
                    } catch (Throwable th2) {
                        hd10.i(th2);
                    }
                }
                return false;
        }
    }

    public boolean j() {
        return false;
    }
}
