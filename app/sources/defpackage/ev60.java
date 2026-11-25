package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ev60 extends dd10 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ev60(Unsafe unsafe, byte b) {
        super(unsafe);
        this.b = b;
    }

    @Override // defpackage.dd10
    public final double l(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // defpackage.dd10
    public final void m(long j, Object obj, byte b) {
        switch (this.b) {
            case 0:
                if (!fv60.g) {
                    fv60.h(j, obj, b);
                } else {
                    fv60.e(j, obj, b);
                }
                break;
            default:
                if (!fv60.g) {
                    fv60.h(j, obj, b);
                } else {
                    fv60.e(j, obj, b);
                }
                break;
        }
    }

    @Override // defpackage.dd10
    public final void n(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                this.a.putLong(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.dd10
    public final void o(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
            default:
                this.a.putInt(obj, j, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // defpackage.dd10
    public final void p(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!fv60.g) {
                    fv60.h(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    fv60.e(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!fv60.g) {
                    fv60.h(j, obj, z ? (byte) 1 : (byte) 0);
                } else {
                    fv60.e(j, obj, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.dd10
    public final float r(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // defpackage.dd10
    public final boolean u(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (fv60.g) {
                    if (((byte) (fv60.d((-4) & j, obj) >>> ((int) (((~j) & 3) << 3)))) == 0) {
                        return false;
                    }
                } else if (((byte) (fv60.d((-4) & j, obj) >>> ((int) ((j & 3) << 3)))) == 0) {
                    return false;
                }
                return true;
            default:
                if (fv60.g) {
                    if (((byte) (fv60.d((-4) & j, obj) >>> ((int) (((~j) & 3) << 3)))) == 0) {
                        return false;
                    }
                } else if (((byte) (fv60.d((-4) & j, obj) >>> ((int) ((j & 3) << 3)))) == 0) {
                    return false;
                }
                return true;
        }
    }
}
