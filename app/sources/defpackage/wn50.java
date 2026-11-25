package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wn50 extends dd10 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wn50(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // defpackage.dd10
    public final void A(Object obj, long j, float f) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
            case 0:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                unsafe.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // defpackage.dd10
    public final boolean C(long j, Object obj) {
        switch (this.b) {
            case 0:
                return xo50.g ? xo50.j(j, obj) : xo50.k(j, obj);
            default:
                return xo50.g ? xo50.j(j, obj) : xo50.k(j, obj);
        }
    }

    @Override // defpackage.dd10
    public final double l(long j, Object obj) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(unsafe.getLong(obj, j));
    }

    @Override // defpackage.dd10
    public final float r(long j, Object obj) {
        byte b = this.b;
        Unsafe unsafe = this.a;
        switch (b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(unsafe.getInt(obj, j));
    }

    @Override // defpackage.dd10
    public final void t(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!xo50.g) {
                    xo50.d(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    xo50.c(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!xo50.g) {
                    xo50.d(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    xo50.c(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.dd10
    public final void v(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!xo50.g) {
                    xo50.d(j, obj, b);
                } else {
                    xo50.c(j, obj, b);
                }
                break;
            default:
                if (!xo50.g) {
                    xo50.d(j, obj, b);
                } else {
                    xo50.c(j, obj, b);
                }
                break;
        }
    }

    @Override // defpackage.dd10
    public final void x(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }
}
