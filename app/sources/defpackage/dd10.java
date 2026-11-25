package defpackage;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dd10 {
    public final Unsafe a;

    public /* synthetic */ dd10(Unsafe unsafe) {
        this.a = unsafe;
    }

    public abstract void A(Object obj, long j, float f);

    public void B(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    public abstract boolean C(long j, Object obj);

    public void D(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    public boolean E(long j, Object obj) {
        return cj60.h ? cj60.m(j, obj) : cj60.n(j, obj);
    }

    public abstract boolean a(long j, Object obj);

    public abstract byte b(long j, Object obj);

    public abstract double c(long j, Object obj);

    public abstract float d(long j, Object obj);

    public abstract void e(Object obj, long j, boolean z);

    public abstract void f(Object obj, long j, byte b);

    public abstract void g(Object obj, long j, double d);

    public abstract void h(Object obj, long j, float f);

    public boolean i() {
        Unsafe unsafe = this.a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            fd10.k(th);
            return false;
        }
    }

    public abstract boolean j();

    public abstract byte k(long j);

    public abstract double l(long j, Object obj);

    public abstract void m(long j, Object obj, byte b);

    public abstract void n(Object obj, long j, double d);

    public abstract void o(Object obj, long j, float f);

    public abstract void p(Object obj, long j, boolean z);

    public double q(long j, Object obj) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    public abstract float r(long j, Object obj);

    public float s(long j, Object obj) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    public abstract void t(Object obj, long j, boolean z);

    public abstract boolean u(long j, Object obj);

    public abstract void v(long j, Object obj, byte b);

    public abstract void w(long j, byte[] bArr, long j2, long j3);

    public abstract void x(Object obj, long j, double d);

    public void y(Object obj, long j, boolean z) {
        if (cj60.h) {
            cj60.d(j, obj, z ? (byte) 1 : (byte) 0);
        } else {
            cj60.e(j, obj, z ? (byte) 1 : (byte) 0);
        }
    }

    public void z(long j, Object obj, byte b) {
        if (cj60.h) {
            cj60.d(j, obj, b);
        } else {
            cj60.e(j, obj, b);
        }
    }
}
