package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class fv60 {
    public static final Unsafe a;
    public static final Class b;
    public static final dd10 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    static {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z;
        Unsafe unsafe3;
        boolean z2;
        dd10 dd10Var;
        ev60 ev60Var = null;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new c3((byte) 8));
        } catch (Throwable unused) {
            unsafe = null;
        }
        a = unsafe;
        b = jo60.a;
        Class cls = Long.TYPE;
        boolean zI = i(cls);
        Class cls2 = Integer.TYPE;
        boolean zI2 = i(cls2);
        if (unsafe != null) {
            if (zI) {
                ev60Var = new ev60(unsafe, (byte) 1);
            } else if (zI2) {
                ev60Var = new ev60(unsafe, (byte) 0);
            }
        }
        c = ev60Var;
        if (ev60Var == null || (unsafe2 = ev60Var.a) == null) {
            z = false;
        } else {
            try {
                Class<?> cls3 = unsafe2.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (k() == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                Logger.getLogger(fv60.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th)));
            }
        }
        d = z;
        dd10 dd10Var2 = c;
        if (dd10Var2 == null || (unsafe3 = dd10Var2.a) == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = unsafe3.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                Logger.getLogger(fv60.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th2)));
                z2 = false;
            }
        }
        e = z2;
        f = c(byte[].class);
        c(boolean[].class);
        f(boolean[].class);
        c(int[].class);
        f(int[].class);
        c(long[].class);
        f(long[].class);
        c(float[].class);
        f(float[].class);
        c(double[].class);
        f(double[].class);
        c(Object[].class);
        f(Object[].class);
        Field fieldK = k();
        if (fieldK != null && (dd10Var = c) != null) {
            dd10Var.a.objectFieldOffset(fieldK);
        }
        g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Object obj, long j, int i) {
        c.a.putInt(obj, j, i);
    }

    public static void b(Object obj, long j, Object obj2) {
        c.a.putObject(obj, j, obj2);
    }

    public static int c(Class cls) {
        if (e) {
            return c.a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static int d(long j, Object obj) {
        return c.a.getInt(obj, j);
    }

    public static void e(long j, Object obj, byte b2) {
        long j2 = (-4) & j;
        int iD = d(j2, obj);
        int i = ((~((int) j)) & 3) << 3;
        a(obj, j2, ((255 & b2) << i) | (iD & (~(255 << i))));
    }

    public static void f(Class cls) {
        if (e) {
            c.a.arrayIndexScale(cls);
        }
    }

    public static long g(long j, Object obj) {
        return c.a.getLong(obj, j);
    }

    public static void h(long j, Object obj, byte b2) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        a(obj, j2, ((255 & b2) << i) | (d(j2, obj) & (~(255 << i))));
    }

    public static boolean i(Class cls) {
        try {
            Class cls2 = b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Object j(long j, Object obj) {
        return c.a.getObject(obj, j);
    }

    public static Field k() {
        Field declaredField;
        Field declaredField2;
        try {
            declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused) {
            declaredField = null;
        }
        if (declaredField != null) {
            return declaredField;
        }
        try {
            declaredField2 = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField2 = null;
        }
        if (declaredField2 == null || declaredField2.getType() != Long.TYPE) {
            return null;
        }
        return declaredField2;
    }
}
