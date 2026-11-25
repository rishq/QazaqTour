package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.net.Uri;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.zzaz;
import com.google.android.gms.internal.ads.zzba;
import com.google.android.gms.internal.ads.zzgf;
import com.google.android.gms.internal.ads.zzgi;
import com.google.android.gms.internal.ads.zzgk;
import com.google.android.gms.internal.ads.zzgs;
import com.google.android.gms.internal.ads.zzhs;
import com.google.android.gms.internal.ads.zzpb;
import com.google.android.gms.internal.ads.zzpe;
import com.google.android.gms.internal.ads.zzqr;
import com.google.android.gms.internal.ads.zzrb;
import com.google.android.gms.internal.ads.zzry;
import com.google.android.gms.internal.ads.zzs;
import com.google.android.gms.internal.ads.zzsc;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bx60 implements ku60 {
    public final Context b;
    public final ww60 c;
    public final PlaybackSession d;
    public String j;
    public PlaybackMetrics.Builder k;
    public zzba n;
    public ne20 o;
    public ne20 p;
    public ne20 q;
    public r670 r;
    public r670 s;
    public r670 t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public boolean z;
    public final nh40 f = new nh40();
    public final tg40 g = new tg40();
    public final HashMap i = new HashMap();
    public final HashMap h = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public int l = 0;
    public int m = 0;

    public bx60(Context context, PlaybackSession playbackSession) {
        this.b = context.getApplicationContext();
        this.d = playbackSession;
        Random random = ww60.h;
        ww60 ww60Var = new ww60();
        this.c = ww60Var;
        ww60Var.d = this;
    }

    public final void a(gu60 gu60Var, String str) {
        z270 z270Var = gu60Var.d;
        if (z270Var == null || !z270Var.b()) {
            h();
            this.j = str;
            this.k = r41.d().setPlayerName("AndroidXMedia3").setPlayerVersion("1.6.0-alpha01");
            o(gu60Var.b, z270Var);
        }
    }

    public final void b(gu60 gu60Var, String str) {
        z270 z270Var = gu60Var.d;
        if ((z270Var == null || !z270Var.b()) && str.equals(this.j)) {
            h();
        }
        this.h.remove(str);
        this.i.remove(str);
    }

    @Override // defpackage.ku60
    public final void d(gu60 gu60Var, w270 w270Var) {
        z270 z270Var = gu60Var.d;
        if (z270Var == null) {
            return;
        }
        r670 r670Var = w270Var.b;
        r670Var.getClass();
        ne20 ne20Var = new ne20(r670Var, this.c.a(gu60Var.b, z270Var), (byte) 29);
        int i = w270Var.a;
        if (i != 0) {
            if (i == 1) {
                this.p = ne20Var;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.q = ne20Var;
                return;
            }
        }
        this.o = ne20Var;
    }

    @Override // defpackage.ku60
    public final void e(gu60 gu60Var, int i, long j) {
        z270 z270Var = gu60Var.d;
        if (z270Var != null) {
            String strA = this.c.a(gu60Var.b, z270Var);
            HashMap map = this.i;
            Long l = (Long) map.get(strA);
            HashMap map2 = this.h;
            Long l2 = (Long) map2.get(strA);
            map.put(strA, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strA, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    public final void h() {
        PlaybackMetrics.Builder builder = this.k;
        if (builder != null && this.z) {
            builder.setAudioUnderrunCount(this.y);
            this.k.setVideoFramesDropped(this.w);
            this.k.setVideoFramesPlayed(this.x);
            Long l = (Long) this.h.get(this.j);
            this.k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.i.get(this.j);
            this.k.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.k.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.d.reportPlaybackMetrics(this.k.build());
        }
        this.k = null;
        this.j = null;
        this.y = 0;
        this.w = 0;
        this.x = 0;
        this.r = null;
        this.s = null;
        this.t = null;
        this.z = false;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x020b A[PHI: r5
  0x020b: PHI (r5v26 int) = (r5v8 int), (r5v57 int) binds: [B:207:0x030c, B:133:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:135:0x020e A[PHI: r5
  0x020e: PHI (r5v25 int) = (r5v8 int), (r5v57 int) binds: [B:207:0x030c, B:133:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x0211 A[PHI: r5
  0x0211: PHI (r5v24 int) = (r5v8 int), (r5v57 int) binds: [B:207:0x030c, B:133:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:137:0x0214 A[PHI: r5
  0x0214: PHI (r5v23 int) = (r5v8 int), (r5v57 int) binds: [B:207:0x030c, B:133:0x0208] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:150:0x023b  */
    /* JADX WARN: Code duplicated, block: B:182:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:185:0x02bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x02bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:191:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:193:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:197:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:198:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:200:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:201:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:203:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:204:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:206:0x0302  */
    /* JADX WARN: Code duplicated, block: B:209:0x0311  */
    /* JADX WARN: Code duplicated, block: B:218:0x035a  */
    /* JADX WARN: Code duplicated, block: B:229:0x037a  */
    /* JADX WARN: Code duplicated, block: B:348:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:351:0x0520  */
    /* JADX WARN: Code duplicated, block: B:355:0x0534 A[Catch: all -> 0x0542, TryCatch #0 {all -> 0x0542, blocks: (B:353:0x0530, B:355:0x0534, B:357:0x053e, B:360:0x0544, B:361:0x0545, B:362:0x054f, B:364:0x0555, B:366:0x0562, B:368:0x0566), top: B:375:0x0530 }] */
    /* JADX WARN: Code duplicated, block: B:357:0x053e A[Catch: all -> 0x0542, TryCatch #0 {all -> 0x0542, blocks: (B:353:0x0530, B:355:0x0534, B:357:0x053e, B:360:0x0544, B:361:0x0545, B:362:0x054f, B:364:0x0555, B:366:0x0562, B:368:0x0566), top: B:375:0x0530 }] */
    /* JADX WARN: Code duplicated, block: B:360:0x0544 A[Catch: all -> 0x0542, TryCatch #0 {all -> 0x0542, blocks: (B:353:0x0530, B:355:0x0534, B:357:0x053e, B:360:0x0544, B:361:0x0545, B:362:0x054f, B:364:0x0555, B:366:0x0562, B:368:0x0566), top: B:375:0x0530 }] */
    /* JADX WARN: Code duplicated, block: B:364:0x0555 A[Catch: all -> 0x0542, TryCatch #0 {all -> 0x0542, blocks: (B:353:0x0530, B:355:0x0534, B:357:0x053e, B:360:0x0544, B:361:0x0545, B:362:0x054f, B:364:0x0555, B:366:0x0562, B:368:0x0566), top: B:375:0x0530 }] */
    /* JADX WARN: Code duplicated, block: B:374:0x0570 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:375:0x0530 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.ku60
    public final void j(x0 x0Var, ne20 ne20Var) {
        int i;
        int i2;
        int errorCode;
        int i3;
        int iQ;
        int i4;
        int i5;
        int i6;
        boolean z;
        ww60 ww60Var;
        String str;
        Iterator it;
        tw60 tw60Var;
        bx60 bx60Var;
        tw60 tw60Var2;
        boolean z2;
        zzs zzsVar;
        int i7;
        int i8;
        if (((d470) ne20Var.c).a.size() == 0) {
            return;
        }
        for (int i9 = 0; i9 < ((d470) ne20Var.c).a.size(); i9++) {
            int iA = ((d470) ne20Var.c).a(i9);
            gu60 gu60Var = (gu60) ((SparseArray) ne20Var.d).get(iA);
            gu60Var.getClass();
            ww60 ww60Var2 = this.c;
            if (iA == 0) {
                synchronized (ww60Var2) {
                    try {
                        if (ww60Var2.d == null) {
                            throw null;
                        }
                        ci40 ci40Var = ww60Var2.e;
                        ww60Var2.e = gu60Var.b;
                        Iterator it2 = ww60Var2.c.values().iterator();
                        while (it2.hasNext()) {
                            tw60 tw60Var3 = (tw60) it2.next();
                            if (!tw60Var3.b(ci40Var, ww60Var2.e) || tw60Var3.a(gu60Var)) {
                                it2.remove();
                                if (tw60Var3.e) {
                                    if (tw60Var3.a.equals(ww60Var2.f)) {
                                        ww60Var2.d(tw60Var3);
                                    }
                                    ww60Var2.d.b(gu60Var, tw60Var3.a);
                                }
                            }
                        }
                        ww60Var2.e(gu60Var);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (iA == 11) {
                synchronized (ww60Var2) {
                    try {
                        if (ww60Var2.d == null) {
                            throw null;
                        }
                        Iterator it3 = ww60Var2.c.values().iterator();
                        while (it3.hasNext()) {
                            tw60 tw60Var4 = (tw60) it3.next();
                            if (tw60Var4.a(gu60Var)) {
                                it3.remove();
                                if (tw60Var4.e) {
                                    if (tw60Var4.a.equals(ww60Var2.f)) {
                                        ww60Var2.d(tw60Var4);
                                    }
                                    ww60Var2.d.b(gu60Var, tw60Var4.a);
                                }
                            }
                        }
                        ww60Var2.e(gu60Var);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                ww60Var2.b(gu60Var);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (ne20Var.x(0)) {
            gu60 gu60Var2 = (gu60) ((SparseArray) ne20Var.d).get(0);
            gu60Var2.getClass();
            if (this.k != null) {
                o(gu60Var2.b, gu60Var2.d);
            }
        }
        if (ne20Var.x(2) && this.k != null) {
            o160 o160Var = x0Var.P1().a;
            int size = o160Var.size();
            int i10 = 0;
            loop3: while (true) {
                if (i10 >= size) {
                    zzsVar = null;
                    break;
                }
                hm40 hm40Var = (hm40) o160Var.get(i10);
                int i11 = 0;
                while (true) {
                    i8 = i10 + 1;
                    if (i11 < hm40Var.a) {
                        if (hm40Var.e[i11] && (zzsVar = hm40Var.b.d[i11].q) != null) {
                            break loop3;
                        } else {
                            i11++;
                        }
                    }
                }
                i10 = i8;
            }
            if (zzsVar != null) {
                PlaybackMetrics.Builder builder = this.k;
                int i12 = vi50.a;
                int i13 = 0;
                while (true) {
                    if (i13 >= zzsVar.e) {
                        i7 = 1;
                        break;
                    }
                    UUID uuid = zzsVar.b[i13].c;
                    if (uuid.equals(jj60.d)) {
                        i7 = 3;
                        break;
                    } else if (uuid.equals(jj60.e)) {
                        i7 = 2;
                        break;
                    } else {
                        if (uuid.equals(jj60.c)) {
                            i7 = 6;
                            break;
                        }
                        i13++;
                    }
                }
                builder.setDrmType(i7);
            }
        }
        if (ne20Var.x(1011)) {
            this.y++;
        }
        zzba zzbaVar = this.n;
        if (zzbaVar == null) {
            i4 = 1;
        } else {
            Context context = this.b;
            if (zzbaVar.b == 1001) {
                i2 = 20;
            } else {
                zzhs zzhsVar = (zzhs) zzbaVar;
                boolean z3 = zzhsVar.d == 1;
                int i14 = zzhsVar.h;
                Throwable cause = zzbaVar.getCause();
                cause.getClass();
                int i15 = 28;
                if (cause instanceof IOException) {
                    if (cause instanceof zzgk) {
                        iQ = ((zzgk) cause).d;
                        i2 = 5;
                    } else if (cause instanceof zzaz) {
                        iQ = 0;
                        i2 = 11;
                    } else {
                        boolean z4 = cause instanceof zzgi;
                        if (z4 || (cause instanceof zzgs)) {
                            if (uc50.t(context).n() == 1) {
                                iQ = 0;
                                i2 = 3;
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    iQ = 0;
                                    i2 = 6;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    iQ = 0;
                                    i2 = 7;
                                } else if (z4 && ((zzgi) cause).c == 1) {
                                    iQ = 0;
                                    i2 = 4;
                                } else {
                                    iQ = 0;
                                    i2 = 8;
                                }
                            }
                        } else if (zzbaVar.b == 1002) {
                            i2 = 21;
                        } else if (cause instanceof zzqr) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                errorCode = vi50.q(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (vi50.p(errorCode)) {
                                    case 6002:
                                        i15 = 24;
                                        break;
                                    case 6003:
                                        break;
                                    case 6004:
                                        i15 = 25;
                                        break;
                                    case 6005:
                                        i15 = 26;
                                        break;
                                    default:
                                        i15 = 27;
                                        break;
                                }
                                iQ = errorCode;
                                i2 = i15;
                            } else {
                                int i16 = vi50.a;
                                if (cause3 instanceof MediaDrmResetException) {
                                    iQ = 0;
                                    i2 = 27;
                                } else if (cause3 instanceof NotProvisionedException) {
                                    iQ = 0;
                                    i2 = 24;
                                } else if (cause3 instanceof DeniedByServerException) {
                                    i2 = 29;
                                } else if (cause3 instanceof zzrb) {
                                    iQ = 0;
                                    i2 = 23;
                                } else {
                                    i2 = 30;
                                }
                            }
                        } else if ((cause instanceof zzgf) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            if ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) {
                                i2 = 32;
                            } else {
                                iQ = 0;
                                i2 = 31;
                            }
                        } else {
                            iQ = 0;
                            i2 = 9;
                        }
                    }
                } else if (z3) {
                    i2 = 35;
                    if (i14 != 0 && i14 != 1) {
                        if (!z3 && i14 == 3) {
                            i2 = 15;
                        } else if (!z3 && i14 == 2) {
                            iQ = 0;
                            i2 = 23;
                        } else if (cause instanceof zzsc) {
                            iQ = vi50.q(((zzsc) cause).d);
                            i2 = 13;
                        } else {
                            i = 14;
                            if (cause instanceof zzry) {
                                i3 = ((zzry) cause).b;
                            } else if (cause instanceof OutOfMemoryError) {
                                i2 = 14;
                            } else if (cause instanceof zzpb) {
                                i3 = ((zzpb) cause).b;
                                i = 17;
                            } else if (cause instanceof zzpe) {
                                i3 = ((zzpe) cause).b;
                                i = 18;
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                switch (vi50.p(errorCode)) {
                                    case 6002:
                                        i15 = 24;
                                        break;
                                    case 6003:
                                        break;
                                    case 6004:
                                        i15 = 25;
                                        break;
                                    case 6005:
                                        i15 = 26;
                                        break;
                                    default:
                                        i15 = 27;
                                        break;
                                }
                                iQ = errorCode;
                                i2 = i15;
                            } else {
                                i2 = 22;
                            }
                            int i17 = i;
                            iQ = i3;
                            i2 = i17;
                        }
                    }
                } else if (!z3) {
                    if (!z3) {
                    }
                    if (cause instanceof zzsc) {
                        iQ = vi50.q(((zzsc) cause).d);
                        i2 = 13;
                    } else {
                        i = 14;
                        if (cause instanceof zzry) {
                            i3 = ((zzry) cause).b;
                        } else if (cause instanceof OutOfMemoryError) {
                            i2 = 14;
                        } else if (cause instanceof zzpb) {
                            i3 = ((zzpb) cause).b;
                            i = 17;
                        } else if (cause instanceof zzpe) {
                            i3 = ((zzpe) cause).b;
                            i = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (vi50.p(errorCode)) {
                                case 6002:
                                    i15 = 24;
                                    break;
                                case 6003:
                                    break;
                                case 6004:
                                    i15 = 25;
                                    break;
                                case 6005:
                                    i15 = 26;
                                    break;
                                default:
                                    i15 = 27;
                                    break;
                            }
                            iQ = errorCode;
                            i2 = i15;
                        } else {
                            i2 = 22;
                        }
                        int i18 = i;
                        iQ = i3;
                        i2 = i18;
                    }
                } else {
                    if (!z3) {
                    }
                    if (cause instanceof zzsc) {
                        iQ = vi50.q(((zzsc) cause).d);
                        i2 = 13;
                    } else {
                        i = 14;
                        if (cause instanceof zzry) {
                            i3 = ((zzry) cause).b;
                        } else if (cause instanceof OutOfMemoryError) {
                            i2 = 14;
                        } else if (cause instanceof zzpb) {
                            i3 = ((zzpb) cause).b;
                            i = 17;
                        } else if (cause instanceof zzpe) {
                            i3 = ((zzpe) cause).b;
                            i = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            switch (vi50.p(errorCode)) {
                                case 6002:
                                    i15 = 24;
                                    break;
                                case 6003:
                                    break;
                                case 6004:
                                    i15 = 25;
                                    break;
                                case 6005:
                                    i15 = 26;
                                    break;
                                default:
                                    i15 = 27;
                                    break;
                            }
                            iQ = errorCode;
                            i2 = i15;
                        } else {
                            i2 = 22;
                        }
                        int i19 = i;
                        iQ = i3;
                        i2 = i19;
                    }
                }
                this.d.reportPlaybackErrorEvent(r41.c().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(i2).setSubErrorCode(iQ).setException(zzbaVar).build());
                i4 = 1;
                this.z = true;
                this.n = null;
            }
            iQ = 0;
            this.d.reportPlaybackErrorEvent(r41.c().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(i2).setSubErrorCode(iQ).setException(zzbaVar).build());
            i4 = 1;
            this.z = true;
            this.n = null;
        }
        if (ne20Var.x(2)) {
            zm40 zm40VarP1 = x0Var.P1();
            boolean zA = zm40VarP1.a(2);
            boolean zA2 = zm40VarP1.a(i4);
            boolean zA3 = zm40VarP1.a(3);
            if (zA || zA2) {
                z2 = zA3;
            } else if (zA3) {
                z2 = true;
            } else {
                i5 = 4;
            }
            if (zA) {
                i5 = 4;
            } else {
                r670 r670Var = this.r;
                int i20 = vi50.a;
                if (Objects.equals(r670Var, null)) {
                    i5 = 4;
                } else {
                    int i21 = this.r == null ? 1 : 0;
                    this.r = null;
                    i5 = 4;
                    p(1, jElapsedRealtime, null, i21);
                }
            }
            if (!zA2) {
                r670 r670Var2 = this.s;
                int i22 = vi50.a;
                if (!Objects.equals(r670Var2, null)) {
                    int i23 = this.s == null ? 1 : 0;
                    this.s = null;
                    p(0, jElapsedRealtime, null, i23);
                }
            }
            if (!z2) {
                r670 r670Var3 = this.t;
                int i24 = vi50.a;
                if (!Objects.equals(r670Var3, null)) {
                    int i25 = this.t == null ? 1 : 0;
                    this.t = null;
                    p(2, jElapsedRealtime, null, i25);
                }
            }
        } else {
            i5 = 4;
        }
        if (q(this.o)) {
            r670 r670Var4 = (r670) this.o.c;
            if (r670Var4.u != -1) {
                r670 r670Var5 = this.r;
                int i26 = vi50.a;
                if (!Objects.equals(r670Var5, r670Var4)) {
                    int i27 = this.r == null ? 1 : 0;
                    this.r = r670Var4;
                    p(1, jElapsedRealtime, r670Var4, i27);
                }
                this.o = 0;
            }
        }
        if (q(this.p)) {
            r670 r670Var6 = (r670) this.p.c;
            r670 r670Var7 = this.s;
            int i28 = vi50.a;
            if (!Objects.equals(r670Var7, r670Var6)) {
                int i29 = this.s == null ? 1 : 0;
                this.s = r670Var6;
                p(0, jElapsedRealtime, r670Var6, i29);
            }
            this.p = r4;
        }
        if (q(this.q)) {
            r670 r670Var8 = (r670) this.q.c;
            r670 r670Var9 = this.t;
            int i30 = vi50.a;
            if (!Objects.equals(r670Var9, r670Var8)) {
                int i31 = this.t == null ? 1 : 0;
                this.t = r670Var8;
                p(2, jElapsedRealtime, r670Var8, i31);
            }
            this.q = r4;
        }
        switch (uc50.t(this.b).n()) {
            case 0:
                i6 = 0;
                break;
            case 1:
                i6 = 9;
                break;
            case 2:
                i6 = 2;
                break;
            case 3:
                i6 = i5;
                break;
            case 4:
                i6 = 5;
                break;
            case 5:
                i6 = 6;
                break;
            case 6:
            case 8:
            default:
                i6 = 1;
                break;
            case 7:
                i6 = 3;
                break;
            case 9:
                i6 = 8;
                break;
            case 10:
                i6 = 7;
                break;
        }
        if (i6 != this.m) {
            this.m = i6;
            this.d.reportNetworkEvent(r41.b().setNetworkType(i6).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build());
        }
        if (x0Var.f() != 2) {
            this.u = false;
        }
        bu60 bu60Var = (bu60) x0Var;
        bu60Var.e.h();
        fq60 fq60Var = bu60Var.d;
        fq60Var.i2();
        if (fq60Var.U.f == null) {
            this.v = false;
        } else if (ne20Var.x(10)) {
            this.v = true;
        }
        int iF = x0Var.f();
        if (!this.u) {
            if (this.v) {
                z = true;
                i5 = 13;
            } else if (iF == i5) {
                z = true;
                i5 = 11;
            } else if (iF == 2) {
                int i32 = this.l;
                if (i32 == 0 || i32 == 2 || i32 == 12) {
                    i5 = 2;
                } else if (!x0Var.T1()) {
                    z = true;
                    i5 = 7;
                } else if (x0Var.h() != 0) {
                    i5 = 10;
                } else {
                    z = true;
                    i5 = 6;
                }
            } else if (iF != 3) {
                z = true;
                i5 = (iF != 1 || this.l == 0) ? this.l : 12;
            } else if (x0Var.T1()) {
                i5 = x0Var.h() != 0 ? 9 : 3;
            }
            if (this.l != i5) {
                this.l = i5;
                this.z = z;
                this.d.reportPlaybackStateEvent(r41.e().setState(this.l).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build());
            }
            if (ne20Var.x(1028)) {
                ww60Var = this.c;
                gu60 gu60Var3 = (gu60) ((SparseArray) ne20Var.d).get(1028);
                gu60Var3.getClass();
                synchronized (ww60Var) {
                    try {
                        str = ww60Var.f;
                        if (str != null) {
                            tw60Var2 = (tw60) ww60Var.c.get(str);
                            if (tw60Var2 != null) {
                                throw r4;
                            }
                            ww60Var.d(tw60Var2);
                        }
                        it = ww60Var.c.values().iterator();
                        while (it.hasNext()) {
                            tw60Var = (tw60) it.next();
                            it.remove();
                            if (!tw60Var.e && (bx60Var = ww60Var.d) != null) {
                                bx60Var.b(gu60Var3, tw60Var.a);
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        i5 = 5;
        z = true;
        if (this.l != i5) {
            this.l = i5;
            this.z = z;
            this.d.reportPlaybackStateEvent(r41.e().setState(this.l).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build());
        }
        if (ne20Var.x(1028)) {
            ww60Var = this.c;
            gu60 gu60Var4 = (gu60) ((SparseArray) ne20Var.d).get(1028);
            gu60Var4.getClass();
            synchronized (ww60Var) {
                str = ww60Var.f;
                if (str != null) {
                    tw60Var2 = (tw60) ww60Var.c.get(str);
                    if (tw60Var2 != null) {
                        throw r4;
                    }
                    ww60Var.d(tw60Var2);
                }
                it = ww60Var.c.values().iterator();
                while (it.hasNext()) {
                    tw60Var = (tw60) it.next();
                    it.remove();
                    if (!tw60Var.e) {
                    }
                }
            }
        }
    }

    @Override // defpackage.ku60
    public final void k(gs40 gs40Var) {
        ne20 ne20Var = this.o;
        if (ne20Var != null) {
            r670 r670Var = (r670) ne20Var.c;
            if (r670Var.u == -1) {
                r570 r570Var = new r570(r670Var);
                r570Var.s = gs40Var.a;
                r570Var.t = gs40Var.b;
                this.o = new ne20(new r670(r570Var), (String) ne20Var.d, (byte) 29);
            }
        }
    }

    @Override // defpackage.ku60
    public final void l(zzba zzbaVar) {
        this.n = zzbaVar;
    }

    @Override // defpackage.ku60
    public final void m(zh8 zh8Var) {
        this.w += zh8Var.h;
        this.x += zh8Var.f;
    }

    @Override // defpackage.ku60
    public final void n(int i) {
        if (i == 1) {
            this.u = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:40:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bb  */
    public final void o(ci40 ci40Var, z270 z270Var) {
        int iA;
        Matcher matcher;
        String strGroup;
        int i;
        PlaybackMetrics.Builder builder = this.k;
        if (z270Var == null || (iA = ci40Var.a(z270Var.a)) == -1) {
            return;
        }
        tg40 tg40Var = this.g;
        int i2 = 0;
        ci40Var.d(iA, tg40Var, false);
        int i3 = tg40Var.c;
        nh40 nh40Var = this.f;
        ci40Var.e(i3, nh40Var, 0L);
        vx30 vx30Var = nh40Var.b.b;
        if (vx30Var != null) {
            Uri uri = vx30Var.a;
            int i4 = vi50.a;
            String scheme = uri.getScheme();
            if (scheme == null || !gz50.e("rtsp", scheme)) {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                    if (iLastIndexOf >= 0) {
                        switch (gz50.b(lastPathSegment.substring(iLastIndexOf + 1))) {
                            case "ism":
                                i = 1;
                                break;
                            case "mpd":
                                i = 0;
                                break;
                            case "isml":
                                i = 1;
                                break;
                            case "m3u8":
                                i = 2;
                                break;
                            default:
                                i = 4;
                                break;
                        }
                        if (i == 4) {
                            Pattern pattern = vi50.g;
                            String path = uri.getPath();
                            path.getClass();
                            matcher = pattern.matcher(path);
                            if (matcher.matches()) {
                                strGroup = matcher.group(2);
                                if (strGroup == null) {
                                    i2 = 1;
                                } else if (!strGroup.contains("format=mpd-time-csf")) {
                                    if (strGroup.contains("format=m3u8-aapl")) {
                                        i2 = 2;
                                    } else {
                                        i2 = 1;
                                    }
                                }
                            } else {
                                i2 = 4;
                            }
                        } else {
                            i2 = i;
                        }
                    } else {
                        Pattern pattern2 = vi50.g;
                        String path2 = uri.getPath();
                        path2.getClass();
                        matcher = pattern2.matcher(path2);
                        if (matcher.matches()) {
                            strGroup = matcher.group(2);
                            if (strGroup == null) {
                                i2 = 1;
                            } else if (!strGroup.contains("format=mpd-time-csf")) {
                                if (strGroup.contains("format=m3u8-aapl")) {
                                    i2 = 2;
                                } else {
                                    i2 = 1;
                                }
                            }
                        } else {
                            i2 = 4;
                        }
                    }
                } else {
                    i2 = 4;
                }
            } else {
                i2 = 3;
            }
            if (i2 == 0) {
                i2 = 3;
            } else if (i2 != 1) {
                i2 = i2 != 2 ? 1 : 4;
            } else {
                i2 = 5;
            }
        }
        builder.setStreamType(i2);
        long j = nh40Var.j;
        if (j != -9223372036854775807L && !nh40Var.i && !nh40Var.g && !nh40Var.b()) {
            builder.setMediaDurationMillis(vi50.w(j));
        }
        builder.setPlaybackType(true != nh40Var.b() ? 1 : 2);
        this.z = true;
    }

    public final void p(int i, long j, r670 r670Var, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (r670Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i2 != 1 ? 1 : 2);
            String str = r670Var.l;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = r670Var.m;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = r670Var.j;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = r670Var.i;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = r670Var.t;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = r670Var.u;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = r670Var.C;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = r670Var.D;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = r670Var.d;
            if (str4 != null) {
                int i8 = vi50.a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = r670Var.v;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.z = true;
        this.d.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    public final boolean q(ne20 ne20Var) {
        String str;
        if (ne20Var == null) {
            return false;
        }
        ww60 ww60Var = this.c;
        String str2 = (String) ne20Var.d;
        synchronized (ww60Var) {
            str = ww60Var.f;
        }
        return str2.equals(str);
    }

    @Override // defpackage.ku60
    public final /* synthetic */ void i() {
    }

    @Override // defpackage.ku60
    public final /* synthetic */ void V(int i) {
    }

    @Override // defpackage.ku60
    public final void c(IOException iOException) {
    }

    @Override // defpackage.ku60
    public final /* synthetic */ void f(r670 r670Var) {
    }

    @Override // defpackage.ku60
    public final /* synthetic */ void g(r670 r670Var) {
    }

    @Override // defpackage.ku60
    public final /* synthetic */ void z(int i) {
    }
}
