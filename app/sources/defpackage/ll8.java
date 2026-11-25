package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.a;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import androidx.media3.exoplayer.audio.AudioOutput$WriteException;
import androidx.media3.exoplayer.audio.AudioOutputProvider$ConfigurationException;
import androidx.media3.exoplayer.audio.AudioOutputProvider$InitializationException;
import androidx.media3.exoplayer.audio.AudioSink$ConfigurationException;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;
import androidx.media3.exoplayer.audio.AudioSink$WriteException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ll8 {
    public long A;
    public long B;
    public long C;
    public int D;
    public int E;
    public long F;
    public boolean G;
    public boolean H;
    public long I;
    public long J;
    public float K;
    public ByteBuffer L;
    public int M;
    public ByteBuffer N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public iw2 V;
    public AudioDeviceInfo W;
    public int X;
    public boolean Y;
    public long Z;
    public final Context a;
    public boolean a0;
    public final pl40 b;
    public boolean b0;
    public final ph4 c;
    public long c0;
    public final bt00 d;
    public long d0;
    public final awy e;
    public Handler e0;
    public final awy f;
    public final cqs g;
    public final ArrayDeque h;
    public byte i;
    public hl8 j;
    public final kl8 k;
    public final kl8 l;
    public tiq m;
    public hpk n;
    public il8 o;
    public il8 p;
    public kd2 q;
    public jd2 r;
    public fl8 s;
    public ge2 t;
    public pc2 u;
    public jl8 v;
    public jl8 w;
    public khq x;
    public boolean y;
    public long z;

    public ll8(x46 x46Var) {
        int deviceId;
        Context context = (Context) x46Var.c;
        this.a = context == null ? null : context.getApplicationContext();
        this.u = pc2.c;
        this.b = (pl40) x46Var.e;
        this.i = (byte) 0;
        this.r = (ie2) x46Var.g;
        ph4 ph4Var = new ph4();
        this.c = ph4Var;
        bt00 bt00Var = new bt00();
        bt00Var.m = va20.b;
        this.d = bt00Var;
        this.e = new awy((byte) 1);
        this.f = new awy((byte) 0);
        this.g = sfg.A(bt00Var, ph4Var);
        this.K = 1.0f;
        this.T = 0;
        this.V = new iw2();
        khq khqVar = khq.d;
        this.w = new jl8(khqVar, 0L, 0L);
        this.x = khqVar;
        this.y = false;
        this.h = new ArrayDeque();
        this.k = new kl8(this);
        this.l = new kl8(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.X = i;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
    public static int i(int i, ByteBuffer byteBuffer) {
        int i2;
        int i3;
        byte b;
        int i4;
        byte b2;
        int i5;
        int i6;
        int i7;
        int i8;
        if (i == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i2 = 0;
            } else {
                byte b3 = byteBuffer.get(26);
                int i9 = 28;
                int i10 = 28;
                for (int i11 = 0; i11 < b3; i11++) {
                    i10 += byteBuffer.get(i11 + 27);
                }
                byte b4 = byteBuffer.get(i10 + 26);
                for (int i12 = 0; i12 < b4; i12++) {
                    i9 += byteBuffer.get(i10 + 27 + i12);
                }
                i2 = i10 + i9;
            }
            int i13 = byteBuffer.get(i2 + 26) + 27 + i2;
            return (int) ((b3j.C(byteBuffer.get(i13), byteBuffer.limit() - i13 > 1 ? byteBuffer.get(i13 + 1) : (byte) 0) * 48000) / 1000000);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iPosition = byteBuffer.position();
                    String str = va20.a;
                    int iReverseBytes = byteBuffer.getInt(iPosition);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        iReverseBytes = Integer.reverseBytes(iReverseBytes);
                    }
                    if ((iReverseBytes & (-2097152)) != -2097152 || (i6 = (iReverseBytes >>> 19) & 3) == 1 || (i7 = (iReverseBytes >>> 17) & 3) == 0) {
                        i5 = -1;
                    } else {
                        int i14 = (iReverseBytes >>> 12) & 15;
                        int i15 = (iReverseBytes >>> 10) & 3;
                        if (i14 == 0 || i14 == 15 || i15 == 3) {
                            i5 = -1;
                        } else {
                            i5 = 1152;
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    if (i7 != 3) {
                                        qfu.e();
                                        return 0;
                                    }
                                    i5 = 384;
                                }
                            } else if (i6 != 3) {
                                i5 = 576;
                            }
                        }
                    }
                    if (i5 != -1) {
                        return i5;
                    }
                    qfu.e();
                    return 0;
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int iPosition2 = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i16 = iPosition2;
                            while (true) {
                                if (i16 <= iLimit) {
                                    String str2 = va20.a;
                                    int iReverseBytes2 = byteBuffer.getInt(i16 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                    }
                                    if ((iReverseBytes2 & (-2)) == -126718022) {
                                        i8 = i16 - iPosition2;
                                    } else {
                                        i16++;
                                    }
                                } else {
                                    i8 = -1;
                                }
                            }
                            if (i8 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i8) + (((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? (byte) 1 : (byte) 0) != 0 ? 9 : 8)) >> 4) & 7)) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int iPosition3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(iPosition3);
                            return gn1.N(new xb4(bArr, 16, (byte) 1)).c;
                        case 18:
                            break;
                        default:
                            k530.f(fbu.f(i, "Unexpected audio encoding: "));
                            return 0;
                    }
                    break;
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return ta20.d[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
            }
            return 1536;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition4 = byteBuffer.position();
        byte b5 = byteBuffer.get(iPosition4);
        if (b5 != -2) {
            if (b5 == -1) {
                i3 = (byteBuffer.get(iPosition4 + 4) & 7) << 4;
                b2 = byteBuffer.get(iPosition4 + 7);
            } else if (b5 != 31) {
                i3 = (byteBuffer.get(iPosition4 + 4) & 1) << 6;
                b = byteBuffer.get(iPosition4 + 5);
            } else {
                i3 = (byteBuffer.get(iPosition4 + 5) & 7) << 4;
                b2 = byteBuffer.get(iPosition4 + 6);
            }
            i4 = b2 & 60;
            return (((i4 >> 2) | i3) + 1) * 32;
        }
        i3 = (byteBuffer.get(iPosition4 + 5) & 1) << 6;
        b = byteBuffer.get(iPosition4 + 4);
        i4 = b & 252;
        return (((i4 >> 2) | i3) + 1) * 32;
    }

    public final void a(long j) {
        khq khqVar;
        boolean z;
        boolean zV = v();
        byte b = 0;
        pl40 pl40Var = this.b;
        if (zV) {
            khqVar = khq.d;
        } else {
            if (this.Y || !this.p.f()) {
                khqVar = khq.d;
            } else {
                int i = ((a) this.p.c).M;
                khqVar = this.x;
                esw eswVar = (esw) pl40Var.e;
                float f = khqVar.a;
                ln1.w(f > 0.0f);
                if (eswVar.b != f) {
                    eswVar.b = f;
                    eswVar.h = true;
                }
                float f2 = khqVar.b;
                ln1.w(f2 > 0.0f);
                if (eswVar.c != f2) {
                    eswVar.c = f2;
                    eswVar.h = true;
                }
            }
            this.x = khqVar;
        }
        khq khqVar2 = khqVar;
        if (this.Y || !this.p.f()) {
            z = false;
        } else {
            int i2 = ((a) this.p.c).M;
            z = this.y;
            ((nbw) pl40Var.d).j = z;
        }
        this.y = z;
        this.h.add(new jl8(khqVar2, Math.max(0L, j), va20.V(((id2) this.p.e).b, j())));
        u(j);
        hpk hpkVar = this.n;
        if (hpkVar != null) {
            boolean z2 = this.y;
            vd2 vd2Var = ((ipk) hpkVar.c).g2;
            Handler handler = vd2Var.a;
            if (handler != null) {
                handler.post(new pd2(vd2Var, z2, b));
            }
        }
    }

    public final ge2 b(id2 id2Var) throws AudioSink$InitializationException {
        try {
            return ((ie2) this.r).a(id2Var);
        } catch (AudioOutputProvider$InitializationException e) {
            AudioSink$InitializationException audioSink$InitializationException = new AudioSink$InitializationException(id2Var.b, id2Var.c, id2Var.a, id2Var.f, (a) this.p.c, id2Var.e, e);
            hpk hpkVar = this.n;
            if (hpkVar == null) {
                throw audioSink$InitializationException;
            }
            hpkVar.F(audioSink$InitializationException);
            throw audioSink$InitializationException;
        }
    }

    public final void c(wd2 wd2Var) {
        int i;
        kd2 kd2Var;
        a aVar;
        int iT;
        if (this.s == null && this.a != null) {
            fl8 fl8Var = new fl8(this);
            this.s = fl8Var;
            ie2 ie2Var = (ie2) this.r;
            ie2Var.f();
            q7c q7cVar = ie2Var.e;
            if (q7cVar == null) {
                q7cVar = new q7c(Thread.currentThread());
                ie2Var.e = q7cVar;
            }
            q7cVar.a(fl8Var);
        }
        a aVar2 = wd2Var.a;
        String str = aVar2.p;
        int i2 = aVar2.J;
        int i3 = aVar2.M;
        if ("audio/raw".equals(str)) {
            ln1.w(va20.M(i3));
            int iT2 = va20.t(i3) * i2;
            nfg nfgVar = new nfg(4);
            nfgVar.d(this.g);
            nfgVar.b(this.e);
            nfgVar.c((nd2[]) this.b.c);
            kd2 kd2Var2 = new kd2(nfgVar.g());
            if (kd2Var2.equals(this.q)) {
                kd2Var2 = this.q;
            }
            int i4 = aVar2.N;
            int i5 = aVar2.O;
            bt00 bt00Var = this.d;
            bt00Var.i = i4;
            bt00Var.j = i5;
            this.c.i = wd2Var.b;
            ld2 ld2Var = new ld2(aVar2.L, i2, i3);
            try {
                sfg sfgVar = kd2Var2.a;
                if (ld2Var.equals(ld2.e)) {
                    throw new AudioProcessor$UnhandledAudioFormatException(ld2Var);
                }
                for (int i6 = 0; i6 < sfgVar.size(); i6++) {
                    nd2 nd2Var = (nd2) sfgVar.get(i6);
                    ld2 ld2VarF = nd2Var.f(ld2Var);
                    if (nd2Var.isActive()) {
                        ln1.F(!ld2VarF.equals(ld2.e));
                        ld2Var = ld2VarF;
                    }
                }
                int i7 = ld2Var.b;
                int i8 = ld2Var.c;
                nud nudVarA = aVar2.a();
                nudVarA.L = i8;
                nudVarA.K = ld2Var.a;
                nudVarA.I = i7;
                nudVarA.J = i7 == i2 ? aVar2.K : -1;
                a aVar3 = new a(nudVarA);
                i = iT2;
                kd2Var = kd2Var2;
                iT = va20.t(i8) * i7;
                aVar = aVar3;
            } catch (AudioProcessor$UnhandledAudioFormatException e) {
                throw new AudioSink$ConfigurationException(e, aVar2);
            }
        } else {
            ofg ofgVar = sfg.c;
            i = -1;
            kd2Var = new kd2(cqs.f);
            aVar = aVar2;
            iT = -1;
        }
        fd2 fd2VarG = g(aVar);
        a aVar4 = fd2VarG.a;
        try {
            id2 id2VarC = ((ie2) this.r).c(fd2VarG);
            boolean z = id2VarC.e;
            if (id2VarC.a == 0) {
                throw new AudioSink$ConfigurationException(rr4.n("Invalid output encoding (isOffload=", ")", z), aVar4);
            }
            if (id2VarC.c == 0) {
                throw new AudioSink$ConfigurationException(rr4.n("Invalid output channel config (isOffload=", ")", z), aVar4);
            }
            this.a0 = false;
            avy avyVar = wd2Var.c;
            ark arkVar = wd2Var.d;
            il8 il8Var = new il8(aVar2, aVar, i, iT, id2VarC, kd2Var, avyVar, arkVar != null ? arkVar.a : null);
            if (m()) {
                this.o = il8Var;
            } else {
                this.p = il8Var;
            }
        } catch (AudioOutputProvider$ConfigurationException e2) {
            throw new AudioSink$ConfigurationException(e2, aVar2);
        }
    }

    public final void d(long j) throws Exception {
        hpk hpkVar;
        q2b q2bVar;
        boolean z;
        kl8 kl8Var = this.l;
        if (this.N == null) {
            return;
        }
        boolean z2 = false;
        if (((Exception) kl8Var.d) != null) {
            ((ie2) ((ll8) kl8Var.e).r).getClass();
            synchronized (ge2.p) {
                z = ge2.r > 0;
            }
            if (z || SystemClock.elapsedRealtime() < kl8Var.c) {
                return;
            }
        }
        int iRemaining = this.N.remaining();
        try {
            boolean zG = this.t.g(j, this.M, this.N);
            this.Z = SystemClock.elapsedRealtime();
            kl8Var.d = null;
            kl8Var.b = -9223372036854775807L;
            kl8Var.c = -9223372036854775807L;
            if (this.t.c()) {
                if (this.C > 0) {
                    this.b0 = false;
                }
                if (this.R && (hpkVar = this.n) != null && !zG && !this.b0 && (q2bVar = ((ipk) hpkVar.c).I) != null) {
                    q2bVar.a.Q = true;
                }
            }
            int iRemaining2 = iRemaining - this.N.remaining();
            if (this.p.f()) {
                this.B += (long) iRemaining2;
            }
            il8 il8Var = this.p;
            if (zG) {
                if (!il8Var.f()) {
                    ln1.F(this.N == this.L);
                    this.C = ((((long) this.D) * ((long) this.M)) - this.F) + this.C;
                    this.F = 0L;
                }
                this.N = null;
                return;
            }
            if (il8Var.f() || iRemaining2 <= 0) {
                return;
            }
            ln1.F(this.E > 0);
            long jX = va20.X(this.E - this.N.remaining(), ((long) this.M) * ((long) this.D), this.E, RoundingMode.CEILING);
            this.C += jX - this.F;
            this.F = jX;
        } catch (AudioOutput$WriteException e) {
            boolean z3 = e.c;
            if (z3) {
                if (j() > 0) {
                    z2 = true;
                } else if (this.t.c()) {
                    if (((id2) this.p.e).e) {
                        this.a0 = true;
                    }
                    z2 = true;
                }
            }
            AudioSink$WriteException audioSink$WriteException = new AudioSink$WriteException(e.b, (a) this.p.c, z2);
            hpk hpkVar2 = this.n;
            if (hpkVar2 != null) {
                hpkVar2.F(audioSink$WriteException);
            }
            if (z3) {
                throw audioSink$WriteException;
            }
            kl8Var.l(audioSink$WriteException);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[RETURN] */
    public final boolean e() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.q.c()) {
            d(Long.MIN_VALUE);
            if (this.N == null) {
                return true;
            }
            return false;
        }
        kd2 kd2Var = this.q;
        if (kd2Var.c() && !kd2Var.d) {
            kd2Var.d = true;
            ((nd2) kd2Var.b.get(0)).g();
        }
        p(Long.MIN_VALUE);
        if (!this.q.b() || ((byteBuffer = this.N) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    public final void f() {
        if (m()) {
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0L;
            this.b0 = false;
            this.D = 0;
            this.E = 0;
            this.F = 0L;
            this.w = new jl8(this.x, 0L, 0L);
            this.I = 0L;
            this.v = null;
            this.h.clear();
            this.L = null;
            this.M = 0;
            this.N = null;
            this.P = false;
            this.O = false;
            this.Q = false;
            this.d.o = 0L;
            u(-9223372036854775807L);
            this.j = null;
            il8 il8Var = this.o;
            if (il8Var != null) {
                this.p = il8Var;
                this.o = null;
            }
            ge2 ge2Var = this.t;
            if (ge2Var.e.d.getPlayState() == 3) {
                ge2Var.a.pause();
            }
            if (Build.VERSION.SDK_INT >= 29 && ge2Var.c()) {
                fe2 fe2Var = ge2Var.h;
                fe2Var.getClass();
                fe2Var.b();
            }
            n640 n640Var = ge2Var.d;
            if (n640Var != null) {
                AudioTrack audioTrack = (AudioTrack) n640Var.c;
                be2 be2Var = (be2) n640Var.f;
                be2Var.getClass();
                audioTrack.removeOnRoutingChangedListener(be2Var);
                n640Var.f = null;
                ge2Var.d = null;
            }
            AudioTrack audioTrack2 = ge2Var.a;
            q7c q7cVar = ge2Var.i;
            Handler handlerQ = va20.q(null);
            synchronized (ge2.p) {
                try {
                    ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = ge2.q;
                    if (scheduledExecutorServiceNewSingleThreadScheduledExecutor == null) {
                        scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new s6c((byte) 1));
                        ge2.q = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                    }
                    ge2.r++;
                    scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new h1(audioTrack2, handlerQ, q7cVar, (byte) 4), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.t = null;
        }
        kl8 kl8Var = this.l;
        kl8Var.d = null;
        kl8Var.b = -9223372036854775807L;
        kl8Var.c = -9223372036854775807L;
        kl8 kl8Var2 = this.k;
        kl8Var2.d = null;
        kl8Var2.b = -9223372036854775807L;
        kl8Var2.c = -9223372036854775807L;
        this.c0 = 0L;
        this.d0 = 0L;
        Handler handler = this.e0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final fd2 g(a aVar) {
        fd2 fd2Var = new fd2(aVar);
        fd2Var.b = this.u;
        fd2Var.d = this.i != 0;
        fd2Var.c = this.W;
        fd2Var.e = this.T;
        fd2Var.g = this.Y;
        fd2Var.f = this.X;
        return new fd2(fd2Var);
    }

    public final int h(a aVar) {
        boolean z;
        if (!va20.M(aVar.M) || aVar.M == 2) {
            z = false;
        } else {
            nud nudVarA = aVar.a();
            nudVarA.L = 2;
            aVar = new a(nudVarA);
            z = true;
        }
        int i = ((ie2) this.r).b(g(aVar)).d;
        if (i != 1) {
            if (i != 2) {
                return 0;
            }
            if (!z) {
                return 2;
            }
        }
        return 1;
    }

    public final long j() {
        if (!this.p.f()) {
            return this.C;
        }
        long j = this.B;
        long j2 = this.p.b;
        return ((j + j2) - 1) / j2;
    }

    public final boolean k() {
        if (!m()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.t.c() && this.Q) {
            return false;
        }
        long j = j();
        long jA = this.t.a();
        ge2 ge2Var = this.t;
        ge2Var.getClass();
        return j > va20.X(jA, (long) ge2Var.a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    public final boolean l() throws AudioSink$InitializationException {
        int iA;
        ge2 ge2VarB;
        nmj nmjVar;
        boolean z;
        kl8 kl8Var = this.k;
        byte b = 1;
        if (((Exception) kl8Var.d) != null) {
            ((ie2) ((ll8) kl8Var.e).r).getClass();
            synchronized (ge2.p) {
                z = ge2.r > 0;
            }
            if (z || SystemClock.elapsedRealtime() < kl8Var.c) {
                return false;
            }
        }
        try {
            ge2VarB = b((id2) this.p.e);
        } catch (AudioSink$InitializationException e) {
            id2 id2Var = (id2) this.p.e;
            int i = id2Var.f;
            boolean zM = va20.M(id2Var.a);
            il8 il8Var = this.p;
            if (zM) {
                iA = ((id2) il8Var.e).b * il8Var.b;
            } else {
                int i2 = ((a) il8Var.c).k;
                if (i2 != -1) {
                    iA = i2 / 8;
                } else {
                    iA = fos.A(((id2) il8Var.e).a);
                    if (iA == -2147483647) {
                        iA = 1000000;
                    }
                }
            }
            id2 id2Var2 = (id2) this.p.e;
            int iMax = Math.max(iA, AudioTrack.getMinBufferSize(id2Var2.b, id2Var2.c, id2Var2.a));
            int i3 = this.p.b;
            int i4 = i3 != -1 ? i3 : 1;
            while (true) {
                if (i <= iMax) {
                    if (!((id2) this.p.e).e) {
                        throw e;
                    }
                    this.a0 = true;
                    throw e;
                }
                int iMax2 = Math.max(iMax, i / 2);
                int i5 = iMax2 % i4;
                i = i5 != 0 ? (i4 - i5) + iMax2 : iMax2;
                hd2 hd2VarA = ((id2) this.p.e).a();
                hd2VarA.f = i;
                id2 id2Var3 = new id2(hd2VarA);
                try {
                    ge2VarB = b(id2Var3);
                    this.p = this.p.a(id2Var3);
                    break;
                } catch (AudioSink$InitializationException e2) {
                    e.addSuppressed(e2);
                }
            }
        }
        this.t = ge2VarB;
        hl8 hl8Var = new hl8(this, (id2) this.p.e);
        this.j = hl8Var;
        ge2VarB.i.a(hl8Var);
        if (this.t.c()) {
            il8 il8Var2 = this.p;
            if (((id2) il8Var2.e).k) {
                ge2 ge2Var = this.t;
                a aVar = (a) il8Var2.c;
                ge2Var.d(aVar.N, aVar.O);
            }
        }
        tiq tiqVar = this.m;
        if (tiqVar != null) {
            this.t.f(tiqVar);
        }
        if (m()) {
            this.t.a.setVolume(this.K);
        }
        this.V.getClass();
        AudioDeviceInfo audioDeviceInfo = this.W;
        if (audioDeviceInfo != null) {
            this.t.a.setPreferredDevice(audioDeviceInfo);
        }
        this.H = true;
        int audioSessionId = this.t.a.getAudioSessionId();
        boolean z2 = audioSessionId != this.T;
        this.T = audioSessionId;
        hpk hpkVar = this.n;
        if (hpkVar != null) {
            id2 id2Var4 = (id2) this.p.e;
            xd2 xd2Var = new xd2(id2Var4.a, id2Var4.b, id2Var4.c, id2Var4.d, id2Var4.e, id2Var4.f);
            vd2 vd2Var = ((ipk) hpkVar.c).g2;
            Handler handler = vd2Var.a;
            if (handler != null) {
                handler.post(new od2(vd2Var, xd2Var, b));
            }
            if (z2) {
                this.U = true;
                il8 il8Var3 = this.p;
                hd2 hd2VarA2 = ((id2) il8Var3.e).a();
                hd2VarA2.h = this.T;
                this.p = il8Var3.a(new id2(hd2VarA2));
                il8 il8Var4 = this.o;
                if (il8Var4 != null) {
                    hd2 hd2VarA3 = ((id2) il8Var4.e).a();
                    hd2VarA3.h = this.T;
                    this.o = il8Var4.a(new id2(hd2VarA3));
                }
                hpk hpkVar2 = this.n;
                int i6 = this.T;
                ipk ipkVar = (ipk) hpkVar2.c;
                if (Build.VERSION.SDK_INT >= 35 && (nmjVar = ipkVar.i2) != null) {
                    nmjVar.d(i6);
                }
                vd2 vd2Var2 = ipkVar.g2;
                Handler handler2 = vd2Var2.a;
                if (handler2 != null) {
                    handler2.post(new ci1(vd2Var2, i6, b));
                }
            }
        }
        return true;
    }

    public final boolean m() {
        return this.t != null;
    }

    public final void n() {
        this.R = true;
        if (m()) {
            ge2 ge2Var = this.t;
            je2 je2Var = ge2Var.e;
            if (je2Var.u != -9223372036854775807L) {
                je2Var.b.getClass();
                je2Var.u = va20.Q(SystemClock.elapsedRealtime());
            }
            je2Var.j = va20.V(je2Var.e, je2Var.a());
            je2Var.h.a(0);
            if (!ge2Var.j || ge2Var.c()) {
                ge2Var.a.play();
            }
        }
    }

    public final void o() {
        if (this.P) {
            return;
        }
        this.P = true;
        if (this.t.c()) {
            this.Q = false;
        }
        ge2 ge2Var = this.t;
        if (ge2Var.j) {
            return;
        }
        ge2Var.j = true;
        je2 je2Var = ge2Var.e;
        long jB = ge2Var.b();
        je2Var.w = je2Var.a();
        je2Var.b.getClass();
        je2Var.u = va20.Q(SystemClock.elapsedRealtime());
        je2Var.x = jB;
        ge2Var.a.stop();
    }

    public final void p(long j) throws Exception {
        ByteBuffer byteBuffer;
        d(j);
        if (this.N != null) {
            return;
        }
        if (!this.q.c()) {
            ByteBuffer byteBuffer2 = this.L;
            if (byteBuffer2 != null) {
                t(byteBuffer2);
                d(j);
                return;
            }
            return;
        }
        while (!this.q.b()) {
            do {
                kd2 kd2Var = this.q;
                if (kd2Var.c()) {
                    ByteBuffer byteBuffer3 = kd2Var.c[kd2Var.a()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        kd2Var.d(nd2.a);
                        byteBuffer = kd2Var.c[kd2Var.a()];
                    }
                } else {
                    byteBuffer = nd2.a;
                }
                if (byteBuffer.hasRemaining()) {
                    t(byteBuffer);
                    d(j);
                } else {
                    ByteBuffer byteBuffer4 = this.L;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    kd2 kd2Var2 = this.q;
                    ByteBuffer byteBuffer5 = this.L;
                    if (kd2Var2.c() && !kd2Var2.d) {
                        kd2Var2.d(byteBuffer5);
                    }
                }
            } while (this.N == null);
            return;
        }
    }

    public final void q() {
        il8 il8Var = this.p;
        if (il8Var != null) {
            il8 il8Var2 = this.o;
            if (il8Var2 != null) {
                this.p = il8Var2;
                this.o = null;
                il8Var = il8Var2;
            }
            try {
                this.p = this.p.a(((ie2) this.r).c(g((a) il8Var.d)));
            } catch (AudioOutputProvider$ConfigurationException e) {
                bwm.r(new AudioSink$ConfigurationException(e, (a) this.p.c));
                return;
            }
        }
        f();
    }

    public final void r() {
        f();
        ofg ofgVarListIterator = this.g.listIterator(0);
        while (ofgVarListIterator.hasNext()) {
            ((nd2) ofgVarListIterator.next()).reset();
        }
        this.e.reset();
        this.f.reset();
        kd2 kd2Var = this.q;
        if (kd2Var != null) {
            sfg sfgVar = kd2Var.a;
            for (int i = 0; i < sfgVar.size(); i++) {
                nd2 nd2Var = (nd2) sfgVar.get(i);
                nd2Var.d(md2.d);
                nd2Var.reset();
            }
            kd2Var.b.clear();
            kd2Var.c = new ByteBuffer[0];
            ld2 ld2Var = ld2.e;
            kd2Var.d = false;
        }
        this.R = false;
        this.a0 = false;
    }

    public final void s() {
        if (m()) {
            ge2 ge2Var = this.t;
            khq khqVar = this.x;
            AudioTrack audioTrack = ge2Var.a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(va20.i(khqVar.a, 0.1f, 8.0f)).setPitch(va20.i(khqVar.b, 0.1f, 8.0f)).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                sm30.J("AudioTrackAudioOutput", "Failed to set playback params", e);
            }
            je2 je2Var = ge2Var.e;
            je2Var.i = audioTrack.getPlaybackParams().getSpeed();
            je2Var.h.a(0);
            je2Var.e();
            PlaybackParams playbackParams = this.t.a.getPlaybackParams();
            this.x = new khq(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0245  */
    /* JADX WARN: Code duplicated, block: B:101:0x0252  */
    /* JADX WARN: Code duplicated, block: B:102:0x0269  */
    /* JADX WARN: Code duplicated, block: B:103:0x027c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x027e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0286  */
    /* JADX WARN: Code duplicated, block: B:106:0x028d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0296  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1 A[PHI: r9
  0x00c1: PHI (r9v94 double) = (r9v89 double), (r9v101 double) binds: [B:49:0x00f9, B:37:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7 A[PHI: r9
  0x00c7: PHI (r9v90 double) = (r9v89 double), (r9v101 double) binds: [B:49:0x00f9, B:37:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e2 A[PHI: r9
  0x00e2: PHI (r9v65 float) = (r9v60 float), (r9v100 float) binds: [B:59:0x018b, B:44:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8 A[PHI: r9
  0x00e8: PHI (r9v61 float) = (r9v60 float), (r9v100 float) binds: [B:59:0x018b, B:44:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x01af  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:95:0x0207 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0209  */
    /* JADX WARN: Code duplicated, block: B:97:0x0212  */
    /* JADX WARN: Code duplicated, block: B:98:0x021a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0232  */
    public final void t(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder;
        int i;
        byte b;
        int i2;
        int i3;
        int i4;
        float f;
        double d;
        float fI;
        float f2;
        double dMax;
        double d2;
        ln1.F(this.N == null);
        if (byteBuffer.hasRemaining()) {
            if (this.p.f()) {
                int iX = (int) va20.X(va20.Q(20L), ((id2) this.p.e).b, 1000000L, RoundingMode.UP);
                long j = j();
                long j2 = iX;
                if (j >= j2) {
                    byteBufferOrder = byteBuffer;
                } else {
                    il8 il8Var = this.p;
                    int i5 = ((id2) il8Var.e).a;
                    int i6 = il8Var.b;
                    int i7 = (int) j;
                    byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i7 < iX) {
                        if (i5 != 2) {
                            if (i5 == 3) {
                                i3 = ((byteBuffer.get() & 255) - 128) << 24;
                            } else if (i5 == 4) {
                                fI = va20.i(byteBuffer.getFloat(), -1.0f, 1.0f);
                                if (fI < 0.0f) {
                                    f2 = (-fI) * (-2.1474836E9f);
                                } else {
                                    f2 = fI * 2.1474836E9f;
                                }
                                i3 = (int) f2;
                            } else if (i5 == 21) {
                                i = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b = byteBuffer.get();
                            } else if (i5 != 22) {
                                if (i5 == 268435456) {
                                    i = (byteBuffer.get() & 255) << 24;
                                    i2 = (byteBuffer.get() & 255) << 16;
                                } else if (i5 == 1342177280) {
                                    i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                    i2 = (byteBuffer.get() & 255) << 8;
                                } else if (i5 != 1610612736) {
                                    if (i5 == 1879048192) {
                                        dMax = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                        if (dMax < 0.0d) {
                                            d2 = (-dMax) * (-2.147483648E9d);
                                        } else {
                                            d2 = dMax * 2.147483647E9d;
                                        }
                                    } else if (i5 == 1895825408) {
                                        fI = va20.i(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), -1.0f, 1.0f);
                                        if (fI < 0.0f) {
                                            f2 = (-fI) * (-2.1474836E9f);
                                        } else {
                                            f2 = fI * 2.1474836E9f;
                                        }
                                        i3 = (int) f2;
                                    } else {
                                        if (i5 != 1912602624) {
                                            ea20.q();
                                            return;
                                        }
                                        dMax = Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong())), 1.0d));
                                        if (dMax < 0.0d) {
                                            d2 = (-dMax) * (-2.147483648E9d);
                                        } else {
                                            d2 = dMax * 2.147483647E9d;
                                        }
                                    }
                                    i3 = (int) d2;
                                } else {
                                    i = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                    i2 = byteBuffer.get() & 255;
                                }
                                i3 = i | i2;
                            } else {
                                i = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b = byteBuffer.get();
                            }
                            i4 = (int) ((((long) i3) * ((long) i7)) / j2);
                            if (i5 != 2) {
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i5 != 3) {
                                byteBufferOrder.put((byte) ((i4 >> 24) + 128));
                            } else if (i5 != 4) {
                                if (i5 != 21) {
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i5 != 22) {
                                    byteBufferOrder.put((byte) i4);
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i5 != 268435456) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                } else if (i5 != 1342177280) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                } else if (i5 != 1610612736) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) i4);
                                } else if (i5 != 1879048192) {
                                    if (i5 != 1895825408) {
                                        if (i4 < 0) {
                                            f = (-i4) / (-2.1474836E9f);
                                        } else {
                                            f = i4 / 2.1474836E9f;
                                        }
                                        byteBufferOrder.putInt(Integer.reverseBytes(Float.floatToIntBits(f)));
                                    } else {
                                        if (i5 == 1912602624) {
                                            ea20.q();
                                            return;
                                        }
                                        if (i4 < 0) {
                                            d = (-i4) / (-2.147483648E9d);
                                        } else {
                                            d = ((double) i4) / 2.147483647E9d;
                                        }
                                        byteBufferOrder.putLong(Long.reverseBytes(Double.doubleToLongBits(d)));
                                    }
                                } else if (i4 < 0) {
                                    byteBufferOrder.putDouble((-i4) / (-2.147483648E9d));
                                } else {
                                    byteBufferOrder.putDouble(((double) i4) / 2.147483647E9d);
                                }
                            } else if (i4 < 0) {
                                byteBufferOrder.putFloat((-i4) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i4 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == iPosition + i6) {
                                i7++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            b = byteBuffer.get();
                        }
                        i2 = (b & 255) << 24;
                        i3 = i | i2;
                        i4 = (int) ((((long) i3) * ((long) i7)) / j2);
                        if (i5 != 2) {
                            byteBufferOrder.put((byte) (i4 >> 16));
                            byteBufferOrder.put((byte) (i4 >> 24));
                        } else if (i5 != 3) {
                            byteBufferOrder.put((byte) ((i4 >> 24) + 128));
                        } else if (i5 != 4) {
                            if (i5 != 21) {
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i5 != 22) {
                                byteBufferOrder.put((byte) i4);
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i5 != 268435456) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                            } else if (i5 != 1342177280) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                            } else if (i5 != 1610612736) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) i4);
                            } else if (i5 != 1879048192) {
                                if (i5 != 1895825408) {
                                    if (i4 < 0) {
                                        f = (-i4) / (-2.1474836E9f);
                                    } else {
                                        f = i4 / 2.1474836E9f;
                                    }
                                    byteBufferOrder.putInt(Integer.reverseBytes(Float.floatToIntBits(f)));
                                } else {
                                    if (i5 == 1912602624) {
                                        ea20.q();
                                        return;
                                    }
                                    if (i4 < 0) {
                                        d = (-i4) / (-2.147483648E9d);
                                    } else {
                                        d = ((double) i4) / 2.147483647E9d;
                                    }
                                    byteBufferOrder.putLong(Long.reverseBytes(Double.doubleToLongBits(d)));
                                }
                            } else if (i4 < 0) {
                                byteBufferOrder.putDouble((-i4) / (-2.147483648E9d));
                            } else {
                                byteBufferOrder.putDouble(((double) i4) / 2.147483647E9d);
                            }
                        } else if (i4 < 0) {
                            byteBufferOrder.putFloat((-i4) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i4 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == iPosition + i6) {
                            i7++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                }
            } else {
                byteBufferOrder = byteBuffer;
            }
            this.N = byteBufferOrder;
        }
    }

    public final void u(long j) {
        long j2;
        il8 il8Var = this.p;
        this.q = (kd2) il8Var.f;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.J;
            if (((avy) il8Var.g) != avy.a && il8Var.h != null) {
                suy suyVar = new suy();
                il8 il8Var2 = this.p;
                ((avy) il8Var2.g).g(il8Var2.h, suyVar);
                j2 += suyVar.e;
            }
        }
        kd2 kd2Var = this.q;
        el30 el30Var = new el30((byte) 1);
        il8 il8Var3 = this.p;
        el30Var.c = (avy) il8Var3.g;
        el30Var.d = il8Var3.h;
        el30Var.b = j2;
        md2 md2VarH = el30Var.h();
        sfg sfgVar = kd2Var.a;
        ArrayList arrayList = kd2Var.b;
        arrayList.clear();
        kd2Var.d = false;
        for (int i = 0; i < sfgVar.size(); i++) {
            nd2 nd2Var = (nd2) sfgVar.get(i);
            nd2Var.d(md2VarH);
            if (nd2Var.isActive()) {
                el30 el30Var2 = new el30();
                long j3 = md2VarH.a;
                el30Var2.b = j3;
                el30Var2.c = md2VarH.b;
                el30Var2.d = md2VarH.c;
                el30Var2.b = nd2Var.h(j3);
                md2VarH = el30Var2.h();
                arrayList.add(nd2Var);
            }
        }
        kd2Var.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= kd2Var.a(); i2++) {
            kd2Var.c[i2] = ((nd2) arrayList.get(i2)).c();
        }
    }

    public final boolean v() {
        il8 il8Var = this.p;
        return il8Var != null && ((id2) il8Var.e).j;
    }
}
