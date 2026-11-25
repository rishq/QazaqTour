package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.media3.common.a;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import androidx.media3.exoplayer.image.ImageOutput;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ocg extends f63 {
    public long A;
    public long B;
    public byte C;
    public int D;
    public a E;
    public qc3 F;
    public ai8 G;
    public ImageOutput H;
    public p2b I;
    public Bitmap J;
    public boolean K;
    public v42 L;
    public v42 M;
    public int N;
    public boolean O;
    public final nu50 u;
    public final ai8 v;
    public final ArrayDeque w;
    public boolean x;
    public boolean y;
    public ncg z;

    public ocg(nu50 nu50Var) {
        super(4);
        this.u = nu50Var;
        this.H = ImageOutput.a;
        this.v = new ai8(0);
        this.z = ncg.c;
        this.w = new ArrayDeque();
        this.B = -9223372036854775807L;
        this.A = -9223372036854775807L;
        this.C = (byte) 0;
        this.D = 1;
    }

    @Override // defpackage.f63
    public final int D(a aVar) {
        return nu50.c(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:68:0x0106  */
    /* JADX WARN: Code duplicated, block: B:77:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:0x015d  */
    public final boolean H(long j) throws ExoPlaybackException {
        boolean z;
        v42 v42Var;
        boolean z2;
        int i;
        p2b p2bVar;
        int i2;
        int i3;
        a aVar;
        v2b v2bVar;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap = this.J;
        if ((bitmap == null || this.L != null) && (this.D != 0 || this.i == 2)) {
            ArrayDeque arrayDeque = this.w;
            if (bitmap == null) {
                this.F.getClass();
                pc3 pc3Var = (pc3) this.F.b();
                if (pc3Var != null) {
                    if (!pc3Var.e(4)) {
                        ln1.B(pc3Var.f, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.J = pc3Var.f;
                        pc3Var.h();
                        if (this.K && this.J != null && this.L != null) {
                            this.E.getClass();
                            a aVar2 = this.E;
                            int i4 = aVar2.R;
                            int i5 = aVar2.S;
                            z = ((i4 != 1 && i5 == 1) || i4 == -1 || i5 == -1) ? false : true;
                            v42Var = this.L;
                            if (((Bitmap) v42Var.e) == null) {
                                if (z) {
                                    int i6 = v42Var.c;
                                    this.J.getClass();
                                    int width = this.J.getWidth();
                                    a aVar3 = this.E;
                                    aVar3.getClass();
                                    int i7 = width / aVar3.R;
                                    int height = this.J.getHeight();
                                    a aVar4 = this.E;
                                    aVar4.getClass();
                                    int i8 = height / aVar4.S;
                                    int i9 = this.E.R;
                                    bitmapCreateBitmap = Bitmap.createBitmap(this.J, (i6 % i9) * i7, (i6 / i9) * i8, i7, i8);
                                } else {
                                    bitmapCreateBitmap = this.J;
                                    bitmapCreateBitmap.getClass();
                                }
                                v42Var.e = bitmapCreateBitmap;
                            }
                            Bitmap bitmap2 = (Bitmap) this.L.e;
                            bitmap2.getClass();
                            long j2 = this.L.d;
                            long j3 = j2 - j;
                            if (this.i == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            i = this.D;
                            if (i != 0) {
                                if (i != 1) {
                                    z2 = true;
                                } else {
                                    if (i == 3) {
                                        ea20.q();
                                        return false;
                                    }
                                    z2 = false;
                                }
                            }
                            if (!z2 || j3 < 30000) {
                                p2bVar = this.I;
                                if (p2bVar != null) {
                                    long j4 = this.z.b;
                                    this.E.getClass();
                                    v2bVar = p2bVar.a;
                                    if (v2bVar.C) {
                                        v2bVar.h.a(37).b();
                                    }
                                }
                                this.H.onImageAvailable(j2 - this.z.b, bitmap2);
                                v42 v42Var2 = this.L;
                                v42Var2.getClass();
                                long j5 = v42Var2.d;
                                this.A = j5;
                                while (!arrayDeque.isEmpty() && j5 >= ((ncg) arrayDeque.peek()).a) {
                                    this.z = (ncg) arrayDeque.removeFirst();
                                }
                                this.D = 3;
                                if (z) {
                                    v42 v42Var3 = this.L;
                                    v42Var3.getClass();
                                    i2 = v42Var3.c;
                                    a aVar5 = this.E;
                                    aVar5.getClass();
                                    i3 = aVar5.S;
                                    aVar = this.E;
                                    aVar.getClass();
                                    if (i2 == (i3 * aVar.R) - 1) {
                                        this.J = null;
                                    }
                                } else {
                                    this.J = null;
                                }
                                this.L = this.M;
                                this.M = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.C == 3) {
                            K();
                            this.E.getClass();
                            J();
                            return false;
                        }
                        pc3Var.h();
                        if (arrayDeque.isEmpty()) {
                            this.y = true;
                            return false;
                        }
                    }
                }
            } else if (this.K) {
                this.E.getClass();
                a aVar6 = this.E;
                int i10 = aVar6.R;
                int i11 = aVar6.S;
                if (i10 != 1) {
                }
                v42Var = this.L;
                if (((Bitmap) v42Var.e) == null) {
                    if (z) {
                        int i12 = v42Var.c;
                        this.J.getClass();
                        int width2 = this.J.getWidth();
                        a aVar7 = this.E;
                        aVar7.getClass();
                        int i13 = width2 / aVar7.R;
                        int height2 = this.J.getHeight();
                        a aVar8 = this.E;
                        aVar8.getClass();
                        int i14 = height2 / aVar8.S;
                        int i15 = this.E.R;
                        bitmapCreateBitmap = Bitmap.createBitmap(this.J, (i12 % i15) * i13, (i12 / i15) * i14, i13, i14);
                    } else {
                        bitmapCreateBitmap = this.J;
                        bitmapCreateBitmap.getClass();
                    }
                    v42Var.e = bitmapCreateBitmap;
                }
                Bitmap bitmap3 = (Bitmap) this.L.e;
                bitmap3.getClass();
                long j6 = this.L.d;
                long j7 = j6 - j;
                if (this.i == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i = this.D;
                if (i != 0) {
                    if (i != 1) {
                        z2 = true;
                    } else {
                        if (i == 3) {
                            ea20.q();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (!z2) {
                }
                p2bVar = this.I;
                if (p2bVar != null) {
                    long j8 = this.z.b;
                    this.E.getClass();
                    v2bVar = p2bVar.a;
                    if (v2bVar.C) {
                        v2bVar.h.a(37).b();
                    }
                }
                this.H.onImageAvailable(j6 - this.z.b, bitmap3);
                v42 v42Var4 = this.L;
                v42Var4.getClass();
                long j9 = v42Var4.d;
                this.A = j9;
                while (!arrayDeque.isEmpty()) {
                    this.z = (ncg) arrayDeque.removeFirst();
                }
                this.D = 3;
                if (z) {
                    v42 v42Var5 = this.L;
                    v42Var5.getClass();
                    i2 = v42Var5.c;
                    a aVar9 = this.E;
                    aVar9.getClass();
                    i3 = aVar9.S;
                    aVar = this.E;
                    aVar.getClass();
                    if (i2 == (i3 * aVar.R) - 1) {
                        this.J = null;
                    }
                } else {
                    this.J = null;
                }
                this.L = this.M;
                this.M = null;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0030 A[PHI: r3
  0x0030: PHI (r3v3 ai8) = (r3v2 ai8), (r3v13 ai8) binds: [B:15:0x0021, B:17:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:80:0x0104  */
    /* JADX WARN: Code duplicated, block: B:83:0x0115  */
    /* JADX WARN: Code duplicated, block: B:85:0x011a  */
    /* JADX WARN: Code duplicated, block: B:87:0x012b  */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:91:0x013a  */
    public final boolean I(long j) {
        ai8 ai8Var;
        int iY;
        ByteBuffer byteBuffer;
        ai8 ai8Var2;
        boolean z;
        ai8 ai8Var3;
        long j2;
        boolean z2;
        v42 v42Var;
        boolean z3;
        a aVar;
        boolean z4;
        boolean z5;
        a aVar2;
        int i;
        ai8 ai8Var4;
        if (!this.K || this.L == null) {
            anc ancVar = this.d;
            ancVar.c();
            qc3 qc3Var = this.F;
            if (qc3Var != null && this.C != 3 && !this.x) {
                ai8 ai8Var5 = this.G;
                if (ai8Var5 == null) {
                    ai8Var5 = (ai8) qc3Var.e();
                    this.G = ai8Var5;
                    if (ai8Var5 != null) {
                        ai8Var = ai8Var5;
                        if (this.C == 2) {
                            ai8Var.c = 4;
                            qc3 qc3Var2 = this.F;
                            qc3Var2.getClass();
                            qc3Var2.c(this.G);
                            this.G = null;
                            this.C = (byte) 3;
                            return false;
                        }
                        iY = y(ancVar, ai8Var5, 0);
                        if (iY != -5) {
                            a aVar3 = (a) ancVar.d;
                            aVar3.getClass();
                            this.E = aVar3;
                            this.O = true;
                            this.C = (byte) 2;
                            return true;
                        }
                        if (iY != -4) {
                            this.G.l();
                            byteBuffer = this.G.f;
                            if (byteBuffer != null || byteBuffer.remaining() <= 0) {
                                ai8Var2 = this.G;
                                ai8Var2.getClass();
                                if (ai8Var2.e(4)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                            if (z) {
                                ai8 ai8Var6 = this.G;
                                ai8Var6.getClass();
                                ai8Var6.d = this.E;
                                qc3 qc3Var3 = this.F;
                                qc3Var3.getClass();
                                ai8 ai8Var7 = this.G;
                                ai8Var7.getClass();
                                qc3Var3.c(ai8Var7);
                                this.N = 0;
                            }
                            ai8Var3 = this.G;
                            ai8Var3.getClass();
                            if (ai8Var3.e(4)) {
                                this.K = true;
                            } else {
                                int i2 = this.N;
                                j2 = ai8Var3.h;
                                this.M = new v42(i2, j2);
                                this.N = i2 + 1;
                                if (this.K) {
                                    this.L = this.M;
                                    this.M = null;
                                } else {
                                    if (j2 - 30000 <= j || j > 30000 + j2) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    v42Var = this.L;
                                    if (v42Var != null || v42Var.d > j || j >= j2) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    aVar = this.E;
                                    aVar.getClass();
                                    if (aVar.R != -1 || (i = (aVar2 = this.E).S) == -1 || i2 == (i * aVar2.R) - 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z2 || z3 || z4) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    this.K = z5;
                                    if (z3 || z2) {
                                        this.L = this.M;
                                        this.M = null;
                                    }
                                }
                            }
                            ai8Var4 = this.G;
                            ai8Var4.getClass();
                            if (ai8Var4.e(4)) {
                                this.x = true;
                                this.G = null;
                                return false;
                            }
                            long j3 = this.B;
                            ai8 ai8Var8 = this.G;
                            ai8Var8.getClass();
                            this.B = Math.max(j3, ai8Var8.h);
                            if (z) {
                                this.G = null;
                            } else {
                                ai8 ai8Var9 = this.G;
                                ai8Var9.getClass();
                                ai8Var9.g();
                            }
                            return !this.K;
                        }
                        if (iY != -3) {
                            ea20.q();
                            return false;
                        }
                    }
                } else {
                    ai8Var = ai8Var5;
                    if (this.C == 2) {
                        ai8Var.c = 4;
                        qc3 qc3Var4 = this.F;
                        qc3Var4.getClass();
                        qc3Var4.c(this.G);
                        this.G = null;
                        this.C = (byte) 3;
                        return false;
                    }
                    iY = y(ancVar, ai8Var5, 0);
                    if (iY != -5) {
                        a aVar4 = (a) ancVar.d;
                        aVar4.getClass();
                        this.E = aVar4;
                        this.O = true;
                        this.C = (byte) 2;
                        return true;
                    }
                    if (iY != -4) {
                        this.G.l();
                        byteBuffer = this.G.f;
                        if (byteBuffer != null) {
                            ai8Var2 = this.G;
                            ai8Var2.getClass();
                            if (ai8Var2.e(4)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            ai8Var2 = this.G;
                            ai8Var2.getClass();
                            if (ai8Var2.e(4)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z) {
                            ai8 ai8Var10 = this.G;
                            ai8Var10.getClass();
                            ai8Var10.d = this.E;
                            qc3 qc3Var5 = this.F;
                            qc3Var5.getClass();
                            ai8 ai8Var11 = this.G;
                            ai8Var11.getClass();
                            qc3Var5.c(ai8Var11);
                            this.N = 0;
                        }
                        ai8Var3 = this.G;
                        ai8Var3.getClass();
                        if (ai8Var3.e(4)) {
                            this.K = true;
                        } else {
                            int i3 = this.N;
                            j2 = ai8Var3.h;
                            this.M = new v42(i3, j2);
                            this.N = i3 + 1;
                            if (this.K) {
                                this.L = this.M;
                                this.M = null;
                            } else {
                                if (j2 - 30000 <= j) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                v42Var = this.L;
                                if (v42Var != null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                aVar = this.E;
                                aVar.getClass();
                                if (aVar.R != -1) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                if (z2) {
                                    z5 = true;
                                } else {
                                    z5 = true;
                                }
                                this.K = z5;
                                if (z3) {
                                    this.L = this.M;
                                    this.M = null;
                                } else {
                                    this.L = this.M;
                                    this.M = null;
                                }
                            }
                        }
                        ai8Var4 = this.G;
                        ai8Var4.getClass();
                        if (ai8Var4.e(4)) {
                            this.x = true;
                            this.G = null;
                            return false;
                        }
                        long j4 = this.B;
                        ai8 ai8Var12 = this.G;
                        ai8Var12.getClass();
                        this.B = Math.max(j4, ai8Var12.h);
                        if (z) {
                            this.G = null;
                        } else {
                            ai8 ai8Var13 = this.G;
                            ai8Var13.getClass();
                            ai8Var13.g();
                        }
                        return !this.K;
                    }
                    if (iY != -3) {
                        ea20.q();
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void J() throws ExoPlaybackException {
        if (this.O) {
            a aVar = this.E;
            aVar.getClass();
            int iC = nu50.c(aVar);
            if (iC != f63.b(4, 0, 0, 0) && iC != f63.b(3, 0, 0, 0)) {
                throw e(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.E, false, 4005);
            }
            qc3 qc3Var = this.F;
            if (qc3Var != null) {
                qc3Var.release();
            }
            this.F = new qc3(this.u.b);
            this.O = false;
        }
    }

    public final void K() {
        this.G = null;
        this.C = (byte) 0;
        this.B = -9223372036854775807L;
        qc3 qc3Var = this.F;
        if (qc3Var != null) {
            qc3Var.release();
            this.F = null;
        }
    }

    @Override // defpackage.f63, defpackage.viq
    public final void a(int i, Object obj) {
        if (i != 15) {
            if (i != 23) {
                return;
            }
            this.I = (p2b) obj;
        } else {
            ImageOutput imageOutput = obj instanceof ImageOutput ? (ImageOutput) obj : null;
            if (imageOutput == null) {
                imageOutput = ImageOutput.a;
            }
            this.H = imageOutput;
        }
    }

    @Override // defpackage.f63
    public final String k() {
        return "ImageRenderer";
    }

    @Override // defpackage.f63
    public final boolean m() {
        return this.y;
    }

    @Override // defpackage.f63
    public final boolean o() {
        int i = this.D;
        if (i != 3) {
            return i == 0 && this.K;
        }
        return true;
    }

    @Override // defpackage.f63
    public final void p() {
        this.E = null;
        this.z = ncg.c;
        this.w.clear();
        K();
        this.H.a();
    }

    @Override // defpackage.f63
    public final void q(boolean z, boolean z2) {
        this.D = z2 ? 1 : 0;
    }

    @Override // defpackage.f63
    public final void r(long j, boolean z, boolean z2) {
        this.D = Math.min(this.D, 1);
        this.y = false;
        this.x = false;
        this.J = null;
        this.L = null;
        this.M = null;
        this.K = false;
        this.G = null;
        qc3 qc3Var = this.F;
        if (qc3Var != null) {
            qc3Var.flush();
        }
        this.w.clear();
    }

    @Override // defpackage.f63
    public final void s() {
        K();
    }

    @Override // defpackage.f63
    public final void t() {
        K();
        this.D = Math.min(this.D, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // defpackage.f63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(androidx.media3.common.a[] r5, long r6, long r8, defpackage.ark r10) {
        /*
            r4 = this;
            ncg r5 = r4.z
            long r5 = r5.b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L31
            java.util.ArrayDeque r5 = r4.w
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L26
            long r6 = r4.B
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 == 0) goto L31
            long r2 = r4.A
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 == 0) goto L26
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L26
            goto L31
        L26:
            ncg r6 = new ncg
            long r0 = r4.B
            r6.<init>(r0, r8)
            r5.add(r6)
            return
        L31:
            ncg r5 = new ncg
            r5.<init>(r0, r8)
            r4.z = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ocg.w(androidx.media3.common.a[], long, long, ark):void");
    }

    @Override // defpackage.f63
    public final void z(long j, long j2) throws ExoPlaybackException {
        if (this.y) {
            return;
        }
        if (this.E == null) {
            anc ancVar = this.d;
            ancVar.c();
            ai8 ai8Var = this.v;
            ai8Var.g();
            int iY = y(ancVar, ai8Var, 2);
            if (iY != -5) {
                if (iY == -4) {
                    ln1.F(ai8Var.e(4));
                    this.x = true;
                    this.y = true;
                    return;
                }
                return;
            }
            a aVar = (a) ancVar.d;
            aVar.getClass();
            this.E = aVar;
            this.O = true;
        }
        if (this.F == null) {
            J();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (H(j)) {
            }
            while (I(j)) {
            }
            Trace.endSection();
        } catch (ImageDecoderException e) {
            throw e(e, null, false, 4003);
        }
    }
}
