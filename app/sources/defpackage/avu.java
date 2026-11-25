package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import androidx.media3.common.a;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class avu implements mh20, u34 {
    public int j;
    public SurfaceTexture k;
    public byte[] n;
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicBoolean c = new AtomicBoolean(true);
    public final djr d = new djr();
    public final rc2 e = new rc2();
    public final quy f = new quy((byte) 0);
    public final quy g = new quy((byte) 0);
    public final float[] h = new float[16];
    public final float[] i = new float[16];
    public volatile int l = 0;
    public int m = -1;

    public final SurfaceTexture a() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            j62.C();
            this.d.a();
            j62.C();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            j62.C();
            int i = iArr[0];
            j62.B(36197, i);
            this.j = i;
        } catch (GlUtil$GlException e) {
            sm30.u("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.j);
        this.k = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: zuu
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.b.b.set(true);
            }
        });
        return this.k;
    }

    @Override // defpackage.u34
    public final void b(long j, float[] fArr) {
        ((quy) this.e.e).a(j, fArr);
    }

    @Override // defpackage.u34
    public final void c() {
        this.f.b();
        rc2 rc2Var = this.e;
        ((quy) rc2Var.e).b();
        rc2Var.b = false;
        this.c.set(true);
    }

    @Override // defpackage.mh20
    public final void d(long j, long j2, a aVar, MediaFormat mediaFormat) {
        int i;
        ArrayList arrayListA;
        this.f.a(j2, Long.valueOf(j));
        byte[] bArr = aVar.F;
        int i2 = aVar.G;
        byte[] bArr2 = this.n;
        int i3 = this.m;
        this.n = bArr;
        if (i2 == -1) {
            i2 = this.l;
        }
        this.m = i2;
        if (i3 == i2 && Arrays.equals(bArr2, this.n)) {
            return;
        }
        byte[] bArr3 = this.n;
        zir zirVar = null;
        if (bArr3 != null) {
            int i4 = this.m;
            int i5 = ajr.b;
            lop lopVar = new lop(bArr3);
            try {
                lopVar.N(4);
                int iM = lopVar.m();
                lopVar.M(0);
                if (iM == 1886547818) {
                    lopVar.N(8);
                    int i6 = lopVar.b;
                    int i7 = lopVar.c;
                    while (true) {
                        if (i6 < i7) {
                            int iM2 = lopVar.m() + i6;
                            if (iM2 > i6 && iM2 <= i7) {
                                int iM3 = lopVar.m();
                                if (iM3 != 2037673328 && iM3 != 1836279920) {
                                    lopVar.M(iM2);
                                    i6 = iM2;
                                }
                                lopVar.L(iM2);
                                arrayListA = ajr.a(lopVar);
                            }
                        }
                        arrayListA = null;
                    }
                } else {
                    arrayListA = ajr.a(lopVar);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListA != null) {
                int size = arrayListA.size();
                if (size == 1) {
                    xir xirVar = (xir) arrayListA.get(0);
                    zirVar = new zir(xirVar, xirVar, i4);
                } else if (size == 2) {
                    zirVar = new zir((xir) arrayListA.get(0), (xir) arrayListA.get(1), i4);
                }
            }
        }
        if (zirVar == null || !djr.b(zirVar)) {
            int i8 = this.m;
            float radians = (float) Math.toRadians(180.0d);
            float radians2 = (float) Math.toRadians(360.0d);
            float f = radians / 36.0f;
            float f2 = radians2 / 72.0f;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < 36; i11 = i) {
                float f3 = radians / 2.0f;
                float f4 = (i11 * f) - f3;
                i = i11 + 1;
                float f5 = (i * f) - f3;
                int i12 = 0;
                while (i12 < 73) {
                    int i13 = i;
                    int i14 = 0;
                    int i15 = 2;
                    while (i14 < i15) {
                        float f6 = radians;
                        float f7 = i12 * f2;
                        float f8 = radians2;
                        double d = (f7 + 3.1415927f) - (radians2 / 2.0f);
                        double d2 = i14 == 0 ? f4 : f5;
                        fArr[i9] = -((float) (Math.cos(d2) * Math.sin(d) * 50.0d));
                        fArr[i9 + 1] = (float) (Math.sin(d2) * 50.0d);
                        int i16 = i9 + 3;
                        float f9 = f;
                        fArr[i9 + 2] = (float) (Math.cos(d2) * Math.cos(d) * 50.0d);
                        fArr2[i10] = f7 / f8;
                        int i17 = i10 + 2;
                        fArr2[i10 + 1] = ((i11 + i14) * f9) / f6;
                        if ((i12 == 0 && i14 == 0) || (i12 == 72 && i14 == 1)) {
                            System.arraycopy(fArr, i9, fArr, i16, 3);
                            i9 += 6;
                            i15 = 2;
                            System.arraycopy(fArr2, i10, fArr2, i17, 2);
                            i10 += 4;
                        } else {
                            i15 = 2;
                            i9 = i16;
                            i10 = i17;
                        }
                        i14++;
                        radians = f6;
                        f = f9;
                        radians2 = f8;
                    }
                    i12++;
                    i = i13;
                }
            }
            xir xirVar2 = new xir(new bq8(0, 1, fArr, fArr2));
            zirVar = new zir(xirVar2, xirVar2, i8);
        }
        this.g.a(j2, zirVar);
    }
}
