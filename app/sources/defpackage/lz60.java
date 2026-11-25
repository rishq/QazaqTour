package defpackage;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lz60 {
    public long A;
    public boolean B;
    public long C;
    public long D;
    public we50 E;
    public final w030 a;
    public final long[] b;
    public AudioTrack c;
    public int d;
    public iz60 e;
    public int f;
    public long g;
    public float h;
    public boolean i;
    public long j;
    public long k;
    public Method l;
    public long m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public long r;
    public long s;
    public int t;
    public int u;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;

    public lz60(w030 w030Var) {
        this.a = w030Var;
        try {
            this.l = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.b = new long[10];
        this.E = we50.a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026a  */
    /* JADX WARN: Code duplicated, block: B:102:0x026e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0279  */
    /* JADX WARN: Code duplicated, block: B:105:0x0284  */
    /* JADX WARN: Code duplicated, block: B:108:0x0291  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:114:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:121:0x02da  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f0 A[Catch: Exception -> 0x0227, TryCatch #0 {Exception -> 0x0227, blocks: (B:85:0x01ec, B:87:0x01f0, B:89:0x0210, B:90:0x0226), top: B:129:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0210 A[Catch: Exception -> 0x0227, TryCatch #0 {Exception -> 0x0227, blocks: (B:85:0x01ec, B:87:0x01f0, B:89:0x0210, B:90:0x0226), top: B:129:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0226 A[Catch: Exception -> 0x0227, TRY_LEAVE, TryCatch #0 {Exception -> 0x0227, blocks: (B:85:0x01ec, B:87:0x01f0, B:89:0x0210, B:90:0x0226), top: B:129:0x01ec }] */
    /* JADX WARN: Code duplicated, block: B:96:0x024b  */
    /* JADX WARN: Code duplicated, block: B:97:0x024d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0250  */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x0210, please report this as an issue */
    public final long a(boolean z) {
        long j;
        float f;
        lz60 lz60Var;
        boolean z2;
        long jNanoTime;
        iz60 iz60Var;
        yz30 yz30Var;
        boolean z3;
        long jS;
        long j2;
        float f2;
        long jW;
        long jCurrentTimeMillis;
        ym60 ym60Var;
        ir30 ir30Var;
        Handler handler;
        boolean timestamp;
        long j3;
        long j4;
        long j5;
        Method method;
        AudioTrack audioTrack;
        long jMax;
        o070 o070Var = (o070) this.a.c;
        AudioTrack audioTrack2 = this.c;
        audioTrack2.getClass();
        if (audioTrack2.getPlayState() == 3) {
            this.E.getClass();
            long jNanoTime2 = System.nanoTime() / 1000;
            if (jNanoTime2 - this.k >= 30000) {
                long jU = vi50.u(this.f, d());
                if (jU != 0) {
                    int i = this.t;
                    f = 1.0f;
                    float f3 = this.h;
                    if (f3 != 1.0f) {
                        jU = Math.round(jU / ((double) f3));
                    }
                    long[] jArr = this.b;
                    jArr[i] = jU - jNanoTime2;
                    this.t = (this.t + 1) % 10;
                    int i2 = this.u;
                    if (i2 < 10) {
                        this.u = i2 + 1;
                    }
                    this.k = jNanoTime2;
                    this.j = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = this.u;
                        if (i3 >= i4) {
                            break;
                        }
                        this.j = (jArr[i3] / ((long) i4)) + this.j;
                        i3++;
                    }
                } else {
                    j = 1000;
                }
            } else {
                f = 1.0f;
            }
            iz60 iz60Var2 = this.e;
            iz60Var2.getClass();
            yz30 yz30Var2 = iz60Var2.a;
            if (jNanoTime2 - iz60Var2.e < iz60Var2.d) {
                timestamp = false;
                j3 = 500000;
            } else {
                iz60Var2.e = jNanoTime2;
                AudioTrack audioTrack3 = (AudioTrack) yz30Var2.d;
                AudioTimestamp audioTimestamp = (AudioTimestamp) yz30Var2.e;
                timestamp = audioTrack3.getTimestamp(audioTimestamp);
                if (timestamp) {
                    j3 = 500000;
                    long j6 = audioTimestamp.framePosition;
                    if (yz30Var2.b > j6) {
                        yz30Var2.a++;
                    }
                    yz30Var2.b = j6;
                    yz30Var2.c = j6 + (yz30Var2.a << 32);
                } else {
                    j3 = 500000;
                }
                byte b = iz60Var2.b;
                if (b == 0) {
                    if (timestamp) {
                        if (audioTimestamp.nanoTime / 1000 >= iz60Var2.c) {
                            iz60Var2.f = yz30Var2.c;
                            iz60Var2.a(1);
                            timestamp = true;
                        }
                    } else if (jNanoTime2 - iz60Var2.c > j3) {
                        iz60Var2.a(3);
                    }
                    timestamp = false;
                } else if (b != 1) {
                    if (b != 2) {
                        if (b == 3) {
                            if (timestamp) {
                                iz60Var2.a(0);
                                timestamp = true;
                            } else {
                                timestamp = false;
                            }
                        }
                        lz60Var.E.getClass();
                        jNanoTime = System.nanoTime() / j;
                        iz60Var = lz60Var.e;
                        iz60Var.getClass();
                        yz30Var = iz60Var.a;
                        if (iz60Var.b == 2) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (z3) {
                            jS = vi50.s(jNanoTime - (((AudioTimestamp) yz30Var.e).nanoTime / j), lz60Var.h) + vi50.u(lz60Var.f, yz30Var.c);
                        } else {
                            if (lz60Var.u == 0) {
                                jS = vi50.u(lz60Var.f, lz60Var.d());
                            } else {
                                jS = vi50.s(lz60Var.j + jNanoTime, lz60Var.h);
                            }
                            if (!z) {
                                jS = Math.max(0L, jS - lz60Var.m);
                            }
                        }
                        if (lz60Var.B != z3) {
                            lz60Var.D = lz60Var.A;
                            lz60Var.C = lz60Var.z;
                        }
                        j2 = jNanoTime - lz60Var.D;
                        if (j2 < 1000000) {
                            long jS2 = vi50.s(j2, lz60Var.h) + lz60Var.C;
                            long j7 = (j2 * j) / 1000000;
                            jS = (((j - j7) * jS2) + (jS * j7)) / j;
                        }
                        if (!lz60Var.i && jS > lz60Var.z && audioTrack2.getPlayState() == 3) {
                            lz60Var.i = true;
                            long j8 = jS - lz60Var.z;
                            f2 = lz60Var.h;
                            jW = vi50.w(j8);
                            if (f2 != f) {
                                jW = Math.round(jW / ((double) f2));
                            }
                            lz60Var.E.getClass();
                            jCurrentTimeMillis = System.currentTimeMillis() - vi50.w(jW);
                            ym60Var = o070Var.l;
                            if (ym60Var != null && (handler = (ir30Var = ((q070) ym60Var.c).V1).a) != null) {
                                handler.post(new hy60(ir30Var, jCurrentTimeMillis));
                            }
                        }
                        lz60Var.A = jNanoTime;
                        lz60Var.z = jS;
                        lz60Var.B = z3;
                        return jS;
                    }
                    if (timestamp) {
                        timestamp = true;
                    } else {
                        iz60Var2.a(0);
                        timestamp = false;
                    }
                } else if (timestamp) {
                    if (yz30Var2.c > iz60Var2.f) {
                        iz60Var2.a(2);
                    }
                    timestamp = true;
                } else {
                    iz60Var2.a(0);
                    timestamp = false;
                }
            }
            if (timestamp) {
                long j9 = ((AudioTimestamp) yz30Var2.e).nanoTime / 1000;
                long j10 = yz30Var2.c;
                j4 = 5000000;
                j = 1000;
                long jU2 = vi50.u(this.f, d());
                if (Math.abs(j9 - jNanoTime2) > 5000000) {
                    long jA = o070Var.a();
                    long jB = o070Var.b();
                    StringBuilder sbP = fbu.p(j10, "Spurious audio timestamp (system clock mismatch): ", ", ");
                    sbP.append(j9);
                    u.B(jNanoTime2, ", ", ", ", sbP);
                    sbP.append(jU2);
                    u.B(jA, ", ", ", ", sbP);
                    sbP.append(jB);
                    uwm.T("DefaultAudioSink", sbP.toString());
                    iz60Var2.a(4);
                    j5 = jNanoTime2;
                } else {
                    audioTrack2 = audioTrack2;
                    j5 = jNanoTime2;
                    if (Math.abs(vi50.u(this.f, j10) - jU2) > 5000000) {
                        long jA2 = o070Var.a();
                        o070Var = o070Var;
                        long jB2 = o070Var.b();
                        StringBuilder sbP2 = fbu.p(j10, "Spurious audio timestamp (frame position mismatch): ", ", ");
                        sbP2.append(j9);
                        u.B(j5, ", ", ", ", sbP2);
                        sbP2.append(jU2);
                        u.B(jA2, ", ", ", ", sbP2);
                        sbP2.append(jB2);
                        uwm.T("DefaultAudioSink", sbP2.toString());
                        iz60Var2.a(4);
                    } else {
                        o070Var = o070Var;
                        if (iz60Var2.b == 4) {
                            z2 = false;
                            iz60Var2.a(0);
                        }
                        lz60Var = this;
                    }
                    z2 = false;
                    lz60Var = this;
                }
                if (lz60Var.o && (method = lz60Var.l) != null && j5 - lz60Var.p >= j3) {
                    try {
                        audioTrack = lz60Var.c;
                        if (audioTrack != null) {
                            throw null;
                        }
                        Integer num = (Integer) method.invoke(audioTrack, null);
                        int i5 = vi50.a;
                        long jIntValue = (((long) num.intValue()) * j) - lz60Var.g;
                        lz60Var.m = jIntValue;
                        jMax = Math.max(jIntValue, 0L);
                        lz60Var.m = jMax;
                        if (jMax > j4) {
                            uwm.T("DefaultAudioSink", "Ignoring impossibly large audio latency: " + jMax);
                            lz60Var.m = 0L;
                        }
                        lz60Var.p = j5;
                    } catch (Exception unused) {
                        lz60Var.l = null;
                    }
                }
                lz60Var.E.getClass();
                jNanoTime = System.nanoTime() / j;
                iz60Var = lz60Var.e;
                iz60Var.getClass();
                yz30Var = iz60Var.a;
                if (iz60Var.b == 2) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    jS = vi50.s(jNanoTime - (((AudioTimestamp) yz30Var.e).nanoTime / j), lz60Var.h) + vi50.u(lz60Var.f, yz30Var.c);
                } else {
                    if (lz60Var.u == 0) {
                        jS = vi50.u(lz60Var.f, lz60Var.d());
                    } else {
                        jS = vi50.s(lz60Var.j + jNanoTime, lz60Var.h);
                    }
                    if (!z) {
                        jS = Math.max(0L, jS - lz60Var.m);
                    }
                }
                if (lz60Var.B != z3) {
                    lz60Var.D = lz60Var.A;
                    lz60Var.C = lz60Var.z;
                }
                j2 = jNanoTime - lz60Var.D;
                if (j2 < 1000000) {
                    long jS3 = vi50.s(j2, lz60Var.h) + lz60Var.C;
                    long j11 = (j2 * j) / 1000000;
                    jS = (((j - j11) * jS3) + (jS * j11)) / j;
                }
                if (!lz60Var.i) {
                    lz60Var.i = true;
                    long j12 = jS - lz60Var.z;
                    f2 = lz60Var.h;
                    jW = vi50.w(j12);
                    if (f2 != f) {
                        jW = Math.round(jW / ((double) f2));
                    }
                    lz60Var.E.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis() - vi50.w(jW);
                    ym60Var = o070Var.l;
                    if (ym60Var != null) {
                        handler.post(new hy60(ir30Var, jCurrentTimeMillis));
                    }
                }
                lz60Var.A = jNanoTime;
                lz60Var.z = jS;
                lz60Var.B = z3;
                return jS;
            }
            j5 = jNanoTime2;
            j = 1000;
            j4 = 5000000;
            lz60Var = this;
            z2 = false;
            if (lz60Var.o) {
                audioTrack = lz60Var.c;
                if (audioTrack != null) {
                    throw null;
                }
                Integer num2 = (Integer) method.invoke(audioTrack, null);
                int i6 = vi50.a;
                long jIntValue2 = (((long) num2.intValue()) * j) - lz60Var.g;
                lz60Var.m = jIntValue2;
                jMax = Math.max(jIntValue2, 0L);
                lz60Var.m = jMax;
                if (jMax > j4) {
                    uwm.T("DefaultAudioSink", "Ignoring impossibly large audio latency: " + jMax);
                    lz60Var.m = 0L;
                }
                lz60Var.p = j5;
            }
            lz60Var.E.getClass();
            jNanoTime = System.nanoTime() / j;
            iz60Var = lz60Var.e;
            iz60Var.getClass();
            yz30Var = iz60Var.a;
            if (iz60Var.b == 2) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (z3) {
                jS = vi50.s(jNanoTime - (((AudioTimestamp) yz30Var.e).nanoTime / j), lz60Var.h) + vi50.u(lz60Var.f, yz30Var.c);
            } else {
                if (lz60Var.u == 0) {
                    jS = vi50.u(lz60Var.f, lz60Var.d());
                } else {
                    jS = vi50.s(lz60Var.j + jNanoTime, lz60Var.h);
                }
                if (!z) {
                    jS = Math.max(0L, jS - lz60Var.m);
                }
            }
            if (lz60Var.B != z3) {
                lz60Var.D = lz60Var.A;
                lz60Var.C = lz60Var.z;
            }
            j2 = jNanoTime - lz60Var.D;
            if (j2 < 1000000) {
                long jS4 = vi50.s(j2, lz60Var.h) + lz60Var.C;
                long j13 = (j2 * j) / 1000000;
                jS = (((j - j13) * jS4) + (jS * j13)) / j;
            }
            if (!lz60Var.i) {
                lz60Var.i = true;
                long j14 = jS - lz60Var.z;
                f2 = lz60Var.h;
                jW = vi50.w(j14);
                if (f2 != f) {
                    jW = Math.round(jW / ((double) f2));
                }
                lz60Var.E.getClass();
                jCurrentTimeMillis = System.currentTimeMillis() - vi50.w(jW);
                ym60Var = o070Var.l;
                if (ym60Var != null) {
                    handler.post(new hy60(ir30Var, jCurrentTimeMillis));
                }
            }
            lz60Var.A = jNanoTime;
            lz60Var.z = jS;
            lz60Var.B = z3;
            return jS;
        }
        j = 1000;
        f = 1.0f;
        lz60Var = this;
        z2 = false;
        lz60Var.E.getClass();
        jNanoTime = System.nanoTime() / j;
        iz60Var = lz60Var.e;
        iz60Var.getClass();
        yz30Var = iz60Var.a;
        if (iz60Var.b == 2) {
            z3 = true;
        } else {
            z3 = z2;
        }
        if (z3) {
            jS = vi50.s(jNanoTime - (((AudioTimestamp) yz30Var.e).nanoTime / j), lz60Var.h) + vi50.u(lz60Var.f, yz30Var.c);
        } else {
            if (lz60Var.u == 0) {
                jS = vi50.u(lz60Var.f, lz60Var.d());
            } else {
                jS = vi50.s(lz60Var.j + jNanoTime, lz60Var.h);
            }
            if (!z) {
                jS = Math.max(0L, jS - lz60Var.m);
            }
        }
        if (lz60Var.B != z3) {
            lz60Var.D = lz60Var.A;
            lz60Var.C = lz60Var.z;
        }
        j2 = jNanoTime - lz60Var.D;
        if (j2 < 1000000) {
            long jS5 = vi50.s(j2, lz60Var.h) + lz60Var.C;
            long j15 = (j2 * j) / 1000000;
            jS = (((j - j15) * jS5) + (jS * j15)) / j;
        }
        if (!lz60Var.i) {
            lz60Var.i = true;
            long j16 = jS - lz60Var.z;
            f2 = lz60Var.h;
            jW = vi50.w(j16);
            if (f2 != f) {
                jW = Math.round(jW / ((double) f2));
            }
            lz60Var.E.getClass();
            jCurrentTimeMillis = System.currentTimeMillis() - vi50.w(jW);
            ym60Var = o070Var.l;
            if (ym60Var != null) {
                handler.post(new hy60(ir30Var, jCurrentTimeMillis));
            }
        }
        lz60Var.A = jNanoTime;
        lz60Var.z = jS;
        lz60Var.B = z3;
        return jS;
    }

    public final void b(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        long jU;
        this.c = audioTrack;
        this.d = i3;
        this.e = new iz60(audioTrack);
        this.f = audioTrack.getSampleRate();
        if (z) {
            int i4 = vi50.a;
        }
        boolean zC = vi50.c(i);
        this.o = zC;
        if (zC) {
            jU = vi50.u(this.f, i3 / i2);
        } else {
            jU = -9223372036854775807L;
        }
        this.g = jU;
        this.r = 0L;
        this.s = 0L;
        this.n = false;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.p = 0L;
        this.m = 0L;
        this.h = 1.0f;
    }

    public final boolean c(long j) {
        if (this.v == -9223372036854775807L) {
            long jA = a(false);
            int i = this.f;
            int i2 = vi50.a;
            if (j > vi50.v(jA, i, 1000000L, RoundingMode.UP)) {
                return true;
            }
        } else if (j > d()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    public final long d() {
        this.E.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.v != -9223372036854775807L) {
            AudioTrack audioTrack = this.c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2) {
                return this.x;
            }
            return Math.min(this.y, this.x + vi50.v(vi50.s(vi50.t(jElapsedRealtime) - this.v, this.h), this.f, 1000000L, RoundingMode.UP));
        }
        if (jElapsedRealtime - this.q >= 5) {
            AudioTrack audioTrack2 = this.c;
            audioTrack2.getClass();
            int playState = audioTrack2.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack2.getPlaybackHeadPosition()) & 4294967295L;
                if (vi50.a > 29) {
                    if (this.r > playbackHeadPosition) {
                        this.s++;
                    }
                    this.r = playbackHeadPosition;
                } else {
                    if (playbackHeadPosition == 0) {
                        if (this.r <= 0 || playState != 3) {
                            playbackHeadPosition = 0;
                        } else if (this.w == -9223372036854775807L) {
                            this.w = jElapsedRealtime;
                        }
                    }
                    this.w = -9223372036854775807L;
                    if (this.r > playbackHeadPosition) {
                        this.s++;
                    }
                    this.r = playbackHeadPosition;
                }
            }
            this.q = jElapsedRealtime;
        }
        return this.r + (this.s << 32);
    }
}
