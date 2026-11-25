package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.common.a;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink$ConfigurationException;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;
import androidx.media3.exoplayer.audio.AudioSink$WriteException;
import ch.qos.logback.core.util.FileSize;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ipk extends npk implements epk {
    public final Context f2;
    public final vd2 g2;
    public final ll8 h2;
    public final nmj i2;
    public final AtomicBoolean j2;
    public int k2;
    public boolean l2;
    public a m2;
    public a n2;
    public long o2;
    public boolean p2;
    public boolean q2;
    public boolean r2;
    public boolean s2;
    public int t2;
    public boolean u2;
    public long v2;
    public long w2;
    public boolean x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ipk(Context context, fpk fpkVar, Handler handler, g2b g2bVar, ll8 ll8Var) {
        super(context.getApplicationContext(), 1, fpkVar);
        nmj nmjVar = Build.VERSION.SDK_INT >= 35 ? new nmj((byte) 0) : null;
        this.f2 = context.getApplicationContext();
        this.h2 = ll8Var;
        this.i2 = nmjVar;
        this.t2 = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        this.g2 = new vd2(handler, g2bVar, (byte) 0);
        this.j2 = new AtomicBoolean();
        this.v2 = -9223372036854775807L;
        this.w2 = -9223372036854775807L;
        this.x2 = false;
    }

    public static cqs H0(a aVar, boolean z, ll8 ll8Var) {
        if (aVar.p == null) {
            ofg ofgVar = sfg.c;
            return cqs.f;
        }
        if (ll8Var.h(aVar) != 0) {
            List listE = rpk.e("audio/raw", false, false);
            kpk kpkVar = listE.isEmpty() ? null : (kpk) listE.get(0);
            if (kpkVar != null) {
                return sfg.z(kpkVar);
            }
        }
        return rpk.g(aVar, z, false);
    }

    @Override // defpackage.npk
    public final boolean B0(a aVar) {
        x1t x1tVar = this.e;
        x1tVar.getClass();
        if (x1tVar.a != 0) {
            int iG0 = G0(aVar);
            if ((iG0 & 512) != 0) {
                x1t x1tVar2 = this.e;
                x1tVar2.getClass();
                if (x1tVar2.a == 2 || (iG0 & 1024) != 0 || (aVar.N == 0 && aVar.O == 0)) {
                    return true;
                }
            }
        }
        return this.h2.h(aVar) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    @Override // defpackage.npk
    public final int C0(a aVar) {
        int iG0;
        boolean z;
        boolean z2 = true;
        int iB = f63.b(1, 0, 0, 0);
        if (!b4l.i(aVar.p)) {
            return f63.b(0, 0, 0, 0);
        }
        int i = aVar.T;
        boolean z3 = i != 0;
        boolean z4 = i == 0 || i == 2;
        int i2 = 8;
        ll8 ll8Var = this.h2;
        if (z4) {
            if (z3) {
                List listE = rpk.e("audio/raw", false, false);
                if ((listE.isEmpty() ? null : (kpk) listE.get(0)) == null) {
                    iG0 = 0;
                }
            }
            iG0 = G0(aVar);
            if (ll8Var.h(aVar) != 0) {
                return f63.b(4, 8, 32, iG0);
            }
        } else {
            iG0 = 0;
        }
        if (!"audio/raw".equals(aVar.p) || ll8Var.h(aVar) != 0) {
            int i3 = aVar.J;
            int i4 = aVar.L;
            nud nudVar = new nud();
            nudVar.o = b4l.n("audio/raw");
            nudVar.I = i3;
            nudVar.K = i4;
            nudVar.L = 2;
            if (ll8Var.h(new a(nudVar)) != 0) {
                cqs cqsVarH0 = H0(aVar, false, ll8Var);
                if (!cqsVarH0.isEmpty()) {
                    if (!z4) {
                        return f63.b(2, 0, 0, 0);
                    }
                    kpk kpkVar = (kpk) cqsVarH0.get(0);
                    Context context = this.f2;
                    boolean zE = kpkVar.e(context, aVar);
                    if (!zE) {
                        int i5 = 1;
                        while (true) {
                            if (i5 >= cqsVarH0.e) {
                                z = true;
                                z2 = zE;
                                break;
                            }
                            kpk kpkVar2 = (kpk) cqsVarH0.get(i5);
                            if (kpkVar2.e(context, aVar)) {
                                z = false;
                                kpkVar = kpkVar2;
                                break;
                            }
                            i5++;
                        }
                    } else {
                        z = true;
                        z2 = zE;
                        break;
                    }
                    int i6 = z2 ? 4 : 3;
                    if (z2 && kpkVar.f(aVar)) {
                        i2 = 16;
                    }
                    return i6 | i2 | 32 | (kpkVar.g ? 64 : 0) | (z ? 128 : 0) | iG0;
                }
            }
        }
        return iB;
    }

    public final int G0(a aVar) {
        ed2 ed2VarA;
        ll8 ll8Var = this.h2;
        if (ll8Var.a0) {
            ed2VarA = ed2.d;
        } else {
            gd2 gd2VarB = ((ie2) ll8Var.r).b(ll8Var.g(aVar));
            dd2 dd2Var = new dd2();
            dd2Var.a = gd2VarB.a;
            dd2Var.b = gd2VarB.b;
            dd2Var.c = gd2VarB.c;
            ed2VarA = dd2Var.a();
        }
        if (!ed2VarA.a) {
            return 0;
        }
        int i = ed2VarA.b ? 1536 : 512;
        return ed2VarA.c ? i | 2048 : i;
    }

    public final void I0() {
        long j;
        long jMax;
        long j2;
        m();
        ll8 ll8Var = this.h2;
        pl40 pl40Var = ll8Var.b;
        if (!ll8Var.m() || ll8Var.H) {
            j = Long.MIN_VALUE;
            jMax = Long.MIN_VALUE;
        } else {
            long jMin = Math.min(ll8Var.t.a(), va20.V(((id2) ll8Var.p.e).b, ll8Var.j()));
            ArrayDeque arrayDeque = ll8Var.h;
            while (!arrayDeque.isEmpty() && jMin >= ((jl8) arrayDeque.getFirst()).c) {
                ll8Var.w = (jl8) arrayDeque.remove();
            }
            jl8 jl8Var = ll8Var.w;
            long jX = jMin - jl8Var.c;
            long jC = va20.C(jX, jl8Var.a.a);
            if (arrayDeque.isEmpty()) {
                esw eswVar = (esw) pl40Var.e;
                if (!eswVar.isActive()) {
                    j = Long.MIN_VALUE;
                } else if (eswVar.m >= FileSize.KB_COEFFICIENT) {
                    long j3 = eswVar.l;
                    dsw dswVar = eswVar.i;
                    dswVar.getClass();
                    long jQ = j3 - ((long) (dswVar.i.q() * (dswVar.j * dswVar.b)));
                    int i = eswVar.g.a;
                    int i2 = eswVar.f.a;
                    j = Long.MIN_VALUE;
                    long j4 = eswVar.m;
                    jX = i == i2 ? va20.X(jX, jQ, j4, RoundingMode.DOWN) : va20.X(jX, jQ * ((long) i), j4 * ((long) i2), RoundingMode.DOWN);
                } else {
                    j = Long.MIN_VALUE;
                    jX = (long) (((double) eswVar.b) * jX);
                }
                jl8 jl8Var2 = ll8Var.w;
                j2 = jl8Var2.b + jX;
                jl8Var2.d = jX - jC;
            } else {
                j = Long.MIN_VALUE;
                jl8 jl8Var3 = ll8Var.w;
                j2 = jl8Var3.b + jC + jl8Var3.d;
            }
            long j5 = ((nbw) pl40Var.d).l;
            jMax = va20.V(((id2) ll8Var.p.e).b, j5) + j2;
            long j6 = ll8Var.c0;
            if (j5 > j6) {
                long jV = va20.V(((id2) ll8Var.p.e).b, j5 - j6);
                ll8Var.c0 = j5;
                ll8Var.d0 += jV;
                Handler handler = ll8Var.e0;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    ll8Var.e0 = handler;
                }
                handler.removeCallbacksAndMessages(null);
                ll8Var.e0.postDelayed(new ig5((Object) ll8Var, (byte) 8), 100L);
            }
        }
        if (jMax != j) {
            if (!this.p2) {
                jMax = Math.max(this.o2, jMax);
            }
            this.o2 = jMax;
            this.p2 = false;
        }
    }

    @Override // defpackage.npk
    public final ci8 J(kpk kpkVar, a aVar, a aVar2, boolean z) {
        ci8 ci8VarB = kpkVar.b(aVar, aVar2);
        int i = ci8VarB.e;
        if (this.H == null && B0(aVar2)) {
            i |= 32768;
        }
        "OMX.google.raw.decoder".equals(kpkVar.a);
        if (aVar2.q > this.k2) {
            i |= 64;
        }
        int i2 = i;
        return new ci8(kpkVar.a, aVar, aVar2, i2 != 0 ? 0 : ci8VarB.d, i2);
    }

    @Override // defpackage.npk
    public final ArrayList T(a aVar, boolean z) {
        cqs cqsVarH0 = H0(aVar, z, this.h2);
        HashMap map = rpk.a;
        ArrayList arrayList = new ArrayList(cqsVarH0);
        Collections.sort(arrayList, new tz4(new qoi(this.f2, aVar, (byte) 10), (byte) 1));
        return arrayList;
    }

    @Override // defpackage.npk
    public final long U(long j, long j2, boolean z) {
        long jX;
        ll8 ll8Var = this.h2;
        boolean z2 = ll8Var.k() && this.v2 != -9223372036854775807L;
        if (this.u2) {
            if (!ll8Var.m()) {
                jX = -9223372036854775807L;
            } else if (ll8Var.p.f()) {
                jX = va20.V(((id2) ll8Var.p.e).b, ll8Var.t.a.getBufferSizeInFrames());
            } else {
                long bufferSizeInFrames = ll8Var.t.a.getBufferSizeInFrames();
                int iA = fos.A(((id2) ll8Var.p.e).a);
                ln1.F(iA != -2147483647);
                jX = va20.X(bufferSizeInFrames, 1000000L, iA, RoundingMode.DOWN);
            }
            if (this.s2 && z2 && jX != -9223372036854775807L) {
                float fMin = Math.min(jX, this.v2 - j);
                khq khqVar = ll8Var.x;
                return Math.max(10000L, (long) ((fMin / (khqVar != null ? khqVar.a : 1.0f)) / 2.0f));
            }
        } else if (z2 || this.P1) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // defpackage.npk
    public final sb60 W(kpk kpkVar, a aVar, MediaCrypto mediaCrypto, float f) {
        int iIntValue;
        Integer num;
        a[] aVarArr = this.k;
        aVarArr.getClass();
        String str = kpkVar.a;
        "OMX.google.raw.decoder".equals(str);
        int iMax = aVar.q;
        String str2 = aVar.p;
        int i = aVar.J;
        int i2 = 0;
        if (aVarArr.length != 1) {
            for (a aVar2 : aVarArr) {
                if (kpkVar.b(aVar, aVar2).d != 0) {
                    "OMX.google.raw.decoder".equals(str);
                    iMax = Math.max(iMax, aVar2.q);
                }
            }
        }
        this.k2 = iMax;
        HashSet hashSet = iqk.a;
        this.l2 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str3 = kpkVar.c;
        int i3 = this.k2;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        mediaFormat.setInteger("channel-count", i);
        int i4 = aVar.L;
        mediaFormat.setInteger("sample-rate", i4);
        e9j.M(mediaFormat, aVar.s);
        e9j.K(mediaFormat, "max-input-size", i3);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if ("audio/ac4".equals(str2)) {
            Pair pairB = gs4.b(aVar);
            if (pairB != null) {
                e9j.K(mediaFormat, "profile", ((Integer) pairB.first).intValue());
                e9j.K(mediaFormat, "level", ((Integer) pairB.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        nud nudVar = new nud();
        nudVar.o = b4l.n("audio/raw");
        nudVar.I = i;
        nudVar.K = i4;
        nudVar.L = 4;
        a aVar3 = new a(nudVar);
        ll8 ll8Var = this.h2;
        if (ll8Var.h(aVar3) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i5 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.t2));
        }
        a aVar4 = null;
        if (Objects.equals(str2, "audio/iamf")) {
            jd2 jd2Var = ll8Var.r;
            tc2 tc2Var = jd2Var instanceof ie2 ? ((ie2) jd2Var).g : null;
            int i6 = 12;
            if (tc2Var == null) {
                sm30.I("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                cgg cggVar = q7g.a;
                Iterator it = tc2Var.d.iterator();
                do {
                    if (!it.hasNext()) {
                        iIntValue = 0;
                        break;
                    }
                    num = (Integer) it.next();
                    iIntValue = num.intValue();
                } while (!q7g.a.contains(num));
                if (iIntValue != 0) {
                    i6 = iIntValue;
                } else {
                    for (Integer num2 : tc2Var.c) {
                        int iIntValue2 = num2.intValue();
                        if (q7g.a.contains(num2)) {
                            i2 = iIntValue2;
                            break;
                        }
                    }
                    if (i2 != 0) {
                        i6 = i2;
                    }
                }
                int iBitCount = Integer.bitCount(i6);
                mediaFormat.setInteger("channel-mask", i6);
                mediaFormat.setInteger("max-output-channel-count", iBitCount);
            }
        }
        H(mediaFormat);
        if ("audio/raw".equals(kpkVar.b) && !"audio/raw".equals(str2)) {
            aVar4 = aVar;
        }
        this.n2 = aVar4;
        return new sb60(kpkVar, mediaFormat, aVar, null, mediaCrypto, this.i2, (byte) 11);
    }

    @Override // defpackage.npk
    public final void X(ai8 ai8Var) {
        a aVar;
        il8 il8Var;
        if (Build.VERSION.SDK_INT < 29 || (aVar = ai8Var.d) == null || !Objects.equals(aVar.p, "audio/opus") || !this.C1) {
            return;
        }
        ByteBuffer byteBuffer = ai8Var.i;
        byteBuffer.getClass();
        a aVar2 = ai8Var.d;
        aVar2.getClass();
        int i = aVar2.N;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            ll8 ll8Var = this.h2;
            ge2 ge2Var = ll8Var.t;
            if (ge2Var == null || !ge2Var.c() || (il8Var = ll8Var.p) == null || !((id2) il8Var.e).k) {
                return;
            }
            ll8Var.t.d(i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    @Override // defpackage.npk, defpackage.f63, defpackage.viq
    public final void a(int i, Object obj) {
        nmj nmjVar;
        ll8 ll8Var = this.h2;
        if (i == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            if (ll8Var.K != fFloatValue) {
                ll8Var.K = fFloatValue;
                if (ll8Var.m()) {
                    ll8Var.t.a.setVolume(ll8Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            pc2 pc2Var = (pc2) obj;
            pc2Var.getClass();
            if (ll8Var.u.equals(pc2Var)) {
                return;
            }
            ll8Var.u = pc2Var;
            if (ll8Var.Y) {
                return;
            }
            ll8Var.q();
            return;
        }
        if (i == 6) {
            iw2 iw2Var = (iw2) obj;
            iw2Var.getClass();
            if (ll8Var.V.equals(iw2Var)) {
                return;
            }
            if (ll8Var.t != null) {
                ll8Var.V.getClass();
            }
            ll8Var.V = iw2Var;
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            ll8Var.W = audioDeviceInfo;
            ge2 ge2Var = ll8Var.t;
            if (ge2Var != null) {
                ge2Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.t2 = ((Integer) obj).intValue();
            gpk gpkVar = this.M;
            if (gpkVar != null && Build.VERSION.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.t2));
                gpkVar.f(bundle);
                return;
            }
            return;
        }
        if (i == 9) {
            obj.getClass();
            ll8Var.y = ((Boolean) obj).booleanValue();
            jl8 jl8Var = new jl8(ll8Var.v() ? khq.d : ll8Var.x, -9223372036854775807L, -9223372036854775807L);
            if (ll8Var.m()) {
                ll8Var.v = jl8Var;
                return;
            } else {
                ll8Var.w = jl8Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (ll8Var.U) {
                if (ll8Var.T == iIntValue) {
                    ll8Var.U = false;
                    if (ll8Var.T != iIntValue) {
                        ll8Var.T = iIntValue;
                        ll8Var.S = iIntValue != 0;
                        ll8Var.q();
                    }
                }
            } else if (ll8Var.T != iIntValue) {
                ll8Var.T = iIntValue;
                ll8Var.S = iIntValue != 0;
                ll8Var.q();
            }
            if (Build.VERSION.SDK_INT < 35 || (nmjVar = this.i2) == null) {
                return;
            }
            nmjVar.d(iIntValue);
            return;
        }
        if (i == 19) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            if (iIntValue2 == 0 || iIntValue2 == -1) {
                iIntValue2 = -1;
            }
            if (ll8Var.X == iIntValue2) {
                return;
            }
            ll8Var.X = iIntValue2;
            ll8Var.q();
            return;
        }
        if (i != 20) {
            super.a(i, obj);
            return;
        }
        obj.getClass();
        jd2 jd2Var = (jd2) obj;
        if (jd2Var.equals(ll8Var.r)) {
            return;
        }
        ((ie2) ll8Var.r).d();
        ll8Var.r = jd2Var;
        fl8 fl8Var = ll8Var.s;
        if (fl8Var != null) {
            ie2 ie2Var = (ie2) jd2Var;
            ie2Var.f();
            q7c q7cVar = ie2Var.e;
            if (q7cVar == null) {
                q7cVar = new q7c(Thread.currentThread());
                ie2Var.e = q7cVar;
            }
            q7cVar.a(fl8Var);
        }
        ll8Var.q();
    }

    @Override // defpackage.epk
    public final boolean c() {
        boolean z = this.r2;
        this.r2 = false;
        return z;
    }

    @Override // defpackage.epk
    public final khq d() {
        return this.h2.x;
    }

    @Override // defpackage.npk
    public final void d0(Exception exc) {
        sm30.u("MediaCodecAudioRenderer", "Audio codec error", exc);
        vd2 vd2Var = this.g2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new sd2(vd2Var, exc, (byte) 0));
        }
    }

    @Override // defpackage.npk
    public final void e0(long j, long j2, String str) {
        vd2 vd2Var = this.g2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new td2(vd2Var, str, j, j2, (byte) 0));
        }
    }

    @Override // defpackage.epk
    public final void f(khq khqVar) {
        ll8 ll8Var = this.h2;
        if (ll8Var.v()) {
            ll8Var.x = khqVar;
            ll8Var.s();
            return;
        }
        khq khqVar2 = new khq(va20.i(khqVar.a, 0.1f, 8.0f), va20.i(khqVar.b, 0.1f, 8.0f));
        ll8Var.x = khqVar2;
        jl8 jl8Var = new jl8(khqVar2, -9223372036854775807L, -9223372036854775807L);
        if (ll8Var.m()) {
            ll8Var.v = jl8Var;
        } else {
            ll8Var.w = jl8Var;
        }
    }

    @Override // defpackage.npk
    public final void f0(es4 es4Var) {
        vd2 vd2Var = this.g2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new s41(vd2Var, es4Var, (byte) 10));
        }
    }

    @Override // defpackage.npk
    public final void g0(String str) {
        vd2 vd2Var = this.g2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new s41(vd2Var, str, (byte) 9));
        }
    }

    @Override // defpackage.epk
    public final long h() {
        if (this.i == 2) {
            I0();
        }
        return this.o2;
    }

    @Override // defpackage.npk
    public final ci8 h0(anc ancVar) throws ExoPlaybackException {
        a aVar = (a) ancVar.d;
        aVar.getClass();
        this.m2 = aVar;
        ci8 ci8VarH0 = super.h0(ancVar);
        vd2 vd2Var = this.g2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new h1(vd2Var, aVar, ci8VarH0, (byte) 3));
        }
        return ci8VarH0;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101  */
    @Override // defpackage.npk
    public final void i0(a aVar, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iD;
        int integer;
        ark arkVar;
        boolean z;
        a aVar2 = this.n2;
        lfg lfgVar = null;
        if (aVar2 != null) {
            aVar = aVar2;
        } else if (this.M != null) {
            mediaFormat.getClass();
            if ("audio/raw".equals(aVar.p)) {
                iD = aVar.M;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iD = mediaFormat.getInteger("pcm-encoding");
            } else {
                iD = mediaFormat.containsKey("v-bits-per-sample") ? va20.D(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i = aVar.K;
            if (i == -1 || aVar.J != integer2) {
                i = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i = integer;
            }
            nud nudVar = new nud();
            nudVar.o = b4l.n("audio/raw");
            nudVar.L = iD;
            nudVar.M = aVar.N;
            nudVar.N = aVar.O;
            nudVar.l = aVar.m;
            nudVar.a = aVar.a;
            nudVar.b = aVar.b;
            nudVar.c = sfg.u(aVar.c);
            nudVar.d = aVar.d;
            nudVar.e = aVar.e;
            nudVar.f = aVar.f;
            nudVar.I = integer2;
            nudVar.J = i;
            nudVar.K = mediaFormat.getInteger("sample-rate");
            aVar = new a(nudVar);
            if (this.l2) {
                int i2 = aVar.J;
                if (i2 == 3) {
                    lfgVar = fq20.a;
                } else if (i2 == 5) {
                    lfgVar = fq20.b;
                } else if (i2 == 6) {
                    lfgVar = fq20.c;
                } else if (i2 == 7) {
                    lfgVar = fq20.d;
                } else if (i2 != 8) {
                    lfg lfgVar2 = fq20.a;
                } else {
                    lfgVar = fq20.e;
                }
            }
        }
        try {
            int i3 = Build.VERSION.SDK_INT;
            boolean z2 = true;
            ll8 ll8Var = this.h2;
            if (i3 >= 29) {
                if (this.C1) {
                    x1t x1tVar = this.e;
                    x1tVar.getClass();
                    if (x1tVar.a != 0) {
                        x1t x1tVar2 = this.e;
                        x1tVar2.getClass();
                        byte b = x1tVar2.a;
                        ln1.F(i3 >= 29);
                        ll8Var.i = b;
                    } else {
                        if (i3 >= 29) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ln1.F(z);
                        ll8Var.i = (byte) 0;
                    }
                } else {
                    if (i3 >= 29) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ln1.F(z);
                    ll8Var.i = (byte) 0;
                }
            }
            n640 n640Var = new n640(aVar);
            n640Var.d = lfgVar;
            avy avyVar = this.q;
            n640Var.e = avyVar;
            n640Var.f = this.r;
            if (!avyVar.p() && (arkVar = (ark) n640Var.f) != null) {
                if (((avy) n640Var.e).b(arkVar.a) == -1) {
                    z2 = false;
                }
                ln1.w(z2);
            }
            ll8Var.c(new wd2(n640Var));
            D0(this.N);
        } catch (AudioSink$ConfigurationException e) {
            throw e(e, e.b, false, 5001);
        }
    }

    @Override // defpackage.npk
    public final void j0(long j) {
        this.h2.J = j;
    }

    @Override // defpackage.f63
    public final String k() {
        return "MediaCodecAudioRenderer";
    }

    @Override // defpackage.npk
    public final void l0() {
        this.h2.G = true;
    }

    @Override // defpackage.f63
    public final boolean m() {
        if (!this.P1) {
            return false;
        }
        ll8 ll8Var = this.h2;
        if (ll8Var.m()) {
            return ll8Var.O && !ll8Var.k();
        }
        return true;
    }

    @Override // defpackage.f63
    public final boolean o() {
        boolean zD;
        if (this.h2.k()) {
            this.w2 = -9223372036854775807L;
            this.x2 = true;
            return true;
        }
        if (!this.x2 || !this.u2) {
            return false;
        }
        if (l()) {
            zD = this.o;
        } else {
            rgu rguVar = this.j;
            rguVar.getClass();
            zD = rguVar.d();
        }
        if (!zD || l()) {
            return false;
        }
        this.h.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.w2;
        if (j != -9223372036854775807L) {
            return jElapsedRealtime - j < 100;
        }
        this.w2 = jElapsedRealtime;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    @Override // defpackage.npk
    public final boolean o0(long j, long j2, gpk gpkVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, a aVar) throws ExoPlaybackException {
        ipk ipkVar;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.v2 = -9223372036854775807L;
        if (this.n2 != null && (i2 & 2) != 0) {
            gpkVar.getClass();
            gpkVar.s(i);
            return true;
        }
        if (z) {
            if (gpkVar != null) {
                gpkVar.s(i);
            }
            this.T1.g += i3;
            this.h2.G = true;
            return true;
        }
        try {
            try {
                ipkVar = this;
                try {
                    kl00 kl00Var = new kl00(ipkVar, byteBuffer, j3, i3);
                    if (gpkVar != null) {
                        gpkVar.x(kl00Var);
                    } else {
                        kl00Var.run();
                    }
                    if (!ipkVar.j2.get()) {
                        ipkVar.v2 = j3;
                        return false;
                    }
                    if (gpkVar != null) {
                        gpkVar.s(i);
                    }
                    ipkVar.T1.f += i3;
                    return true;
                } catch (AudioSink$InitializationException e) {
                    e = e;
                    AudioSink$InitializationException audioSink$InitializationException = e;
                    a aVar2 = ipkVar.m2;
                    if (ipkVar.C1) {
                        x1t x1tVar = ipkVar.e;
                        x1tVar.getClass();
                        if (x1tVar.a != 0) {
                            i5 = 5004;
                        } else {
                            i5 = 5001;
                        }
                    } else {
                        i5 = 5001;
                    }
                    throw ipkVar.e(audioSink$InitializationException, aVar2, audioSink$InitializationException.b, i5);
                } catch (AudioSink$WriteException e2) {
                    e = e2;
                    AudioSink$WriteException audioSink$WriteException = e;
                    if (ipkVar.C1) {
                        x1t x1tVar2 = ipkVar.e;
                        x1tVar2.getClass();
                        if (x1tVar2.a != 0) {
                            i4 = 5003;
                        } else {
                            i4 = 5002;
                        }
                    } else {
                        i4 = 5002;
                    }
                    throw ipkVar.e(audioSink$WriteException, aVar, audioSink$WriteException.c, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                bwm.r(e4);
                return false;
            }
        } catch (AudioSink$InitializationException e5) {
            e = e5;
            ipkVar = this;
        } catch (AudioSink$WriteException e6) {
            e = e6;
            ipkVar = this;
        }
    }

    @Override // defpackage.npk, defpackage.f63
    public final void p() {
        vd2 vd2Var = this.g2;
        this.q2 = true;
        this.m2 = null;
        this.v2 = -9223372036854775807L;
        this.s2 = false;
        try {
            this.h2.f();
            try {
                super.p();
            } finally {
                vd2Var.a(this.T1);
            }
        } catch (Throwable th) {
            try {
                super.p();
                throw th;
            } finally {
                vd2Var.a(this.T1);
            }
        }
    }

    @Override // defpackage.f63
    public final void q(boolean z, boolean z2) {
        byte b = 0;
        zh8 zh8Var = new zh8((byte) 0);
        this.T1 = zh8Var;
        vd2 vd2Var = this.g2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new ud2(vd2Var, zh8Var, b));
        }
        x1t x1tVar = this.e;
        x1tVar.getClass();
        boolean z3 = x1tVar.b;
        ll8 ll8Var = this.h2;
        if (z3) {
            ln1.F(ll8Var.S);
            if (!ll8Var.Y) {
                ll8Var.Y = true;
                ll8Var.q();
            }
        } else if (ll8Var.Y) {
            ll8Var.Y = false;
            ll8Var.q();
        }
        tiq tiqVar = this.g;
        tiqVar.getClass();
        ll8Var.m = tiqVar;
        h3y h3yVar = this.h;
        h3yVar.getClass();
        ((ie2) ll8Var.r).f = h3yVar;
        ll8Var.n = new hpk(this, b);
    }

    @Override // defpackage.npk, defpackage.f63
    public final void r(long j, boolean z, boolean z2) throws ExoPlaybackException {
        super.r(j, z, z2);
        this.h2.f();
        this.o2 = j;
        this.v2 = -9223372036854775807L;
        this.w2 = -9223372036854775807L;
        this.x2 = false;
        this.r2 = false;
        this.s2 = false;
        this.p2 = true;
    }

    @Override // defpackage.npk
    public final void r0() throws ExoPlaybackException {
        try {
            ll8 ll8Var = this.h2;
            if (!ll8Var.O && ll8Var.m() && ll8Var.e()) {
                ll8Var.o();
                ll8Var.O = true;
            }
            long j = this.U1.h;
            if (j != -9223372036854775807L) {
                this.v2 = j;
            }
        } catch (AudioSink$WriteException e) {
            throw e(e, e.d, e.c, this.C1 ? 5003 : 5002);
        }
    }

    @Override // defpackage.f63
    public final void s() {
        nmj nmjVar;
        ((ie2) this.h2.r).d();
        if (Build.VERSION.SDK_INT < 35 || (nmjVar = this.i2) == null) {
            return;
        }
        nmjVar.b();
    }

    @Override // defpackage.f63
    public final void t() {
        ll8 ll8Var = this.h2;
        this.r2 = false;
        this.s2 = false;
        this.v2 = -9223372036854775807L;
        try {
            try {
                this.C1 = false;
                s0();
                q0();
                pxm pxmVar = this.H;
                if (pxmVar != null) {
                    pxmVar.A(null);
                }
                this.H = null;
                if (this.q2) {
                    this.q2 = false;
                    ll8Var.r();
                }
            } catch (Throwable th) {
                pxm pxmVar2 = this.H;
                if (pxmVar2 != null) {
                    pxmVar2.A(null);
                }
                this.H = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.q2) {
                this.q2 = false;
                ll8Var.r();
            }
            throw th2;
        }
    }

    @Override // defpackage.f63
    public final void u() {
        this.h2.n();
        this.u2 = true;
    }

    @Override // defpackage.f63
    public final void v() {
        I0();
        this.u2 = false;
        ll8 ll8Var = this.h2;
        ll8Var.R = false;
        if (ll8Var.m()) {
            ge2 ge2Var = ll8Var.t;
            je2 je2Var = ge2Var.e;
            je2Var.e();
            if (je2Var.u == -9223372036854775807L) {
                je2Var.h.a(0);
            }
            je2Var.w = je2Var.a();
            if (!ge2Var.j || ge2Var.c()) {
                ge2Var.a.pause();
            }
        }
        this.s2 = false;
        this.w2 = -9223372036854775807L;
        this.x2 = false;
    }

    @Override // defpackage.f63
    public final epk j() {
        return this;
    }
}
