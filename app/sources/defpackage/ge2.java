package defpackage;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import androidx.media3.exoplayer.audio.AudioOutput$WriteException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ge2 {
    public static final Object p = new Object();
    public static ScheduledExecutorService q;
    public static int r;
    public final AudioTrack a;
    public final id2 b;
    public final pxm c;
    public n640 d;
    public final je2 e;
    public final boolean f;
    public final int g;
    public final fe2 h;
    public final q7c i = new q7c(Thread.currentThread());
    public boolean j;
    public long k;
    public long l;
    public long m;
    public int n;
    public int o;

    public ge2(AudioTrack audioTrack, id2 id2Var, pxm pxmVar, h3y h3yVar) {
        int iT;
        this.a = audioTrack;
        this.b = id2Var;
        this.c = pxmVar;
        int i = id2Var.a;
        boolean zM = va20.M(i);
        this.f = zM;
        if (zM) {
            iT = va20.t(i) * Integer.bitCount(id2Var.c);
            this.g = iT;
        } else {
            iT = -1;
            this.g = -1;
        }
        this.e = new je2(new owm((Object) this, (byte) 6), h3yVar, audioTrack, id2Var.a, iT, id2Var.f);
        if (pxmVar != null) {
            this.d = new n640(audioTrack, pxmVar);
        }
        this.h = c() ? new fe2(this) : null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:101:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:103:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00df  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x0114  */
    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:48:0x012c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0132  */
    /* JADX WARN: Code duplicated, block: B:51:0x013e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0147  */
    /* JADX WARN: Code duplicated, block: B:54:0x0157  */
    /* JADX WARN: Code duplicated, block: B:56:0x015f  */
    /* JADX WARN: Code duplicated, block: B:58:0x018b  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x021a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0223  */
    /* JADX WARN: Code duplicated, block: B:65:0x0228  */
    /* JADX WARN: Code duplicated, block: B:69:0x0235  */
    /* JADX WARN: Code duplicated, block: B:71:0x0239  */
    /* JADX WARN: Code duplicated, block: B:73:0x023c  */
    /* JADX WARN: Code duplicated, block: B:75:0x023f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0243  */
    /* JADX WARN: Code duplicated, block: B:79:0x0249 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x024b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0251  */
    /* JADX WARN: Code duplicated, block: B:83:0x0254  */
    /* JADX WARN: Code duplicated, block: B:84:0x0259 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x025b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0264  */
    /* JADX WARN: Code duplicated, block: B:90:0x028f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0294  */
    /* JADX WARN: Code duplicated, block: B:93:0x029e  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:96:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b9  */
    public final long a() {
        h3y h3yVar;
        AudioTrack audioTrack;
        long j;
        je2 je2Var;
        long jB;
        byte b;
        long j2;
        String str;
        long j3;
        boolean z;
        float f;
        long jB2;
        zd2 zd2Var;
        zd2 zd2Var2;
        int i;
        AudioTimestamp audioTimestamp;
        boolean timestamp;
        boolean z2;
        AudioTimestamp audioTimestamp2;
        zd2 zd2Var3;
        byte b2;
        byte b3;
        AudioTimestamp audioTimestamp3;
        long j4;
        long j5;
        long j6;
        zd2 zd2Var4;
        owm owmVar;
        long j7;
        long jV;
        long j8;
        long j9;
        Method method;
        long jB3 = b();
        je2 je2Var2 = this.e;
        h3y h3yVar2 = je2Var2.b;
        int i2 = je2Var2.e;
        ae2 ae2Var = je2Var2.h;
        AudioTrack audioTrack2 = je2Var2.d;
        if (audioTrack2.getPlayState() == 3) {
            long[] jArr = je2Var2.c;
            h3yVar2.getClass();
            j = 1000;
            long jNanoTime = System.nanoTime() / 1000;
            if (jNanoTime - je2Var2.l >= 30000) {
                long jV2 = va20.V(i2, je2Var2.a());
                if (jV2 == 0) {
                    jB3 = jB3;
                    je2Var2 = je2Var2;
                    h3yVar = h3yVar2;
                    i2 = i2;
                    audioTrack = audioTrack2;
                } else {
                    jArr[je2Var2.s] = va20.E(jV2, je2Var2.i) - jNanoTime;
                    je2Var2.s = (je2Var2.s + 1) % 10;
                    int i3 = je2Var2.t;
                    if (i3 < 10) {
                        je2Var2.t = i3 + 1;
                    }
                    je2Var2.l = jNanoTime;
                    je2Var2.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = je2Var2.t;
                        if (i4 >= i5) {
                            break;
                        }
                        je2Var2.k = (jArr[i4] / ((long) i5)) + je2Var2.k;
                        i4++;
                    }
                    j2 = je2Var2.n;
                    if (je2Var2.g || (method = je2Var2.m) == null) {
                        str = "AudioTrackAudioOutput";
                        j3 = 500000;
                    } else {
                        j3 = 500000;
                        if (jNanoTime - je2Var2.o >= 500000) {
                            try {
                                Integer num = (Integer) method.invoke(audioTrack2, null);
                                String str2 = va20.a;
                                long jIntValue = (((long) num.intValue()) * 1000) - je2Var2.f;
                                je2Var2.n = jIntValue;
                                str = "AudioTrackAudioOutput";
                                try {
                                    long jMax = Math.max(jIntValue, 0L);
                                    je2Var2.n = jMax;
                                    if (jMax > 10000000) {
                                        sm30.I(str, "Ignoring impossibly large audio latency: " + jMax);
                                        je2Var2.n = 0L;
                                    }
                                } catch (Exception unused) {
                                    je2Var2.m = null;
                                }
                            } catch (Exception unused2) {
                                str = "AudioTrackAudioOutput";
                            }
                            je2Var2.o = jNanoTime;
                        } else {
                            str = "AudioTrackAudioOutput";
                        }
                    }
                    if (j2 != je2Var2.n) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f = je2Var2.i;
                    jB2 = je2Var2.b(jNanoTime);
                    zd2Var = ae2Var.a;
                    zd2Var2 = ae2Var.a;
                    h3yVar = h3yVar2;
                    i = ae2Var.b;
                    audioTrack = audioTrack2;
                    if (!z || jNanoTime - ae2Var.g >= ae2Var.f) {
                        ae2Var.g = jNanoTime;
                        AudioTrack audioTrack3 = zd2Var.a;
                        audioTimestamp = zd2Var.b;
                        timestamp = audioTrack3.getTimestamp(audioTimestamp);
                        if (timestamp) {
                            j8 = audioTimestamp.framePosition;
                            j9 = zd2Var.d;
                            if (j9 > j8) {
                                z2 = timestamp;
                                if (zd2Var.f) {
                                    zd2Var.g += j9;
                                    zd2Var.f = false;
                                } else {
                                    zd2Var.c++;
                                }
                            } else {
                                z2 = timestamp;
                            }
                            zd2Var.d = j8;
                            zd2Var.e = j8 + zd2Var.g + (zd2Var.c << 32);
                        } else {
                            z2 = timestamp;
                        }
                        if (z2) {
                            owmVar = ae2Var.c;
                            j7 = audioTimestamp.nanoTime / 1000;
                            audioTimestamp2 = audioTimestamp;
                            jV = va20.V(i, zd2Var2.e) + va20.C(jNanoTime - (zd2Var2.b.nanoTime / 1000), f);
                            if (Math.abs(j7 - jNanoTime) > 5000000) {
                                long j10 = zd2Var.e;
                                owmVar.getClass();
                                StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                                sb.append(j10);
                                sb.append(", ");
                                sb.append(j7);
                                u.B(jNanoTime, ", ", ", ", sb);
                                sb.append(jB2);
                                sb.append(", ");
                                sb.append(((ge2) owmVar.c).b());
                                String string = sb.toString();
                                HashSet hashSet = iqk.a;
                                sm30.I(str, string);
                                ae2Var.a(4);
                            } else {
                                i2 = i2;
                                if (Math.abs(jV - jB2) > 5000000) {
                                    long j11 = zd2Var.e;
                                    owmVar.getClass();
                                    je2Var2 = je2Var2;
                                    zd2Var3 = zd2Var2;
                                    StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                                    sb2.append(j11);
                                    sb2.append(", ");
                                    sb2.append(j7);
                                    u.B(jNanoTime, ", ", ", ", sb2);
                                    sb2.append(jB2);
                                    sb2.append(", ");
                                    sb2.append(((ge2) owmVar.c).b());
                                    String string2 = sb2.toString();
                                    HashSet hashSet2 = iqk.a;
                                    sm30.I(str, string2);
                                    b2 = 4;
                                    ae2Var.a(4);
                                } else {
                                    je2Var2 = je2Var2;
                                    zd2Var3 = zd2Var2;
                                    b2 = 4;
                                    if (ae2Var.d == 4) {
                                        ae2Var.a(0);
                                    }
                                }
                            }
                            b3 = ae2Var.d;
                            if (b3 != 0) {
                                audioTimestamp3 = audioTimestamp2;
                                if (z2) {
                                    j4 = audioTimestamp3.nanoTime;
                                    if (j4 / 1000 >= ae2Var.e) {
                                        ae2Var.h = zd2Var.e;
                                        ae2Var.i = j4 / 1000;
                                        ae2Var.a(1);
                                    }
                                } else if (jNanoTime - ae2Var.e > j3) {
                                    ae2Var.a(3);
                                }
                            } else if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 != 3) {
                                        if (b3 != b2) {
                                            ea20.q();
                                            return 0L;
                                        }
                                    } else if (z2) {
                                        ae2Var.a(0);
                                    }
                                } else if (!z2) {
                                    ae2Var.a(0);
                                }
                            } else if (z2) {
                                j5 = zd2Var.e;
                                j6 = ae2Var.h;
                                if (j5 <= j6) {
                                    zd2Var4 = zd2Var3;
                                    if (Math.abs((va20.C(jNanoTime - (zd2Var4.b.nanoTime / 1000), f) + va20.V(i, zd2Var4.e)) - (va20.C(jNanoTime - ae2Var.i, f) + va20.V(i, j6))) < 1000) {
                                        ae2Var.a(2);
                                    } else if (jNanoTime - ae2Var.e > 2000000) {
                                        ae2Var.a(3);
                                    } else {
                                        ae2Var.h = zd2Var.e;
                                        ae2Var.i = audioTimestamp2.nanoTime / 1000;
                                    }
                                } else if (jNanoTime - ae2Var.e > 2000000) {
                                    ae2Var.a(3);
                                } else {
                                    ae2Var.h = zd2Var.e;
                                    ae2Var.i = audioTimestamp2.nanoTime / 1000;
                                }
                            } else {
                                ae2Var.a(0);
                            }
                        } else {
                            audioTimestamp2 = audioTimestamp;
                        }
                        zd2Var3 = zd2Var2;
                        b2 = 4;
                        b3 = ae2Var.d;
                        if (b3 != 0) {
                            audioTimestamp3 = audioTimestamp2;
                            if (z2) {
                                j4 = audioTimestamp3.nanoTime;
                                if (j4 / 1000 >= ae2Var.e) {
                                    ae2Var.h = zd2Var.e;
                                    ae2Var.i = j4 / 1000;
                                    ae2Var.a(1);
                                }
                            } else if (jNanoTime - ae2Var.e > j3) {
                                ae2Var.a(3);
                            }
                        } else if (b3 != 1) {
                            if (b3 != 2) {
                                if (b3 != 3) {
                                    if (b3 != b2) {
                                        ea20.q();
                                        return 0L;
                                    }
                                } else if (z2) {
                                    ae2Var.a(0);
                                }
                            } else if (!z2) {
                                ae2Var.a(0);
                            }
                        } else if (z2) {
                            j5 = zd2Var.e;
                            j6 = ae2Var.h;
                            if (j5 <= j6) {
                                zd2Var4 = zd2Var3;
                                if (Math.abs((va20.C(jNanoTime - (zd2Var4.b.nanoTime / 1000), f) + va20.V(i, zd2Var4.e)) - (va20.C(jNanoTime - ae2Var.i, f) + va20.V(i, j6))) < 1000) {
                                    ae2Var.a(2);
                                } else if (jNanoTime - ae2Var.e > 2000000) {
                                    ae2Var.a(3);
                                } else {
                                    ae2Var.h = zd2Var.e;
                                    ae2Var.i = audioTimestamp2.nanoTime / 1000;
                                }
                            } else if (jNanoTime - ae2Var.e > 2000000) {
                                ae2Var.a(3);
                            } else {
                                ae2Var.h = zd2Var.e;
                                ae2Var.i = audioTimestamp2.nanoTime / 1000;
                            }
                        } else {
                            ae2Var.a(0);
                        }
                    } else {
                        jB3 = jB3;
                        je2Var2 = je2Var2;
                        i2 = i2;
                    }
                }
            } else {
                j2 = je2Var2.n;
                if (je2Var2.g) {
                    str = "AudioTrackAudioOutput";
                    j3 = 500000;
                } else {
                    str = "AudioTrackAudioOutput";
                    j3 = 500000;
                }
                if (j2 != je2Var2.n) {
                    z = true;
                } else {
                    z = false;
                }
                f = je2Var2.i;
                jB2 = je2Var2.b(jNanoTime);
                zd2Var = ae2Var.a;
                zd2Var2 = ae2Var.a;
                h3yVar = h3yVar2;
                i = ae2Var.b;
                audioTrack = audioTrack2;
                if (z) {
                    ae2Var.g = jNanoTime;
                    AudioTrack audioTrack4 = zd2Var.a;
                    audioTimestamp = zd2Var.b;
                    timestamp = audioTrack4.getTimestamp(audioTimestamp);
                    if (timestamp) {
                        j8 = audioTimestamp.framePosition;
                        j9 = zd2Var.d;
                        if (j9 > j8) {
                            z2 = timestamp;
                            if (zd2Var.f) {
                                zd2Var.g += j9;
                                zd2Var.f = false;
                            } else {
                                zd2Var.c++;
                            }
                        } else {
                            z2 = timestamp;
                        }
                        zd2Var.d = j8;
                        zd2Var.e = j8 + zd2Var.g + (zd2Var.c << 32);
                    } else {
                        z2 = timestamp;
                    }
                    if (z2) {
                        owmVar = ae2Var.c;
                        j7 = audioTimestamp.nanoTime / 1000;
                        audioTimestamp2 = audioTimestamp;
                        jV = va20.V(i, zd2Var2.e) + va20.C(jNanoTime - (zd2Var2.b.nanoTime / 1000), f);
                        if (Math.abs(j7 - jNanoTime) > 5000000) {
                            long j12 = zd2Var.e;
                            owmVar.getClass();
                            StringBuilder sb3 = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                            sb3.append(j12);
                            sb3.append(", ");
                            sb3.append(j7);
                            u.B(jNanoTime, ", ", ", ", sb3);
                            sb3.append(jB2);
                            sb3.append(", ");
                            sb3.append(((ge2) owmVar.c).b());
                            String string3 = sb3.toString();
                            HashSet hashSet3 = iqk.a;
                            sm30.I(str, string3);
                            ae2Var.a(4);
                        } else {
                            i2 = i2;
                            if (Math.abs(jV - jB2) > 5000000) {
                                long j13 = zd2Var.e;
                                owmVar.getClass();
                                je2Var2 = je2Var2;
                                zd2Var3 = zd2Var2;
                                StringBuilder sb4 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                                sb4.append(j13);
                                sb4.append(", ");
                                sb4.append(j7);
                                u.B(jNanoTime, ", ", ", ", sb4);
                                sb4.append(jB2);
                                sb4.append(", ");
                                sb4.append(((ge2) owmVar.c).b());
                                String string4 = sb4.toString();
                                HashSet hashSet4 = iqk.a;
                                sm30.I(str, string4);
                                b2 = 4;
                                ae2Var.a(4);
                            } else {
                                je2Var2 = je2Var2;
                                zd2Var3 = zd2Var2;
                                b2 = 4;
                                if (ae2Var.d == 4) {
                                    ae2Var.a(0);
                                }
                            }
                        }
                        b3 = ae2Var.d;
                        if (b3 != 0) {
                            audioTimestamp3 = audioTimestamp2;
                            if (z2) {
                                j4 = audioTimestamp3.nanoTime;
                                if (j4 / 1000 >= ae2Var.e) {
                                    ae2Var.h = zd2Var.e;
                                    ae2Var.i = j4 / 1000;
                                    ae2Var.a(1);
                                }
                            } else if (jNanoTime - ae2Var.e > j3) {
                                ae2Var.a(3);
                            }
                        } else if (b3 != 1) {
                            if (b3 != 2) {
                                if (b3 != 3) {
                                    if (b3 != b2) {
                                        ea20.q();
                                        return 0L;
                                    }
                                } else if (z2) {
                                    ae2Var.a(0);
                                }
                            } else if (!z2) {
                                ae2Var.a(0);
                            }
                        } else if (z2) {
                            j5 = zd2Var.e;
                            j6 = ae2Var.h;
                            if (j5 <= j6) {
                                zd2Var4 = zd2Var3;
                                if (Math.abs((va20.C(jNanoTime - (zd2Var4.b.nanoTime / 1000), f) + va20.V(i, zd2Var4.e)) - (va20.C(jNanoTime - ae2Var.i, f) + va20.V(i, j6))) < 1000) {
                                    ae2Var.a(2);
                                } else if (jNanoTime - ae2Var.e > 2000000) {
                                    ae2Var.a(3);
                                } else {
                                    ae2Var.h = zd2Var.e;
                                    ae2Var.i = audioTimestamp2.nanoTime / 1000;
                                }
                            } else if (jNanoTime - ae2Var.e > 2000000) {
                                ae2Var.a(3);
                            } else {
                                ae2Var.h = zd2Var.e;
                                ae2Var.i = audioTimestamp2.nanoTime / 1000;
                            }
                        } else {
                            ae2Var.a(0);
                        }
                    } else {
                        audioTimestamp2 = audioTimestamp;
                    }
                    zd2Var3 = zd2Var2;
                    b2 = 4;
                    b3 = ae2Var.d;
                    if (b3 != 0) {
                        audioTimestamp3 = audioTimestamp2;
                        if (z2) {
                            j4 = audioTimestamp3.nanoTime;
                            if (j4 / 1000 >= ae2Var.e) {
                                ae2Var.h = zd2Var.e;
                                ae2Var.i = j4 / 1000;
                                ae2Var.a(1);
                            }
                        } else if (jNanoTime - ae2Var.e > j3) {
                            ae2Var.a(3);
                        }
                    } else if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                if (b3 != b2) {
                                    ea20.q();
                                    return 0L;
                                }
                            } else if (z2) {
                                ae2Var.a(0);
                            }
                        } else if (!z2) {
                            ae2Var.a(0);
                        }
                    } else if (z2) {
                        j5 = zd2Var.e;
                        j6 = ae2Var.h;
                        if (j5 <= j6) {
                            zd2Var4 = zd2Var3;
                            if (Math.abs((va20.C(jNanoTime - (zd2Var4.b.nanoTime / 1000), f) + va20.V(i, zd2Var4.e)) - (va20.C(jNanoTime - ae2Var.i, f) + va20.V(i, j6))) < 1000) {
                                ae2Var.a(2);
                            } else if (jNanoTime - ae2Var.e > 2000000) {
                                ae2Var.a(3);
                            } else {
                                ae2Var.h = zd2Var.e;
                                ae2Var.i = audioTimestamp2.nanoTime / 1000;
                            }
                        } else if (jNanoTime - ae2Var.e > 2000000) {
                            ae2Var.a(3);
                        } else {
                            ae2Var.h = zd2Var.e;
                            ae2Var.i = audioTimestamp2.nanoTime / 1000;
                        }
                    } else {
                        ae2Var.a(0);
                    }
                } else {
                    ae2Var.g = jNanoTime;
                    AudioTrack audioTrack5 = zd2Var.a;
                    audioTimestamp = zd2Var.b;
                    timestamp = audioTrack5.getTimestamp(audioTimestamp);
                    if (timestamp) {
                        j8 = audioTimestamp.framePosition;
                        j9 = zd2Var.d;
                        if (j9 > j8) {
                            z2 = timestamp;
                            if (zd2Var.f) {
                                zd2Var.g += j9;
                                zd2Var.f = false;
                            } else {
                                zd2Var.c++;
                            }
                        } else {
                            z2 = timestamp;
                        }
                        zd2Var.d = j8;
                        zd2Var.e = j8 + zd2Var.g + (zd2Var.c << 32);
                    } else {
                        z2 = timestamp;
                    }
                    if (z2) {
                        owmVar = ae2Var.c;
                        j7 = audioTimestamp.nanoTime / 1000;
                        audioTimestamp2 = audioTimestamp;
                        jV = va20.V(i, zd2Var2.e) + va20.C(jNanoTime - (zd2Var2.b.nanoTime / 1000), f);
                        if (Math.abs(j7 - jNanoTime) > 5000000) {
                            long j14 = zd2Var.e;
                            owmVar.getClass();
                            StringBuilder sb5 = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                            sb5.append(j14);
                            sb5.append(", ");
                            sb5.append(j7);
                            u.B(jNanoTime, ", ", ", ", sb5);
                            sb5.append(jB2);
                            sb5.append(", ");
                            sb5.append(((ge2) owmVar.c).b());
                            String string5 = sb5.toString();
                            HashSet hashSet5 = iqk.a;
                            sm30.I(str, string5);
                            ae2Var.a(4);
                        } else {
                            i2 = i2;
                            if (Math.abs(jV - jB2) > 5000000) {
                                long j15 = zd2Var.e;
                                owmVar.getClass();
                                je2Var2 = je2Var2;
                                zd2Var3 = zd2Var2;
                                StringBuilder sb6 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                                sb6.append(j15);
                                sb6.append(", ");
                                sb6.append(j7);
                                u.B(jNanoTime, ", ", ", ", sb6);
                                sb6.append(jB2);
                                sb6.append(", ");
                                sb6.append(((ge2) owmVar.c).b());
                                String string6 = sb6.toString();
                                HashSet hashSet6 = iqk.a;
                                sm30.I(str, string6);
                                b2 = 4;
                                ae2Var.a(4);
                            } else {
                                je2Var2 = je2Var2;
                                zd2Var3 = zd2Var2;
                                b2 = 4;
                                if (ae2Var.d == 4) {
                                    ae2Var.a(0);
                                }
                            }
                        }
                        b3 = ae2Var.d;
                        if (b3 != 0) {
                            audioTimestamp3 = audioTimestamp2;
                            if (z2) {
                                j4 = audioTimestamp3.nanoTime;
                                if (j4 / 1000 >= ae2Var.e) {
                                    ae2Var.h = zd2Var.e;
                                    ae2Var.i = j4 / 1000;
                                    ae2Var.a(1);
                                }
                            } else if (jNanoTime - ae2Var.e > j3) {
                                ae2Var.a(3);
                            }
                        } else if (b3 != 1) {
                            if (b3 != 2) {
                                if (b3 != 3) {
                                    if (b3 != b2) {
                                        ea20.q();
                                        return 0L;
                                    }
                                } else if (z2) {
                                    ae2Var.a(0);
                                }
                            } else if (!z2) {
                                ae2Var.a(0);
                            }
                        } else if (z2) {
                            j5 = zd2Var.e;
                            j6 = ae2Var.h;
                            if (j5 <= j6) {
                                zd2Var4 = zd2Var3;
                                if (Math.abs((va20.C(jNanoTime - (zd2Var4.b.nanoTime / 1000), f) + va20.V(i, zd2Var4.e)) - (va20.C(jNanoTime - ae2Var.i, f) + va20.V(i, j6))) < 1000) {
                                    ae2Var.a(2);
                                } else if (jNanoTime - ae2Var.e > 2000000) {
                                    ae2Var.a(3);
                                } else {
                                    ae2Var.h = zd2Var.e;
                                    ae2Var.i = audioTimestamp2.nanoTime / 1000;
                                }
                            } else if (jNanoTime - ae2Var.e > 2000000) {
                                ae2Var.a(3);
                            } else {
                                ae2Var.h = zd2Var.e;
                                ae2Var.i = audioTimestamp2.nanoTime / 1000;
                            }
                        } else {
                            ae2Var.a(0);
                        }
                    } else {
                        audioTimestamp2 = audioTimestamp;
                    }
                    zd2Var3 = zd2Var2;
                    b2 = 4;
                    b3 = ae2Var.d;
                    if (b3 != 0) {
                        audioTimestamp3 = audioTimestamp2;
                        if (z2) {
                            j4 = audioTimestamp3.nanoTime;
                            if (j4 / 1000 >= ae2Var.e) {
                                ae2Var.h = zd2Var.e;
                                ae2Var.i = j4 / 1000;
                                ae2Var.a(1);
                            }
                        } else if (jNanoTime - ae2Var.e > j3) {
                            ae2Var.a(3);
                        }
                    } else if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                if (b3 != b2) {
                                    ea20.q();
                                    return 0L;
                                }
                            } else if (z2) {
                                ae2Var.a(0);
                            }
                        } else if (!z2) {
                            ae2Var.a(0);
                        }
                    } else if (z2) {
                        j5 = zd2Var.e;
                        j6 = ae2Var.h;
                        if (j5 <= j6) {
                            zd2Var4 = zd2Var3;
                            if (Math.abs((va20.C(jNanoTime - (zd2Var4.b.nanoTime / 1000), f) + va20.V(i, zd2Var4.e)) - (va20.C(jNanoTime - ae2Var.i, f) + va20.V(i, j6))) < 1000) {
                                ae2Var.a(2);
                            } else if (jNanoTime - ae2Var.e > 2000000) {
                                ae2Var.a(3);
                            } else {
                                ae2Var.h = zd2Var.e;
                                ae2Var.i = audioTimestamp2.nanoTime / 1000;
                            }
                        } else if (jNanoTime - ae2Var.e > 2000000) {
                            ae2Var.a(3);
                        } else {
                            ae2Var.h = zd2Var.e;
                            ae2Var.i = audioTimestamp2.nanoTime / 1000;
                        }
                    } else {
                        ae2Var.a(0);
                    }
                }
            }
        } else {
            jB3 = jB3;
            je2Var2 = je2Var2;
            h3yVar = h3yVar2;
            i2 = i2;
            audioTrack = audioTrack2;
            j = 1000;
        }
        h3yVar.getClass();
        long jNanoTime2 = System.nanoTime() / j;
        boolean z3 = ae2Var.d == 2;
        if (z3) {
            je2Var = je2Var2;
            float f2 = je2Var.i;
            zd2 zd2Var5 = ae2Var.a;
            jB = va20.C(jNanoTime2 - (zd2Var5.b.nanoTime / j), f2) + va20.V(ae2Var.b, zd2Var5.e);
        } else {
            je2Var = je2Var2;
            jB = je2Var.b(jNanoTime2);
        }
        long jK = jB;
        long jV3 = va20.V(i2, jB3);
        if (jK >= jV3) {
            je2Var.e();
            ae2Var.a(0);
            return jV3;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (z3 || ((b = ae2Var.d) != 0 && b != 1)) {
                je2Var.d(jK);
            }
            long j16 = je2Var.z;
            if (j16 != -9223372036854775807L) {
                long j17 = jK - je2Var.y;
                long jC = va20.C(jNanoTime2 - j16, je2Var.i);
                long j18 = je2Var.y + jC;
                long jAbs = Math.abs(j18 - jK);
                if (j17 != 0 && jAbs < 1000000) {
                    long j19 = (jC * 10) / 100;
                    jK = va20.k(jK, j18 - j19, j18 + j19);
                }
            }
            je2Var.z = jNanoTime2;
            je2Var.y = jK;
        } else if (playState == 1) {
            je2Var.d(jK);
        }
        return jK;
    }

    public final long b() {
        if (!this.f) {
            return this.l;
        }
        long j = this.k;
        long j2 = this.g;
        String str = va20.a;
        return ((j + j2) - 1) / j2;
    }

    public final boolean c() {
        return Build.VERSION.SDK_INT >= 29 && this.a.isOffloadedPlayback();
    }

    public final void d(int i, int i2) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.a.setOffloadDelayPadding(i, i2);
    }

    public final void e() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        AudioTrack audioTrack = this.a;
        if (audioTrack.getPlayState() != 3) {
            return;
        }
        audioTrack.setOffloadEndOfStream();
        je2 je2Var = this.e;
        je2Var.A = true;
        je2Var.h.a.f = true;
    }

    public final void f(tiq tiqVar) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionIdA = tiqVar.a();
        if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.a.setLogSessionId(logSessionIdA);
    }

    public final boolean g(long j, int i, ByteBuffer byteBuffer) {
        int iWrite;
        boolean z;
        pxm pxmVar;
        ie2 ie2Var;
        ps00 ps00Var;
        id2 id2Var = this.b;
        boolean z2 = this.f;
        if (!z2 && this.n == 0) {
            this.n = ll8.i(id2Var.a, byteBuffer);
        }
        q7c q7cVar = this.i;
        q7cVar.getClass();
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = (Thread) q7cVar.c;
        AudioTrack audioTrack = this.a;
        if (threadCurrentThread == thread) {
            b();
            int underrunCount = audioTrack.getUnderrunCount();
            boolean z3 = underrunCount > this.o;
            this.o = underrunCount;
            if (z3) {
                q7cVar.f(-1, new r82((byte) 12));
            }
        }
        int iRemaining = byteBuffer.remaining();
        if (id2Var.d) {
            if (j == Long.MIN_VALUE) {
                j = this.m;
            } else {
                this.m = j;
            }
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1, j * 1000);
        } else {
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite >= 0) {
            z = iWrite == iRemaining;
            if (z2) {
                this.k += (long) iWrite;
                return z;
            }
            if (z) {
                this.l = (((long) this.n) * ((long) i)) + this.l;
            }
            return z;
        }
        z = iWrite == -6 || iWrite == -32;
        if (z && (pxmVar = this.c) != null && (ps00Var = (ie2Var = (ie2) pxmVar.b).h) != null) {
            tc2 tc2Var = tc2.f;
            ie2Var.g = tc2Var;
            ps00Var.h(tc2Var);
        }
        throw new AudioOutput$WriteException(iWrite, z);
    }
}
