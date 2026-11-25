package defpackage;

import libcore.io.Memory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bj60 extends dd10 {
    @Override // defpackage.dd10
    public final void B(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.dd10
    public final void D(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.dd10
    public final boolean E(long j, Object obj) {
        return cj60.h ? cj60.m(j, obj) : cj60.n(j, obj);
    }

    @Override // defpackage.dd10
    public final byte k(long j) {
        return Memory.peekByte(j);
    }

    @Override // defpackage.dd10
    public final double q(long j, Object obj) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // defpackage.dd10
    public final float s(long j, Object obj) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // defpackage.dd10
    public final void w(long j, byte[] bArr, long j2, long j3) {
        Memory.peekByteArray(j, bArr, (int) j2, (int) j3);
    }

    @Override // defpackage.dd10
    public final void y(Object obj, long j, boolean z) {
        if (cj60.h) {
            cj60.d(j, obj, z ? (byte) 1 : (byte) 0);
        } else {
            cj60.e(j, obj, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.dd10
    public final void z(long j, Object obj, byte b) {
        if (cj60.h) {
            cj60.d(j, obj, b);
        } else {
            cj60.e(j, obj, b);
        }
    }
}
