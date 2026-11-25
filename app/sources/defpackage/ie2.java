package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Pair;
import androidx.media3.common.a;
import androidx.media3.exoplayer.audio.AudioOutputProvider$ConfigurationException;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ie2 implements jd2 {
    public static final zrx k = u2j.J(new he2((byte) 0));
    public final Context a;
    public final a0t b;
    public final gl8 c;
    public final pxm d;
    public q7c e;
    public h3y f;
    public tc2 g;
    public ps00 h;
    public Looper i;
    public Context j;

    public ie2(n640 n640Var) {
        Context context = (Context) n640Var.c;
        this.a = context;
        gl8 gl8Var = (gl8) n640Var.d;
        gl8Var.getClass();
        this.c = gl8Var;
        this.b = (a0t) n640Var.e;
        this.g = (tc2) n640Var.f;
        this.d = context == null ? null : new pxm(this);
        this.f = h3y.a;
    }

    public final ge2 a(id2 id2Var) throws Exception {
        Context context;
        Context context2;
        try {
            int i = id2Var.h;
            int i2 = id2Var.i;
            if (i2 == -1 || (context2 = this.a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.j;
                if (context3 == null || context3.getDeviceId() != i2) {
                    this.j = context2.createDeviceContext(i2);
                }
                context = this.j;
                i = 0;
            }
            try {
                AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(id2Var.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : id2Var.g.a()).setAudioFormat(new AudioFormat.Builder().setSampleRate(id2Var.b).setChannelMask(id2Var.c).setEncoding(id2Var.a).build()).setTransferMode(1).setBufferSizeInBytes(id2Var.f).setSessionId(i);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    sessionId.setOffloadedPlayback(id2Var.e);
                }
                if (i3 >= 34 && context != null) {
                    sessionId.setContext(context);
                }
                AudioTrack audioTrackBuild = sessionId.build();
                if (audioTrackBuild.getState() == 1) {
                    return new ge2(audioTrackBuild, id2Var, this.d, this.f);
                }
                try {
                    audioTrackBuild.release();
                } catch (Exception unused) {
                }
                throw new Exception() { // from class: androidx.media3.exoplayer.audio.AudioOutputProvider$InitializationException
                };
            } catch (IllegalArgumentException e) {
                e = e;
                throw new Exception(e) { // from class: androidx.media3.exoplayer.audio.AudioOutputProvider$InitializationException
                };
            }
        } catch (IllegalArgumentException | UnsupportedOperationException e2) {
            e = e2;
        }
    }

    public final gd2 b(fd2 fd2Var) {
        e(fd2Var);
        a aVar = fd2Var.a;
        pc2 pc2Var = fd2Var.b;
        ed2 ed2VarA = ((el8) this.c).a(pc2Var, aVar);
        gd2 gd2Var = new gd2();
        int i = 0;
        gd2Var.d = 0;
        String str = aVar.p;
        int i2 = aVar.M;
        if (!Objects.equals(str, "audio/raw") ? this.g.c(pc2Var, aVar) != null : i2 == 2) {
            i = 2;
        }
        gd2Var.d = i;
        boolean z = ed2VarA.a;
        gd2Var.a = z;
        boolean z2 = ed2VarA.b;
        gd2Var.b = z2;
        boolean z3 = ed2VarA.c;
        gd2Var.c = z3;
        if (!z && (z2 || z3)) {
            k530.f("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        gd2 gd2Var2 = new gd2();
        gd2Var2.a = gd2Var.a;
        gd2Var2.b = gd2Var.b;
        gd2Var2.c = gd2Var.c;
        gd2Var2.d = gd2Var.d;
        return gd2Var2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00db  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100  */
    /* JADX WARN: Code duplicated, block: B:70:0x0113  */
    /* JADX WARN: Code duplicated, block: B:72:0x0118  */
    /* JADX WARN: Code duplicated, block: B:74:0x0120  */
    /* JADX WARN: Code duplicated, block: B:75:0x0123  */
    /* JADX WARN: Code duplicated, block: B:77:0x0134  */
    /* JADX WARN: Code duplicated, block: B:80:0x016c  */
    /* JADX WARN: Code duplicated, block: B:81:0x016e  */
    public final id2 c(fd2 fd2Var) throws AudioOutputProvider$ConfigurationException {
        char c;
        int iT;
        boolean z;
        boolean z2;
        int i;
        int minBufferSize;
        boolean z3;
        double d;
        boolean z4;
        int iE;
        boolean z5;
        boolean z6;
        int iA;
        boolean z7;
        int i2;
        int iA2;
        boolean z8;
        int iB;
        a aVar = fd2Var.a;
        boolean z9 = fd2Var.d;
        pc2 pc2Var = fd2Var.b;
        e(fd2Var);
        String str = aVar.p;
        int iIntValue = aVar.K;
        int i3 = aVar.J;
        int i4 = aVar.L;
        int iIntValue2 = aVar.M;
        if (!Objects.equals(str, "audio/raw")) {
            ed2 ed2VarA = z9 ? ((el8) this.c).a(pc2Var, aVar) : ed2.d;
            if (z9 && ed2VarA.a) {
                str.getClass();
                int iC = b4l.c(str, aVar.l);
                if (iIntValue == -1) {
                    iIntValue = va20.s(i3);
                }
                if ((iC == 11 || iC == 12) && i4 >= 16000 && !((Boolean) k.get()).booleanValue()) {
                    if (iC == 12 && i3 == 2) {
                        iIntValue = 4;
                    }
                    i4 /= 2;
                    iC = 10;
                }
                z = ed2VarA.b;
                iIntValue2 = iC;
                iT = -1;
                c = 1;
                z2 = true;
            } else {
                Pair pairC = this.g.c(pc2Var, aVar);
                if (pairC == null) {
                    throw new AudioOutputProvider$ConfigurationException("Unable to configure passthrough for: " + aVar);
                }
                iIntValue2 = ((Integer) pairC.first).intValue();
                iIntValue = ((Integer) pairC.second).intValue();
                c = 2;
                iT = -1;
                z = false;
            }
            i = aVar.k;
            if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i == -1) {
                i = 768000;
            }
            minBufferSize = AudioTrack.getMinBufferSize(i4, iIntValue, iIntValue2);
            if (minBufferSize != -2) {
                z3 = true;
            } else {
                z3 = false;
            }
            ln1.F(z3);
            if (iT == -1) {
                iT = 1;
            }
            if (z2) {
                d = 8.0d;
            } else {
                d = 1.0d;
            }
            this.b.getClass();
            if (c != 0) {
                z4 = true;
                iE = j62.E(((500000 * ((long) i4)) * ((long) iT)) / 1000000);
            } else if (c != 1) {
                z4 = true;
                iA = fos.A(iIntValue2);
                if (iA != -2147483647) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                ln1.F(z7);
                iE = j62.E((50000000 * ((long) iA)) / 1000000);
            } else {
                if (c == 2) {
                    qfu.e();
                    return null;
                }
                if (iIntValue2 == 5) {
                    i2 = 500000;
                } else if (iIntValue2 == 8) {
                    i2 = 1000000;
                } else {
                    i2 = 250000;
                }
                if (i != -1) {
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    iB = ta20.B(i, 8);
                } else {
                    iA2 = fos.A(iIntValue2);
                    if (iA2 != -2147483647) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    ln1.F(z8);
                    iB = iA2;
                }
                z4 = true;
                iE = j62.E((((long) i2) * ((long) iB)) / 1000000);
            }
            int iMax = (((Math.max(minBufferSize, (int) (((double) iE) * d)) + iT) - 1) / iT) * iT;
            hd2 hd2Var = new hd2();
            pc2 pc2Var2 = pc2.c;
            hd2Var.i = -1;
            hd2Var.b = i4;
            hd2Var.c = iIntValue;
            hd2Var.a = iIntValue2;
            hd2Var.f = iMax;
            hd2Var.h = fd2Var.e;
            hd2Var.g = pc2Var;
            z5 = z4;
            if (c == z5) {
                z6 = z5;
            } else {
                z6 = false;
            }
            hd2Var.e = z6;
            hd2Var.d = fd2Var.g;
            hd2Var.j = z2;
            hd2Var.k = z;
            hd2Var.i = fd2Var.f;
            return new id2(hd2Var);
        }
        ln1.w(va20.M(iIntValue2));
        if (iIntValue == -1) {
            iIntValue = va20.s(i3);
        }
        iT = va20.t(iIntValue2) * i3;
        z = false;
        c = 0;
        z2 = false;
        i = aVar.k;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i = 768000;
        }
        minBufferSize = AudioTrack.getMinBufferSize(i4, iIntValue, iIntValue2);
        if (minBufferSize != -2) {
            z3 = true;
        } else {
            z3 = false;
        }
        ln1.F(z3);
        if (iT == -1) {
            iT = 1;
        }
        if (z2) {
            d = 8.0d;
        } else {
            d = 1.0d;
        }
        this.b.getClass();
        if (c != 0) {
            z4 = true;
            iE = j62.E(((500000 * ((long) i4)) * ((long) iT)) / 1000000);
        } else if (c != 1) {
            z4 = true;
            iA = fos.A(iIntValue2);
            if (iA != -2147483647) {
                z7 = true;
            } else {
                z7 = false;
            }
            ln1.F(z7);
            iE = j62.E((50000000 * ((long) iA)) / 1000000);
        } else {
            if (c == 2) {
                qfu.e();
                return null;
            }
            if (iIntValue2 == 5) {
                i2 = 500000;
            } else if (iIntValue2 == 8) {
                i2 = 1000000;
            } else {
                i2 = 250000;
            }
            if (i != -1) {
                RoundingMode roundingMode2 = RoundingMode.CEILING;
                iB = ta20.B(i, 8);
            } else {
                iA2 = fos.A(iIntValue2);
                if (iA2 != -2147483647) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                ln1.F(z8);
                iB = iA2;
            }
            z4 = true;
            iE = j62.E((((long) i2) * ((long) iB)) / 1000000);
        }
        int iMax2 = (((Math.max(minBufferSize, (int) (((double) iE) * d)) + iT) - 1) / iT) * iT;
        hd2 hd2Var2 = new hd2();
        pc2 pc2Var3 = pc2.c;
        hd2Var2.i = -1;
        hd2Var2.b = i4;
        hd2Var2.c = iIntValue;
        hd2Var2.a = iIntValue2;
        hd2Var2.f = iMax2;
        hd2Var2.h = fd2Var.e;
        hd2Var2.g = pc2Var;
        z5 = z4;
        if (c == z5) {
            z6 = z5;
        } else {
            z6 = false;
        }
        hd2Var2.e = z6;
        hd2Var2.d = fd2Var.g;
        hd2Var2.j = z2;
        hd2Var2.k = z;
        hd2Var2.i = fd2Var.f;
        return new id2(hd2Var2);
    }

    public final void d() {
        fww fwwVar;
        q7c q7cVar = this.e;
        if (q7cVar != null) {
            q7cVar.e();
        }
        ps00 ps00Var = this.h;
        if (ps00Var != null) {
            Context context = (Context) ps00Var.b;
            if (ps00Var.a) {
                ps00Var.i = null;
                cd2.u(context).unregisterAudioDeviceCallback((uc2) ps00Var.e);
                if (Build.VERSION.SDK_INT >= 32 && (fwwVar = (fww) ps00Var.h) != null) {
                    fwwVar.e();
                    ps00Var.h = null;
                }
                context.unregisterReceiver((fl1) ps00Var.f);
                vc2 vc2Var = (vc2) ps00Var.g;
                if (vc2Var != null) {
                    vc2Var.b.unregisterContentObserver(vc2Var);
                }
                ps00Var.a = false;
            }
        }
    }

    public final void e(fd2 fd2Var) {
        Context context;
        tc2 tc2VarB;
        AudioDeviceInfo audioDeviceInfo = fd2Var.c;
        pc2 pc2Var = fd2Var.b;
        f();
        ps00 ps00Var = this.h;
        if (ps00Var == null && (context = this.a) != null) {
            byte b = 11;
            pe peVar = new pe(this, b);
            ps00 ps00Var2 = new ps00();
            Context applicationContext = context.getApplicationContext();
            ps00Var2.b = applicationContext;
            ps00Var2.c = peVar;
            ps00Var2.k = pc2Var;
            ps00Var2.j = audioDeviceInfo;
            Handler handler = new Handler(va20.x(), null);
            ps00Var2.d = handler;
            ps00Var2.e = new uc2(ps00Var2, (byte) 0);
            ps00Var2.f = new fl1(ps00Var2, (byte) 1);
            cqs cqsVar = tc2.e;
            String str = Build.MANUFACTURER;
            Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
            ps00Var2.g = uriFor != null ? new vc2(ps00Var2, handler, applicationContext.getContentResolver(), uriFor, (byte) 0) : null;
            this.h = ps00Var2;
            Handler handler2 = (Handler) ps00Var2.d;
            Context context2 = (Context) ps00Var2.b;
            if (ps00Var2.a) {
                tc2VarB = (tc2) ps00Var2.i;
                tc2VarB.getClass();
            } else {
                ps00Var2.a = true;
                vc2 vc2Var = (vc2) ps00Var2.g;
                if (vc2Var != null) {
                    vc2Var.b.registerContentObserver(vc2Var.c, false, vc2Var);
                }
                cd2.u(context2).registerAudioDeviceCallback((uc2) ps00Var2.e, handler2);
                if (Build.VERSION.SDK_INT >= 32 && ((fww) ps00Var2.h) == null) {
                    ps00Var2.h = new fww(context2, new a7(ps00Var2, b), Boolean.valueOf(va20.P(context2)));
                }
                tc2VarB = tc2.b(context2, context2.registerReceiver((fl1) ps00Var2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler2), (pc2) ps00Var2.k, (AudioDeviceInfo) ps00Var2.j, ps00Var2.f());
                ps00Var2.i = tc2VarB;
            }
            this.g = tc2VarB;
        } else if (ps00Var != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) ps00Var.j)) {
                ps00Var.j = audioDeviceInfo;
                Context context3 = (Context) ps00Var.b;
                pc2 pc2Var2 = (pc2) ps00Var.k;
                List listF = ps00Var.f();
                cqs cqsVar2 = tc2.e;
                ps00Var.h(tc2.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), pc2Var2, audioDeviceInfo, listF));
            }
            ps00 ps00Var3 = this.h;
            if (!Objects.equals(pc2Var, (pc2) ps00Var3.k)) {
                ps00Var3.k = pc2Var;
                Context context4 = (Context) ps00Var3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) ps00Var3.j;
                List listF2 = ps00Var3.f();
                cqs cqsVar3 = tc2.e;
                ps00Var3.h(tc2.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), pc2Var, audioDeviceInfo2, listF2));
            }
        }
        this.g.getClass();
    }

    public final void f() {
        if (this.a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.i;
        boolean z = looper == null || looper == looperMyLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null";
        if (z) {
            this.i = looperMyLooper;
        } else {
            k530.f(mcj.Z("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
