package defpackage;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yc10 extends dd10 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yc10(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // defpackage.dd10
    public final boolean a(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (fd10.g) {
                    if (fd10.f(j, obj) == 0) {
                        return false;
                    }
                } else if (fd10.g(j, obj) == 0) {
                    return false;
                }
                return true;
            case 1:
                if (fd10.g) {
                    if (fd10.f(j, obj) == 0) {
                        return false;
                    }
                } else if (fd10.g(j, obj) == 0) {
                    return false;
                }
                return true;
            default:
                return this.a.getBoolean(obj, j);
        }
    }

    @Override // defpackage.dd10
    public final byte b(long j, Object obj) {
        switch (this.b) {
            case 0:
                return fd10.g ? fd10.f(j, obj) : fd10.g(j, obj);
            case 1:
                return fd10.g ? fd10.f(j, obj) : fd10.g(j, obj);
            default:
                return this.a.getByte(obj, j);
        }
    }

    @Override // defpackage.dd10
    public final double c(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Double.longBitsToDouble(this.a.getLong(obj, j));
            case 1:
                return Double.longBitsToDouble(this.a.getLong(obj, j));
            default:
                return this.a.getDouble(obj, j);
        }
    }

    @Override // defpackage.dd10
    public final float d(long j, Object obj) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat(this.a.getInt(obj, j));
            case 1:
                return Float.intBitsToFloat(this.a.getInt(obj, j));
            default:
                return this.a.getFloat(obj, j);
        }
    }

    @Override // defpackage.dd10
    public final void e(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!fd10.g) {
                    fd10.n(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    fd10.m(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
            case 1:
                if (!fd10.g) {
                    fd10.n(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    fd10.m(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                this.a.putBoolean(obj, j, z);
                break;
        }
    }

    @Override // defpackage.dd10
    public final void f(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!fd10.g) {
                    fd10.n(j, obj, b);
                } else {
                    fd10.m(j, obj, b);
                }
                break;
            case 1:
                if (!fd10.g) {
                    fd10.n(j, obj, b);
                } else {
                    fd10.m(j, obj, b);
                }
                break;
            default:
                this.a.putByte(obj, j, b);
                break;
        }
    }

    @Override // defpackage.dd10
    public final void g(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            case 1:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.a.putDouble(obj, j, d);
                break;
        }
    }

    @Override // defpackage.dd10
    public final void h(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            case 1:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putFloat(obj, j, f);
                break;
        }
    }

    @Override // defpackage.dd10
    public boolean i() {
        switch (this.b) {
            case 2:
                if (!super.i()) {
                    return false;
                }
                try {
                    Class<?> cls = this.a.getClass();
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getByte", Object.class, cls2);
                    cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                    cls.getMethod("getBoolean", Object.class, cls2);
                    cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                    cls.getMethod("getFloat", Object.class, cls2);
                    cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                    cls.getMethod("getDouble", Object.class, cls2);
                    cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                    return true;
                } catch (Throwable th) {
                    fd10.k(th);
                    return false;
                }
            default:
                return super.i();
        }
    }

    @Override // defpackage.dd10
    public final boolean j() {
        switch (this.b) {
            case 0:
            case 1:
                return false;
            default:
                Unsafe unsafe = this.a;
                if (unsafe == null) {
                    return false;
                }
                try {
                    Class<?> cls = unsafe.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getLong", Object.class, cls2);
                    if (fd10.c() == null) {
                        return false;
                    }
                    try {
                        Class<?> cls3 = unsafe.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        fd10.k(th);
                        return false;
                    }
                } catch (Throwable th2) {
                    fd10.k(th2);
                    return false;
                }
        }
    }
}
