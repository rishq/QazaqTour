package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qpu extends ut3 {
    public final Bundle c;
    public final opu d;
    public String e;
    public int f;

    public qpu(Bundle bundle, opu opuVar) {
        opuVar.getClass();
        this.c = bundle;
        this.d = opuVar;
        this.e = "";
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final String B() {
        return x9j.N(this.c, this.e);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final int C(emv emvVar) {
        emvVar.getClass();
        return x9j.G(this.c, this.e);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final boolean D() {
        return !x9j.U(this.c, this.e);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final byte F() {
        return (byte) x9j.G(this.c, this.e);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final zk5 b(emv emvVar) {
        emvVar.getClass();
        return Intrinsics.f(this.e, "") ? this : new qpu(x9j.L(this.c, this.e), this.d);
    }

    @Override // defpackage.zk5
    public final xzo c() {
        return this.d.a;
    }

    @Override // defpackage.xh8
    public final Object f(egh eghVar) {
        Object objA;
        eghVar.getClass();
        emv descriptor = eghVar.getDescriptor();
        if (Intrinsics.f(descriptor, npu.a)) {
            si4 si4Var = si4.a;
            objA = si4.a(this);
        } else if (Intrinsics.f(descriptor, npu.b)) {
            objA = zp8.b.deserialize(this);
        } else if (Intrinsics.f(descriptor, npu.c)) {
            objA = fo8.b.deserialize(this);
        } else if (Intrinsics.f(descriptor, npu.d)) {
            objA = g6g.a(this);
        } else if (Intrinsics.f(descriptor, npu.i) || Intrinsics.f(descriptor, npu.j)) {
            objA = pi4.a(this);
        } else if (Intrinsics.f(descriptor, npu.k) || Intrinsics.f(descriptor, npu.l)) {
            objA = ri4.a.deserialize(this);
        } else if (Intrinsics.f(descriptor, npu.e)) {
            Parcelable[] parcelableArrA = p3p.a(this);
            Object objDeserialize = eghVar.deserialize(o9a.c);
            objDeserialize.getClass();
            objA = Arrays.copyOf(parcelableArrA, parcelableArrA.length, vbh.E(tos.a.b(objDeserialize.getClass())));
        } else if (Intrinsics.f(descriptor, npu.f)) {
            objA = p3p.a(this);
        } else if (Intrinsics.f(descriptor, npu.g) || Intrinsics.f(descriptor, npu.h)) {
            objA = r3p.a.deserialize(this);
        } else {
            objA = (Intrinsics.f(descriptor, npu.m) || Intrinsics.f(descriptor, npu.n) || Intrinsics.f(descriptor, npu.o)) ? dww.a.deserialize(this) : null;
        }
        if (objA != null) {
            return objA;
        }
        emv descriptor2 = eghVar.getDescriptor();
        boolean zF = Intrinsics.f(descriptor2, mpu.a);
        Bundle bundle = this.c;
        if (zF) {
            String str = this.e;
            str.getClass();
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str);
            if (integerArrayList != null) {
                return integerArrayList;
            }
            baj.X(str);
            throw null;
        }
        if (Intrinsics.f(descriptor2, mpu.b)) {
            return x9j.P(bundle, this.e);
        }
        if (Intrinsics.f(descriptor2, mpu.c)) {
            String str2 = this.e;
            str2.getClass();
            boolean[] booleanArray = bundle.getBooleanArray(str2);
            if (booleanArray != null) {
                return booleanArray;
            }
            baj.X(str2);
            throw null;
        }
        if (Intrinsics.f(descriptor2, mpu.d)) {
            String str3 = this.e;
            str3.getClass();
            char[] charArray = bundle.getCharArray(str3);
            if (charArray != null) {
                return charArray;
            }
            baj.X(str3);
            throw null;
        }
        if (Intrinsics.f(descriptor2, mpu.e)) {
            String str4 = this.e;
            str4.getClass();
            double[] doubleArray = bundle.getDoubleArray(str4);
            if (doubleArray != null) {
                return doubleArray;
            }
            baj.X(str4);
            throw null;
        }
        if (Intrinsics.f(descriptor2, mpu.f)) {
            String str5 = this.e;
            str5.getClass();
            float[] floatArray = bundle.getFloatArray(str5);
            if (floatArray != null) {
                return floatArray;
            }
            baj.X(str5);
            throw null;
        }
        if (Intrinsics.f(descriptor2, mpu.g)) {
            return x9j.H(bundle, this.e);
        }
        if (!Intrinsics.f(descriptor2, mpu.h)) {
            return Intrinsics.f(descriptor2, mpu.i) ? x9j.O(bundle, this.e) : eghVar.deserialize(this);
        }
        String str6 = this.e;
        str6.getClass();
        long[] longArray = bundle.getLongArray(str6);
        if (longArray != null) {
            return longArray;
        }
        baj.X(str6);
        throw null;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final int k() {
        return x9j.G(this.c, this.e);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final long o() {
        return x9j.J(this.c, this.e);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final short p() {
        return (short) x9j.G(this.c, this.e);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final float q() {
        return x9j.F(this.c, this.e);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final double s() {
        return x9j.E(this.c, this.e);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final boolean v() {
        return x9j.C(this.c, this.e);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final char w() {
        String str = this.e;
        str.getClass();
        Bundle bundle = this.c;
        char c = bundle.getChar(str, (char) 0);
        if (c != 0 || bundle.getChar(str, (char) 65535) != 65535) {
            return c;
        }
        baj.X(str);
        throw null;
    }

    @Override // defpackage.zk5
    public final int y(emv emvVar) {
        emvVar.getClass();
        boolean zF = Intrinsics.f(emvVar.b(), aex.v);
        Bundle bundle = this.c;
        int size = (zF || Intrinsics.f(emvVar.b(), aex.w)) ? bundle.size() : emvVar.e();
        while (true) {
            int i = this.f;
            if (i >= size) {
                return -1;
            }
            String strF = emvVar.f(i);
            if (!emvVar.j(this.f) || x9j.v(bundle, strF)) {
                this.e = strF;
                int i2 = this.f;
                this.f = i2 + 1;
                return i2;
            }
            this.f++;
        }
    }
}
