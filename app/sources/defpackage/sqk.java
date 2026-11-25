package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.a;
import androidx.media3.datasource.FileDataSource$FileDataSourceException;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidContentTypeException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.UdpDataSource$UdpDataSourceException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;
import androidx.media3.exoplayer.audio.AudioSink$WriteException;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sqk implements gz0 {
    public int A;
    public boolean B;
    public final Context a;
    public final eq8 c;
    public final PlaybackSession d;
    public String j;
    public PlaybackMetrics.Builder k;
    public int l;
    public PlaybackException o;
    public t040 p;
    public t040 q;
    public t040 r;
    public a s;
    public a t;
    public a u;
    public boolean v;
    public byte w;
    public boolean x;
    public int y;
    public int z;
    public final Executor b = oy2.F();
    public final tuy f = new tuy();
    public final suy g = new suy();
    public final HashMap i = new HashMap();
    public final HashMap h = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public int m = 0;
    public int n = 0;

    public sqk(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        eq8 eq8Var = new eq8();
        this.c = eq8Var;
        eq8Var.d = this;
    }

    public static sqk S(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new sqk(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override // defpackage.gz0
    public final void K(fz0 fz0Var, jqk jqkVar) {
        ark arkVar = fz0Var.d;
        if (arkVar == null) {
            return;
        }
        a aVar = jqkVar.c;
        aVar.getClass();
        int i = jqkVar.d;
        avy avyVar = fz0Var.b;
        arkVar.getClass();
        t040 t040Var = new t040(aVar, i, this.c.c(avyVar, arkVar));
        int i2 = jqkVar.b;
        if (i2 != 0) {
            if (i2 == 1) {
                this.q = t040Var;
                return;
            } else if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.r = t040Var;
                return;
            }
        }
        this.p = t040Var;
    }

    public final boolean R(t040 t040Var) {
        String str;
        if (t040Var == null) {
            return false;
        }
        String str2 = (String) t040Var.e;
        eq8 eq8Var = this.c;
        synchronized (eq8Var) {
            str = eq8Var.f;
        }
        return str2.equals(str);
    }

    public final void T() {
        PlaybackMetrics.Builder builder = this.k;
        if (builder != null && this.B) {
            builder.setAudioUnderrunCount(this.A);
            this.k.setVideoFramesDropped(this.y);
            this.k.setVideoFramesPlayed(this.z);
            Long l = (Long) this.h.get(this.j);
            this.k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.i.get(this.j);
            this.k.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.k.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.b.execute(new c9i(this, this.k.build(), (byte) 10));
        }
        this.k = null;
        this.j = null;
        this.A = 0;
        this.y = 0;
        this.z = 0;
        this.s = null;
        this.t = null;
        this.u = null;
        this.B = false;
    }

    public final LogSessionId U() {
        return this.d.getSessionId();
    }

    public final /* synthetic */ void V(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final /* synthetic */ void W(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final /* synthetic */ void X(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public final /* synthetic */ void Y(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    public final /* synthetic */ void Z(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void a0(avy avyVar, ark arkVar) {
        int iB;
        PlaybackMetrics.Builder builder = this.k;
        if (arkVar == null || (iB = avyVar.b(arkVar.a)) == -1) {
            return;
        }
        suy suyVar = this.g;
        int i = 0;
        avyVar.f(iB, suyVar, false);
        int i2 = suyVar.c;
        tuy tuyVar = this.f;
        avyVar.n(i2, tuyVar);
        eqk eqkVar = tuyVar.b.b;
        if (eqkVar != null) {
            int iJ = va20.J(eqkVar.a, eqkVar.b);
            if (iJ == 0) {
                i = 3;
            } else if (iJ != 1) {
                i = iJ != 2 ? 1 : 4;
            } else {
                i = 5;
            }
        }
        builder.setStreamType(i);
        if (tuyVar.l != -9223372036854775807L && !tuyVar.j && !tuyVar.h && !tuyVar.a()) {
            builder.setMediaDurationMillis(va20.c0(tuyVar.l));
        }
        builder.setPlaybackType(tuyVar.a() ? 2 : 1);
        this.B = true;
    }

    public final void b0(fz0 fz0Var, String str) {
        ark arkVar = fz0Var.d;
        if (arkVar == null || !arkVar.c()) {
            T();
            this.j = str;
            this.k = r41.d().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
            a0(fz0Var.b, arkVar);
        }
    }

    public final void c0(fz0 fz0Var, String str) {
        ark arkVar = fz0Var.d;
        if ((arkVar == null || !arkVar.c()) && str.equals(this.j)) {
            T();
        }
        this.h.remove(str);
        this.i.remove(str);
    }

    public final void d0(int i, long j, a aVar, int i2) {
        int i3;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (aVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    i3 = i2 != 3 ? 1 : 4;
                }
            } else {
                i3 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i3);
            String str = aVar.o;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = aVar.p;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = aVar.l;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i4 = aVar.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = aVar.w;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = aVar.x;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = aVar.J;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = aVar.L;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str4 = aVar.d;
            if (str4 != null) {
                String str5 = va20.a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = aVar.B;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.B = true;
        this.b.execute(new c9i(this, timeSinceCreatedMillis.build(), (byte) 7));
    }

    @Override // defpackage.gz0
    public final void i(fz0 fz0Var, int i, long j) {
        ark arkVar = fz0Var.d;
        if (arkVar != null) {
            String strC = this.c.c(fz0Var.b, arkVar);
            HashMap map = this.i;
            Long l = (Long) map.get(strC);
            HashMap map2 = this.h;
            Long l2 = (Long) map2.get(strC);
            map.put(strC, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strC, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    @Override // defpackage.gz0
    public final void m(fz0 fz0Var, pi20 pi20Var) {
        t040 t040Var = this.p;
        if (t040Var != null) {
            a aVar = (a) t040Var.c;
            if (aVar.x == -1) {
                nud nudVarA = aVar.a();
                nudVarA.v = pi20Var.a;
                nudVarA.w = pi20Var.b;
                this.p = new t040(new a(nudVarA), t040Var.d, (String) t040Var.e);
            }
        }
    }

    @Override // defpackage.gz0
    public final void p(fz0 fz0Var, PlaybackException playbackException) {
        this.o = playbackException;
    }

    @Override // defpackage.gz0
    public final void q(fz0 fz0Var, zh8 zh8Var) {
        this.y += zh8Var.h;
        this.z += zh8Var.f;
    }

    @Override // defpackage.gz0
    public final void r(int i, fz0 fz0Var, yhq yhqVar, yhq yhqVar2) {
        if (i == 1) {
            this.v = true;
        }
        this.l = i;
    }

    @Override // defpackage.gz0
    public final void v(fz0 fz0Var, jqk jqkVar, IOException iOException) {
        this.w = jqkVar.a;
    }

    /* JADX WARN: Code duplicated, block: B:252:0x043e  */
    /* JADX WARN: Code duplicated, block: B:350:0x0594 A[PHI: r9
  0x0594: PHI (r9v17 int) = (r9v15 int), (r9v16 int), (r9v16 int), (r9v16 int) binds: [B:349:0x0592, B:356:0x05a2, B:357:0x05a4, B:358:0x05a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:384:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:387:0x060d  */
    /* JADX WARN: Code duplicated, block: B:391:0x0621 A[Catch: all -> 0x0630, TryCatch #0 {all -> 0x0630, blocks: (B:389:0x061d, B:391:0x0621, B:394:0x0632, B:395:0x063c, B:397:0x0642, B:399:0x064f, B:401:0x0653), top: B:408:0x061d }] */
    /* JADX WARN: Code duplicated, block: B:397:0x0642 A[Catch: all -> 0x0630, TryCatch #0 {all -> 0x0630, blocks: (B:389:0x061d, B:391:0x0621, B:394:0x0632, B:395:0x063c, B:397:0x0642, B:399:0x064f, B:401:0x0653), top: B:408:0x061d }] */
    /* JADX WARN: Code duplicated, block: B:407:0x065d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:408:0x061d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gz0
    public final void z(zhq zhqVar, tb60 tb60Var) {
        int i;
        boolean z;
        byte b;
        byte b2;
        byte b3;
        int i2;
        xm xmVar;
        xm xmVar2;
        byte b4;
        byte b5;
        xm xmVar3;
        byte b6;
        int i3;
        int i4;
        t040 t040Var;
        byte b7;
        int i5;
        boolean z2;
        int i6;
        eq8 eq8Var;
        String str;
        Iterator it;
        dq8 dq8Var;
        sqk sqkVar;
        a aVar;
        DrmInitData drmInitData;
        int i7;
        if (((i6d) tb60Var.c).a.size() == 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            boolean z3 = true;
            if (i8 >= ((i6d) tb60Var.c).a.size()) {
                break;
            }
            SparseBooleanArray sparseBooleanArray = ((i6d) tb60Var.c).a;
            ln1.z(i8, sparseBooleanArray.size());
            int iKeyAt = sparseBooleanArray.keyAt(i8);
            fz0 fz0Var = (fz0) ((SparseArray) tb60Var.d).get(iKeyAt);
            fz0Var.getClass();
            eq8 eq8Var2 = this.c;
            if (iKeyAt == 0) {
                synchronized (eq8Var2) {
                    try {
                        eq8Var2.d.getClass();
                        avy avyVar = eq8Var2.e;
                        eq8Var2.e = fz0Var.b;
                        Iterator it2 = eq8Var2.c.values().iterator();
                        while (it2.hasNext()) {
                            dq8 dq8Var2 = (dq8) it2.next();
                            if (!dq8Var2.b(avyVar, eq8Var2.e) || dq8Var2.a(fz0Var)) {
                                it2.remove();
                                if (dq8Var2.a.equals(eq8Var2.f)) {
                                    eq8Var2.a(dq8Var2);
                                }
                                if (dq8Var2.e) {
                                    eq8Var2.d.c0(fz0Var, dq8Var2.a);
                                }
                            }
                        }
                        eq8Var2.d(fz0Var);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (iKeyAt == 11) {
                int i9 = this.l;
                synchronized (eq8Var2) {
                    try {
                        eq8Var2.d.getClass();
                        if (i9 != 0) {
                            z3 = false;
                        }
                        Iterator it3 = eq8Var2.c.values().iterator();
                        while (it3.hasNext()) {
                            dq8 dq8Var3 = (dq8) it3.next();
                            if (dq8Var3.a(fz0Var)) {
                                it3.remove();
                                boolean zEquals = dq8Var3.a.equals(eq8Var2.f);
                                if (zEquals) {
                                    eq8Var2.a(dq8Var3);
                                }
                                if (dq8Var3.e) {
                                    if (z3 && zEquals) {
                                        boolean z4 = dq8Var3.f;
                                    }
                                    eq8Var2.d.c0(fz0Var, dq8Var3.a);
                                }
                            }
                        }
                        eq8Var2.d(fz0Var);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                eq8Var2.e(fz0Var);
            }
            i8++;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (tb60Var.C(0)) {
            fz0 fz0Var2 = (fz0) ((SparseArray) tb60Var.d).get(0);
            fz0Var2.getClass();
            if (this.k != null) {
                a0(fz0Var2.b, fz0Var2.d);
            }
        }
        if (tb60Var.C(2) && this.k != null) {
            ofg ofgVarListIterator = ((m2b) zhqVar).m().a.listIterator(0);
            loop3: while (true) {
                if (!ofgVarListIterator.hasNext()) {
                    drmInitData = null;
                    break;
                }
                kfz kfzVar = (kfz) ofgVarListIterator.next();
                for (int i10 = 0; i10 < kfzVar.a; i10++) {
                    if (kfzVar.e[i10] && (drmInitData = kfzVar.b.d[i10].t) != null) {
                        break loop3;
                    }
                }
            }
            if (drmInitData != null) {
                PlaybackMetrics.Builder builder = this.k;
                String str2 = va20.a;
                int i11 = 0;
                while (true) {
                    if (i11 >= drmInitData.e) {
                        i7 = 1;
                        break;
                    }
                    UUID uuid = drmInitData.b[i11].c;
                    if (uuid.equals(gs3.d)) {
                        i7 = 3;
                        break;
                    } else if (uuid.equals(gs3.e)) {
                        i7 = 2;
                        break;
                    } else {
                        if (uuid.equals(gs3.c)) {
                            i7 = 6;
                            break;
                        }
                        i11++;
                    }
                }
                builder.setDrmType(i7);
            }
        }
        if (tb60Var.C(1011)) {
            this.A++;
        }
        PlaybackException playbackException = this.o;
        if (playbackException == null) {
            b2 = 4;
            i3 = 1;
            i4 = 2;
            b6 = 9;
            i2 = 13;
            b = 6;
            b3 = 7;
        } else {
            int i12 = playbackException.b;
            Context context = this.a;
            boolean z5 = this.w == 4;
            if (i12 == 1001) {
                xmVar = new xm(20, 0);
            } else {
                if (playbackException instanceof ExoPlaybackException) {
                    ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
                    z = exoPlaybackException.d == 1;
                    i = exoPlaybackException.h;
                } else {
                    i = 0;
                    z = false;
                }
                Throwable cause = playbackException.getCause();
                cause.getClass();
                int i13 = 27;
                if (cause instanceof IOException) {
                    if (cause instanceof HttpDataSource$InvalidResponseCodeException) {
                        xmVar3 = new xm(5, ((HttpDataSource$InvalidResponseCodeException) cause).d);
                    } else {
                        if ((cause instanceof HttpDataSource$InvalidContentTypeException) || (cause instanceof ParserException)) {
                            b4 = 7;
                            b5 = 4;
                            b = 6;
                            xmVar = new xm(z5 ? 10 : 11, 0);
                        } else {
                            boolean z6 = cause instanceof HttpDataSource$HttpDataSourceException;
                            if (z6 || (cause instanceof UdpDataSource$UdpDataSourceException)) {
                                if (o0n.b(context).c() == 1) {
                                    xmVar = new xm(3, 0);
                                } else {
                                    Throwable cause2 = cause.getCause();
                                    if (cause2 instanceof UnknownHostException) {
                                        b = 6;
                                        xmVar = new xm(6, 0);
                                        i2 = 13;
                                        b2 = 4;
                                        b3 = 7;
                                    } else {
                                        b = 6;
                                        if (cause2 instanceof SocketTimeoutException) {
                                            xmVar = new xm(7, 0);
                                            b3 = 7;
                                            i2 = 13;
                                            b2 = 4;
                                        } else {
                                            b4 = 7;
                                            if (z6 && ((HttpDataSource$HttpDataSourceException) cause).c == 1) {
                                                b5 = 4;
                                                xmVar = new xm(4, 0);
                                            } else {
                                                b5 = 4;
                                                xmVar = new xm(8, 0);
                                            }
                                        }
                                    }
                                }
                            } else if (i12 == 1002) {
                                xmVar = new xm(21, 0);
                            } else if (cause instanceof DrmSession$DrmSessionException) {
                                Throwable cause3 = cause.getCause();
                                cause3.getClass();
                                if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                    int iZ = va20.z(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                    switch (va20.y(iZ)) {
                                        case 6002:
                                            i13 = 24;
                                            break;
                                        case 6003:
                                            i13 = 28;
                                            break;
                                        case 6004:
                                            i13 = 25;
                                            break;
                                        case 6005:
                                            i13 = 26;
                                            break;
                                    }
                                    xmVar3 = new xm(i13, iZ);
                                } else if (cause3 instanceof MediaDrmResetException) {
                                    xmVar = new xm(27, 0);
                                } else if (cause3 instanceof NotProvisionedException) {
                                    xmVar = new xm(24, 0);
                                } else if (cause3 instanceof DeniedByServerException) {
                                    xmVar = new xm(29, 0);
                                } else if (cause3 instanceof UnsupportedDrmException) {
                                    xmVar = new xm(23, 0);
                                } else {
                                    xmVar = cause3 instanceof DefaultDrmSessionManager$MissingSchemeDataException ? new xm(28, 0) : new xm(30, 0);
                                }
                            } else if ((cause instanceof FileDataSource$FileDataSourceException) && (cause.getCause() instanceof FileNotFoundException)) {
                                Throwable cause4 = cause.getCause();
                                cause4.getClass();
                                Throwable cause5 = cause4.getCause();
                                xmVar = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new xm(32, 0) : new xm(31, 0);
                            } else {
                                xmVar = new xm(9, 0);
                            }
                        }
                        b3 = b4;
                        b2 = b5;
                        i2 = 13;
                    }
                    xmVar = xmVar3;
                } else {
                    b = 6;
                    b2 = 4;
                    b3 = 7;
                    if (z && (i == 0 || i == 1)) {
                        xmVar = new xm(35, 0);
                    } else if (z && i == 3) {
                        xmVar = new xm(15, 0);
                    } else if (z && i == 2) {
                        xmVar = new xm(23, 0);
                    } else {
                        if (cause instanceof MediaCodecRenderer$DecoderInitializationException) {
                            i2 = 13;
                            xmVar2 = new xm(13, va20.z(((MediaCodecRenderer$DecoderInitializationException) cause).e));
                        } else {
                            i2 = 13;
                            if (cause instanceof MediaCodecDecoderException) {
                                xmVar = new xm(14, ((MediaCodecDecoderException) cause).b);
                            } else if (cause instanceof OutOfMemoryError) {
                                xmVar = new xm(14, 0);
                            } else if (cause instanceof AudioSink$InitializationException) {
                                xmVar = new xm(17, 0);
                            } else if (cause instanceof AudioSink$WriteException) {
                                xmVar2 = new xm(18, ((AudioSink$WriteException) cause).b);
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                switch (va20.y(errorCode)) {
                                    case 6002:
                                        i13 = 24;
                                        break;
                                    case 6003:
                                        i13 = 28;
                                        break;
                                    case 6004:
                                        i13 = 25;
                                        break;
                                    case 6005:
                                        i13 = 26;
                                        break;
                                }
                                xmVar2 = new xm(i13, errorCode);
                            } else {
                                xmVar = new xm(22, 0);
                            }
                        }
                        xmVar = xmVar2;
                    }
                    i2 = 13;
                }
                b6 = 9;
                this.b.execute(new c9i(this, r41.c().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(xmVar.a).setSubErrorCode(xmVar.b).setException(playbackException).build(), b6));
                i3 = 1;
                this.B = true;
                this.o = null;
                i4 = 2;
            }
            i2 = 13;
            b = 6;
            b2 = 4;
            b3 = 7;
            b6 = 9;
            this.b.execute(new c9i(this, r41.c().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(xmVar.a).setSubErrorCode(xmVar.b).setException(playbackException).build(), b6));
            i3 = 1;
            this.B = true;
            this.o = null;
            i4 = 2;
        }
        if (tb60Var.C(i4)) {
            lfz lfzVarM = ((m2b) zhqVar).m();
            boolean zA = lfzVarM.a(i4);
            boolean zA2 = lfzVarM.a(i3);
            boolean zA3 = lfzVarM.a(3);
            if (zA || zA2 || zA3) {
                if (zA) {
                    aVar = null;
                } else {
                    aVar = null;
                    if (!Objects.equals(this.s, null)) {
                        int i14 = this.s == null ? 1 : 0;
                        this.s = null;
                        d0(1, jElapsedRealtime, null, i14);
                    }
                }
                if (!zA2 && !Objects.equals(this.t, aVar)) {
                    int i15 = this.t == null ? 1 : 0;
                    this.t = aVar;
                    d0(0, jElapsedRealtime, aVar, i15);
                }
                if (!zA3 && !Objects.equals(this.u, aVar)) {
                    int i16 = this.u == null ? 1 : 0;
                    this.u = aVar;
                    d0(2, jElapsedRealtime, aVar, i16);
                }
                t040Var = aVar;
            } else {
                b2 = b2;
                t040Var = 0;
            }
        } else {
            b2 = b2;
            t040Var = 0;
        }
        if (R(this.p)) {
            t040 t040Var2 = this.p;
            a aVar2 = (a) t040Var2.c;
            if (aVar2.x != -1) {
                int i17 = t040Var2.d;
                if (!Objects.equals(this.s, aVar2)) {
                    int i18 = (this.s == null && i17 == 0) ? 1 : i17;
                    this.s = aVar2;
                    d0(1, jElapsedRealtime, aVar2, i18);
                }
                this.p = t040Var;
            }
        }
        if (R(this.q)) {
            t040 t040Var3 = this.q;
            a aVar3 = (a) t040Var3.c;
            int i19 = t040Var3.d;
            if (!Objects.equals(this.t, aVar3)) {
                int i20 = (this.t == null && i19 == 0) ? 1 : i19;
                this.t = aVar3;
                d0(0, jElapsedRealtime, aVar3, i20);
            }
            this.q = t040Var;
        }
        if (R(this.r)) {
            t040 t040Var4 = this.r;
            a aVar4 = (a) t040Var4.c;
            int i21 = t040Var4.d;
            if (!Objects.equals(this.u, aVar4)) {
                int i22 = (this.u == null && i21 == 0) ? 1 : i21;
                this.u = aVar4;
                d0(2, jElapsedRealtime, aVar4, i22);
            }
            this.r = t040Var;
        }
        switch (o0n.b(this.a).c()) {
            case 0:
                b7 = 0;
                break;
            case 1:
                b7 = b6;
                break;
            case 2:
                b7 = 2;
                break;
            case 3:
                b7 = b2;
                break;
            case 4:
                b7 = 5;
                break;
            case 5:
                b7 = b;
                break;
            case 6:
            case 8:
            default:
                b7 = 1;
                break;
            case 7:
                b7 = 3;
                break;
            case 9:
                b7 = 8;
                break;
            case 10:
                b7 = b3;
                break;
        }
        if (b7 != this.n) {
            this.n = b7;
            this.b.execute(new c9i(this, r41.b().setNetworkType(b7).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build(), (byte) 8));
        }
        m2b m2bVar = (m2b) zhqVar;
        if (m2bVar.q() != 2) {
            this.v = false;
        }
        m2bVar.X();
        if (m2bVar.n0.f == null) {
            this.x = false;
            i5 = 10;
        } else {
            i5 = 10;
            if (tb60Var.C(10)) {
                this.x = true;
            }
        }
        int iQ = m2bVar.q();
        if (!this.v) {
            if (this.x) {
                i6 = i2;
            } else if (iQ == b2) {
                i6 = 11;
            } else {
                i2 = 2;
                if (iQ == 2) {
                    int i23 = this.m;
                    if (i23 == 0 || i23 == 2 || i23 == 12) {
                        i6 = i2;
                    } else if (m2bVar.p()) {
                        i6 = m2bVar.r() != 0 ? i5 : b;
                    } else {
                        i6 = b3;
                    }
                } else if (iQ != 3) {
                    z2 = true;
                    i6 = (iQ != 1 || this.m == 0) ? this.m : 12;
                } else if (m2bVar.p()) {
                    i6 = m2bVar.r() != 0 ? b6 : 3;
                } else {
                    i6 = b2;
                }
            }
            if (this.m != i6) {
                this.m = i6;
                this.B = z2;
                this.b.execute(new c9i(this, r41.e().setState(this.m).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build(), (byte) 11));
            }
            if (tb60Var.C(1028)) {
                eq8Var = this.c;
                fz0 fz0Var3 = (fz0) ((SparseArray) tb60Var.d).get(1028);
                fz0Var3.getClass();
                synchronized (eq8Var) {
                    try {
                        str = eq8Var.f;
                        if (str != null) {
                            dq8 dq8Var4 = (dq8) eq8Var.c.get(str);
                            dq8Var4.getClass();
                            eq8Var.a(dq8Var4);
                        }
                        it = eq8Var.c.values().iterator();
                        while (it.hasNext()) {
                            dq8Var = (dq8) it.next();
                            it.remove();
                            if (!dq8Var.e && (sqkVar = eq8Var.d) != null) {
                                sqkVar.c0(fz0Var3, dq8Var.a);
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        i6 = 5;
        z2 = true;
        if (this.m != i6) {
            this.m = i6;
            this.B = z2;
            this.b.execute(new c9i(this, r41.e().setState(this.m).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build(), (byte) 11));
        }
        if (tb60Var.C(1028)) {
            eq8Var = this.c;
            fz0 fz0Var4 = (fz0) ((SparseArray) tb60Var.d).get(1028);
            fz0Var4.getClass();
            synchronized (eq8Var) {
                str = eq8Var.f;
                if (str != null) {
                    dq8 dq8Var5 = (dq8) eq8Var.c.get(str);
                    dq8Var5.getClass();
                    eq8Var.a(dq8Var5);
                }
                it = eq8Var.c.values().iterator();
                while (it.hasNext()) {
                    dq8Var = (dq8) it.next();
                    it.remove();
                    if (!dq8Var.e) {
                    }
                }
            }
        }
    }
}
