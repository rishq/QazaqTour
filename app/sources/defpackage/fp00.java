package defpackage;

import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fp00 extends up00 {
    public boolean b;
    public boolean c;
    public nzw e;
    public final t040 f;
    public Runnable g;
    public final /* synthetic */ aq00 h;
    public long a = -1;
    public byte d = 0;

    public fp00(aq00 aq00Var) {
        this.h = aq00Var;
        t040 t040Var = new t040((byte) 11, false);
        long[] jArr = new long[20];
        t040Var.c = jArr;
        t040Var.e = new float[20];
        t040Var.d = 0;
        Arrays.fill(jArr, Long.MIN_VALUE);
        this.f = t040Var;
    }

    @Override // defpackage.up00, defpackage.jp00
    public final void d(lp00 lp00Var) {
        this.c = true;
    }

    public final void h() {
        if (this.b) {
            i();
            this.e.a(this.h.z + 1);
        } else {
            this.d = (byte) 1;
            this.g = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    public final void i() {
        float f;
        t040 t040Var = this.f;
        float[] fArr = (float[]) t040Var.e;
        long[] jArr = (long[]) t040Var.c;
        if (this.e != null) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        float f2 = this.a;
        char c = 20;
        int i = (t040Var.d + 1) % 20;
        t040Var.d = i;
        jArr[i] = jCurrentAnimationTimeMillis;
        fArr[i] = f2;
        qv3 qv3Var = new qv3();
        float fSqrt = 0.0f;
        qv3Var.a = 0.0f;
        this.e = new nzw(qv3Var);
        ozw ozwVar = new ozw();
        ozwVar.b = 1.0d;
        int i2 = 0;
        ozwVar.c = false;
        ozwVar.a = Math.sqrt(200.0d);
        ozwVar.c = false;
        nzw nzwVar = this.e;
        nzwVar.l = ozwVar;
        nzwVar.b = this.a;
        nzwVar.c = true;
        ArrayList arrayList = nzwVar.k;
        if (nzwVar.e) {
            k530.o("Error: Update listeners must be added beforethe animation.");
            return;
        }
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        nzw nzwVar2 = this.e;
        int i3 = t040Var.d;
        if (i3 != 0 || jArr[i3] != Long.MIN_VALUE) {
            long j = jArr[i3];
            long j2 = j;
            while (true) {
                long j3 = jArr[i3];
                if (j3 == Long.MIN_VALUE) {
                    f = fSqrt;
                    break;
                }
                f = fSqrt;
                int i4 = i3;
                float f3 = j - j3;
                float fAbs = Math.abs(j3 - j2);
                if (f3 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                i3 = (i4 == 0 ? 20 : i4) - 1;
                i2++;
                if (i2 >= 20) {
                    break;
                }
                j2 = j3;
                fSqrt = f;
            }
            if (i2 < 2) {
                fSqrt = f;
            } else {
                int i5 = t040Var.d;
                float f4 = 1000.0f;
                if (i2 == 2) {
                    int i6 = i5 == 0 ? 19 : i5 - 1;
                    float f5 = jArr[i5] - jArr[i6];
                    if (f5 == f) {
                        fSqrt = f;
                    } else {
                        fSqrt = ((fArr[i5] - fArr[i6]) / f5) * 1000.0f;
                    }
                } else {
                    int i7 = ((i5 - i2) + 21) % 20;
                    int i8 = (i5 + 21) % 20;
                    long j4 = jArr[i7];
                    float f6 = fArr[i7];
                    int i9 = i7 + 1;
                    int i10 = i9 % 20;
                    float f7 = f;
                    while (i10 != i8) {
                        long j5 = jArr[i10];
                        char c2 = c;
                        long j6 = j4;
                        float f8 = j5 - j6;
                        if (f8 != f) {
                            float f9 = fArr[i10];
                            j6 = j5;
                            float f10 = (f9 - f6) / f8;
                            float fAbs2 = (Math.abs(f10) * (f10 - ((float) (Math.sqrt(Math.abs(f7) * 2.0f) * ((double) Math.signum(f7)))))) + f7;
                            i10 = i10;
                            if (i10 == i9) {
                                fAbs2 *= 0.5f;
                            }
                            f7 = fAbs2;
                            f6 = f9;
                        }
                        j4 = j6;
                        i10 = (i10 + 1) % 20;
                        f4 = f4;
                        c = c2;
                    }
                    fSqrt = ((float) (Math.sqrt(Math.abs(f7) * 2.0f) * ((double) Math.signum(f7)))) * f4;
                }
            }
        }
        nzwVar2.a = fSqrt;
        nzw nzwVar3 = this.e;
        nzwVar3.f = this.h.z + 1;
        nzwVar3.g = -1.0f;
        nzwVar3.i = 4.0f;
        ep00 ep00Var = new ep00(this);
        ArrayList arrayList2 = nzwVar3.j;
        if (arrayList2.contains(ep00Var)) {
            return;
        }
        arrayList2.add(ep00Var);
    }
}
