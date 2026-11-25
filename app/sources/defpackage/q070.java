package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationManagerCompat;
import ch.qos.logback.core.util.FileSize;
import com.google.android.gms.internal.ads.zzhs;
import com.google.android.gms.internal.ads.zzpa;
import com.google.android.gms.internal.ads.zzpb;
import com.google.android.gms.internal.ads.zzpe;
import io.ktor.http.ContentType;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q070 extends q170 implements js60 {
    public final Context U1;
    public final ir30 V1;
    public final o070 W1;
    public final nmj X1;
    public int Y1;
    public boolean Z1;
    public boolean a2;
    public r670 b2;
    public r670 c2;
    public long d2;
    public boolean e2;
    public boolean f2;
    public boolean g2;
    public int h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q070(Context context, i51 i51Var, Handler handler, tp60 tp60Var, o070 o070Var) {
        super(1, i51Var, 44100.0f);
        nmj nmjVar = vi50.a >= 35 ? new nmj((byte) 1) : null;
        this.U1 = context.getApplicationContext();
        this.W1 = o070Var;
        this.X1 = nmjVar;
        this.h2 = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        this.V1 = new ir30(handler, tp60Var);
        o070Var.l = new ym60((Object) this, (byte) 6);
    }

    public static g260 n0(r670 r670Var, o070 o070Var) {
        if (r670Var.m == null) {
            m160 m160Var = o160.c;
            return g260.f;
        }
        if (o070Var.l(r670Var) != 0) {
            List listB = u170.b("audio/raw", false, false);
            h170 h170Var = listB.isEmpty() ? null : (h170) listB.get(0);
            if (h170Var != null) {
                return o160.v(h170Var);
            }
        }
        return u170.c(r670Var, false, false);
    }

    @Override // defpackage.gm60
    public final void A(boolean z, boolean z2) {
        zh8 zh8Var = new zh8((byte) 1);
        this.N1 = zh8Var;
        ir30 ir30Var = this.V1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            handler.post(new hy60(ir30Var, zh8Var, (byte) 0));
        }
        w();
        ix60 ix60Var = this.g;
        ix60Var.getClass();
        o070 o070Var = this.W1;
        o070Var.k = ix60Var;
        we50 we50Var = this.h;
        we50Var.getClass();
        o070Var.f.E = we50Var;
    }

    @Override // defpackage.q170, defpackage.gm60
    public final void B(long j, boolean z) {
        super.B(j, z);
        this.W1.p();
        this.d2 = j;
        this.g2 = false;
        this.e2 = true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    @Override // defpackage.q170
    public final int T(r670 r670Var) {
        int i;
        boolean z;
        if (!x540.h(r670Var.m)) {
            return 128;
        }
        int i2 = r670Var.J;
        int i3 = 1;
        boolean z2 = i2 == 0;
        o070 o070Var = this.W1;
        if (z2) {
            if (i2 != 0) {
                List listB = u170.b("audio/raw", false, false);
                if ((listB.isEmpty() ? null : (h170) listB.get(0)) == null) {
                    i = 0;
                }
            }
            fy60 fy60VarA = o070Var.S ? fy60.d : o070Var.Y.a(o070Var.t, r670Var);
            if (fy60VarA.a) {
                i = true != fy60VarA.b ? 512 : 1536;
                if (fy60VarA.c) {
                    i |= 2048;
                }
            } else {
                i = 0;
            }
            if (o070Var.l(r670Var) != 0) {
                return i | 172;
            }
        } else {
            i = 0;
        }
        if (!"audio/raw".equals(r670Var.m) || o070Var.l(r670Var) != 0) {
            int i4 = r670Var.C;
            int i5 = r670Var.D;
            r570 r570Var = new r570();
            r570Var.c("audio/raw");
            r570Var.B = i4;
            r570Var.C = i5;
            r570Var.D = 2;
            if (o070Var.l(new r670(r570Var)) != 0) {
                g260 g260VarN0 = n0(r670Var, o070Var);
                if (!g260VarN0.isEmpty()) {
                    if (z2) {
                        h170 h170Var = (h170) g260VarN0.get(0);
                        boolean zC = h170Var.c(r670Var);
                        if (!zC) {
                            int i6 = 1;
                            while (true) {
                                if (i6 >= g260VarN0.e) {
                                    z = true;
                                    break;
                                }
                                h170 h170Var2 = (h170) g260VarN0.get(i6);
                                if (h170Var2.c(r670Var)) {
                                    z = false;
                                    zC = true;
                                    h170Var = h170Var2;
                                    break;
                                }
                                i6++;
                            }
                        } else {
                            z = true;
                            break;
                        }
                        int i7 = true != zC ? 3 : 4;
                        int i8 = 8;
                        if (zC && h170Var.d(r670Var)) {
                            i8 = 16;
                        }
                        return i7 | i8 | 32 | (true != h170Var.g ? 0 : 64) | (true != z ? 0 : 128) | i;
                    }
                    i3 = 2;
                }
            }
        }
        return i3 | 128;
    }

    @Override // defpackage.q170
    public final km60 U(h170 h170Var, r670 r670Var, r670 r670Var2) {
        int i;
        int i2;
        km60 km60VarA = h170Var.a(r670Var, r670Var2);
        int i3 = km60VarA.e;
        if (this.S1 == null && k0(r670Var2)) {
            i3 |= 32768;
        }
        if (m0(h170Var, r670Var2) > this.Y1) {
            i3 |= 64;
        }
        String str = h170Var.a;
        if (i3 != 0) {
            i2 = 0;
            i = i3;
        } else {
            i = 0;
            i2 = km60VarA.d;
        }
        return new km60(str, r670Var, r670Var2, i2, i);
    }

    @Override // defpackage.q170
    public final km60 V(f000 f000Var) throws zzhs {
        r670 r670Var = (r670) f000Var.c;
        r670Var.getClass();
        this.b2 = r670Var;
        km60 km60VarV = super.V(f000Var);
        ir30 ir30Var = this.V1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            handler.post(new cv60(ir30Var, r670Var, km60VarV, (byte) 2));
        }
        return km60VarV;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    @Override // defpackage.q170
    public final f2w Y(h170 h170Var, r670 r670Var, float f) {
        boolean z;
        r670[] r670VarArr = this.k;
        r670VarArr.getClass();
        int length = r670VarArr.length;
        int iM0 = m0(h170Var, r670Var);
        String str = h170Var.a;
        if (length != 1) {
            for (r670 r670Var2 : r670VarArr) {
                if (h170Var.a(r670Var, r670Var2).d != 0) {
                    iM0 = Math.max(iM0, m0(h170Var, r670Var2));
                }
            }
        }
        this.Y1 = iM0;
        int i = vi50.a;
        if (i < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(vi50.c)) {
            String str2 = vi50.b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.Z1 = z;
        this.a2 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str3 = h170Var.c;
        int i2 = this.Y1;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        int i3 = r670Var.C;
        String str4 = r670Var.m;
        int i4 = r670Var.D;
        mediaFormat.setInteger("channel-count", i3);
        mediaFormat.setInteger("sample-rate", i4);
        ja50.b(mediaFormat, r670Var.p);
        ja50.a(mediaFormat, "max-input-size", i2);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            if (i == 23) {
                String str5 = vi50.d;
                if (!"ZTE B2017G".equals(str5) && !"AXON 7 mini".equals(str5)) {
                    mediaFormat.setFloat("operating-rate", f);
                }
            } else {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (i <= 28 && "audio/ac4".equals(str4)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i >= 24) {
            int i5 = r670Var.C;
            r570 r570Var = new r570();
            r570Var.c("audio/raw");
            r570Var.B = i5;
            r570Var.C = i4;
            r570Var.D = 4;
            if (this.W1.l(new r670(r570Var)) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        if (i >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.h2));
        }
        r670 r670Var3 = null;
        if ("audio/raw".equals(h170Var.b) && !"audio/raw".equals(str4)) {
            r670Var3 = r670Var;
        }
        this.c2 = r670Var3;
        return new f2w(h170Var, mediaFormat, r670Var, null, this.X1, (byte) 27);
    }

    @Override // defpackage.q170
    public final ArrayList Z(r670 r670Var) {
        g260 g260VarN0 = n0(r670Var, this.W1);
        HashMap map = u170.a;
        ArrayList arrayList = new ArrayList(g260VarN0);
        Collections.sort(arrayList, new pv20(new zv60(r670Var), (byte) 2));
        return arrayList;
    }

    @Override // defpackage.ct60
    public final void a(int i, Object obj) {
        nmj nmjVar;
        o070 o070Var = this.W1;
        if (i == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            if (o070Var.G != fFloatValue) {
                o070Var.G = fFloatValue;
                if (o070Var.k()) {
                    o070Var.p.setVolume(o070Var.G);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            if50 if50Var = (if50) obj;
            if50Var.getClass();
            if (o070Var.t.equals(if50Var)) {
                return;
            }
            o070Var.t = if50Var;
            vl40 vl40Var = o070Var.r;
            if (vl40Var != null) {
                vl40Var.j = if50Var;
                vl40Var.m(yx60.b((Context) vl40Var.d, if50Var, (vo30) vl40Var.i));
            }
            o070Var.p();
            return;
        }
        if (i == 6) {
            jp50 jp50Var = (jp50) obj;
            jp50Var.getClass();
            if (o070Var.P.equals(jp50Var)) {
                return;
            }
            if (o070Var.p != null) {
                o070Var.P.getClass();
            }
            o070Var.P = jp50Var;
            return;
        }
        if (i == 12) {
            int i2 = vi50.a;
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            o070Var.Q = audioDeviceInfo == null ? null : new vo30((Object) audioDeviceInfo, (byte) 29);
            vl40 vl40Var2 = o070Var.r;
            if (vl40Var2 != null) {
                vl40Var2.l(audioDeviceInfo);
            }
            AudioTrack audioTrack = o070Var.p;
            if (audioTrack != null) {
                vo30 vo30Var = o070Var.Q;
                audioTrack.setPreferredDevice(vo30Var != null ? (AudioDeviceInfo) vo30Var.c : null);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.h2 = ((Integer) obj).intValue();
            g170 g170Var = this.G;
            if (g170Var == null || vi50.a < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.h2));
            g170Var.D(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            o070Var.x = ((Boolean) obj).booleanValue();
            yz60 yz60Var = new yz60(o070Var.w, -9223372036854775807L, -9223372036854775807L);
            if (o070Var.k()) {
                o070Var.u = yz60Var;
                return;
            } else {
                o070Var.v = yz60Var;
                return;
            }
        }
        if (i != 10) {
            if (i == 11) {
                nq60 nq60Var = (nq60) obj;
                nq60Var.getClass();
                this.D = nq60Var;
                return;
            }
            return;
        }
        obj.getClass();
        int iIntValue = ((Integer) obj).intValue();
        if (o070Var.O != iIntValue) {
            o070Var.O = iIntValue;
            o070Var.p();
        }
        if (vi50.a < 35 || (nmjVar = this.X1) == null) {
            return;
        }
        nmjVar.h(iIntValue);
    }

    @Override // defpackage.js60
    public final long b() {
        if (this.i == 2) {
            o0();
        }
        return this.d2;
    }

    @Override // defpackage.gm60
    public final void c() {
        nmj nmjVar;
        vl40 vl40Var = this.W1.r;
        if (vl40Var != null) {
            Context context = (Context) vl40Var.d;
            if (vl40Var.b) {
                vl40Var.h = null;
                int i = vi50.a;
                uc2 uc2Var = (uc2) vl40Var.e;
                if (uc2Var != null) {
                    AudioManager audioManager = (AudioManager) context.getSystemService(ContentType.Audio.TYPE);
                    audioManager.getClass();
                    audioManager.unregisterAudioDeviceCallback(uc2Var);
                }
                context.unregisterReceiver((fl1) vl40Var.f);
                vc2 vc2Var = (vc2) vl40Var.g;
                if (vc2Var != null) {
                    vc2Var.b.unregisterContentObserver(vc2Var);
                }
                vl40Var.b = false;
            }
        }
        if (vi50.a < 35 || (nmjVar = this.X1) == null) {
            return;
        }
        nmjVar.f();
    }

    @Override // defpackage.q170
    public final void c0(vj60 vj60Var) {
        r670 r670Var;
        if (vi50.a < 29 || (r670Var = vj60Var.b) == null || !Objects.equals(r670Var.m, "audio/opus") || !this.y1) {
            return;
        }
        ByteBuffer byteBuffer = vj60Var.g;
        byteBuffer.getClass();
        vj60Var.b.getClass();
        if (byteBuffer.remaining() == 8) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong();
            AudioTrack audioTrack = this.W1.p;
            if (audioTrack != null) {
                o070.m(audioTrack);
            }
        }
    }

    @Override // defpackage.gm60
    public final void d() {
        o070 o070Var = this.W1;
        this.g2 = false;
        try {
            try {
                W();
                H();
                this.S1 = null;
                if (this.f2) {
                    this.f2 = false;
                    o070Var.r();
                }
            } catch (Throwable th) {
                this.S1 = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.f2) {
                this.f2 = false;
                o070Var.r();
            }
            throw th2;
        }
    }

    @Override // defpackage.q170
    public final void d0(Exception exc) {
        uwm.R("MediaCodecAudioRenderer", "Audio codec error", exc);
        ir30 ir30Var = this.V1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            handler.post(new hy60(ir30Var, exc, (byte) 5));
        }
    }

    @Override // defpackage.gm60
    public final void e() {
        this.W1.q();
    }

    @Override // defpackage.q170
    public final void e0(long j, long j2, String str) {
        ir30 ir30Var = this.V1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            handler.post(new hy60(ir30Var, str, j, j2));
        }
    }

    @Override // defpackage.gm60
    public final void f() {
        o0();
        o070 o070Var = this.W1;
        o070Var.N = false;
        if (o070Var.k()) {
            lz60 lz60Var = o070Var.f;
            lz60Var.j = 0L;
            lz60Var.u = 0;
            lz60Var.t = 0;
            lz60Var.k = 0L;
            lz60Var.A = 0L;
            lz60Var.D = 0L;
            lz60Var.i = false;
            if (lz60Var.v == -9223372036854775807L) {
                iz60 iz60Var = lz60Var.e;
                iz60Var.getClass();
                iz60Var.a(0);
            } else {
                lz60Var.x = lz60Var.d();
                if (!o070.m(o070Var.p)) {
                    return;
                }
            }
            o070Var.p.pause();
        }
    }

    @Override // defpackage.q170
    public final void f0(String str) {
        ir30 ir30Var = this.V1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            handler.post(new hy60(ir30Var, str, (byte) 8));
        }
    }

    @Override // defpackage.q170
    public final void g0(r670 r670Var, MediaFormat mediaFormat) throws zzhs {
        int iR;
        r670 r670Var2 = this.c2;
        int[] iArr = null;
        boolean z = true;
        if (r670Var2 != null) {
            r670Var = r670Var2;
        } else if (this.G != null) {
            mediaFormat.getClass();
            String str = r670Var.m;
            int i = r670Var.C;
            if ("audio/raw".equals(str)) {
                iR = r670Var.E;
            } else if (vi50.a < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iR = mediaFormat.containsKey("v-bits-per-sample") ? vi50.r(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iR = mediaFormat.getInteger("pcm-encoding");
            }
            r570 r570Var = new r570();
            r570Var.c("audio/raw");
            r570Var.D = iR;
            r570Var.E = r670Var.F;
            r570Var.F = r670Var.G;
            r570Var.j = r670Var.k;
            r570Var.a = r670Var.a;
            r570Var.b = r670Var.b;
            r570Var.c = o160.t(r670Var.c);
            r570Var.d = r670Var.d;
            r570Var.e = r670Var.e;
            r570Var.f = r670Var.f;
            r570Var.B = mediaFormat.getInteger("channel-count");
            r570Var.C = mediaFormat.getInteger("sample-rate");
            r670Var = new r670(r570Var);
            boolean z2 = this.Z1;
            int i2 = r670Var.C;
            if (z2 && i2 == 6 && i < 6) {
                iArr = new int[i];
                for (int i3 = 0; i3 < i; i3++) {
                    iArr[i3] = i3;
                }
            } else if (this.a2) {
                if (i2 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i2 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i2 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i2 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i2 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
        }
        try {
            int i4 = vi50.a;
            if (i4 >= 29) {
                if (this.y1) {
                    w();
                }
                if (i4 < 29) {
                    z = false;
                }
                i150.f(z);
            }
            this.W1.o(r670Var, iArr);
        } catch (zzpa e) {
            throw t(e, e.b, false, 5001);
        }
    }

    @Override // defpackage.q170
    public final void h0() {
        this.W1.D = true;
    }

    @Override // defpackage.js60
    public final ra40 i() {
        return this.W1.w;
    }

    @Override // defpackage.q170
    public final void i0() throws zzhs {
        try {
            o070 o070Var = this.W1;
            if (!o070Var.K && o070Var.k() && o070Var.j()) {
                o070Var.g();
                o070Var.K = true;
            }
        } catch (zzpe e) {
            throw t(e, e.d, e.c, true != this.y1 ? 5002 : 5003);
        }
    }

    @Override // defpackage.js60
    public final boolean j() {
        boolean z = this.g2;
        this.g2 = false;
        return z;
    }

    @Override // defpackage.q170
    public final boolean j0(long j, long j2, g170 g170Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, r670 r670Var) throws zzhs {
        byteBuffer.getClass();
        if (this.c2 != null && (i2 & 2) != 0) {
            g170Var.getClass();
            g170Var.B(i);
            return true;
        }
        o070 o070Var = this.W1;
        if (z) {
            if (g170Var != null) {
                g170Var.B(i);
            }
            this.N1.g += i3;
            o070Var.D = true;
            return true;
        }
        try {
            if (!o070Var.s(j3, i3, byteBuffer)) {
                return false;
            }
            if (g170Var != null) {
                g170Var.B(i);
            }
            this.N1.f += i3;
            return true;
        } catch (zzpb e) {
            r670 r670Var2 = this.b2;
            if (this.y1) {
                w();
            }
            throw t(e, r670Var2, e.c, 5001);
        } catch (zzpe e2) {
            if (this.y1) {
                w();
            }
            throw t(e2, r670Var, e2.c, 5002);
        }
    }

    @Override // defpackage.js60
    public final void k(ra40 ra40Var) {
        float f = ra40Var.a;
        int i = vi50.a;
        ra40 ra40Var2 = new ra40(Math.max(0.1f, Math.min(f, 8.0f)), Math.max(0.1f, Math.min(ra40Var.b, 8.0f)));
        o070 o070Var = this.W1;
        o070Var.w = ra40Var2;
        yz60 yz60Var = new yz60(ra40Var, -9223372036854775807L, -9223372036854775807L);
        if (o070Var.k()) {
            o070Var.u = yz60Var;
        } else {
            o070Var.v = yz60Var;
        }
    }

    @Override // defpackage.q170
    public final boolean k0(r670 r670Var) {
        w();
        return this.W1.l(r670Var) != 0;
    }

    public final int m0(h170 h170Var, r670 r670Var) {
        int i;
        if (!"OMX.google.raw.decoder".equals(h170Var.a) || (i = vi50.a) >= 24 || (i == 23 && vi50.e(this.U1))) {
            return r670Var.n;
        }
        return -1;
    }

    public final void o0() {
        long jMax;
        long j;
        boolean zP = p();
        o070 o070Var = this.W1;
        gv50 gv50Var = o070Var.X;
        ArrayDeque arrayDeque = o070Var.g;
        if (!o070Var.k() || o070Var.E) {
            jMax = Long.MIN_VALUE;
        } else {
            long jMin = Math.min(o070Var.f.a(zP), vi50.u(o070Var.n.e, o070Var.b()));
            while (!arrayDeque.isEmpty() && jMin >= ((yz60) arrayDeque.getFirst()).c) {
                o070Var.v = (yz60) arrayDeque.remove();
            }
            yz60 yz60Var = o070Var.v;
            long jV = jMin - yz60Var.c;
            long jS = vi50.s(jV, yz60Var.a.a);
            if (arrayDeque.isEmpty()) {
                bw40 bw40Var = (bw40) gv50Var.d;
                if (bw40Var.f()) {
                    long j2 = bw40Var.o;
                    if (j2 >= FileSize.KB_COEFFICIENT) {
                        long j3 = bw40Var.n;
                        kv40 kv40Var = bw40Var.j;
                        kv40Var.getClass();
                        int i = kv40Var.k * kv40Var.b;
                        long j4 = j3 - ((long) (i + i));
                        int i2 = bw40Var.h.a;
                        int i3 = bw40Var.g.a;
                        jV = i2 == i3 ? vi50.v(jV, j4, j2, RoundingMode.DOWN) : vi50.v(jV, j4 * ((long) i2), j2 * ((long) i3), RoundingMode.DOWN);
                    } else {
                        jV = (long) (((double) bw40Var.c) * jV);
                    }
                }
                yz60 yz60Var2 = o070Var.v;
                j = yz60Var2.b + jV;
                yz60Var2.d = jV - jS;
            } else {
                yz60 yz60Var3 = o070Var.v;
                j = yz60Var3.b + jS + yz60Var3.d;
            }
            long j5 = ((r070) gv50Var.c).l;
            jMax = vi50.u(o070Var.n.e, j5) + j;
            long j6 = o070Var.U;
            if (j5 > j6) {
                long jU = vi50.u(o070Var.n.e, j5 - j6);
                o070Var.U = j5;
                o070Var.V += jU;
                Handler handler = o070Var.W;
                if (handler == null) {
                    handler = new Handler(Looper.myLooper());
                    o070Var.W = handler;
                }
                handler.removeCallbacksAndMessages(null);
                o070Var.W.postDelayed(new kd50((Object) o070Var, (byte) 27), 100L);
            }
        }
        if (jMax != Long.MIN_VALUE) {
            if (!this.e2) {
                jMax = Math.max(this.d2, jMax);
            }
            this.d2 = jMax;
            this.e2 = false;
        }
    }

    @Override // defpackage.gm60
    public final boolean p() {
        if (!this.L1) {
            return false;
        }
        o070 o070Var = this.W1;
        if (o070Var.k()) {
            return o070Var.K && !o070Var.t();
        }
        return true;
    }

    @Override // defpackage.q170, defpackage.gm60
    public final boolean q() {
        return this.W1.t() || super.q();
    }

    @Override // defpackage.q170, defpackage.gm60
    public final void z() {
        ir30 ir30Var = this.V1;
        this.f2 = true;
        this.b2 = null;
        byte b = 20;
        try {
            try {
                this.W1.p();
                super.z();
                synchronized (this.N1) {
                }
            } finally {
                super.z();
                zh8 zh8Var = this.N1;
                synchronized (zh8Var) {
                    Handler handler = ir30Var.a;
                    if (handler != null) {
                        handler.post(new l650(ir30Var, zh8Var, b));
                    }
                }
            }
        } catch (Throwable th) {
            zh8 zh8Var2 = this.N1;
            synchronized (zh8Var2) {
                Handler handler2 = ir30Var.a;
                if (handler2 != null) {
                    handler2.post(new l650(ir30Var, zh8Var2, b));
                }
                throw th;
            }
        }
    }

    @Override // defpackage.gm60
    public final js60 v() {
        return this;
    }
}
