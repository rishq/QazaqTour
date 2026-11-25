package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.internal.ads.zzcf;
import com.google.android.gms.internal.ads.zzpa;
import com.google.android.gms.internal.ads.zzpb;
import com.google.android.gms.internal.ads.zzpd;
import com.google.android.gms.internal.ads.zzpe;
import io.ktor.http.ContentType;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o070 {
    public static final Object Z = new Object();
    public static ScheduledExecutorService a0;
    public static int b0;
    public long A;
    public long B;
    public int C;
    public boolean D;
    public boolean E;
    public long F;
    public float G;
    public ByteBuffer H;
    public int I;
    public ByteBuffer J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public jp50 P;
    public vo30 Q;
    public long R;
    public boolean S;
    public Looper T;
    public long U;
    public long V;
    public Handler W;
    public final gv50 X;
    public final oz60 Y;
    public final Context a;
    public final nz60 b;
    public final t070 c;
    public final g260 d;
    public final g260 e;
    public final lz60 f;
    public final ArrayDeque g;
    public fe2 h;
    public final yy3 i;
    public final yy3 j;
    public ix60 k;
    public ym60 l;
    public vz60 m;
    public vz60 n;
    public vs40 o;
    public AudioTrack p;
    public yx60 q;
    public vl40 r;
    public xq50 s;
    public if50 t;
    public yz60 u;
    public yz60 v;
    public ra40 w;
    public boolean x;
    public long y;
    public long z;

    public o070(lp3 lp3Var) {
        Context context = (Context) lp3Var.c;
        this.a = context;
        this.t = if50.b;
        this.q = context != null ? null : (yx60) lp3Var.d;
        this.X = (gv50) lp3Var.e;
        int i = vi50.a;
        oz60 oz60Var = (oz60) lp3Var.f;
        oz60Var.getClass();
        this.Y = oz60Var;
        this.f = new lz60(new w030((Object) this, (byte) 28));
        nz60 nz60Var = new nz60();
        this.b = nz60Var;
        t070 t070Var = new t070();
        t070Var.m = vi50.f;
        this.c = t070Var;
        lw40 lw40Var = new lw40();
        m160 m160Var = o160.c;
        Object[] objArr = {lw40Var, nz60Var, t070Var};
        ro40.c(3, objArr);
        this.d = o160.s(3, objArr);
        this.e = o160.v(new s070());
        this.G = 1.0f;
        this.O = 0;
        this.P = new jp50();
        ra40 ra40Var = ra40.d;
        this.v = new yz60(ra40Var, 0L, 0L);
        this.w = ra40Var;
        this.x = false;
        this.g = new ArrayDeque();
        this.i = new yy3();
        this.j = new yy3();
    }

    public static boolean m(AudioTrack audioTrack) {
        return vi50.a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public static final AudioTrack n(vzi vziVar, if50 if50Var, int i, r670 r670Var) throws zzpb {
        RuntimeException runtimeException;
        try {
            int i2 = vziVar.b;
            int i3 = vziVar.c;
            int i4 = vziVar.a;
            try {
                int i5 = vi50.a;
                AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i2).setChannelMask(i3).setEncoding(i4).build();
                AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(if50Var.a().a).setAudioFormat(audioFormatBuild).setTransferMode(1).setBufferSizeInBytes(vziVar.e).setSessionId(i);
                if (vi50.a >= 29) {
                    try {
                        sessionId.setOffloadedPlayback(vziVar.d);
                    } catch (IllegalArgumentException | UnsupportedOperationException e) {
                        runtimeException = e;
                        throw new zzpb(0, vziVar.b, vziVar.c, vziVar.a, r670Var, vziVar.d, runtimeException);
                    }
                }
                AudioTrack audioTrackBuild = sessionId.build();
                int state = audioTrackBuild.getState();
                if (state == 1) {
                    return audioTrackBuild;
                }
                try {
                    audioTrackBuild.release();
                } catch (Exception unused) {
                }
                throw new zzpb(state, vziVar.b, vziVar.c, vziVar.a, r670Var, vziVar.d, null);
            } catch (IllegalArgumentException e2) {
                e = e2;
                runtimeException = e;
                throw new zzpb(0, vziVar.b, vziVar.c, vziVar.a, r670Var, vziVar.d, runtimeException);
            } catch (UnsupportedOperationException e3) {
                e = e3;
                runtimeException = e;
                throw new zzpb(0, vziVar.b, vziVar.c, vziVar.a, r670Var, vziVar.d, runtimeException);
            }
        } catch (IllegalArgumentException e4) {
            e = e4;
        } catch (UnsupportedOperationException e5) {
            e = e5;
        }
    }

    public final long a() {
        vz60 vz60Var = this.n;
        return vz60Var.c == 0 ? this.y / ((long) vz60Var.b) : this.z;
    }

    public final long b() {
        vz60 vz60Var = this.n;
        if (vz60Var.c != 0) {
            return this.B;
        }
        long j = this.A;
        long j2 = vz60Var.d;
        int i = vi50.a;
        return ((j + j2) - 1) / j2;
    }

    public final AudioTrack c(vz60 vz60Var) throws zzpb {
        try {
            return n(vz60Var.a(), this.t, this.O, vz60Var.a);
        } catch (zzpb e) {
            ym60 ym60Var = this.l;
            if (ym60Var != null) {
                ym60Var.b(e);
            }
            throw e;
        }
    }

    public final void d(long j) {
        ra40 ra40Var;
        vz60 vz60Var = this.n;
        int i = vz60Var.c;
        boolean z = false;
        gv50 gv50Var = this.X;
        if (i == 0) {
            int i2 = vz60Var.a.E;
            ra40Var = this.w;
            bw40 bw40Var = (bw40) gv50Var.d;
            float f = ra40Var.a;
            i150.d(f > 0.0f);
            if (bw40Var.c != f) {
                bw40Var.c = f;
                bw40Var.i = true;
            }
            float f2 = ra40Var.b;
            i150.d(f2 > 0.0f);
            if (bw40Var.d != f2) {
                bw40Var.d = f2;
                bw40Var.i = true;
            }
        } else {
            ra40Var = ra40.d;
        }
        ra40 ra40Var2 = ra40Var;
        this.w = ra40Var2;
        vz60 vz60Var2 = this.n;
        if (vz60Var2.c == 0) {
            int i3 = vz60Var2.a.E;
            z = this.x;
            ((r070) gv50Var.c).j = z;
        }
        this.x = z;
        this.g.add(new yz60(ra40Var2, Math.max(0L, j), vi50.u(this.n.e, b())));
        vs40 vs40Var = this.n.i;
        this.o = vs40Var;
        vs40Var.a();
        ym60 ym60Var = this.l;
        if (ym60Var != null) {
            boolean z2 = this.x;
            ir30 ir30Var = ((q070) ym60Var.c).V1;
            Handler handler = ir30Var.a;
            if (handler != null) {
                handler.post(new m62(ir30Var, z2, (byte) 8));
            }
        }
    }

    public final void e() throws zzpe {
        boolean z;
        yy3 yy3Var = this.j;
        if (this.J == null) {
            return;
        }
        boolean z2 = false;
        if (((Exception) yy3Var.d) != null) {
            synchronized (Z) {
                z = b0 > 0;
            }
            if (z || SystemClock.elapsedRealtime() < yy3Var.c) {
                return;
            }
        }
        int iRemaining = this.J.remaining();
        int iWrite = this.p.write(this.J, iRemaining, 1);
        this.R = SystemClock.elapsedRealtime();
        if (iWrite >= 0) {
            yy3Var.d = null;
            yy3Var.b = -9223372036854775807L;
            yy3Var.c = -9223372036854775807L;
            m(this.p);
            int i = this.n.c;
            if (i == 0) {
                this.A += (long) iWrite;
            }
            if (iWrite == iRemaining) {
                if (i != 0) {
                    i150.f(this.J == this.H);
                    this.B = (((long) this.C) * ((long) this.I)) + this.B;
                }
                this.J = null;
                return;
            }
            return;
        }
        if ((vi50.a >= 24 && iWrite == -6) || iWrite == -32) {
            if (b() > 0) {
                z2 = true;
            } else if (m(this.p)) {
                if (this.n.c == 1) {
                    this.S = true;
                }
                z2 = true;
            }
        }
        zzpe zzpeVar = new zzpe(iWrite, this.n.a, z2);
        ym60 ym60Var = this.l;
        if (ym60Var != null) {
            ym60Var.b(zzpeVar);
        }
        if (zzpeVar.c) {
            this.q = yx60.c;
            throw zzpeVar;
        }
        yy3Var.k(zzpeVar);
    }

    public final void f() {
        Context context;
        yx60 yx60VarC;
        if (this.r == null && (context = this.a) != null) {
            this.T = Looper.myLooper();
            vl40 vl40Var = new vl40(context, new vp40((Object) this, (byte) 17), this.t, this.Q);
            this.r = vl40Var;
            Handler handler = (Handler) vl40Var.c;
            Context context2 = (Context) vl40Var.d;
            if (vl40Var.b) {
                yx60VarC = (yx60) vl40Var.h;
                yx60VarC.getClass();
            } else {
                vl40Var.b = true;
                vc2 vc2Var = (vc2) vl40Var.g;
                if (vc2Var != null) {
                    vc2Var.b.registerContentObserver(vc2Var.c, false, vc2Var);
                }
                int i = vi50.a;
                uc2 uc2Var = (uc2) vl40Var.e;
                if (uc2Var != null) {
                    AudioManager audioManager = (AudioManager) context2.getSystemService(ContentType.Audio.TYPE);
                    audioManager.getClass();
                    audioManager.registerAudioDeviceCallback(uc2Var, handler);
                }
                yx60VarC = yx60.c(context2, context2.registerReceiver((fl1) vl40Var.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (if50) vl40Var.j, (vo30) vl40Var.i);
                vl40Var.h = yx60VarC;
            }
            this.q = yx60VarC;
        }
        this.q.getClass();
    }

    public final void g() {
        if (this.L) {
            return;
        }
        this.L = true;
        long jB = b();
        lz60 lz60Var = this.f;
        lz60Var.x = lz60Var.d();
        lz60Var.E.getClass();
        lz60Var.v = vi50.t(SystemClock.elapsedRealtime());
        lz60Var.y = jB;
        if (m(this.p)) {
            this.M = false;
        }
        this.p.stop();
    }

    public final void h() throws zzpe {
        ByteBuffer byteBuffer;
        e();
        if (this.J != null) {
            return;
        }
        if (!this.o.c()) {
            ByteBuffer byteBuffer2 = this.H;
            if (byteBuffer2 != null) {
                i(byteBuffer2);
                e();
                return;
            }
            return;
        }
        while (!this.o.b()) {
            do {
                vs40 vs40Var = this.o;
                if (vs40Var.c()) {
                    ByteBuffer byteBuffer3 = vs40Var.c[vs40Var.d()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        vs40Var.e(ku40.a);
                        byteBuffer = vs40Var.c[vs40Var.d()];
                    }
                } else {
                    byteBuffer = ku40.a;
                }
                if (byteBuffer.hasRemaining()) {
                    i(byteBuffer);
                    e();
                } else {
                    ByteBuffer byteBuffer4 = this.H;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    vs40 vs40Var2 = this.o;
                    ByteBuffer byteBuffer5 = this.H;
                    if (vs40Var2.c() && !vs40Var2.d) {
                        vs40Var2.e(byteBuffer5);
                    }
                }
            } while (this.J == null);
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0149  */
    /* JADX WARN: Code duplicated, block: B:49:0x014d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0151  */
    /* JADX WARN: Code duplicated, block: B:53:0x0155  */
    /* JADX WARN: Code duplicated, block: B:55:0x0159  */
    /* JADX WARN: Code duplicated, block: B:57:0x015d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0179  */
    /* JADX WARN: Code duplicated, block: B:61:0x018c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0199  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:66:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01db  */
    /* JADX WARN: Code duplicated, block: B:73:0x0201  */
    /* JADX WARN: Code duplicated, block: B:79:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0051 A[SYNTHETIC] */
    public final void i(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        i150.f(this.J == null);
        if (byteBuffer.hasRemaining()) {
            if (this.n.c == 0) {
                int iV = (int) vi50.v(vi50.t(20L), this.n.e, 1000000L, RoundingMode.UP);
                long jB = b();
                long j = iV;
                if (jB < j) {
                    vz60 vz60Var = this.n;
                    int i12 = vz60Var.g;
                    int i13 = vz60Var.d;
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    int i14 = (int) jB;
                    while (byteBuffer.hasRemaining() && i14 < iV) {
                        if (i12 != 2) {
                            if (i12 == 3) {
                                i3 = (byteBuffer.get() & 255) << 24;
                            } else if (i12 != 4) {
                                if (i12 != 21) {
                                    if (i12 == 22) {
                                        i8 = byteBuffer.get() & 255;
                                        i9 = (byteBuffer.get() & 255) << 8;
                                        i10 = (byteBuffer.get() & 255) << 16;
                                        i11 = (byteBuffer.get() & 255) << 24;
                                    } else if (i12 == 268435456) {
                                        i = (byteBuffer.get() & 255) << 24;
                                        i2 = (byteBuffer.get() & 255) << 16;
                                    } else if (i12 == 1342177280) {
                                        i5 = (byteBuffer.get() & 255) << 24;
                                        i6 = (byteBuffer.get() & 255) << 16;
                                        i7 = (byteBuffer.get() & 255) << 8;
                                    } else {
                                        if (i12 != 1610612736) {
                                            ea20.q();
                                            return;
                                        }
                                        i8 = (byteBuffer.get() & 255) << 24;
                                        i9 = (byteBuffer.get() & 255) << 16;
                                        i10 = (byteBuffer.get() & 255) << 8;
                                        i11 = byteBuffer.get() & 255;
                                    }
                                    i3 = i8 | i9 | i10 | i11;
                                } else {
                                    i5 = (byteBuffer.get() & 255) << 8;
                                    i6 = (byteBuffer.get() & 255) << 16;
                                    i7 = (byteBuffer.get() & 255) << 24;
                                }
                                i3 = i5 | i6 | i7;
                            } else {
                                float fMax = Math.max(-1.0f, Math.min(byteBuffer.getFloat(), 1.0f));
                                i3 = (int) (fMax < 0.0f ? (-fMax) * (-2.1474836E9f) : fMax * 2.1474836E9f);
                            }
                            i4 = (int) ((((long) i3) * ((long) i14)) / j);
                            if (i12 != 2) {
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i12 != 3) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i12 != 4) {
                                if (i12 != 21) {
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i12 != 22) {
                                    byteBufferOrder.put((byte) i4);
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                } else if (i12 != 268435456) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                } else if (i12 != 1342177280) {
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                } else {
                                    if (i12 == 1610612736) {
                                        ea20.q();
                                        return;
                                    }
                                    byteBufferOrder.put((byte) (i4 >> 24));
                                    byteBufferOrder.put((byte) (i4 >> 16));
                                    byteBufferOrder.put((byte) (i4 >> 8));
                                    byteBufferOrder.put((byte) i4);
                                }
                            } else if (i4 < 0) {
                                byteBufferOrder.putFloat((-i4) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i4 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == iPosition + i13) {
                                i14++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i = (byteBuffer.get() & 255) << 16;
                            i2 = (byteBuffer.get() & 255) << 24;
                        }
                        i3 = i | i2;
                        i4 = (int) ((((long) i3) * ((long) i14)) / j);
                        if (i12 != 2) {
                            byteBufferOrder.put((byte) (i4 >> 16));
                            byteBufferOrder.put((byte) (i4 >> 24));
                        } else if (i12 != 3) {
                            byteBufferOrder.put((byte) (i4 >> 24));
                        } else if (i12 != 4) {
                            if (i12 != 21) {
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i12 != 22) {
                                byteBufferOrder.put((byte) i4);
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 24));
                            } else if (i12 != 268435456) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                            } else if (i12 != 1342177280) {
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                            } else {
                                if (i12 == 1610612736) {
                                    ea20.q();
                                    return;
                                }
                                byteBufferOrder.put((byte) (i4 >> 24));
                                byteBufferOrder.put((byte) (i4 >> 16));
                                byteBufferOrder.put((byte) (i4 >> 8));
                                byteBufferOrder.put((byte) i4);
                            }
                        } else if (i4 < 0) {
                            byteBufferOrder.putFloat((-i4) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i4 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == iPosition + i13) {
                            i14++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                    byteBuffer2 = byteBufferOrder;
                } else {
                    byteBuffer2 = byteBuffer;
                }
            } else {
                byteBuffer2 = byteBuffer;
            }
            this.J = byteBuffer2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0043 A[RETURN] */
    public final boolean j() throws zzpe {
        ByteBuffer byteBuffer;
        if (!this.o.c()) {
            e();
            if (this.J == null) {
                return true;
            }
            return false;
        }
        vs40 vs40Var = this.o;
        if (vs40Var.c() && !vs40Var.d) {
            vs40Var.d = true;
            ((ku40) vs40Var.b.get(0)).k();
        }
        h();
        if (!this.o.b() || ((byteBuffer = this.J) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    public final boolean k() {
        return this.p != null;
    }

    public final int l(r670 r670Var) {
        f();
        String str = r670Var.m;
        int i = r670Var.E;
        if (!"audio/raw".equals(str)) {
            return this.q.a(this.t, r670Var) != null ? 2 : 0;
        }
        if (vi50.c(i)) {
            return i != 2 ? 1 : 2;
        }
        n830.i(i, "Invalid PCM encoding: ", "DefaultAudioSink");
        return 0;
    }

    public final void o(r670 r670Var, int[] iArr) throws zzpa {
        int iIntValue;
        vs40 vs40Var;
        int iIntValue2;
        int i;
        int iO;
        int i2;
        int i3;
        int iMax;
        int i4;
        int iB;
        f();
        String str = r670Var.m;
        int i5 = r670Var.D;
        int i6 = r670Var.C;
        int i7 = r670Var.E;
        if ("audio/raw".equals(str)) {
            i150.d(vi50.c(i7));
            int iO2 = vi50.o(i7) * i6;
            l160 l160Var = new l160(4);
            l160Var.c(this.d);
            ku40[] ku40VarArr = (ku40[]) this.X.b;
            ro40.c(2, ku40VarArr);
            l160Var.e(2);
            System.arraycopy(ku40VarArr, 0, l160Var.a, l160Var.b, 2);
            l160Var.b += 2;
            vs40 vs40Var2 = new vs40(l160Var.f());
            if (vs40Var2.equals(this.o)) {
                vs40Var2 = this.o;
            }
            int i8 = r670Var.F;
            int i9 = r670Var.G;
            t070 t070Var = this.c;
            t070Var.i = i8;
            t070Var.j = i9;
            this.b.i = iArr;
            jt40 jt40Var = new jt40(i5, i6, i7);
            try {
                o160 o160Var = vs40Var2.a;
                if (jt40Var.equals(jt40.e)) {
                    throw new zzcf(jt40Var);
                }
                for (int i10 = 0; i10 < o160Var.size(); i10++) {
                    ku40 ku40Var = (ku40) o160Var.get(i10);
                    jt40 jt40VarB = ku40Var.b(jt40Var);
                    if (ku40Var.f()) {
                        i150.f(!jt40VarB.equals(jt40.e));
                        jt40Var = jt40VarB;
                    }
                }
                int i11 = jt40Var.c;
                int i12 = jt40Var.a;
                int i13 = jt40Var.b;
                int iN = vi50.n(i13);
                iO = vi50.o(i11) * i13;
                iIntValue = i11;
                i3 = iO2;
                iIntValue2 = iN;
                vs40Var = vs40Var2;
                i2 = i12;
                i = 0;
            } catch (zzcf e) {
                throw new zzpa(e, r670Var);
            }
        } else {
            m160 m160Var = o160.c;
            vs40 vs40Var3 = new vs40(g260.f);
            fy60 fy60Var = fy60.d;
            Pair pairA = this.q.a(this.t, r670Var);
            if (pairA == null) {
                throw new zzpa("Unable to configure passthrough for: ".concat(String.valueOf(r670Var)), r670Var);
            }
            iIntValue = ((Integer) pairA.first).intValue();
            vs40Var = vs40Var3;
            iIntValue2 = ((Integer) pairA.second).intValue();
            i = 2;
            iO = -1;
            i2 = i5;
            i3 = -1;
        }
        if (iIntValue == 0) {
            throw new zzpa(coi.g("Invalid output encoding (mode=", i, ") for: ", String.valueOf(r670Var)), r670Var);
        }
        if (iIntValue2 == 0) {
            throw new zzpa(coi.g("Invalid output channel config (mode=", i, ") for: ", String.valueOf(r670Var)), r670Var);
        }
        int i14 = r670Var.i;
        if ("audio/vnd.dts.hd;profile=lbr".equals(r670Var.m) && i14 == -1) {
            i14 = 768000;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i2, iIntValue2, iIntValue);
        i150.f(minBufferSize != -2);
        int i15 = iO != -1 ? iO : 1;
        if (i == 0) {
            long j = i2;
            long j2 = i15;
            int iB2 = dz40.b(((250000 * j) * j2) / 1000000);
            int iB3 = dz40.b(((750000 * j) * j2) / 1000000);
            int i16 = vi50.a;
            iMax = Math.max(iB2, Math.min(minBufferSize * 4, iB3));
        } else if (i != 1) {
            if (iIntValue == 5) {
                i4 = 500000;
            } else if (iIntValue == 8) {
                i4 = 1000000;
                iIntValue = 8;
            } else {
                i4 = 250000;
            }
            if (i14 != -1) {
                RoundingMode roundingMode = RoundingMode.CEILING;
                iB = zs40.c(i14, 8);
            } else {
                iB = ro40.b(iIntValue);
            }
            iMax = dz40.b((((long) i4) * ((long) iB)) / 1000000);
        } else {
            iMax = dz40.b((((long) ro40.b(iIntValue)) * 50000000) / 1000000);
        }
        int i17 = iMax;
        int i18 = iIntValue;
        int iMax2 = (((Math.max(minBufferSize, i17) + i15) - 1) / i15) * i15;
        this.S = false;
        vz60 vz60Var = new vz60(r670Var, i3, i, iO, i2, iIntValue2, i18, iMax2, vs40Var);
        if (k()) {
            this.m = vz60Var;
        } else {
            this.n = vz60Var;
        }
    }

    public final void p() {
        xq50 xq50Var;
        if (k()) {
            this.y = 0L;
            this.z = 0L;
            this.A = 0L;
            this.B = 0L;
            this.C = 0;
            this.v = new yz60(this.w, 0L, 0L);
            this.F = 0L;
            this.u = null;
            this.g.clear();
            this.H = null;
            this.I = 0;
            this.J = null;
            this.L = false;
            this.K = false;
            this.M = false;
            this.c.o = 0L;
            vs40 vs40Var = this.n.i;
            this.o = vs40Var;
            vs40Var.a();
            AudioTrack audioTrack = this.f.c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.p.pause();
            }
            if (m(this.p)) {
                fe2 fe2Var = this.h;
                fe2Var.getClass();
                fe2Var.c(this.p);
            }
            vzi vziVarA = this.n.a();
            vz60 vz60Var = this.m;
            if (vz60Var != null) {
                this.n = vz60Var;
                this.m = null;
            }
            lz60 lz60Var = this.f;
            lz60Var.j = 0L;
            lz60Var.u = 0;
            lz60Var.t = 0;
            lz60Var.k = 0L;
            lz60Var.A = 0L;
            lz60Var.D = 0L;
            lz60Var.i = false;
            lz60Var.c = null;
            lz60Var.e = null;
            if (vi50.a >= 24 && (xq50Var = this.s) != null) {
                zz60 zz60Var = (zz60) xq50Var.e;
                zz60Var.getClass();
                ((AudioTrack) xq50Var.c).removeOnRoutingChangedListener(zz60Var);
                xq50Var.e = null;
                this.s = null;
            }
            AudioTrack audioTrack2 = this.p;
            ym60 ym60Var = this.l;
            Handler handler = new Handler(Looper.myLooper());
            synchronized (Z) {
                try {
                    ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = a0;
                    if (scheduledExecutorServiceNewSingleThreadScheduledExecutor == null) {
                        scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ud((byte) 4));
                        a0 = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
                    }
                    b0++;
                    scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new hb4(audioTrack2, ym60Var, handler, false, vziVarA, (byte) 18), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.p = null;
        }
        yy3 yy3Var = this.j;
        yy3Var.d = null;
        yy3Var.b = -9223372036854775807L;
        yy3Var.c = -9223372036854775807L;
        yy3 yy3Var2 = this.i;
        yy3Var2.d = null;
        yy3Var2.b = -9223372036854775807L;
        yy3Var2.c = -9223372036854775807L;
        this.U = 0L;
        this.V = 0L;
        Handler handler2 = this.W;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    public final void q() {
        this.N = true;
        if (k()) {
            lz60 lz60Var = this.f;
            if (lz60Var.v != -9223372036854775807L) {
                lz60Var.E.getClass();
                lz60Var.v = vi50.t(SystemClock.elapsedRealtime());
            }
            iz60 iz60Var = lz60Var.e;
            iz60Var.getClass();
            iz60Var.a(0);
            this.p.play();
        }
    }

    public final void r() {
        p();
        g260 g260Var = this.d;
        int i = g260Var.e;
        for (int i2 = 0; i2 < i; i2++) {
            ((ku40) g260Var.get(i2)).d();
        }
        g260 g260Var2 = this.e;
        int i3 = g260Var2.e;
        for (int i4 = 0; i4 < i3; i4++) {
            ((ku40) g260Var2.get(i4)).d();
        }
        vs40 vs40Var = this.o;
        if (vs40Var != null) {
            o160 o160Var = vs40Var.a;
            for (int i5 = 0; i5 < o160Var.size(); i5++) {
                ku40 ku40Var = (ku40) o160Var.get(i5);
                ku40Var.i();
                ku40Var.d();
            }
            vs40Var.c = new ByteBuffer[0];
            jt40 jt40Var = jt40.e;
            vs40Var.d = false;
        }
        this.N = false;
        this.S = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x019d A[Catch: zzpb -> 0x00fe, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01ad A[Catch: zzpb -> 0x00fe, TRY_LEAVE, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x027c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0357  */
    /* JADX WARN: Code duplicated, block: B:192:0x0361  */
    /* JADX WARN: Code duplicated, block: B:195:0x0374  */
    /* JADX WARN: Code duplicated, block: B:197:0x0386  */
    /* JADX WARN: Code duplicated, block: B:198:0x0388  */
    /* JADX WARN: Code duplicated, block: B:200:0x039e  */
    /* JADX WARN: Code duplicated, block: B:288:0x0590 A[Catch: zzpb -> 0x00fe, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:? A[Catch: zzpb -> 0x00fe, SYNTHETIC, TRY_LEAVE, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:319:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5 A[Catch: zzpb -> 0x00aa, TryCatch #2 {zzpb -> 0x00aa, blocks: (B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:301:0x00a1, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad A[Catch: zzpb -> 0x00aa, TRY_LEAVE, TryCatch #2 {zzpb -> 0x00aa, blocks: (B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:301:0x00a1, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00f0 A[Catch: zzpb -> 0x00fe, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f6 A[Catch: zzpb -> 0x00fe, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0120 A[Catch: zzpb -> 0x00fe, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0137 A[Catch: zzpb -> 0x00fe, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x014d  */
    /* JADX WARN: Code duplicated, block: B:84:0x014f  */
    /* JADX WARN: Code duplicated, block: B:87:0x015f A[Catch: zzpb -> 0x00fe, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x016f A[Catch: zzpb -> 0x00fe, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x017c A[Catch: zzpb -> 0x00fe, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0189 A[Catch: zzpb -> 0x00fe, TryCatch #3 {zzpb -> 0x00fe, blocks: (B:35:0x0076, B:66:0x00e8, B:68:0x00f0, B:70:0x00f6, B:73:0x0101, B:74:0x011a, B:76:0x0120, B:78:0x0124, B:80:0x0137, B:81:0x013a, B:85:0x0150, B:87:0x015f, B:88:0x0166, B:90:0x016f, B:92:0x017c, B:95:0x0189, B:97:0x018d, B:98:0x0196, B:100:0x019d, B:102:0x01ad, B:60:0x00ae, B:62:0x00b7, B:285:0x0586, B:286:0x0589, B:288:0x0590, B:289:0x0592, B:38:0x007f, B:39:0x0081, B:47:0x008f, B:292:0x0595, B:40:0x0082, B:44:0x0089, B:64:0x00e1, B:54:0x00a1, B:56:0x00a5, B:59:0x00ad), top: B:302:0x0076, inners: #0, #1, #2 }] */
    public final boolean s(long j, int i, ByteBuffer byteBuffer) throws Throwable {
        boolean z;
        Throwable th;
        boolean z2;
        AudioTrack audioTrackC;
        int i2;
        vz60 vz60Var;
        boolean z3;
        vo30 vo30Var;
        ym60 ym60Var;
        Throwable th2;
        vzi vziVarA;
        ir30 ir30Var;
        Handler handler;
        vl40 vl40Var;
        vl40 vl40Var2;
        ix60 ix60Var;
        AudioTrack audioTrack;
        LogSessionId logSessionId;
        fe2 fe2Var;
        vz60 vz60Var2;
        long j2;
        int i3;
        int iN;
        int i4;
        int i5;
        byte b;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        lz60 lz60Var = this.f;
        yy3 yy3Var = this.i;
        ByteBuffer byteBuffer2 = this.H;
        i150.d(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.m != null) {
            if (!j()) {
                return false;
            }
            vz60 vz60Var3 = this.m;
            vz60 vz60Var4 = this.n;
            if (vz60Var4.c == vz60Var3.c && vz60Var4.g == vz60Var3.g && vz60Var4.e == vz60Var3.e && vz60Var4.f == vz60Var3.f && vz60Var4.d == vz60Var3.d) {
                this.n = vz60Var3;
                this.m = null;
                AudioTrack audioTrack2 = this.p;
                if (audioTrack2 != null && m(audioTrack2)) {
                    this.n.getClass();
                }
            } else {
                g();
                if (t()) {
                    return false;
                }
                p();
            }
            d(j);
        }
        if (k()) {
            th2 = null;
        } else {
            try {
                if (((Exception) yy3Var.d) == null) {
                    th = null;
                } else {
                    synchronized (Z) {
                        z = b0 > 0;
                    }
                    if (z) {
                        th = null;
                    } else {
                        th = null;
                        if (SystemClock.elapsedRealtime() < yy3Var.c) {
                        }
                        if (z2) {
                            return false;
                        }
                        try {
                            vz60Var2 = this.n;
                            if (vz60Var2 == null) {
                                throw th;
                            }
                            audioTrackC = c(vz60Var2);
                            this.p = audioTrackC;
                            if (m(audioTrackC)) {
                                AudioTrack audioTrack3 = this.p;
                                fe2Var = this.h;
                                if (fe2Var == null) {
                                    fe2Var = new fe2(this);
                                    this.h = fe2Var;
                                }
                                Handler handler2 = (Handler) fe2Var.a;
                                Objects.requireNonNull(handler2);
                                audioTrack3.registerStreamEventCallback(new c71(handler2, (byte) 6), (ee2) fe2Var.b);
                                this.n.getClass();
                            }
                            i2 = vi50.a;
                            if (i2 >= 31 && (ix60Var = this.k) != null) {
                                audioTrack = this.p;
                                fx60 fx60Var = ix60Var.a;
                                fx60Var.getClass();
                                logSessionId = fx60Var.a;
                                if (!logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                                    audioTrack.setLogSessionId(logSessionId);
                                }
                            }
                            this.O = this.p.getAudioSessionId();
                            lz60 lz60Var2 = this.f;
                            AudioTrack audioTrack4 = this.p;
                            vz60Var = this.n;
                            if (vz60Var.c == 2) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            lz60Var2.b(audioTrack4, z3, vz60Var.g, vz60Var.d, vz60Var.h);
                            if (k()) {
                                this.p.setVolume(this.G);
                            }
                            this.P.getClass();
                            vo30Var = this.Q;
                            if (vo30Var != null) {
                                this.p.setPreferredDevice((AudioDeviceInfo) vo30Var.c);
                                vl40Var2 = this.r;
                                if (vl40Var2 != null) {
                                    vl40Var2.l((AudioDeviceInfo) this.Q.c);
                                }
                            }
                            if (i2 >= 24 && (vl40Var = this.r) != null) {
                                this.s = new xq50(this.p, vl40Var);
                            }
                            this.E = true;
                            ym60Var = this.l;
                            if (ym60Var != null) {
                                vziVarA = this.n.a();
                                ir30Var = ((q070) ym60Var.c).V1;
                                handler = ir30Var.a;
                                if (handler != null) {
                                    handler.post(new hy60(ir30Var, vziVarA, (byte) 3));
                                }
                            }
                            th2 = th;
                        } catch (zzpb e) {
                            vz60 vz60Var5 = this.n;
                            if (vz60Var5.h > 1000000) {
                                vz60 vz60Var6 = new vz60(vz60Var5.a, vz60Var5.b, vz60Var5.c, vz60Var5.d, vz60Var5.e, vz60Var5.f, vz60Var5.g, 1000000, vz60Var5.i);
                                try {
                                    AudioTrack audioTrackC2 = c(vz60Var6);
                                    this.n = vz60Var6;
                                    audioTrackC = audioTrackC2;
                                } catch (zzpb e2) {
                                    e.addSuppressed(e2);
                                    if (this.n.c == 1) {
                                        throw e;
                                    }
                                    this.S = true;
                                    throw e;
                                }
                            }
                            if (this.n.c == 1) {
                                throw e;
                            }
                            this.S = true;
                            throw e;
                        }
                    }
                    z2 = true;
                    if (z2) {
                        return false;
                    }
                    vz60Var2 = this.n;
                    if (vz60Var2 == null) {
                        throw th;
                    }
                    audioTrackC = c(vz60Var2);
                    this.p = audioTrackC;
                    if (m(audioTrackC)) {
                        AudioTrack audioTrack5 = this.p;
                        fe2Var = this.h;
                        if (fe2Var == null) {
                            fe2Var = new fe2(this);
                            this.h = fe2Var;
                        }
                        Handler handler3 = (Handler) fe2Var.a;
                        Objects.requireNonNull(handler3);
                        audioTrack5.registerStreamEventCallback(new c71(handler3, (byte) 6), (ee2) fe2Var.b);
                        this.n.getClass();
                    }
                    i2 = vi50.a;
                    if (i2 >= 31) {
                        audioTrack = this.p;
                        fx60 fx60Var2 = ix60Var.a;
                        fx60Var2.getClass();
                        logSessionId = fx60Var2.a;
                        if (!logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                            audioTrack.setLogSessionId(logSessionId);
                        }
                    }
                    this.O = this.p.getAudioSessionId();
                    lz60 lz60Var3 = this.f;
                    AudioTrack audioTrack6 = this.p;
                    vz60Var = this.n;
                    if (vz60Var.c == 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    lz60Var3.b(audioTrack6, z3, vz60Var.g, vz60Var.d, vz60Var.h);
                    if (k()) {
                        this.p.setVolume(this.G);
                    }
                    this.P.getClass();
                    vo30Var = this.Q;
                    if (vo30Var != null) {
                        this.p.setPreferredDevice((AudioDeviceInfo) vo30Var.c);
                        vl40Var2 = this.r;
                        if (vl40Var2 != null) {
                            vl40Var2.l((AudioDeviceInfo) this.Q.c);
                        }
                    }
                    if (i2 >= 24) {
                        this.s = new xq50(this.p, vl40Var);
                    }
                    this.E = true;
                    ym60Var = this.l;
                    if (ym60Var != null) {
                        vziVarA = this.n.a();
                        ir30Var = ((q070) ym60Var.c).V1;
                        handler = ir30Var.a;
                        if (handler != null) {
                            handler.post(new hy60(ir30Var, vziVarA, (byte) 3));
                        }
                    }
                    th2 = th;
                }
                z2 = false;
                if (z2) {
                    return false;
                }
                vz60Var2 = this.n;
                if (vz60Var2 == null) {
                    throw th;
                }
                audioTrackC = c(vz60Var2);
                this.p = audioTrackC;
                if (m(audioTrackC)) {
                    AudioTrack audioTrack7 = this.p;
                    fe2Var = this.h;
                    if (fe2Var == null) {
                        fe2Var = new fe2(this);
                        this.h = fe2Var;
                    }
                    Handler handler4 = (Handler) fe2Var.a;
                    Objects.requireNonNull(handler4);
                    audioTrack7.registerStreamEventCallback(new c71(handler4, (byte) 6), (ee2) fe2Var.b);
                    this.n.getClass();
                }
                i2 = vi50.a;
                if (i2 >= 31) {
                    audioTrack = this.p;
                    fx60 fx60Var3 = ix60Var.a;
                    fx60Var3.getClass();
                    logSessionId = fx60Var3.a;
                    if (!logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                        audioTrack.setLogSessionId(logSessionId);
                    }
                }
                this.O = this.p.getAudioSessionId();
                lz60 lz60Var4 = this.f;
                AudioTrack audioTrack8 = this.p;
                vz60Var = this.n;
                if (vz60Var.c == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                lz60Var4.b(audioTrack8, z3, vz60Var.g, vz60Var.d, vz60Var.h);
                if (k()) {
                    this.p.setVolume(this.G);
                }
                this.P.getClass();
                vo30Var = this.Q;
                if (vo30Var != null) {
                    this.p.setPreferredDevice((AudioDeviceInfo) vo30Var.c);
                    vl40Var2 = this.r;
                    if (vl40Var2 != null) {
                        vl40Var2.l((AudioDeviceInfo) this.Q.c);
                    }
                }
                if (i2 >= 24) {
                    this.s = new xq50(this.p, vl40Var);
                }
                this.E = true;
                ym60Var = this.l;
                if (ym60Var != null) {
                    vziVarA = this.n.a();
                    ir30Var = ((q070) ym60Var.c).V1;
                    handler = ir30Var.a;
                    if (handler != null) {
                        handler.post(new hy60(ir30Var, vziVarA, (byte) 3));
                    }
                }
                th2 = th;
            } catch (zzpb e3) {
                if (e3.c) {
                    throw e3;
                }
                yy3Var.k(e3);
                return false;
            }
        }
        yy3Var.d = th2;
        yy3Var.b = -9223372036854775807L;
        yy3Var.c = -9223372036854775807L;
        if (this.E) {
            this.F = Math.max(0L, j);
            this.D = false;
            this.E = false;
            d(j);
            if (this.N) {
                q();
            }
        }
        long jB = b();
        AudioTrack audioTrack9 = lz60Var.c;
        audioTrack9.getClass();
        int playState = audioTrack9.getPlayState();
        boolean z4 = lz60Var.n;
        boolean zC = lz60Var.c(jB);
        lz60Var.n = zC;
        if (z4 && !zC && playState != 1) {
            w030 w030Var = lz60Var.a;
            int i11 = lz60Var.d;
            long jW = vi50.w(lz60Var.g);
            o070 o070Var = (o070) w030Var.c;
            if (o070Var.l != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - o070Var.R;
                ir30 ir30Var2 = ((q070) o070Var.l.c).V1;
                Handler handler5 = ir30Var2.a;
                if (handler5 != null) {
                    handler5.post(new hy60(ir30Var2, i11, jW, jElapsedRealtime));
                }
            }
        }
        if (this.H == null) {
            i150.d(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            vz60 vz60Var7 = this.n;
            if (vz60Var7.c == 0 || this.C != 0) {
                j2 = -9223372036854775807L;
            } else {
                int i12 = vz60Var7.g;
                if (i12 != 20) {
                    j2 = -9223372036854775807L;
                    byte b2 = 4;
                    if (i12 != 30) {
                        switch (i12) {
                            case 5:
                            case 6:
                                if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                    if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) == 3) {
                                        i9 = 3;
                                    } else {
                                        i9 = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
                                    }
                                    iN = kf60.o[i9] * 256;
                                } else {
                                    iN = 1536;
                                }
                                break;
                            case 7:
                            case 8:
                                if (byteBuffer.getInt(0) == -233094848 && byteBuffer.getInt(0) != -398277519) {
                                    if (byteBuffer.getInt(0) == 622876772) {
                                        iN = 4096;
                                    } else {
                                        int iPosition = byteBuffer.position();
                                        byte b3 = byteBuffer.get(iPosition);
                                        if (b3 != -2) {
                                            if (b3 != -1) {
                                                if (b3 != 31) {
                                                    i5 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                                    i6 = byteBuffer.get(iPosition + 5) & 252;
                                                } else {
                                                    i5 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                                    b = byteBuffer.get(iPosition + 6);
                                                }
                                                i4 = (i6 >> 2) | i5;
                                            } else {
                                                i5 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                                b = byteBuffer.get(iPosition + 7);
                                            }
                                            i6 = b & 60;
                                            i4 = (i6 >> 2) | i5;
                                        } else {
                                            i4 = ((byteBuffer.get(iPosition + 5) & 1) << 6) | ((byteBuffer.get(iPosition + 4) & 252) >> 2);
                                        }
                                        iN = (i4 + 1) * 32;
                                    }
                                }
                                break;
                            case 9:
                                int iPosition2 = byteBuffer.position();
                                int i13 = vi50.a;
                                int iReverseBytes = byteBuffer.getInt(iPosition2);
                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                    iReverseBytes = Integer.reverseBytes(iReverseBytes);
                                }
                                if ((iReverseBytes & (-2097152)) != -2097152 || (i7 = (iReverseBytes >>> 19) & 3) == 1 || (i8 = (iReverseBytes >>> 17) & 3) == 0) {
                                    iN = -1;
                                } else {
                                    int i14 = iReverseBytes >>> 12;
                                    int i15 = (iReverseBytes >>> 10) & 3;
                                    int i16 = i14 & 15;
                                    if (i16 == 0 || i16 == 15 || i15 == 3) {
                                        iN = -1;
                                    } else {
                                        iN = 1152;
                                        if (i8 != 1) {
                                            if (i8 != 2) {
                                                iN = 384;
                                            }
                                        } else if (i7 != 3) {
                                            iN = 576;
                                        }
                                    }
                                }
                                if (iN == -1) {
                                    qfu.e();
                                    return false;
                                }
                                break;
                            case 10:
                                iN = 1024;
                                break;
                            case 11:
                            case 12:
                                iN = 2048;
                                break;
                            default:
                                int i17 = 16;
                                switch (i12) {
                                    case 14:
                                        int iPosition3 = byteBuffer.position();
                                        int iLimit = byteBuffer.limit() - 10;
                                        int i18 = iPosition3;
                                        while (true) {
                                            if (i18 <= iLimit) {
                                                int i19 = vi50.a;
                                                int iReverseBytes2 = byteBuffer.getInt(i18 + 4);
                                                byte b4 = b2;
                                                int i20 = i17;
                                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                    iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                                }
                                                if ((iReverseBytes2 & (-2)) == -126718022) {
                                                    i10 = i18 - iPosition3;
                                                } else {
                                                    i18++;
                                                    b2 = b4;
                                                    i17 = i20;
                                                }
                                            } else {
                                                i10 = -1;
                                            }
                                        }
                                        if (i10 == -1) {
                                            iN = 0;
                                        } else {
                                            iN = (40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                                        }
                                        break;
                                    case 15:
                                        iN = 512;
                                        break;
                                    case 16:
                                        iN = 1024;
                                        break;
                                    case 17:
                                        byte[] bArr = new byte[16];
                                        int iPosition4 = byteBuffer.position();
                                        byteBuffer.get(bArr);
                                        byteBuffer.position(iPosition4);
                                        iN = nh60.B(new xb4(bArr, i17, b2)).c;
                                        break;
                                    case 18:
                                        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                            if (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) == 3) {
                                                i9 = 3;
                                            } else {
                                                i9 = (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4;
                                            }
                                            iN = kf60.o[i9] * 256;
                                        } else {
                                            iN = 1536;
                                        }
                                        break;
                                    default:
                                        k530.f(fbu.f(i12, "Unexpected audio encoding: "));
                                        return false;
                                }
                                break;
                        }
                    } else {
                        iN = byteBuffer.getInt(0) == -233094848 ? 1024 : 1024;
                    }
                } else {
                    j2 = -9223372036854775807L;
                    if ((byteBuffer.get(5) & 2) == 0) {
                        i3 = 0;
                    } else {
                        byte b5 = byteBuffer.get(26);
                        int i21 = 28;
                        int i22 = 28;
                        for (int i23 = 0; i23 < b5; i23++) {
                            i22 += byteBuffer.get(i23 + 27);
                        }
                        byte b6 = byteBuffer.get(i22 + 26);
                        for (int i24 = 0; i24 < b6; i24++) {
                            i21 += byteBuffer.get(i22 + 27 + i24);
                        }
                        i3 = i22 + i21;
                    }
                    int i25 = byteBuffer.get(i3 + 26) + 27 + i3;
                    iN = (int) ((a3j.N(byteBuffer.get(i25), byteBuffer.limit() - i25 > 1 ? byteBuffer.get(i25 + 1) : (byte) 0) * 48000) / 1000000);
                }
                this.C = iN;
                if (iN == 0) {
                    return true;
                }
            }
            if (this.u != null) {
                if (!j()) {
                    return false;
                }
                d(j);
                this.u = null;
            }
            long jU = vi50.u(this.n.a.D, a() - this.c.o) + this.F;
            if (!this.D && Math.abs(jU - j) > 200000) {
                ym60 ym60Var2 = this.l;
                if (ym60Var2 != null) {
                    StringBuilder sbP = fbu.p(jU, "Unexpected audio track timestamp discontinuity: expected ", ", got ");
                    sbP.append(j);
                    ym60Var2.b(new zzpd(sbP.toString()));
                }
                this.D = true;
            }
            if (this.D) {
                if (!j()) {
                    return false;
                }
                long j3 = j - jU;
                this.F += j3;
                this.D = false;
                d(j);
                ym60 ym60Var3 = this.l;
                if (ym60Var3 != null && j3 != 0) {
                    ((q070) ym60Var3.c).e2 = true;
                }
            }
            if (this.n.c == 0) {
                this.y += (long) byteBuffer.remaining();
            } else {
                this.z = (((long) this.C) * ((long) i)) + this.z;
            }
            this.H = byteBuffer;
            this.I = i;
        } else {
            j2 = -9223372036854775807L;
        }
        h();
        if (!this.H.hasRemaining()) {
            this.H = null;
            this.I = 0;
            return true;
        }
        long jB2 = b();
        if (lz60Var.w == j2 || jB2 <= 0) {
            return false;
        }
        lz60Var.E.getClass();
        if (SystemClock.elapsedRealtime() - lz60Var.w < 200) {
            return false;
        }
        uwm.T("DefaultAudioSink", "Resetting stalled audio track");
        p();
        return true;
    }

    public final boolean t() {
        if (k()) {
            return !(vi50.a >= 29 && this.p.isOffloadedPlayback() && this.M) && this.f.c(b());
        }
        return false;
    }
}
