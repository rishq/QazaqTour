package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rpu extends al6 {
    public final Bundle u;
    public final opu v;
    public String w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rpu(Bundle bundle, opu opuVar) {
        super((byte) 6);
        opuVar.getClass();
        this.u = bundle;
        this.v = opuVar;
        this.w = "";
    }

    @Override // defpackage.al6, defpackage.taa
    public final void E(int i) {
        waj.c0(this.u, this.w, i);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void G(String str) {
        str.getClass();
        waj.f0(this.w, str, this.u);
    }

    @Override // defpackage.al6, defpackage.taa
    public final bl5 b(emv emvVar) {
        emvVar.getClass();
        boolean zF = Intrinsics.f(this.w, "");
        opu opuVar = this.v;
        if (zF) {
            opuVar.getClass();
            return this;
        }
        aaa.b.getClass();
        Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
        waj.e0(this.u, this.w, bundleX);
        opuVar.getClass();
        return new rpu(bundleX, opuVar);
    }

    @Override // defpackage.taa
    public final xzo c() {
        return this.v.a;
    }

    @Override // defpackage.bl5
    public final boolean e(emv emvVar) {
        emvVar.getClass();
        this.v.getClass();
        return false;
    }

    @Override // defpackage.al6, defpackage.taa
    public final void f(double d) {
        String str = this.w;
        str.getClass();
        this.u.putDouble(str, d);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void h(byte b) {
        waj.c0(this.u, this.w, b);
    }

    @Override // defpackage.al6
    public final void l0(emv emvVar, int i) {
        emvVar.getClass();
        this.w = emvVar.f(i);
        this.v.getClass();
    }

    @Override // defpackage.al6, defpackage.taa
    public final void n(emv emvVar, int i) {
        emvVar.getClass();
        waj.c0(this.u, this.w, i);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void r(long j) {
        String str = this.w;
        str.getClass();
        this.u.putLong(str, j);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void u() {
        String str = this.w;
        str.getClass();
        this.u.putString(str, null);
    }

    @Override // defpackage.taa
    public final void v(egh eghVar, Object obj) {
        eghVar.getClass();
        emv descriptor = eghVar.getDescriptor();
        if (Intrinsics.f(descriptor, npu.a)) {
            si4 si4Var = si4.a;
            obj.getClass();
            si4.b(this, (CharSequence) obj);
            return;
        }
        if (Intrinsics.f(descriptor, npu.b)) {
            zp8 zp8Var = zp8.b;
            obj.getClass();
            zp8Var.serialize(this, (Parcelable) obj);
            return;
        }
        if (Intrinsics.f(descriptor, npu.c)) {
            fo8 fo8Var = fo8.b;
            obj.getClass();
            fo8Var.serialize(this, (Serializable) obj);
            return;
        }
        if (Intrinsics.f(descriptor, npu.d)) {
            gmv gmvVar = g6g.a;
            obj.getClass();
            IBinder iBinder = (IBinder) obj;
            iBinder.getClass();
            if (!(this instanceof rpu)) {
                wg3.l(nn1.w(g6g.a.a, this));
                return;
            }
            String str = this.w;
            str.getClass();
            this.u.putBinder(str, iBinder);
            return;
        }
        if (Intrinsics.f(descriptor, npu.i) || Intrinsics.f(descriptor, npu.j)) {
            gmv gmvVar2 = pi4.a;
            obj.getClass();
            CharSequence[] charSequenceArr = (CharSequence[]) obj;
            charSequenceArr.getClass();
            if (!(this instanceof rpu)) {
                wg3.l(nn1.w(pi4.a.a, this));
                return;
            }
            String str2 = this.w;
            str2.getClass();
            this.u.putCharSequenceArray(str2, charSequenceArr);
            return;
        }
        if (Intrinsics.f(descriptor, npu.k) || Intrinsics.f(descriptor, npu.l)) {
            ri4 ri4Var = ri4.a;
            obj.getClass();
            ri4Var.serialize(this, (List) obj);
            return;
        }
        if (Intrinsics.f(descriptor, npu.e) || Intrinsics.f(descriptor, npu.f)) {
            gmv gmvVar3 = p3p.a;
            obj.getClass();
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            parcelableArr.getClass();
            if (!(this instanceof rpu)) {
                wg3.l(nn1.w(p3p.a.a, this));
                return;
            }
            String str3 = this.w;
            str3.getClass();
            this.u.putParcelableArray(str3, parcelableArr);
            return;
        }
        if (Intrinsics.f(descriptor, npu.g) || Intrinsics.f(descriptor, npu.h)) {
            r3p r3pVar = r3p.a;
            obj.getClass();
            r3pVar.serialize(this, (List) obj);
            return;
        }
        if (Intrinsics.f(descriptor, npu.m) || Intrinsics.f(descriptor, npu.n) || Intrinsics.f(descriptor, npu.o)) {
            dww dwwVar = dww.a;
            obj.getClass();
            dwwVar.serialize(this, (SparseArray) obj);
            return;
        }
        emv descriptor2 = eghVar.getDescriptor();
        boolean zF = Intrinsics.f(descriptor2, mpu.a);
        Bundle bundle = this.u;
        if (zF) {
            String str4 = this.w;
            obj.getClass();
            str4.getClass();
            bundle.putIntegerArrayList(str4, mbj.p0((List) obj));
            return;
        }
        if (Intrinsics.f(descriptor2, mpu.b)) {
            String str5 = this.w;
            obj.getClass();
            waj.g0(bundle, str5, (List) obj);
            return;
        }
        if (Intrinsics.f(descriptor2, mpu.c)) {
            String str6 = this.w;
            obj.getClass();
            str6.getClass();
            bundle.putBooleanArray(str6, (boolean[]) obj);
            return;
        }
        if (Intrinsics.f(descriptor2, mpu.d)) {
            String str7 = this.w;
            obj.getClass();
            str7.getClass();
            bundle.putCharArray(str7, (char[]) obj);
            return;
        }
        if (Intrinsics.f(descriptor2, mpu.e)) {
            String str8 = this.w;
            obj.getClass();
            str8.getClass();
            bundle.putDoubleArray(str8, (double[]) obj);
            return;
        }
        if (Intrinsics.f(descriptor2, mpu.f)) {
            String str9 = this.w;
            obj.getClass();
            str9.getClass();
            bundle.putFloatArray(str9, (float[]) obj);
            return;
        }
        if (Intrinsics.f(descriptor2, mpu.g)) {
            String str10 = this.w;
            obj.getClass();
            str10.getClass();
            bundle.putIntArray(str10, (int[]) obj);
            return;
        }
        if (Intrinsics.f(descriptor2, mpu.h)) {
            String str11 = this.w;
            obj.getClass();
            str11.getClass();
            bundle.putLongArray(str11, (long[]) obj);
            return;
        }
        if (!Intrinsics.f(descriptor2, mpu.i)) {
            eghVar.serialize(this, obj);
            return;
        }
        String str12 = this.w;
        obj.getClass();
        str12.getClass();
        bundle.putStringArray(str12, (String[]) obj);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void w(short s) {
        waj.c0(this.u, this.w, s);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void x(boolean z) {
        waj.b0(this.u, this.w, z);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void y(float f) {
        String str = this.w;
        str.getClass();
        this.u.putFloat(str, f);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void z(char c) {
        String str = this.w;
        str.getClass();
        this.u.putChar(str, c);
    }
}
