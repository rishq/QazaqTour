package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import androidx.media3.common.a;
import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class npk extends f63 {
    public static final byte[] e2 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, HttpConstants.SP, 0, 0, 1, 101, -120, -124, HttpConstants.CR, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public final MediaCodec.BufferInfo A;
    public ByteBuffer A1;
    public final ArrayDeque B;
    public boolean B1;
    public final k2o C;
    public boolean C1;
    public final AtomicInteger D;
    public boolean D1;
    public a E;
    public boolean E1;
    public a F;
    public boolean F1;
    public pxm G;
    public byte G1;
    public pxm H;
    public byte H1;
    public q2b I;
    public byte I1;
    public MediaCrypto J;
    public boolean J1;
    public float K;
    public boolean K1;
    public float L;
    public boolean L1;
    public gpk M;
    public long M1;
    public a N;
    public long N1;
    public MediaFormat O;
    public boolean O1;
    public boolean P;
    public boolean P1;
    public float Q;
    public boolean Q1;
    public ArrayDeque R;
    public boolean R1;
    public MediaCodecRenderer$DecoderInitializationException S;
    public ExoPlaybackException S1;
    public kpk T;
    public zh8 T1;
    public boolean U;
    public mpk U1;
    public boolean V;
    public long V1;
    public boolean W;
    public boolean W1;
    public boolean X;
    public boolean X1;
    public long Y;
    public boolean Y1;
    public boolean Z;
    public long Z1;
    public long a2;
    public es4 b2;
    public es4 c2;
    public cgg d2;
    public long i1;
    public final Context u;
    public final fpk v;
    public final ai8 w;
    public final ai8 x;
    public final ai8 y;
    public int y1;
    public final b93 z;
    public int z1;

    public npk(Context context, int i, fpk fpkVar) {
        super(i);
        this.u = context.getApplicationContext();
        this.v = fpkVar;
        this.D = new AtomicInteger();
        this.w = new ai8(0);
        this.x = new ai8(0);
        this.y = new ai8(2);
        b93 b93Var = new b93(2);
        b93Var.m = HttpConstants.SP;
        this.z = b93Var;
        this.A = new MediaCodec.BufferInfo();
        this.K = 1.0f;
        this.L = 1.0f;
        this.B = new ArrayDeque();
        this.U1 = mpk.i;
        b93Var.i(0);
        b93Var.f.order(ByteOrder.nativeOrder());
        k2o k2oVar = new k2o();
        k2oVar.a = nd2.a;
        k2oVar.c = 0;
        k2oVar.b = 2;
        this.C = k2oVar;
        this.Q = -1.0f;
        this.G1 = (byte) 0;
        this.y1 = -1;
        this.z1 = -1;
        this.i1 = -9223372036854775807L;
        this.M1 = -9223372036854775807L;
        this.N1 = -9223372036854775807L;
        this.V1 = -9223372036854775807L;
        this.Y = -9223372036854775807L;
        this.H1 = (byte) 0;
        this.I1 = (byte) 0;
        this.T1 = new zh8((byte) 0);
        this.Y1 = false;
        this.Z1 = 0L;
        this.a2 = -9223372036854775807L;
        int i2 = cgg.d;
        this.d2 = jqs.k;
        es4 es4Var = es4.b;
        this.b2 = es4Var;
        this.c2 = es4Var;
    }

    public boolean A0() {
        byte b = this.I1;
        if (b == 3 || (this.U && !this.L1)) {
            return true;
        }
        if (b != 2) {
            return false;
        }
        try {
            E0();
            return false;
        } catch (ExoPlaybackException e) {
            sm30.J("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    public boolean B0(a aVar) {
        return false;
    }

    @Override // defpackage.f63
    public void C(float f, float f2) {
        this.K = f;
        this.L = f2;
        D0(this.N);
    }

    public abstract int C0(a aVar);

    @Override // defpackage.f63
    public final int D(a aVar) throws ExoPlaybackException {
        try {
            return C0(aVar);
        } catch (MediaCodecUtil$DecoderQueryException e) {
            throw e(e, aVar, false, 4002);
        }
    }

    public final void D0(a aVar) {
        if (this.M == null || this.I1 == 3 || this.i == 0) {
            return;
        }
        float f = this.L;
        aVar.getClass();
        a[] aVarArr = this.k;
        aVarArr.getClass();
        float fS = S(f, aVar, aVarArr);
        float f2 = this.Q;
        if (f2 == fS || fS == -1.0f) {
            return;
        }
        if (f2 != -1.0f || fS > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fS);
            gpk gpkVar = this.M;
            gpkVar.getClass();
            gpkVar.f(bundle);
            this.Q = fS;
        }
    }

    @Override // defpackage.f63
    public final int E() {
        return 8;
    }

    public final void E0() {
        pxm pxmVar = this.H;
        pxmVar.getClass();
        pxmVar.s();
        v0(this.H);
        this.H1 = (byte) 0;
        this.I1 = (byte) 0;
    }

    public final void F0(long j) {
        a aVar = (a) this.U1.d.f(j);
        if (aVar == null && this.W1 && this.O != null) {
            aVar = (a) this.U1.d.e();
        }
        if (aVar != null) {
            this.F = aVar;
        } else if (!this.P || (aVar = this.F) == null) {
            return;
        }
        i0(aVar, this.O);
        this.P = false;
        this.W1 = false;
    }

    public final void H(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.b2.a.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0306  */
    /* JADX WARN: Code duplicated, block: B:117:0x030e A[LOOP:0: B:25:0x0090->B:117:0x030e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x030c A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [f63, npk] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r4v22, types: [int] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.util.List] */
    public final boolean I(long j, long j2) throws ExoPlaybackException {
        b93 b93Var;
        ?? r4;
        ?? r28;
        ln1.F(!this.P1);
        b93 b93Var2 = this.z;
        if (b93Var2.n()) {
            ByteBuffer byteBuffer = b93Var2.f;
            int i = this.z1;
            int i2 = b93Var2.l;
            long j3 = b93Var2.h;
            boolean Z = Z(this.m, b93Var2.k);
            boolean zE = b93Var2.e(4);
            a aVar = this.F;
            aVar.getClass();
            b93Var = b93Var2;
            if (o0(j, j2, null, byteBuffer, i, 0, i2, j3, Z, zE, aVar)) {
                k0(b93Var.k);
                b93Var.g();
            }
        }
        b93Var = b93Var2;
        if (this.O1) {
            this.P1 = true;
            return false;
        }
        ?? r2 = 0;
        boolean z = this.D1;
        ai8 ai8Var = this.y;
        if (z) {
            ln1.F(b93Var.m(ai8Var));
            this.D1 = false;
        }
        if (this.E1) {
            if (b93Var.n()) {
                return true;
            }
            this.C1 = false;
            s0();
            this.E1 = false;
            a0();
            if (!this.C1) {
                return false;
            }
        }
        ln1.F(!this.O1);
        anc ancVar = this.d;
        ancVar.c();
        ai8Var.g();
        while (true) {
            ai8Var.g();
            int iY = y(ancVar, ai8Var, r2);
            if (iY == -5) {
                h0(ancVar);
            } else if (iY != -4) {
                if (iY != -3) {
                    ea20.q();
                    return r2;
                }
                if (l()) {
                    V().h = this.M1;
                }
            } else if (ai8Var.e(4)) {
                this.O1 = true;
                V().h = this.M1;
            } else {
                this.M1 = Math.max(this.M1, ai8Var.h);
                if (l() || this.x.e(536870912)) {
                    V().h = this.M1;
                }
                byte[] bArr = null;
                if (this.Q1) {
                    a aVar2 = this.E;
                    aVar2.getClass();
                    this.F = aVar2;
                    if (Objects.equals(aVar2.p, "audio/opus") && !this.F.s.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.F.s.get(r2);
                        int i3 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                        nud nudVarA = this.F.a();
                        nudVarA.M = i3;
                        this.F = new a(nudVarA);
                    }
                    i0(this.F, null);
                    this.Q1 = r2;
                }
                ai8Var.l();
                a aVar3 = this.F;
                if (aVar3 != null && Objects.equals(aVar3.p, "audio/opus")) {
                    if (ai8Var.e(268435456)) {
                        ai8Var.d = this.F;
                        X(ai8Var);
                    }
                    if (this.m - ai8Var.h <= 80000) {
                        ?? r5 = this.F.s;
                        ai8Var.f.getClass();
                        if (ai8Var.f.limit() - ai8Var.f.position() != 0) {
                            k2o k2oVar = this.C;
                            if (k2oVar.b == 2 && (r5.size() == 1 || r5.size() == 3)) {
                                bArr = (byte[]) r5.get(r2);
                            }
                            ByteBuffer byteBuffer2 = ai8Var.f;
                            int iPosition = byteBuffer2.position();
                            int iLimit = byteBuffer2.limit();
                            int i4 = iLimit - iPosition;
                            int i5 = (i4 + 255) / 255;
                            int i6 = i5 + 27 + i4;
                            if (k2oVar.b == 2) {
                                int length = bArr != null ? bArr.length + 28 : 47;
                                i6 = (length == true ? 1 : 0) + 44 + i6;
                                r4 = length;
                            } else {
                                r4 = r2;
                            }
                            if (k2oVar.a.capacity() < i6) {
                                k2oVar.a = ByteBuffer.allocate(i6).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                k2oVar.a.clear();
                            }
                            ByteBuffer byteBuffer3 = k2oVar.a;
                            if (k2oVar.b == 2) {
                                if (bArr != null) {
                                    k2o.a(byteBuffer3, 0L, 0, 1, true);
                                    byteBuffer3.put(mri.z(bArr.length));
                                    byteBuffer3.put(bArr);
                                    byteBuffer3.putInt(22, va20.p(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    byteBuffer3.put(k2o.d);
                                }
                                byteBuffer3.put(k2o.e);
                                r28 = r4;
                            } else {
                                r28 = r4 == true ? 1 : 0;
                                iLimit = iLimit;
                            }
                            int iC = k2oVar.c + ((int) ((b3j.C(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            k2oVar.c = iC;
                            k2o.a(byteBuffer3, iC, k2oVar.b, i5, false);
                            for (int i7 = 0; i7 < i5; i7++) {
                                if (i4 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i4 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i4);
                                    i4 = 0;
                                }
                            }
                            int i8 = iLimit;
                            while (iPosition < i8) {
                                byteBuffer3.put(byteBuffer2.get(iPosition));
                                iPosition++;
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (k2oVar.b == 2) {
                                byteBuffer3.putInt(r28 + 66, va20.p(byteBuffer3.arrayOffset() + r28 + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, va20.p(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            k2oVar.b++;
                            k2oVar.a = byteBuffer3;
                            ai8Var.g();
                            ai8Var.i(k2oVar.a.remaining());
                            ai8Var.f.put(k2oVar.a);
                            ai8Var.l();
                        }
                    }
                }
                if (b93Var.n()) {
                    long j4 = this.m;
                    if (Z(j4, b93Var.k) == Z(j4, ai8Var.h)) {
                        if (!b93Var.m(ai8Var)) {
                            r2 = 0;
                        }
                    }
                } else if (!b93Var.m(ai8Var)) {
                    r2 = 0;
                }
                this.D1 = true;
            }
            if (b93Var.n()) {
                b93Var.l();
            }
            return b93Var.n() || this.O1 || this.E1;
        }
    }

    public abstract ci8 J(kpk kpkVar, a aVar, a aVar2, boolean z);

    public MediaCodecDecoderException K(IllegalStateException illegalStateException, kpk kpkVar) {
        return new MediaCodecDecoderException(illegalStateException, kpkVar);
    }

    public final boolean L() {
        if (!this.J1) {
            E0();
            return true;
        }
        this.H1 = (byte) 1;
        if (A0()) {
            this.I1 = (byte) 3;
            return false;
        }
        this.I1 = (byte) 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    public final boolean M(long j, long j2) throws ExoPlaybackException {
        boolean z;
        gpk gpkVar = this.M;
        gpkVar.getClass();
        int i = this.z1;
        MediaCodec.BufferInfo bufferInfo = this.A;
        if (i < 0) {
            int iV = gpkVar.v(bufferInfo);
            if (iV < 0) {
                if (iV != -2) {
                    if (this.X && (this.O1 || this.H1 == 2)) {
                        n0();
                    }
                    long j3 = this.Y;
                    if (j3 != -9223372036854775807L) {
                        long j4 = j3 + 100;
                        this.h.getClass();
                        if (j4 < System.currentTimeMillis()) {
                            n0();
                            return false;
                        }
                    }
                    return false;
                }
                this.L1 = true;
                gpk gpkVar2 = this.M;
                gpkVar2.getClass();
                MediaFormat mediaFormatH = gpkVar2.h();
                if (Build.VERSION.SDK_INT >= 29 && !this.d2.isEmpty()) {
                    es4 es4Var = new es4(es4.a(mediaFormatH, this.d2).a);
                    if (!es4Var.equals(this.c2)) {
                        this.c2 = es4Var;
                        f0(es4Var);
                    }
                }
                this.O = mediaFormatH;
                this.P = true;
                return true;
            }
            long j5 = this.a2;
            this.B1 = j5 != -9223372036854775807L && bufferInfo.presentationTimeUs <= j5;
            bufferInfo.presentationTimeUs -= this.Z1;
            if (this.W) {
                this.W = false;
                gpkVar.s(iV);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                n0();
                return false;
            }
            this.z1 = iV;
            ByteBuffer byteBufferC = gpkVar.C(iV);
            this.A1 = byteBufferC;
            if (byteBufferC != null) {
                byteBufferC.position(bufferInfo.offset);
                this.A1.limit(bufferInfo.offset + bufferInfo.size);
            }
            F0(bufferInfo.presentationTimeUs);
        }
        mpk mpkVar = this.U1;
        mpk mpkVar2 = mpk.i;
        if ((mpkVar.f & 1) != 0) {
            long j6 = mpkVar.e;
            if (j6 == -9223372036854775807L || bufferInfo.presentationTimeUs - mpkVar.c < j6) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        boolean z2 = this.B1 || this.Y1 || bufferInfo.presentationTimeUs < this.m || z;
        long j7 = mpkVar.h;
        boolean z3 = (j7 == -9223372036854775807L || j7 > bufferInfo.presentationTimeUs || z) ? false : true;
        ByteBuffer byteBuffer = this.A1;
        int i2 = this.z1;
        int i3 = bufferInfo.flags;
        long j8 = bufferInfo.presentationTimeUs;
        a aVar = this.F;
        aVar.getClass();
        if (!o0(j, j2, gpkVar, byteBuffer, i2, i3, 1, j8, z2, z3, aVar)) {
            return false;
        }
        k0(bufferInfo.presentationTimeUs);
        boolean z4 = (bufferInfo.flags & 4) != 0;
        if (!z4 && this.K1 && z3) {
            this.h.getClass();
            this.Y = System.currentTimeMillis();
        }
        this.z1 = -1;
        this.A1 = null;
        if (!z4) {
            return true;
        }
        n0();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01df  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:112:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:116:0x0209  */
    /* JADX WARN: Code duplicated, block: B:119:0x021b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0224  */
    /* JADX WARN: Code duplicated, block: B:130:0x00a4 A[EDGE_INSN: B:130:0x00a4->B:33:0x00a4 BREAK  A[LOOP:0: B:30:0x0082->B:32:0x008f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f A[LOOP:0: B:30:0x0082->B:32:0x008f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0115  */
    /* JADX WARN: Code duplicated, block: B:64:0x0120  */
    /* JADX WARN: Code duplicated, block: B:66:0x0124  */
    /* JADX WARN: Code duplicated, block: B:69:0x012a  */
    /* JADX WARN: Code duplicated, block: B:71:0x013a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:82:0x015e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0166 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x016d  */
    /* JADX WARN: Code duplicated, block: B:92:0x017e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0194  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b0  */
    public final boolean N() throws ExoPlaybackException {
        int iPosition;
        anc ancVar;
        int i;
        long j;
        boolean zE;
        long j2;
        mpk mpkVarV;
        long j3;
        int iR;
        long j4;
        int i2;
        long j5;
        long j6;
        int[] iArr;
        mpk mpkVarV2;
        long j7;
        mpk mpkVarV3;
        long j8;
        int i3;
        a aVar;
        ai8 ai8Var = this.x;
        nz6 nz6Var = ai8Var.e;
        mpk mpkVarV4 = V();
        rgu rguVar = this.j;
        rguVar.getClass();
        mpkVarV4.f = rguVar.a();
        gpk gpkVar = this.M;
        if (gpkVar != null && this.H1 != 2 && !this.O1) {
            if (this.y1 < 0) {
                int iU = gpkVar.u();
                this.y1 = iU;
                if (iU >= 0) {
                    ai8Var.f = gpkVar.p(iU);
                    ai8Var.g();
                    if (this.H1 == 1) {
                        if (!this.X) {
                            this.K1 = true;
                            gpkVar.c(this.y1, 0L, 0, 4);
                            this.y1 = -1;
                            ai8Var.f = null;
                        }
                        this.H1 = (byte) 2;
                        return false;
                    }
                    if (this.V) {
                        this.V = false;
                        ByteBuffer byteBuffer = ai8Var.f;
                        byteBuffer.getClass();
                        byteBuffer.put(e2);
                        gpkVar.c(this.y1, 0L, 38, 0);
                        this.y1 = -1;
                        ai8Var.f = null;
                        this.J1 = true;
                        return true;
                    }
                    if (this.G1 == 1) {
                        i3 = 0;
                        while (true) {
                            aVar = this.N;
                            aVar.getClass();
                            if (i3 < aVar.s.size()) {
                                break;
                            }
                            byte[] bArr = (byte[]) this.N.s.get(i3);
                            ByteBuffer byteBuffer2 = ai8Var.f;
                            byteBuffer2.getClass();
                            byteBuffer2.put(bArr);
                            i3++;
                        }
                        this.G1 = (byte) 2;
                    }
                    ByteBuffer byteBuffer3 = ai8Var.f;
                    byteBuffer3.getClass();
                    iPosition = byteBuffer3.position();
                    ancVar = this.d;
                    ancVar.c();
                    try {
                        gpkVar.x(new qoi(this, ancVar, (byte) 9));
                        i = this.D.get();
                        if (i == -3) {
                            if (l()) {
                                mpk mpkVarV5 = V();
                                mpkVarV3 = V();
                                mpk mpkVar = mpk.i;
                                if ((mpkVarV3.f & 1) != 0) {
                                    j8 = this.N1;
                                } else {
                                    j8 = this.M1;
                                }
                                mpkVarV5.h = j8;
                                return false;
                            }
                        } else {
                            if (i == -5) {
                                if (this.G1 == 2) {
                                    ai8Var.g();
                                    this.G1 = (byte) 1;
                                }
                                h0(ancVar);
                                return true;
                            }
                            if (ai8Var.e(4)) {
                                if (!this.J1 || ai8Var.e(1)) {
                                    j = ai8Var.h;
                                    if (!x0(ai8Var)) {
                                        zE = ai8Var.e(Pow2.MAX_POW2);
                                        if (zE && iPosition != 0) {
                                            iArr = nz6Var.d;
                                            if (iArr == null) {
                                                iArr = new int[1];
                                                nz6Var.d = iArr;
                                                nz6Var.i.numBytesOfClearData = iArr;
                                            }
                                            iArr[0] = iArr[0] + iPosition;
                                        }
                                        if (this.Q1) {
                                            mpk mpkVarV6 = V();
                                            quy quyVar = mpkVarV6.d;
                                            a aVar2 = this.E;
                                            aVar2.getClass();
                                            quyVar.a(j, aVar2);
                                            mpkVarV6.g = true;
                                            this.Q1 = false;
                                        }
                                        if (this.Y1) {
                                            j5 = this.M1;
                                            j6 = this.Z1;
                                            this.a2 = j5 + j6;
                                            if (j <= j5) {
                                                this.Z1 = (j5 - j) + 1 + j6;
                                            }
                                            this.M1 = j;
                                            this.N1 = j;
                                            this.Y1 = false;
                                        }
                                        this.M1 = Math.max(this.M1, j);
                                        j2 = this.s;
                                        if (j2 != -9223372036854775807L || j - V().c < j2) {
                                            this.N1 = Math.max(this.N1, j);
                                        }
                                        if (l() || ai8Var.e(536870912)) {
                                            mpk mpkVarV7 = V();
                                            mpkVarV = V();
                                            mpk mpkVar2 = mpk.i;
                                            if ((mpkVarV.f & 1) != 0) {
                                                j3 = this.N1;
                                            } else {
                                                j3 = this.M1;
                                            }
                                            mpkVarV7.h = j3;
                                        }
                                        ai8Var.l();
                                        if (ai8Var.e(268435456)) {
                                            X(ai8Var);
                                        }
                                        m0(ai8Var);
                                        iR = R(ai8Var);
                                        j4 = j + this.Z1;
                                        i2 = this.y1;
                                        if (zE) {
                                            gpkVar.a(i2, nz6Var, j4, iR);
                                        } else {
                                            ByteBuffer byteBuffer4 = ai8Var.f;
                                            byteBuffer4.getClass();
                                            gpkVar.c(i2, j4, byteBuffer4.limit(), iR);
                                        }
                                        this.y1 = -1;
                                        ai8Var.f = null;
                                        this.J1 = true;
                                        this.G1 = (byte) 0;
                                        this.T1.d++;
                                        return true;
                                    }
                                } else {
                                    ai8Var.g();
                                    this.T1.e++;
                                    if (this.G1 == 2) {
                                        this.G1 = (byte) 1;
                                        return true;
                                    }
                                }
                                return true;
                            }
                            mpk mpkVarV8 = V();
                            mpkVarV2 = V();
                            mpk mpkVar3 = mpk.i;
                            if ((mpkVarV2.f & 1) != 0) {
                                j7 = this.N1;
                            } else {
                                j7 = this.M1;
                            }
                            mpkVarV8.h = j7;
                            if (this.G1 == 2) {
                                ai8Var.g();
                                this.G1 = (byte) 1;
                            }
                            this.O1 = true;
                            if (!this.J1) {
                                n0();
                                return false;
                            }
                            if (!this.X) {
                                this.K1 = true;
                                gpkVar.c(this.y1, 0L, 0, 4);
                                this.y1 = -1;
                                ai8Var.f = null;
                                return false;
                            }
                        }
                    } catch (DecoderInputBuffer$InsufficientCapacityException e) {
                        d0(e);
                        p0(0);
                        O();
                        return true;
                    }
                }
            } else {
                if (this.H1 == 1) {
                    if (!this.X) {
                        this.K1 = true;
                        gpkVar.c(this.y1, 0L, 0, 4);
                        this.y1 = -1;
                        ai8Var.f = null;
                    }
                    this.H1 = (byte) 2;
                    return false;
                }
                if (this.V) {
                    this.V = false;
                    ByteBuffer byteBuffer5 = ai8Var.f;
                    byteBuffer5.getClass();
                    byteBuffer5.put(e2);
                    gpkVar.c(this.y1, 0L, 38, 0);
                    this.y1 = -1;
                    ai8Var.f = null;
                    this.J1 = true;
                    return true;
                }
                if (this.G1 == 1) {
                    i3 = 0;
                    while (true) {
                        aVar = this.N;
                        aVar.getClass();
                        if (i3 < aVar.s.size()) {
                            break;
                            break;
                        }
                        byte[] bArr2 = (byte[]) this.N.s.get(i3);
                        ByteBuffer byteBuffer6 = ai8Var.f;
                        byteBuffer6.getClass();
                        byteBuffer6.put(bArr2);
                        i3++;
                    }
                    this.G1 = (byte) 2;
                }
                ByteBuffer byteBuffer7 = ai8Var.f;
                byteBuffer7.getClass();
                iPosition = byteBuffer7.position();
                ancVar = this.d;
                ancVar.c();
                gpkVar.x(new qoi(this, ancVar, (byte) 9));
                i = this.D.get();
                if (i == -3) {
                    if (l()) {
                        mpk mpkVarV9 = V();
                        mpkVarV3 = V();
                        mpk mpkVar4 = mpk.i;
                        if ((mpkVarV3.f & 1) != 0) {
                            j8 = this.N1;
                        } else {
                            j8 = this.M1;
                        }
                        mpkVarV9.h = j8;
                        return false;
                    }
                } else {
                    if (i == -5) {
                        if (this.G1 == 2) {
                            ai8Var.g();
                            this.G1 = (byte) 1;
                        }
                        h0(ancVar);
                        return true;
                    }
                    if (ai8Var.e(4)) {
                        if (this.J1) {
                            j = ai8Var.h;
                            if (!x0(ai8Var)) {
                                zE = ai8Var.e(Pow2.MAX_POW2);
                                if (zE) {
                                    iArr = nz6Var.d;
                                    if (iArr == null) {
                                        iArr = new int[1];
                                        nz6Var.d = iArr;
                                        nz6Var.i.numBytesOfClearData = iArr;
                                    }
                                    iArr[0] = iArr[0] + iPosition;
                                }
                                if (this.Q1) {
                                    mpk mpkVarV10 = V();
                                    quy quyVar2 = mpkVarV10.d;
                                    a aVar3 = this.E;
                                    aVar3.getClass();
                                    quyVar2.a(j, aVar3);
                                    mpkVarV10.g = true;
                                    this.Q1 = false;
                                }
                                if (this.Y1) {
                                    j5 = this.M1;
                                    j6 = this.Z1;
                                    this.a2 = j5 + j6;
                                    if (j <= j5) {
                                        this.Z1 = (j5 - j) + 1 + j6;
                                    }
                                    this.M1 = j;
                                    this.N1 = j;
                                    this.Y1 = false;
                                }
                                this.M1 = Math.max(this.M1, j);
                                j2 = this.s;
                                if (j2 != -9223372036854775807L) {
                                    this.N1 = Math.max(this.N1, j);
                                } else {
                                    this.N1 = Math.max(this.N1, j);
                                }
                                if (l()) {
                                    mpk mpkVarV11 = V();
                                    mpkVarV = V();
                                    mpk mpkVar5 = mpk.i;
                                    if ((mpkVarV.f & 1) != 0) {
                                        j3 = this.N1;
                                    } else {
                                        j3 = this.M1;
                                    }
                                    mpkVarV11.h = j3;
                                } else {
                                    mpk mpkVarV12 = V();
                                    mpkVarV = V();
                                    mpk mpkVar6 = mpk.i;
                                    if ((mpkVarV.f & 1) != 0) {
                                        j3 = this.N1;
                                    } else {
                                        j3 = this.M1;
                                    }
                                    mpkVarV12.h = j3;
                                }
                                ai8Var.l();
                                if (ai8Var.e(268435456)) {
                                    X(ai8Var);
                                }
                                m0(ai8Var);
                                iR = R(ai8Var);
                                j4 = j + this.Z1;
                                i2 = this.y1;
                                if (zE) {
                                    gpkVar.a(i2, nz6Var, j4, iR);
                                } else {
                                    ByteBuffer byteBuffer8 = ai8Var.f;
                                    byteBuffer8.getClass();
                                    gpkVar.c(i2, j4, byteBuffer8.limit(), iR);
                                }
                                this.y1 = -1;
                                ai8Var.f = null;
                                this.J1 = true;
                                this.G1 = (byte) 0;
                                this.T1.d++;
                                return true;
                            }
                        } else {
                            j = ai8Var.h;
                            if (!x0(ai8Var)) {
                                zE = ai8Var.e(Pow2.MAX_POW2);
                                if (zE) {
                                    iArr = nz6Var.d;
                                    if (iArr == null) {
                                        iArr = new int[1];
                                        nz6Var.d = iArr;
                                        nz6Var.i.numBytesOfClearData = iArr;
                                    }
                                    iArr[0] = iArr[0] + iPosition;
                                }
                                if (this.Q1) {
                                    mpk mpkVarV13 = V();
                                    quy quyVar3 = mpkVarV13.d;
                                    a aVar4 = this.E;
                                    aVar4.getClass();
                                    quyVar3.a(j, aVar4);
                                    mpkVarV13.g = true;
                                    this.Q1 = false;
                                }
                                if (this.Y1) {
                                    j5 = this.M1;
                                    j6 = this.Z1;
                                    this.a2 = j5 + j6;
                                    if (j <= j5) {
                                        this.Z1 = (j5 - j) + 1 + j6;
                                    }
                                    this.M1 = j;
                                    this.N1 = j;
                                    this.Y1 = false;
                                }
                                this.M1 = Math.max(this.M1, j);
                                j2 = this.s;
                                if (j2 != -9223372036854775807L) {
                                    this.N1 = Math.max(this.N1, j);
                                } else {
                                    this.N1 = Math.max(this.N1, j);
                                }
                                if (l()) {
                                    mpk mpkVarV14 = V();
                                    mpkVarV = V();
                                    mpk mpkVar7 = mpk.i;
                                    if ((mpkVarV.f & 1) != 0) {
                                        j3 = this.N1;
                                    } else {
                                        j3 = this.M1;
                                    }
                                    mpkVarV14.h = j3;
                                } else {
                                    mpk mpkVarV15 = V();
                                    mpkVarV = V();
                                    mpk mpkVar8 = mpk.i;
                                    if ((mpkVarV.f & 1) != 0) {
                                        j3 = this.N1;
                                    } else {
                                        j3 = this.M1;
                                    }
                                    mpkVarV15.h = j3;
                                }
                                ai8Var.l();
                                if (ai8Var.e(268435456)) {
                                    X(ai8Var);
                                }
                                m0(ai8Var);
                                iR = R(ai8Var);
                                j4 = j + this.Z1;
                                i2 = this.y1;
                                if (zE) {
                                    gpkVar.a(i2, nz6Var, j4, iR);
                                } else {
                                    ByteBuffer byteBuffer9 = ai8Var.f;
                                    byteBuffer9.getClass();
                                    gpkVar.c(i2, j4, byteBuffer9.limit(), iR);
                                }
                                this.y1 = -1;
                                ai8Var.f = null;
                                this.J1 = true;
                                this.G1 = (byte) 0;
                                this.T1.d++;
                                return true;
                            }
                        }
                        return true;
                    }
                    mpk mpkVarV16 = V();
                    mpkVarV2 = V();
                    mpk mpkVar9 = mpk.i;
                    if ((mpkVarV2.f & 1) != 0) {
                        j7 = this.N1;
                    } else {
                        j7 = this.M1;
                    }
                    mpkVarV16.h = j7;
                    if (this.G1 == 2) {
                        ai8Var.g();
                        this.G1 = (byte) 1;
                    }
                    this.O1 = true;
                    if (!this.J1) {
                        n0();
                        return false;
                    }
                    if (!this.X) {
                        this.K1 = true;
                        gpkVar.c(this.y1, 0L, 0, 4);
                        this.y1 = -1;
                        ai8Var.f = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void O() {
        try {
            gpk gpkVar = this.M;
            gpkVar.getClass();
            gpkVar.flush();
        } finally {
            t0();
        }
    }

    public final boolean P() {
        if (this.M != null) {
            if (A0()) {
                q0();
                return true;
            }
            if (y0()) {
                O();
                return false;
            }
            if (this.J1) {
                this.Y1 = true;
            }
        }
        return false;
    }

    public final List Q(boolean z) {
        a aVar = this.E;
        aVar.getClass();
        ArrayList arrayListT = T(aVar, z);
        if (!arrayListT.isEmpty() || !z) {
            return arrayListT;
        }
        ArrayList arrayListT2 = T(aVar, false);
        if (!arrayListT2.isEmpty()) {
            sm30.I("MediaCodecRenderer", "Drm session requires secure decoder for " + aVar.p + ", but no secure decoder available. Trying to proceed with " + arrayListT2 + ".");
        }
        return arrayListT2;
    }

    public int R(ai8 ai8Var) {
        return 0;
    }

    public float S(float f, a aVar, a[] aVarArr) {
        MediaFormat mediaFormat;
        int integer = -1;
        for (a aVar2 : aVarArr) {
            int i = aVar2.L;
            if (i != -1) {
                integer = Math.max(integer, i);
            }
        }
        if (integer == -1 && (mediaFormat = this.O) != null && mediaFormat.containsKey("sample-rate")) {
            integer = mediaFormat.getInteger("sample-rate");
        }
        if (integer == -1) {
            return -1.0f;
        }
        return integer * f;
    }

    public abstract ArrayList T(a aVar, boolean z);

    public long U(long j, long j2, boolean z) {
        return super.i(j, j2);
    }

    public final mpk V() {
        ArrayDeque arrayDeque = this.B;
        return !arrayDeque.isEmpty() ? (mpk) arrayDeque.getLast() : this.U1;
    }

    public abstract sb60 W(kpk kpkVar, a aVar, MediaCrypto mediaCrypto, float f);

    public abstract void X(ai8 ai8Var);

    public final void Y(kpk kpkVar, MediaCrypto mediaCrypto) {
        this.T = kpkVar;
        a aVar = this.E;
        aVar.getClass();
        String str = kpkVar.a;
        float f = this.L;
        a[] aVarArr = this.k;
        aVarArr.getClass();
        float fS = S(f, aVar, aVarArr);
        if (fS <= 0.0f) {
            fS = -1.0f;
        }
        this.h.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        sb60 sb60VarW = W(kpkVar, aVar, mediaCrypto, fS);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            tiq tiqVar = this.g;
            tiqVar.getClass();
            t41.r(sb60VarW, tiqVar);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            gpk gpkVarF = this.v.f(sb60VarW);
            this.M = gpkVarF;
            this.Z = gpkVarF.G(new yuf(this, (byte) 5));
            Trace.endSection();
            this.h.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!kpkVar.e(this.u, aVar)) {
                String strC = a.c(aVar);
                Locale locale = Locale.US;
                sm30.I("MediaCodecRenderer", u.k("Format exceeds selected codec's capabilities [", strC, ", ", str, "]"));
            }
            this.Q = fS;
            this.N = aVar;
            HashSet hashSet = iqk.a;
            boolean z = false;
            this.U = i == 29 && "c2.android.aac.decoder".equals(str);
            String str2 = kpkVar.a;
            if ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str2) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str2) || "OMX.bcm.vdec.avc.tunnel".equals(str2) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str2) || "OMX.bcm.vdec.hevc.tunnel".equals(str2) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str2))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && kpkVar.f)) {
                z = true;
            }
            this.X = z;
            this.M.getClass();
            if (this.i == 2) {
                this.h.getClass();
                this.i1 = SystemClock.elapsedRealtime() + 1000;
            }
            this.T1.b++;
            long j = jElapsedRealtime2 - jElapsedRealtime;
            if (i >= 31 && !this.d2.isEmpty()) {
                gpk gpkVar = this.M;
                gpkVar.getClass();
                gpkVar.E(new ArrayList(this.d2));
            }
            e0(jElapsedRealtime2, j, str);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean Z(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        a aVar = this.F;
        return aVar == null || !Objects.equals(aVar.p, "audio/opus") || j - j2 > 80000;
    }

    @Override // defpackage.f63, defpackage.viq
    public void a(int i, Object obj) {
        int i2;
        if (i == 11) {
            q2b q2bVar = (q2b) obj;
            q2bVar.getClass();
            this.I = q2bVar;
            return;
        }
        if (i != 21) {
            if (i == 22 && (i2 = Build.VERSION.SDK_INT) >= 29) {
                obj.getClass();
                cgg cggVar = (cgg) obj;
                if (this.d2.equals(cggVar)) {
                    return;
                }
                if (i2 >= 31) {
                    HashSet hashSet = new HashSet(cggVar);
                    HashSet hashSet2 = new HashSet();
                    oc10 it = this.d2.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (!hashSet.remove(str)) {
                            hashSet2.add(str);
                        }
                    }
                    gpk gpkVar = this.M;
                    if (gpkVar != null) {
                        if (!hashSet2.isEmpty()) {
                            gpkVar.H(new ArrayList(hashSet2));
                        }
                        if (!hashSet.isEmpty()) {
                            gpkVar.E(new ArrayList(hashSet));
                        }
                    }
                }
                this.d2 = cggVar;
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            es4 es4Var = (es4) obj;
            this.b2 = es4Var;
            gpk gpkVar2 = this.M;
            if (gpkVar2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : es4Var.a.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        if (value instanceof Integer) {
                            bundle.putInt(str2, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            bundle.putLong(str2, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            bundle.putFloat(str2, ((Float) value).floatValue());
                        } else if (value instanceof String) {
                            bundle.putString(str2, (String) value);
                        } else if (value instanceof ByteBuffer) {
                            ByteBuffer byteBuffer = (ByteBuffer) value;
                            byte[] bArr = new byte[byteBuffer.remaining()];
                            byteBuffer.duplicate().get(bArr);
                            bundle.putByteArray(str2, bArr);
                        }
                    }
                }
                gpkVar2.f(bundle);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a0() throws ExoPlaybackException {
        a aVar;
        pxm pxmVar;
        if (this.M != null || this.C1 || (aVar = this.E) == null) {
            return;
        }
        String str = aVar.p;
        if (this.H == null && B0(aVar)) {
            this.C1 = false;
            s0();
            boolean zEquals = "audio/mp4a-latm".equals(str);
            b93 b93Var = this.z;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                b93Var.m = HttpConstants.SP;
            } else {
                b93Var.m = (byte) 1;
            }
            this.C1 = true;
            return;
        }
        v0(this.H);
        if (this.G == null) {
            try {
                pxmVar = this.G;
                if (pxmVar != null && (pxmVar.w() == 3 || this.G.w() == 4)) {
                    pxm pxmVar2 = this.G;
                    str.getClass();
                    pxmVar2.getClass();
                }
                b0(this.J, false);
            } catch (MediaCodecRenderer$DecoderInitializationException e) {
                throw e(e, aVar, false, 4001);
            }
        } else {
            ln1.F(this.J == null);
            pxm pxmVar3 = this.G;
            pxmVar3.getClass();
            HashSet hashSet = iqk.a;
            boolean z = o0e.a;
            if (pxmVar3.t() != null) {
                pxmVar = this.G;
                if (pxmVar != null) {
                    pxm pxmVar4 = this.G;
                    str.getClass();
                    pxmVar4.getClass();
                }
                b0(this.J, false);
            }
        }
        MediaCrypto mediaCrypto = this.J;
        if (mediaCrypto == null || this.M != null) {
            return;
        }
        mediaCrypto.release();
        this.J = null;
    }

    public final void b0(MediaCrypto mediaCrypto, boolean z) throws MediaCodecRenderer$DecoderInitializationException {
        a aVar = this.E;
        aVar.getClass();
        if (this.R == null) {
            try {
                List listQ = Q(z);
                this.R = new ArrayDeque();
                ArrayList arrayList = (ArrayList) listQ;
                if (!arrayList.isEmpty()) {
                    this.R.add((kpk) arrayList.get(0));
                }
                this.S = null;
            } catch (MediaCodecUtil$DecoderQueryException e) {
                throw new MediaCodecRenderer$DecoderInitializationException(aVar, e, z, -49998);
            }
        }
        if (this.R.isEmpty()) {
            throw new MediaCodecRenderer$DecoderInitializationException(aVar, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.R;
        arrayDeque.getClass();
        while (this.M == null) {
            kpk kpkVar = (kpk) arrayDeque.peekFirst();
            kpkVar.getClass();
            if (!c0(aVar) || !z0(kpkVar)) {
                return;
            }
            try {
                Y(kpkVar, mediaCrypto);
            } catch (Exception e3) {
                sm30.J("MediaCodecRenderer", "Failed to initialize decoder: " + kpkVar, e3);
                arrayDeque.removeFirst();
                MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException("Decoder init failed: " + kpkVar.a + ", " + aVar, e3, aVar.p, z, kpkVar, e3 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e3).getDiagnosticInfo() : null);
                d0(mediaCodecRenderer$DecoderInitializationException);
                MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException2 = this.S;
                if (mediaCodecRenderer$DecoderInitializationException2 == null) {
                    this.S = mediaCodecRenderer$DecoderInitializationException;
                } else {
                    this.S = new MediaCodecRenderer$DecoderInitializationException(mediaCodecRenderer$DecoderInitializationException2.getMessage(), mediaCodecRenderer$DecoderInitializationException2.getCause(), mediaCodecRenderer$DecoderInitializationException2.b, mediaCodecRenderer$DecoderInitializationException2.c, mediaCodecRenderer$DecoderInitializationException2.d, mediaCodecRenderer$DecoderInitializationException2.e);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.S;
                }
            }
        }
        this.R = null;
    }

    public boolean c0(a aVar) {
        return true;
    }

    public abstract void d0(Exception exc);

    public abstract void e0(long j, long j2, String str);

    public abstract void f0(es4 es4Var);

    public abstract void g0(String str);

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d0  */
    public ci8 h0(anc ancVar) throws ExoPlaybackException {
        a aVar;
        int i;
        Pair pairB;
        String str;
        this.Q1 = true;
        a aVar2 = (a) ancVar.d;
        aVar2.getClass();
        String str2 = aVar2.p;
        if (str2 == null) {
            throw e(new IllegalArgumentException("Sample MIME type is null."), aVar2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = gs4.a;
                if (str2.equals("video/dolby-vision") && (pairB = gs4.b(aVar2)) != null) {
                    int iIntValue = ((Integer) pairB.first).intValue();
                    if (iIntValue == 16 || iIntValue == 32 || iIntValue == 256) {
                        str = "video/hevc";
                    } else if (iIntValue == 512) {
                        str = "video/avc";
                    } else if (iIntValue != 1024) {
                        str = null;
                    } else {
                        str = "video/av01";
                    }
                } else {
                    str = null;
                }
                if (Objects.equals(str, "video/av01")) {
                    if (aVar2.s.isEmpty()) {
                        nud nudVarA = aVar2.a();
                        nudVarA.r = null;
                        aVar = new a(nudVarA);
                    }
                }
            }
            aVar = aVar2;
        } else if (aVar2.s.isEmpty()) {
            aVar = aVar2;
        } else {
            nud nudVarA2 = aVar2.a();
            nudVarA2.r = null;
            aVar = new a(nudVarA2);
        }
        pxm pxmVar = (pxm) ancVar.c;
        pxm pxmVar2 = this.H;
        this.H = pxmVar;
        this.E = aVar;
        if (this.C1) {
            this.E1 = true;
            return null;
        }
        gpk gpkVar = this.M;
        if (gpkVar == null) {
            this.R = null;
            a0();
            return null;
        }
        kpk kpkVar = this.T;
        kpkVar.getClass();
        a aVar3 = this.N;
        aVar3.getClass();
        if (this.G != this.H) {
            if (this.J1) {
                this.H1 = (byte) 1;
                this.I1 = (byte) 3;
            } else {
                q0();
                a0();
            }
            return new ci8(kpkVar.a, aVar3, aVar, 0, 128);
        }
        boolean z = this.H != this.G;
        ci8 ci8VarJ = J(kpkVar, aVar3, aVar, V().g);
        int i2 = ci8VarJ.d;
        if (i2 != 0) {
            if (i2 == 1) {
                D0(aVar);
                this.N = aVar;
                if (z) {
                    if (!L()) {
                        i = 2;
                    }
                } else if (this.J1) {
                    this.H1 = (byte) 1;
                    if (A0()) {
                        this.I1 = (byte) 3;
                        i = 2;
                    } else {
                        this.I1 = (byte) 1;
                    }
                }
            } else if (i2 == 2) {
                D0(aVar);
                this.F1 = true;
                this.G1 = (byte) 1;
                this.V = false;
                this.N = aVar;
                if (z && !L()) {
                    i = 2;
                }
            } else {
                if (i2 != 3) {
                    ea20.q();
                    return null;
                }
                D0(aVar);
                this.N = aVar;
                if (z && !L()) {
                    i = 2;
                }
            }
            return (i2 != 0 || (this.M == gpkVar && this.I1 != 3)) ? ci8VarJ : new ci8(kpkVar.a, aVar3, aVar, 0, i);
        }
        if (this.J1) {
            this.H1 = (byte) 1;
            this.I1 = (byte) 3;
        } else {
            q0();
            a0();
        }
        i = 0;
        if (i2 != 0) {
        }
    }

    @Override // defpackage.f63
    public final long i(long j, long j2) {
        return U(j, j2, this.Z);
    }

    public abstract void i0(a aVar, MediaFormat mediaFormat);

    public void k0(long j) {
        this.V1 = Math.max(j, this.V1);
        while (true) {
            ArrayDeque arrayDeque = this.B;
            if (arrayDeque.isEmpty() || j < ((mpk) arrayDeque.peek()).a) {
                return;
            }
            mpk mpkVar = (mpk) arrayDeque.poll();
            mpkVar.getClass();
            w0(mpkVar);
            l0();
        }
    }

    public abstract void l0();

    public final void n0() throws ExoPlaybackException {
        byte b = this.I1;
        if (b == 1) {
            O();
            return;
        }
        if (b == 2) {
            O();
            E0();
        } else if (b != 3) {
            this.P1 = true;
            r0();
        } else {
            q0();
            a0();
        }
    }

    public abstract boolean o0(long j, long j2, gpk gpkVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, a aVar);

    @Override // defpackage.f63
    public void p() {
        this.E = null;
        w0(mpk.i);
        this.B.clear();
        if (!this.C1) {
            P();
        } else {
            this.C1 = false;
            s0();
        }
    }

    public final boolean p0(int i) throws ExoPlaybackException {
        anc ancVar = this.d;
        ancVar.c();
        ai8 ai8Var = this.w;
        ai8Var.g();
        int iY = y(ancVar, ai8Var, i | 4);
        if (iY == -5) {
            h0(ancVar);
            return true;
        }
        if (iY != -4 || !ai8Var.e(4)) {
            return false;
        }
        this.O1 = true;
        n0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0() {
        try {
            gpk gpkVar = this.M;
            if (gpkVar != null) {
                gpkVar.release();
                this.T1.c++;
                kpk kpkVar = this.T;
                kpkVar.getClass();
                g0(kpkVar.a);
            }
            this.M = null;
            try {
                MediaCrypto mediaCrypto = this.J;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.J = null;
                v0(null);
                u0();
            }
        } catch (Throwable th) {
            this.M = null;
            try {
                MediaCrypto mediaCrypto2 = this.J;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.J = null;
                v0(null);
                u0();
            }
        }
    }

    @Override // defpackage.f63
    public void r(long j, boolean z, boolean z2) throws ExoPlaybackException {
        ArrayDeque arrayDeque = this.B;
        if (!arrayDeque.isEmpty()) {
            this.U1 = (mpk) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.O1 = false;
            this.P1 = false;
            this.R1 = false;
            if (this.C1) {
                s0();
            } else if (P()) {
                a0();
            }
            if (this.U1.d.h() > 0) {
                this.Q1 = true;
            }
            this.U1.d.b();
            this.U1.g = false;
        }
    }

    public abstract void r0();

    public final void s0() {
        this.M1 = -9223372036854775807L;
        this.N1 = -9223372036854775807L;
        V().h = -9223372036854775807L;
        this.V1 = -9223372036854775807L;
        this.E1 = false;
        this.z.g();
        this.y.g();
        this.D1 = false;
        ByteBuffer byteBuffer = nd2.a;
        k2o k2oVar = this.C;
        k2oVar.a = byteBuffer;
        k2oVar.c = 0;
        k2oVar.b = 2;
    }

    public void t0() {
        this.y1 = -1;
        this.x.f = null;
        this.z1 = -1;
        this.A1 = null;
        this.M1 = -9223372036854775807L;
        this.N1 = -9223372036854775807L;
        V().h = -9223372036854775807L;
        this.V1 = -9223372036854775807L;
        this.i1 = -9223372036854775807L;
        this.K1 = false;
        this.Y = -9223372036854775807L;
        this.J1 = false;
        this.V = false;
        this.W = false;
        this.B1 = false;
        this.H1 = (byte) 0;
        this.I1 = (byte) 0;
        this.G1 = this.F1 ? (byte) 1 : (byte) 0;
        this.Y1 = false;
        this.Z1 = 0L;
        this.a2 = -9223372036854775807L;
    }

    public final void u0() {
        t0();
        this.S1 = null;
        this.R = null;
        this.T = null;
        this.N = null;
        this.O = null;
        this.P = false;
        this.L1 = false;
        this.Q = -1.0f;
        this.U = false;
        this.X = false;
        this.Z = false;
        this.F1 = false;
        this.G1 = (byte) 0;
    }

    public final void v0(pxm pxmVar) {
        pxm pxmVar2 = this.G;
        this.G = pxmVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r2 >= r0) goto L16;
     */
    @Override // defpackage.f63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void w(androidx.media3.common.a[] r13, long r14, long r16, defpackage.ark r18) {
        /*
            r12 = this;
            long r7 = r12.s
            rgu r13 = r12.j
            r13.getClass()
            rgu r13 = (defpackage.rgu) r13
            int r9 = r13.a()
            mpk r13 = r12.U1
            long r0 = r13.c
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r13 != 0) goto L32
            mpk r0 = new mpk
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = r14
            r5 = r16
            r0.<init>(r1, r3, r5, r7, r9)
            r12.w0(r0)
            boolean r13 = r12.X1
            if (r13 == 0) goto L65
            r12.l0()
            return
        L32:
            java.util.ArrayDeque r13 = r12.B
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L66
            long r0 = r12.M1
            int r2 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r2 == 0) goto L4a
            long r2 = r12.V1
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 == 0) goto L66
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L66
        L4a:
            mpk r0 = new mpk
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3 = r14
            r5 = r16
            r0.<init>(r1, r3, r5, r7, r9)
            r12.w0(r0)
            mpk r13 = r12.U1
            long r0 = r13.c
            int r13 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r13 == 0) goto L65
            r12.l0()
        L65:
            return
        L66:
            mpk r0 = new mpk
            long r1 = r12.M1
            r3 = r14
            r5 = r16
            r0.<init>(r1, r3, r5, r7, r9)
            r13.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.npk.w(androidx.media3.common.a[], long, long, ark):void");
    }

    public final void w0(mpk mpkVar) {
        this.U1 = mpkVar;
        long j = mpkVar.c;
        if (j != -9223372036854775807L) {
            this.W1 = true;
            j0(j);
        }
    }

    @Override // defpackage.f63
    public final void x() {
        V().e = this.s;
    }

    public boolean x0(ai8 ai8Var) {
        return false;
    }

    public boolean y0() {
        return this.J1;
    }

    @Override // defpackage.f63
    public void z(long j, long j2) throws ExoPlaybackException {
        boolean z = false;
        if (this.R1) {
            this.R1 = false;
            n0();
        }
        ExoPlaybackException exoPlaybackException = this.S1;
        if (exoPlaybackException != null) {
            this.S1 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.P1) {
                r0();
                return;
            }
            if (this.E != null || p0(2)) {
                a0();
                if (this.C1) {
                    Trace.beginSection("bypassRender");
                    while (I(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.M != null) {
                    this.h.getClass();
                    SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (M(j, j2)) {
                    }
                    while (N()) {
                    }
                    Trace.endSection();
                } else {
                    zh8 zh8Var = this.T1;
                    int i = zh8Var.e;
                    rgu rguVar = this.j;
                    rguVar.getClass();
                    zh8Var.e = i + rguVar.e(j - this.l);
                    p0(1);
                }
                synchronized (this.T1) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw e(e, this.E, false, va20.y(e.getErrorCode()));
        } catch (IllegalStateException e3) {
            boolean z2 = e3 instanceof MediaCodec.CodecException;
            if (!z2) {
                StackTraceElement[] stackTrace = e3.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e3;
                }
            }
            d0(e3);
            if (z2 && ((MediaCodec.CodecException) e3).isRecoverable()) {
                z = true;
            }
            if (z) {
                q0();
            }
            MediaCodecDecoderException mediaCodecDecoderExceptionK = K(e3, this.T);
            throw e(mediaCodecDecoderExceptionK, this.E, z, mediaCodecDecoderExceptionK.b == 1101 ? 4006 : 4003);
        }
    }

    public boolean z0(kpk kpkVar) {
        return true;
    }

    public void j0(long j) {
    }

    public void m0(ai8 ai8Var) {
    }
}
