package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import com.google.android.gms.internal.ads.zzgz;
import com.google.android.gms.internal.ads.zzhs;
import com.google.android.gms.internal.ads.zzry;
import com.google.android.gms.internal.ads.zzs;
import com.google.android.gms.internal.ads.zzsc;
import com.google.android.gms.internal.ads.zzsn;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q170 extends gm60 {
    public static final byte[] T1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, HttpConstants.SP, 0, 0, 1, 101, -120, -124, HttpConstants.CR, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public final k2o A;
    public boolean A1;
    public r670 B;
    public boolean B1;
    public r670 C;
    public byte C1;
    public nq60 D;
    public byte D1;
    public float E;
    public byte E1;
    public float F;
    public boolean F1;
    public g170 G;
    public boolean G1;
    public r670 H;
    public boolean H1;
    public MediaFormat I;
    public long I1;
    public boolean J;
    public long J1;
    public float K;
    public boolean K1;
    public ArrayDeque L;
    public boolean L1;
    public zzsc M;
    public boolean M1;
    public h170 N;
    public zh8 N1;
    public int O;
    public p170 O1;
    public boolean P;
    public long P1;
    public boolean Q;
    public boolean Q1;
    public boolean R;
    public iq60 R1;
    public boolean S;
    public iq60 S1;
    public boolean T;
    public long U;
    public long V;
    public int W;
    public int X;
    public ByteBuffer Y;
    public boolean Z;
    public boolean i1;
    public final i51 s;
    public final float t;
    public final vj60 u;
    public final vj60 v;
    public final vj60 w;
    public final f170 x;
    public final MediaCodec.BufferInfo y;
    public boolean y1;
    public final ArrayDeque z;
    public boolean z1;

    public q170(int i, i51 i51Var, float f) {
        super(i);
        this.s = i51Var;
        this.t = f;
        this.u = new vj60(0);
        this.v = new vj60(0);
        this.w = new vj60(2);
        f170 f170Var = new f170(2);
        f170Var.k = HttpConstants.SP;
        this.x = f170Var;
        this.y = new MediaCodec.BufferInfo();
        this.E = 1.0f;
        this.F = 1.0f;
        this.z = new ArrayDeque();
        this.O1 = p170.e;
        f170Var.d(0);
        f170Var.d.order(ByteOrder.nativeOrder());
        k2o k2oVar = new k2o();
        k2oVar.a = ku40.a;
        k2oVar.c = 0;
        k2oVar.b = 2;
        this.A = k2oVar;
        this.K = -1.0f;
        this.O = 0;
        this.C1 = (byte) 0;
        this.W = -1;
        this.X = -1;
        this.V = -9223372036854775807L;
        this.I1 = -9223372036854775807L;
        this.J1 = -9223372036854775807L;
        this.P1 = -9223372036854775807L;
        this.U = -9223372036854775807L;
        this.D1 = (byte) 0;
        this.E1 = (byte) 0;
        this.N1 = new zh8((byte) 1);
    }

    @Override // defpackage.gm60
    public void B(long j, boolean z) {
        this.K1 = false;
        this.L1 = false;
        if (this.y1) {
            this.x.a();
            this.w.a();
            this.z1 = false;
            k2o k2oVar = this.A;
            k2oVar.a = ku40.a;
            k2oVar.c = 0;
            k2oVar.b = 2;
        } else if (K()) {
            E();
        }
        quy quyVar = this.O1.d;
        if (quyVar.i() > 0) {
            this.M1 = true;
        }
        synchronized (quyVar) {
            quyVar.c = 0;
            quyVar.d = 0;
            Arrays.fill(quyVar.b, (Object) null);
        }
        this.z.clear();
    }

    public float C(float f, r670[] r670VarArr) {
        int iMax = -1;
        for (r670 r670Var : r670VarArr) {
            int i = r670Var.D;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    public zzry D(IllegalStateException illegalStateException, h170 h170Var) {
        return new zzry(illegalStateException, h170Var);
    }

    /* JADX WARN: Code duplicated, block: B:244:0x0477  */
    /* JADX WARN: Code duplicated, block: B:251:0x048c  */
    /* JADX WARN: Code duplicated, block: B:278:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:315:0x058a A[Catch: zzsc -> 0x0078, TryCatch #5 {zzsc -> 0x0078, blocks: (B:27:0x004f, B:29:0x0054, B:31:0x0058, B:33:0x006c, B:38:0x007d, B:42:0x0089, B:44:0x0091, B:46:0x0095, B:48:0x0099, B:50:0x00a2, B:52:0x00a8, B:313:0x0570, B:315:0x058a, B:317:0x05a6, B:320:0x05ad, B:321:0x05af, B:316:0x058d, B:323:0x05b2, B:324:0x05b3, B:326:0x05b8, B:327:0x05b9, B:328:0x05c2, B:40:0x0080, B:41:0x0088, B:330:0x05c4), top: B:343:0x004f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:316:0x058d A[Catch: zzsc -> 0x0078, TryCatch #5 {zzsc -> 0x0078, blocks: (B:27:0x004f, B:29:0x0054, B:31:0x0058, B:33:0x006c, B:38:0x007d, B:42:0x0089, B:44:0x0091, B:46:0x0095, B:48:0x0099, B:50:0x00a2, B:52:0x00a8, B:313:0x0570, B:315:0x058a, B:317:0x05a6, B:320:0x05ad, B:321:0x05af, B:316:0x058d, B:323:0x05b2, B:324:0x05b3, B:326:0x05b8, B:327:0x05b9, B:328:0x05c2, B:40:0x0080, B:41:0x0088, B:330:0x05c4), top: B:343:0x004f, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:352:0x05ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v47, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r26v0, types: [gm60, q170] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    public final void E() {
        r670 r670Var;
        int i;
        Throwable th;
        zzsc zzscVar;
        zzsc zzscVar2;
        int i2;
        ?? r0;
        int i3;
        if (this.G != null || this.y1 || (r670Var = this.B) == null) {
            return;
        }
        int i4 = 1;
        if (this.S1 == null && k0(r670Var)) {
            W();
            String str = r670Var.m;
            boolean zEquals = "audio/mp4a-latm".equals(str);
            f170 f170Var = this.x;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                f170Var.k = HttpConstants.SP;
            } else {
                f170Var.k = (byte) 1;
            }
            this.y1 = true;
            return;
        }
        iq60 iq60Var = this.S1;
        this.R1 = iq60Var;
        if (iq60Var != null) {
            int i5 = b170.a;
        }
        ArrayDeque arrayDeque = null;
        try {
            r670 r670Var2 = this.B;
            Throwable th2 = null;
            if (r670Var2 == null) {
                throw null;
            }
            if (this.L == null) {
                try {
                    ArrayList arrayListZ = Z(r670Var2);
                    arrayListZ.isEmpty();
                    this.L = new ArrayDeque();
                    if (!arrayListZ.isEmpty()) {
                        this.L.add((h170) arrayListZ.get(0));
                    }
                    this.M = null;
                } catch (zzsn e) {
                    throw new zzsc(r670Var2, e, -49998);
                }
            }
            if (this.L.isEmpty()) {
                throw new zzsc(r670Var2, (zzsn) null, -49999);
            }
            ArrayDeque arrayDeque2 = this.L;
            if (arrayDeque2 == null) {
                throw null;
            }
            while (this.G == null) {
                h170 h170Var = (h170) arrayDeque2.peekFirst();
                if (h170Var == null) {
                    throw th2;
                }
                if (!L(r670Var2) || !M(h170Var)) {
                    return;
                }
                try {
                    r670 r670Var3 = this.B;
                    if (r670Var3 == null) {
                        throw th2;
                    }
                    String str2 = h170Var.a;
                    int i6 = vi50.a;
                    float f = this.F;
                    r670[] r670VarArr = this.k;
                    r670VarArr.getClass();
                    float fC = C(f, r670VarArr);
                    if (fC <= this.t) {
                        fC = -1.0f;
                    }
                    u();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    f2w f2wVarY = Y(h170Var, r670Var3, fC);
                    if (vi50.a >= 31) {
                        ix60 ix60Var = this.g;
                        ix60Var.getClass();
                        fx60 fx60Var = ix60Var.a;
                        fx60Var.getClass();
                        LogSessionId logSessionId = fx60Var.a;
                        if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                            i = i4;
                        } else {
                            i = i4;
                            try {
                                ((MediaFormat) f2wVarY.d).setString("log-session-id", logSessionId.getStringId());
                            } catch (Exception e2) {
                                e = e2;
                                th = th2;
                            }
                        }
                    } else {
                        i = i4;
                    }
                    try {
                        Trace.beginSection("createCodec:" + str2);
                        g170 g170VarC = this.s.c(f2wVarY);
                        this.G = g170VarC;
                        g170VarC.d(new a960((q170) this));
                        Trace.endSection();
                        u();
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        if (h170Var.c(r670Var3)) {
                            jElapsedRealtime2 = jElapsedRealtime2;
                            th = th2;
                            arrayDeque = arrayDeque2;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append("id=");
                            sb.append(r670Var3.a);
                            sb.append(", mimeType=");
                            sb.append(r670Var3.m);
                            if (r670Var3.l != null) {
                                sb.append(", container=");
                                sb.append(r670Var3.l);
                            }
                            th = th2;
                            if (r670Var3.i != -1) {
                                try {
                                    sb.append(", bitrate=");
                                    sb.append(r670Var3.i);
                                } catch (Exception e3) {
                                    e = e3;
                                    arrayDeque = arrayDeque2;
                                    uwm.U("MediaCodecRenderer", "Failed to initialize decoder: ".concat(h170Var.a), e);
                                    arrayDeque.removeFirst();
                                    zzscVar = new zzsc(r670Var2, e, h170Var);
                                    d0(zzscVar);
                                    zzscVar2 = this.M;
                                    if (zzscVar2 == null) {
                                        this.M = zzscVar;
                                    } else {
                                        this.M = new zzsc(zzscVar2.getMessage(), zzscVar2.getCause(), zzscVar2.b, zzscVar2.c, zzscVar2.d);
                                    }
                                    if (arrayDeque.isEmpty()) {
                                        throw this.M;
                                    }
                                }
                            }
                            if (r670Var3.j != null) {
                                sb.append(", codecs=");
                                sb.append(r670Var3.j);
                            }
                            if (r670Var3.q != null) {
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                int i7 = 0;
                                while (true) {
                                    zzs zzsVar = r670Var3.q;
                                    if (i7 >= zzsVar.e) {
                                        break;
                                    }
                                    UUID uuid = zzsVar.b[i7].c;
                                    if (uuid.equals(jj60.b)) {
                                        linkedHashSet.add("cenc");
                                    } else if (uuid.equals(jj60.c)) {
                                        linkedHashSet.add("clearkey");
                                    } else if (uuid.equals(jj60.e)) {
                                        linkedHashSet.add("playready");
                                    } else if (uuid.equals(jj60.d)) {
                                        linkedHashSet.add("widevine");
                                    } else {
                                        if (uuid.equals(jj60.a)) {
                                            linkedHashSet.add("universal");
                                        } else {
                                            linkedHashSet.add("unknown (" + uuid.toString() + ")");
                                        }
                                        i7++;
                                    }
                                    i7++;
                                }
                                sb.append(", drm=[");
                                lz50.c(sb, linkedHashSet.iterator(), ",");
                                sb.append(']');
                            }
                            if (r670Var3.t != -1 && r670Var3.u != -1) {
                                sb.append(", res=");
                                sb.append(r670Var3.t);
                                sb.append("x");
                                sb.append(r670Var3.u);
                            }
                            double d = r670Var3.x;
                            int i8 = d460.a;
                            arrayDeque = arrayDeque2;
                            try {
                                if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
                                    sb.append(", par=");
                                    sb.append(String.format(Locale.US, "%.3f", Float.valueOf(r670Var3.x)));
                                }
                                ur60 ur60Var = r670Var3.A;
                                if (ur60Var != null) {
                                    if (((ur60Var.e == -1 || ur60Var.f == -1) ? 0 : i) != 0 || ur60Var.d()) {
                                        sb.append(", color=");
                                        sb.append(r670Var3.A.c());
                                    }
                                }
                                if (r670Var3.v != -1.0f) {
                                    sb.append(", fps=");
                                    sb.append(r670Var3.v);
                                }
                                if (r670Var3.B != -1) {
                                    sb.append(", maxSubLayers=");
                                    sb.append(r670Var3.B);
                                }
                                if (r670Var3.C != -1) {
                                    sb.append(", channels=");
                                    sb.append(r670Var3.C);
                                }
                                if (r670Var3.D != -1) {
                                    sb.append(", sample_rate=");
                                    sb.append(r670Var3.D);
                                }
                                if (r670Var3.d != null) {
                                    sb.append(", language=");
                                    sb.append(r670Var3.d);
                                }
                                if (!r670Var3.c.isEmpty()) {
                                    sb.append(", labels=[");
                                    lz50.c(sb, ym40.c(r670Var3.c, new ew30((byte) 24)).iterator(), ",");
                                    sb.append("]");
                                }
                                if (r670Var3.e != 0) {
                                    sb.append(", selectionFlags=[");
                                    int i9 = r670Var3.e;
                                    ArrayList arrayList = new ArrayList();
                                    if ((i9 & 1) != 0) {
                                        arrayList.add("default");
                                    }
                                    if ((i9 & 2) != 0) {
                                        arrayList.add("forced");
                                    }
                                    lz50.c(sb, arrayList.iterator(), ",");
                                    sb.append("]");
                                }
                                if (r670Var3.f != 0) {
                                    sb.append(", roleFlags=[");
                                    int i10 = r670Var3.f;
                                    ArrayList arrayList2 = new ArrayList();
                                    if ((i10 & 1) != 0) {
                                        i3 = 32768;
                                        arrayList2.add("main");
                                    } else {
                                        i3 = 32768;
                                    }
                                    if ((i10 & 2) != 0) {
                                        arrayList2.add("alt");
                                    }
                                    if ((i10 & 4) != 0) {
                                        arrayList2.add("supplementary");
                                    }
                                    if ((i10 & 8) != 0) {
                                        arrayList2.add("commentary");
                                    }
                                    if ((i10 & 16) != 0) {
                                        arrayList2.add("dub");
                                    }
                                    if ((i10 & 32) != 0) {
                                        arrayList2.add("emergency");
                                    }
                                    if ((i10 & 64) != 0) {
                                        arrayList2.add("caption");
                                    }
                                    if ((i10 & 128) != 0) {
                                        arrayList2.add("subtitle");
                                    }
                                    if ((i10 & 256) != 0) {
                                        arrayList2.add("sign");
                                    }
                                    if ((i10 & 512) != 0) {
                                        arrayList2.add("describes-video");
                                    }
                                    if ((i10 & 1024) != 0) {
                                        arrayList2.add("describes-music");
                                    }
                                    if ((i10 & 2048) != 0) {
                                        arrayList2.add("enhanced-intelligibility");
                                    }
                                    if ((i10 & 4096) != 0) {
                                        arrayList2.add("transcribes-dialog");
                                    }
                                    if ((i10 & 8192) != 0) {
                                        arrayList2.add("easy-read");
                                    }
                                    if ((i10 & 16384) != 0) {
                                        arrayList2.add("trick-play");
                                    }
                                    if ((i10 & i3) != 0) {
                                        arrayList2.add("auxiliary");
                                    }
                                    lz50.c(sb, arrayList2.iterator(), ",");
                                    sb.append("]");
                                } else {
                                    i3 = 32768;
                                }
                                if ((r670Var3.f & i3) != 0) {
                                    sb.append(", auxiliaryTrackType=");
                                    sb.append("undefined");
                                }
                                String string = sb.toString();
                                Locale locale = Locale.US;
                                uwm.T("MediaCodecRenderer", "Format exceeds selected codec's capabilities [" + string + ", " + str2 + "]");
                            } catch (Exception e4) {
                                e = e4;
                                uwm.U("MediaCodecRenderer", "Failed to initialize decoder: ".concat(h170Var.a), e);
                                arrayDeque.removeFirst();
                                zzscVar = new zzsc(r670Var2, e, h170Var);
                                d0(zzscVar);
                                zzscVar2 = this.M;
                                if (zzscVar2 == null) {
                                    this.M = zzscVar;
                                } else {
                                    this.M = new zzsc(zzscVar2.getMessage(), zzscVar2.getCause(), zzscVar2.b, zzscVar2.c, zzscVar2.d);
                                }
                                if (arrayDeque.isEmpty()) {
                                    throw this.M;
                                }
                            }
                        }
                        this.N = h170Var;
                        this.K = fC;
                        this.H = r670Var3;
                        int i11 = vi50.a;
                        if (i11 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str2)) {
                            String str3 = vi50.d;
                            if (str3.startsWith("SM-T585") || str3.startsWith("SM-A510") || str3.startsWith("SM-A520") || str3.startsWith("SM-J700")) {
                                i2 = 2;
                            } else if (i11 < 24) {
                                i2 = 0;
                            } else {
                                i2 = 0;
                            }
                        } else if (i11 < 24 || !("OMX.Nvidia.h264.decode".equals(str2) || "OMX.Nvidia.h264.decode.secure".equals(str2))) {
                            i2 = 0;
                        } else {
                            String str4 = vi50.b;
                            if ("flounder".equals(str4) || "flounder_lte".equals(str4) || "grouper".equals(str4) || "tilapia".equals(str4)) {
                                i2 = i;
                            } else {
                                i2 = 0;
                            }
                        }
                        this.O = i2;
                        this.P = (i11 == 29 && "c2.android.aac.decoder".equals(str2)) ? i : 0;
                        this.Q = (i11 > 23 || !"OMX.google.vorbis.decoder".equals(str2)) ? 0 : i;
                        String str5 = h170Var.a;
                        if (i11 <= 25 && "OMX.rk.video_decoder.avc".equals(str5)) {
                            r0 = i;
                        } else if ((i11 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str5) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str5) || "OMX.bcm.vdec.avc.tunnel".equals(str5) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str5) || "OMX.bcm.vdec.hevc.tunnel".equals(str5) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str5))) && !("Amazon".equals(vi50.c) && "AFTS".equals(vi50.d) && h170Var.f)) {
                            r0 = 0;
                        } else {
                            r0 = i;
                        }
                        this.T = r0;
                        if (this.G == null) {
                            throw th;
                        }
                        if (this.i == 2) {
                            u();
                            this.V = SystemClock.elapsedRealtime() + 1000;
                        }
                        this.N1.b++;
                        e0(jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime, str2);
                        arrayDeque2 = arrayDeque;
                        i4 = i;
                        th2 = th;
                        arrayDeque = null;
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                } catch (Exception e5) {
                    e = e5;
                    i = i4;
                }
                th = th2;
                arrayDeque = arrayDeque2;
                uwm.U("MediaCodecRenderer", "Failed to initialize decoder: ".concat(h170Var.a), e);
                arrayDeque.removeFirst();
                zzscVar = new zzsc(r670Var2, e, h170Var);
                d0(zzscVar);
                zzscVar2 = this.M;
                if (zzscVar2 == null) {
                    this.M = zzscVar;
                } else {
                    this.M = new zzsc(zzscVar2.getMessage(), zzscVar2.getCause(), zzscVar2.b, zzscVar2.c, zzscVar2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.M;
                }
                arrayDeque2 = arrayDeque;
                i4 = i;
                th2 = th;
                arrayDeque = null;
            }
            this.L = th2;
        } catch (zzsc e6) {
            throw t(e6, r670Var, false, 4001);
        }
    }

    public void F(long j) {
        this.P1 = j;
        while (true) {
            ArrayDeque arrayDeque = this.z;
            if (arrayDeque.isEmpty() || j < ((p170) arrayDeque.peek()).a) {
                return;
            }
            p170 p170Var = (p170) arrayDeque.poll();
            p170Var.getClass();
            O(p170Var);
            h0();
        }
    }

    public final void H() {
        try {
            g170 g170Var = this.G;
            if (g170Var != null) {
                g170Var.o();
                this.N1.c++;
                h170 h170Var = this.N;
                if (h170Var == null) {
                    throw null;
                }
                f0(h170Var.a);
            }
            this.G = null;
            this.R1 = null;
            J();
        } catch (Throwable th) {
            this.G = null;
            this.R1 = null;
            J();
            throw th;
        }
    }

    public void I() {
        this.W = -1;
        this.v.d = null;
        this.X = -1;
        this.Y = null;
        this.V = -9223372036854775807L;
        this.G1 = false;
        this.U = -9223372036854775807L;
        this.F1 = false;
        this.R = false;
        this.S = false;
        this.Z = false;
        this.i1 = false;
        this.I1 = -9223372036854775807L;
        this.J1 = -9223372036854775807L;
        this.P1 = -9223372036854775807L;
        this.D1 = (byte) 0;
        this.E1 = (byte) 0;
        this.C1 = this.B1 ? (byte) 1 : (byte) 0;
    }

    public final void J() {
        I();
        this.L = null;
        this.N = null;
        this.H = null;
        this.I = null;
        this.J = false;
        this.H1 = false;
        this.K = -1.0f;
        this.O = 0;
        this.P = false;
        this.Q = false;
        this.T = false;
        this.B1 = false;
        this.C1 = (byte) 0;
    }

    public final boolean K() {
        if (this.G == null) {
            return false;
        }
        byte b = this.E1;
        if (b == 3 || ((this.P && !this.H1) || (this.Q && this.G1))) {
            H();
            return true;
        }
        if (b == 2) {
            int i = vi50.a;
            try {
                iq60 iq60Var = this.S1;
                iq60Var.getClass();
                this.R1 = iq60Var;
                this.D1 = (byte) 0;
                this.E1 = (byte) 0;
            } catch (zzhs e) {
                uwm.U("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
                H();
                return true;
            }
        }
        a0();
        return false;
    }

    public boolean L(r670 r670Var) {
        return true;
    }

    public boolean M(h170 h170Var) {
        return true;
    }

    public boolean N(vj60 vj60Var) {
        return false;
    }

    public final void O(p170 p170Var) {
        this.O1 = p170Var;
        if (p170Var.c != -9223372036854775807L) {
            this.Q1 = true;
        }
    }

    public final boolean P() {
        if (this.F1) {
            this.D1 = (byte) 1;
            if (this.Q) {
                this.E1 = (byte) 3;
                return false;
            }
            this.E1 = (byte) 2;
            return true;
        }
        iq60 iq60Var = this.S1;
        iq60Var.getClass();
        this.R1 = iq60Var;
        this.D1 = (byte) 0;
        this.E1 = (byte) 0;
        return true;
    }

    public final boolean Q(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        r670 r670Var = this.C;
        return r670Var == null || !Objects.equals(r670Var.m, "audio/opus") || j - j2 > 80000;
    }

    public final boolean R(int i) throws zzhs {
        f000 f000Var = this.d;
        f000Var.d = null;
        f000Var.c = null;
        vj60 vj60Var = this.u;
        vj60Var.a();
        int iS = s(f000Var, vj60Var, i | 4);
        if (iS == -5) {
            V(f000Var);
            return true;
        }
        if (iS != -4 || !vj60Var.b(4)) {
            return false;
        }
        this.K1 = true;
        b0();
        return false;
    }

    public final boolean S(r670 r670Var) {
        int i = vi50.a;
        if (this.G != null && this.E1 != 3 && this.i != 0) {
            float f = this.F;
            r670Var.getClass();
            r670[] r670VarArr = this.k;
            r670VarArr.getClass();
            float fC = C(f, r670VarArr);
            float f2 = this.K;
            if (f2 != fC) {
                if (fC == -1.0f) {
                    X();
                    return false;
                }
                if (f2 != -1.0f || fC > this.t) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fC);
                    g170 g170Var = this.G;
                    g170Var.getClass();
                    g170Var.D(bundle);
                    this.K = fC;
                }
            }
        }
        return true;
    }

    public abstract int T(r670 r670Var);

    public abstract km60 U(h170 h170Var, r670 r670Var, r670 r670Var2);

    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    public km60 V(f000 f000Var) throws zzhs {
        int i;
        boolean z = true;
        this.M1 = true;
        r670 r670Var = (r670) f000Var.c;
        r670Var.getClass();
        String str = r670Var.m;
        if (str == null) {
            throw t(new IllegalArgumentException("Sample MIME type is null."), r670Var, false, 4005);
        }
        if (str.equals("video/av01") && !r670Var.p.isEmpty()) {
            r570 r570Var = new r570(r670Var);
            r570Var.o = null;
            r670Var = new r670(r570Var);
        }
        r670 r670Var2 = r670Var;
        this.S1 = (iq60) f000Var.d;
        this.B = r670Var2;
        if (this.y1) {
            this.A1 = true;
            return null;
        }
        g170 g170Var = this.G;
        if (g170Var == null) {
            this.L = null;
            E();
            return null;
        }
        h170 h170Var = this.N;
        h170Var.getClass();
        r670 r670Var3 = this.H;
        r670Var3.getClass();
        iq60 iq60Var = this.R1;
        iq60 iq60Var2 = this.S1;
        if (iq60Var != iq60Var2) {
            X();
            return new km60(h170Var.a, r670Var3, r670Var2, 0, 128);
        }
        boolean z2 = iq60Var2 != iq60Var;
        if (z2) {
            int i2 = vi50.a;
        }
        km60 km60VarU = U(h170Var, r670Var3, r670Var2);
        int i3 = km60VarU.d;
        if (i3 != 0) {
            i = 2;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (S(r670Var2)) {
                        this.H = r670Var2;
                        if (!z2 || P()) {
                        }
                    } else {
                        i = 16;
                    }
                } else if (S(r670Var2)) {
                    this.B1 = true;
                    this.C1 = (byte) 1;
                    int i4 = this.O;
                    if (i4 != 2 && (i4 != 1 || r670Var2.t != r670Var3.t || r670Var2.u != r670Var3.u)) {
                        z = false;
                    }
                    this.R = z;
                    this.H = r670Var2;
                    if (!z2 || P()) {
                    }
                } else {
                    i = 16;
                }
            } else if (S(r670Var2)) {
                this.H = r670Var2;
                if (z2) {
                    if (P()) {
                    }
                } else if (this.F1) {
                    this.D1 = (byte) 1;
                    if (this.Q) {
                        this.E1 = (byte) 3;
                    } else {
                        this.E1 = (byte) 1;
                    }
                }
            } else {
                i = 16;
            }
            return (i3 != 0 || (this.G == g170Var && this.E1 != 3)) ? km60VarU : new km60(h170Var.a, r670Var3, r670Var2, 0, i);
        }
        X();
        i = 0;
        if (i3 != 0) {
        }
    }

    public final void W() {
        this.A1 = false;
        this.x.a();
        this.w.a();
        this.z1 = false;
        this.y1 = false;
        ByteBuffer byteBuffer = ku40.a;
        k2o k2oVar = this.A;
        k2oVar.a = byteBuffer;
        k2oVar.c = 0;
        k2oVar.b = 2;
    }

    public final void X() {
        if (this.F1) {
            this.D1 = (byte) 1;
            this.E1 = (byte) 3;
        } else {
            H();
            E();
        }
    }

    public abstract f2w Y(h170 h170Var, r670 r670Var, float f);

    public abstract ArrayList Z(r670 r670Var);

    public final void a0() {
        try {
            g170 g170Var = this.G;
            i150.c(g170Var);
            g170Var.j();
        } finally {
            I();
        }
    }

    public final void b0() {
        byte b = this.E1;
        if (b == 1) {
            a0();
            return;
        }
        if (b != 2) {
            if (b != 3) {
                this.L1 = true;
                i0();
                return;
            } else {
                H();
                E();
                return;
            }
        }
        a0();
        iq60 iq60Var = this.S1;
        iq60Var.getClass();
        this.R1 = iq60Var;
        this.D1 = (byte) 0;
        this.E1 = (byte) 0;
    }

    public abstract void c0(vj60 vj60Var);

    public abstract void d0(Exception exc);

    public abstract void e0(long j, long j2, String str);

    public abstract void f0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // defpackage.gm60
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(defpackage.r670[] r13, long r14, long r16, defpackage.z270 r18) {
        /*
            r12 = this;
            p170 r13 = r12.O1
            long r0 = r13.c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L1e
            p170 r4 = new p170
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r14
            r9 = r16
            r4.<init>(r5, r7, r9)
            r12.O(r4)
            return
        L1e:
            java.util.ArrayDeque r13 = r12.z
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L52
            long r0 = r12.I1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L36
            long r4 = r12.P1
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L52
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L52
        L36:
            p170 r5 = new p170
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.O(r5)
            p170 r13 = r12.O1
            long r13 = r13.c
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L51
            r12.h0()
        L51:
            return
        L52:
            p170 r5 = new p170
            long r6 = r12.I1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r13.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q170.g(r670[], long, long, z270):void");
    }

    public abstract void g0(r670 r670Var, MediaFormat mediaFormat);

    public abstract void h0();

    public abstract void i0();

    public abstract boolean j0(long j, long j2, g170 g170Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, r670 r670Var);

    public boolean k0(r670 r670Var) {
        return false;
    }

    @Override // defpackage.gm60
    public void l(float f, float f2) {
        this.E = f;
        this.F = f2;
        S(this.H);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01de  */
    /* JADX WARN: Code duplicated, block: B:114:0x01df A[Catch: IllegalStateException -> 0x00b3, CryptoException -> 0x00b8, TryCatch #13 {CryptoException -> 0x00b8, IllegalStateException -> 0x00b3, blocks: (B:132:0x0229, B:47:0x00b0, B:57:0x00c3, B:59:0x00c7, B:61:0x00cd, B:66:0x00e8, B:67:0x00f7, B:71:0x0104, B:73:0x010a, B:122:0x0206, B:124:0x020c, B:125:0x020f, B:127:0x0215, B:129:0x0219, B:75:0x0116, B:77:0x011d, B:78:0x012b, B:80:0x013b, B:84:0x014a, B:85:0x014c, B:88:0x0152, B:90:0x0156, B:92:0x0160, B:94:0x016a, B:95:0x0192, B:96:0x019a, B:97:0x019b, B:99:0x01a2, B:101:0x01aa, B:103:0x01b2, B:104:0x01b9, B:109:0x01cc, B:111:0x01d8, B:116:0x01ef, B:120:0x01fa, B:114:0x01df, B:121:0x01fd, B:137:0x0238, B:139:0x0245, B:140:0x0250, B:142:0x0254, B:148:0x0260, B:152:0x026e, B:154:0x0274, B:156:0x027c, B:158:0x0286, B:160:0x028e, B:161:0x0291, B:162:0x0296, B:163:0x0297, B:165:0x029b, B:167:0x029f, B:169:0x02a3, B:170:0x02a6, B:173:0x02b9, B:175:0x02c7, B:176:0x02cb, B:178:0x02cf, B:179:0x02d6, B:181:0x02da, B:183:0x02e0, B:184:0x02e4, B:186:0x02ee, B:187:0x02fd, B:191:0x0309, B:197:0x0318, B:199:0x0326, B:201:0x032a, B:203:0x032e, B:205:0x033a, B:210:0x0345, B:213:0x0353, B:206:0x033d, B:208:0x0341), top: B:403:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01f6 A[LOOP:4: B:67:0x00f7->B:119:0x01f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x020c A[Catch: IllegalStateException -> 0x00b3, CryptoException -> 0x00b8, TryCatch #13 {CryptoException -> 0x00b8, IllegalStateException -> 0x00b3, blocks: (B:132:0x0229, B:47:0x00b0, B:57:0x00c3, B:59:0x00c7, B:61:0x00cd, B:66:0x00e8, B:67:0x00f7, B:71:0x0104, B:73:0x010a, B:122:0x0206, B:124:0x020c, B:125:0x020f, B:127:0x0215, B:129:0x0219, B:75:0x0116, B:77:0x011d, B:78:0x012b, B:80:0x013b, B:84:0x014a, B:85:0x014c, B:88:0x0152, B:90:0x0156, B:92:0x0160, B:94:0x016a, B:95:0x0192, B:96:0x019a, B:97:0x019b, B:99:0x01a2, B:101:0x01aa, B:103:0x01b2, B:104:0x01b9, B:109:0x01cc, B:111:0x01d8, B:116:0x01ef, B:120:0x01fa, B:114:0x01df, B:121:0x01fd, B:137:0x0238, B:139:0x0245, B:140:0x0250, B:142:0x0254, B:148:0x0260, B:152:0x026e, B:154:0x0274, B:156:0x027c, B:158:0x0286, B:160:0x028e, B:161:0x0291, B:162:0x0296, B:163:0x0297, B:165:0x029b, B:167:0x029f, B:169:0x02a3, B:170:0x02a6, B:173:0x02b9, B:175:0x02c7, B:176:0x02cb, B:178:0x02cf, B:179:0x02d6, B:181:0x02da, B:183:0x02e0, B:184:0x02e4, B:186:0x02ee, B:187:0x02fd, B:191:0x0309, B:197:0x0318, B:199:0x0326, B:201:0x032a, B:203:0x032e, B:205:0x033a, B:210:0x0345, B:213:0x0353, B:206:0x033d, B:208:0x0341), top: B:403:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:344:0x054e A[Catch: IllegalStateException -> 0x042e, CryptoException -> 0x0431, TryCatch #14 {CryptoException -> 0x0431, IllegalStateException -> 0x042e, blocks: (B:364:0x05c6, B:358:0x05a2, B:260:0x0410, B:262:0x0416, B:267:0x0434, B:268:0x0435, B:271:0x043b, B:273:0x043f, B:275:0x0447, B:277:0x0455, B:278:0x045b, B:279:0x045c, B:280:0x045f, B:281:0x0460, B:283:0x0464, B:284:0x046e, B:287:0x0475, B:289:0x047b, B:292:0x0484, B:294:0x0488, B:295:0x048d, B:297:0x0496, B:299:0x049c, B:301:0x04a4, B:302:0x04a9, B:304:0x04af, B:305:0x04b4, B:307:0x04b8, B:308:0x04c9, B:310:0x04cd, B:312:0x04d3, B:314:0x04da, B:315:0x04dd, B:317:0x04e3, B:318:0x04ee, B:320:0x04f4, B:322:0x04fc, B:324:0x0502, B:326:0x0508, B:328:0x0514, B:333:0x0524, B:329:0x0518, B:330:0x0519, B:332:0x0521, B:334:0x0527, B:335:0x0528, B:337:0x0536, B:341:0x0541, B:342:0x0543, B:344:0x054e, B:345:0x0551, B:348:0x055c, B:352:0x057a, B:349:0x0566, B:351:0x056a, B:354:0x058f, B:356:0x0591, B:357:0x05a1, B:360:0x05a9, B:362:0x05ac, B:363:0x05ad), top: B:403:0x0035, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:348:0x055c A[Catch: IllegalStateException -> 0x042e, CryptoException -> 0x0431, TRY_ENTER, TryCatch #14 {CryptoException -> 0x0431, IllegalStateException -> 0x042e, blocks: (B:364:0x05c6, B:358:0x05a2, B:260:0x0410, B:262:0x0416, B:267:0x0434, B:268:0x0435, B:271:0x043b, B:273:0x043f, B:275:0x0447, B:277:0x0455, B:278:0x045b, B:279:0x045c, B:280:0x045f, B:281:0x0460, B:283:0x0464, B:284:0x046e, B:287:0x0475, B:289:0x047b, B:292:0x0484, B:294:0x0488, B:295:0x048d, B:297:0x0496, B:299:0x049c, B:301:0x04a4, B:302:0x04a9, B:304:0x04af, B:305:0x04b4, B:307:0x04b8, B:308:0x04c9, B:310:0x04cd, B:312:0x04d3, B:314:0x04da, B:315:0x04dd, B:317:0x04e3, B:318:0x04ee, B:320:0x04f4, B:322:0x04fc, B:324:0x0502, B:326:0x0508, B:328:0x0514, B:333:0x0524, B:329:0x0518, B:330:0x0519, B:332:0x0521, B:334:0x0527, B:335:0x0528, B:337:0x0536, B:341:0x0541, B:342:0x0543, B:344:0x054e, B:345:0x0551, B:348:0x055c, B:352:0x057a, B:349:0x0566, B:351:0x056a, B:354:0x058f, B:356:0x0591, B:357:0x05a1, B:360:0x05a9, B:362:0x05ac, B:363:0x05ad), top: B:403:0x0035, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:349:0x0566 A[Catch: IllegalStateException -> 0x042e, CryptoException -> 0x0431, TryCatch #14 {CryptoException -> 0x0431, IllegalStateException -> 0x042e, blocks: (B:364:0x05c6, B:358:0x05a2, B:260:0x0410, B:262:0x0416, B:267:0x0434, B:268:0x0435, B:271:0x043b, B:273:0x043f, B:275:0x0447, B:277:0x0455, B:278:0x045b, B:279:0x045c, B:280:0x045f, B:281:0x0460, B:283:0x0464, B:284:0x046e, B:287:0x0475, B:289:0x047b, B:292:0x0484, B:294:0x0488, B:295:0x048d, B:297:0x0496, B:299:0x049c, B:301:0x04a4, B:302:0x04a9, B:304:0x04af, B:305:0x04b4, B:307:0x04b8, B:308:0x04c9, B:310:0x04cd, B:312:0x04d3, B:314:0x04da, B:315:0x04dd, B:317:0x04e3, B:318:0x04ee, B:320:0x04f4, B:322:0x04fc, B:324:0x0502, B:326:0x0508, B:328:0x0514, B:333:0x0524, B:329:0x0518, B:330:0x0519, B:332:0x0521, B:334:0x0527, B:335:0x0528, B:337:0x0536, B:341:0x0541, B:342:0x0543, B:344:0x054e, B:345:0x0551, B:348:0x055c, B:352:0x057a, B:349:0x0566, B:351:0x056a, B:354:0x058f, B:356:0x0591, B:357:0x05a1, B:360:0x05a9, B:362:0x05ac, B:363:0x05ad), top: B:403:0x0035, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:351:0x056a A[Catch: IllegalStateException -> 0x042e, CryptoException -> 0x0431, TryCatch #14 {CryptoException -> 0x0431, IllegalStateException -> 0x042e, blocks: (B:364:0x05c6, B:358:0x05a2, B:260:0x0410, B:262:0x0416, B:267:0x0434, B:268:0x0435, B:271:0x043b, B:273:0x043f, B:275:0x0447, B:277:0x0455, B:278:0x045b, B:279:0x045c, B:280:0x045f, B:281:0x0460, B:283:0x0464, B:284:0x046e, B:287:0x0475, B:289:0x047b, B:292:0x0484, B:294:0x0488, B:295:0x048d, B:297:0x0496, B:299:0x049c, B:301:0x04a4, B:302:0x04a9, B:304:0x04af, B:305:0x04b4, B:307:0x04b8, B:308:0x04c9, B:310:0x04cd, B:312:0x04d3, B:314:0x04da, B:315:0x04dd, B:317:0x04e3, B:318:0x04ee, B:320:0x04f4, B:322:0x04fc, B:324:0x0502, B:326:0x0508, B:328:0x0514, B:333:0x0524, B:329:0x0518, B:330:0x0519, B:332:0x0521, B:334:0x0527, B:335:0x0528, B:337:0x0536, B:341:0x0541, B:342:0x0543, B:344:0x054e, B:345:0x0551, B:348:0x055c, B:352:0x057a, B:349:0x0566, B:351:0x056a, B:354:0x058f, B:356:0x0591, B:357:0x05a1, B:360:0x05a9, B:362:0x05ac, B:363:0x05ad), top: B:403:0x0035, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:369:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:378:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:380:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:383:0x0608  */
    /* JADX WARN: Code duplicated, block: B:384:0x060b  */
    /* JADX WARN: Code duplicated, block: B:445:0x058f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0101  */
    /* JADX WARN: Code duplicated, block: B:73:0x010a A[Catch: IllegalStateException -> 0x00b3, CryptoException -> 0x00b8, TryCatch #13 {CryptoException -> 0x00b8, IllegalStateException -> 0x00b3, blocks: (B:132:0x0229, B:47:0x00b0, B:57:0x00c3, B:59:0x00c7, B:61:0x00cd, B:66:0x00e8, B:67:0x00f7, B:71:0x0104, B:73:0x010a, B:122:0x0206, B:124:0x020c, B:125:0x020f, B:127:0x0215, B:129:0x0219, B:75:0x0116, B:77:0x011d, B:78:0x012b, B:80:0x013b, B:84:0x014a, B:85:0x014c, B:88:0x0152, B:90:0x0156, B:92:0x0160, B:94:0x016a, B:95:0x0192, B:96:0x019a, B:97:0x019b, B:99:0x01a2, B:101:0x01aa, B:103:0x01b2, B:104:0x01b9, B:109:0x01cc, B:111:0x01d8, B:116:0x01ef, B:120:0x01fa, B:114:0x01df, B:121:0x01fd, B:137:0x0238, B:139:0x0245, B:140:0x0250, B:142:0x0254, B:148:0x0260, B:152:0x026e, B:154:0x0274, B:156:0x027c, B:158:0x0286, B:160:0x028e, B:161:0x0291, B:162:0x0296, B:163:0x0297, B:165:0x029b, B:167:0x029f, B:169:0x02a3, B:170:0x02a6, B:173:0x02b9, B:175:0x02c7, B:176:0x02cb, B:178:0x02cf, B:179:0x02d6, B:181:0x02da, B:183:0x02e0, B:184:0x02e4, B:186:0x02ee, B:187:0x02fd, B:191:0x0309, B:197:0x0318, B:199:0x0326, B:201:0x032a, B:203:0x032e, B:205:0x033a, B:210:0x0345, B:213:0x0353, B:206:0x033d, B:208:0x0341), top: B:403:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0116 A[Catch: IllegalStateException -> 0x00b3, CryptoException -> 0x00b8, TryCatch #13 {CryptoException -> 0x00b8, IllegalStateException -> 0x00b3, blocks: (B:132:0x0229, B:47:0x00b0, B:57:0x00c3, B:59:0x00c7, B:61:0x00cd, B:66:0x00e8, B:67:0x00f7, B:71:0x0104, B:73:0x010a, B:122:0x0206, B:124:0x020c, B:125:0x020f, B:127:0x0215, B:129:0x0219, B:75:0x0116, B:77:0x011d, B:78:0x012b, B:80:0x013b, B:84:0x014a, B:85:0x014c, B:88:0x0152, B:90:0x0156, B:92:0x0160, B:94:0x016a, B:95:0x0192, B:96:0x019a, B:97:0x019b, B:99:0x01a2, B:101:0x01aa, B:103:0x01b2, B:104:0x01b9, B:109:0x01cc, B:111:0x01d8, B:116:0x01ef, B:120:0x01fa, B:114:0x01df, B:121:0x01fd, B:137:0x0238, B:139:0x0245, B:140:0x0250, B:142:0x0254, B:148:0x0260, B:152:0x026e, B:154:0x0274, B:156:0x027c, B:158:0x0286, B:160:0x028e, B:161:0x0291, B:162:0x0296, B:163:0x0297, B:165:0x029b, B:167:0x029f, B:169:0x02a3, B:170:0x02a6, B:173:0x02b9, B:175:0x02c7, B:176:0x02cb, B:178:0x02cf, B:179:0x02d6, B:181:0x02da, B:183:0x02e0, B:184:0x02e4, B:186:0x02ee, B:187:0x02fd, B:191:0x0309, B:197:0x0318, B:199:0x0326, B:201:0x032a, B:203:0x032e, B:205:0x033a, B:210:0x0345, B:213:0x0353, B:206:0x033d, B:208:0x0341), top: B:403:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x012b A[Catch: IllegalStateException -> 0x00b3, CryptoException -> 0x00b8, TryCatch #13 {CryptoException -> 0x00b8, IllegalStateException -> 0x00b3, blocks: (B:132:0x0229, B:47:0x00b0, B:57:0x00c3, B:59:0x00c7, B:61:0x00cd, B:66:0x00e8, B:67:0x00f7, B:71:0x0104, B:73:0x010a, B:122:0x0206, B:124:0x020c, B:125:0x020f, B:127:0x0215, B:129:0x0219, B:75:0x0116, B:77:0x011d, B:78:0x012b, B:80:0x013b, B:84:0x014a, B:85:0x014c, B:88:0x0152, B:90:0x0156, B:92:0x0160, B:94:0x016a, B:95:0x0192, B:96:0x019a, B:97:0x019b, B:99:0x01a2, B:101:0x01aa, B:103:0x01b2, B:104:0x01b9, B:109:0x01cc, B:111:0x01d8, B:116:0x01ef, B:120:0x01fa, B:114:0x01df, B:121:0x01fd, B:137:0x0238, B:139:0x0245, B:140:0x0250, B:142:0x0254, B:148:0x0260, B:152:0x026e, B:154:0x0274, B:156:0x027c, B:158:0x0286, B:160:0x028e, B:161:0x0291, B:162:0x0296, B:163:0x0297, B:165:0x029b, B:167:0x029f, B:169:0x02a3, B:170:0x02a6, B:173:0x02b9, B:175:0x02c7, B:176:0x02cb, B:178:0x02cf, B:179:0x02d6, B:181:0x02da, B:183:0x02e0, B:184:0x02e4, B:186:0x02ee, B:187:0x02fd, B:191:0x0309, B:197:0x0318, B:199:0x0326, B:201:0x032a, B:203:0x032e, B:205:0x033a, B:210:0x0345, B:213:0x0353, B:206:0x033d, B:208:0x0341), top: B:403:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x013b A[Catch: IllegalStateException -> 0x00b3, CryptoException -> 0x00b8, TryCatch #13 {CryptoException -> 0x00b8, IllegalStateException -> 0x00b3, blocks: (B:132:0x0229, B:47:0x00b0, B:57:0x00c3, B:59:0x00c7, B:61:0x00cd, B:66:0x00e8, B:67:0x00f7, B:71:0x0104, B:73:0x010a, B:122:0x0206, B:124:0x020c, B:125:0x020f, B:127:0x0215, B:129:0x0219, B:75:0x0116, B:77:0x011d, B:78:0x012b, B:80:0x013b, B:84:0x014a, B:85:0x014c, B:88:0x0152, B:90:0x0156, B:92:0x0160, B:94:0x016a, B:95:0x0192, B:96:0x019a, B:97:0x019b, B:99:0x01a2, B:101:0x01aa, B:103:0x01b2, B:104:0x01b9, B:109:0x01cc, B:111:0x01d8, B:116:0x01ef, B:120:0x01fa, B:114:0x01df, B:121:0x01fd, B:137:0x0238, B:139:0x0245, B:140:0x0250, B:142:0x0254, B:148:0x0260, B:152:0x026e, B:154:0x0274, B:156:0x027c, B:158:0x0286, B:160:0x028e, B:161:0x0291, B:162:0x0296, B:163:0x0297, B:165:0x029b, B:167:0x029f, B:169:0x02a3, B:170:0x02a6, B:173:0x02b9, B:175:0x02c7, B:176:0x02cb, B:178:0x02cf, B:179:0x02d6, B:181:0x02da, B:183:0x02e0, B:184:0x02e4, B:186:0x02ee, B:187:0x02fd, B:191:0x0309, B:197:0x0318, B:199:0x0326, B:201:0x032a, B:203:0x032e, B:205:0x033a, B:210:0x0345, B:213:0x0353, B:206:0x033d, B:208:0x0341), top: B:403:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0145  */
    /* JADX WARN: Code duplicated, block: B:83:0x0146  */
    /* JADX WARN: Code duplicated, block: B:88:0x0152 A[Catch: IllegalStateException -> 0x00b3, CryptoException -> 0x00b8, TRY_ENTER, TryCatch #13 {CryptoException -> 0x00b8, IllegalStateException -> 0x00b3, blocks: (B:132:0x0229, B:47:0x00b0, B:57:0x00c3, B:59:0x00c7, B:61:0x00cd, B:66:0x00e8, B:67:0x00f7, B:71:0x0104, B:73:0x010a, B:122:0x0206, B:124:0x020c, B:125:0x020f, B:127:0x0215, B:129:0x0219, B:75:0x0116, B:77:0x011d, B:78:0x012b, B:80:0x013b, B:84:0x014a, B:85:0x014c, B:88:0x0152, B:90:0x0156, B:92:0x0160, B:94:0x016a, B:95:0x0192, B:96:0x019a, B:97:0x019b, B:99:0x01a2, B:101:0x01aa, B:103:0x01b2, B:104:0x01b9, B:109:0x01cc, B:111:0x01d8, B:116:0x01ef, B:120:0x01fa, B:114:0x01df, B:121:0x01fd, B:137:0x0238, B:139:0x0245, B:140:0x0250, B:142:0x0254, B:148:0x0260, B:152:0x026e, B:154:0x0274, B:156:0x027c, B:158:0x0286, B:160:0x028e, B:161:0x0291, B:162:0x0296, B:163:0x0297, B:165:0x029b, B:167:0x029f, B:169:0x02a3, B:170:0x02a6, B:173:0x02b9, B:175:0x02c7, B:176:0x02cb, B:178:0x02cf, B:179:0x02d6, B:181:0x02da, B:183:0x02e0, B:184:0x02e4, B:186:0x02ee, B:187:0x02fd, B:191:0x0309, B:197:0x0318, B:199:0x0326, B:201:0x032a, B:203:0x032e, B:205:0x033a, B:210:0x0345, B:213:0x0353, B:206:0x033d, B:208:0x0341), top: B:403:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0156 A[Catch: IllegalStateException -> 0x00b3, CryptoException -> 0x00b8, TryCatch #13 {CryptoException -> 0x00b8, IllegalStateException -> 0x00b3, blocks: (B:132:0x0229, B:47:0x00b0, B:57:0x00c3, B:59:0x00c7, B:61:0x00cd, B:66:0x00e8, B:67:0x00f7, B:71:0x0104, B:73:0x010a, B:122:0x0206, B:124:0x020c, B:125:0x020f, B:127:0x0215, B:129:0x0219, B:75:0x0116, B:77:0x011d, B:78:0x012b, B:80:0x013b, B:84:0x014a, B:85:0x014c, B:88:0x0152, B:90:0x0156, B:92:0x0160, B:94:0x016a, B:95:0x0192, B:96:0x019a, B:97:0x019b, B:99:0x01a2, B:101:0x01aa, B:103:0x01b2, B:104:0x01b9, B:109:0x01cc, B:111:0x01d8, B:116:0x01ef, B:120:0x01fa, B:114:0x01df, B:121:0x01fd, B:137:0x0238, B:139:0x0245, B:140:0x0250, B:142:0x0254, B:148:0x0260, B:152:0x026e, B:154:0x0274, B:156:0x027c, B:158:0x0286, B:160:0x028e, B:161:0x0291, B:162:0x0296, B:163:0x0297, B:165:0x029b, B:167:0x029f, B:169:0x02a3, B:170:0x02a6, B:173:0x02b9, B:175:0x02c7, B:176:0x02cb, B:178:0x02cf, B:179:0x02d6, B:181:0x02da, B:183:0x02e0, B:184:0x02e4, B:186:0x02ee, B:187:0x02fd, B:191:0x0309, B:197:0x0318, B:199:0x0326, B:201:0x032a, B:203:0x032e, B:205:0x033a, B:210:0x0345, B:213:0x0353, B:206:0x033d, B:208:0x0341), top: B:403:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0160 A[Catch: IllegalStateException -> 0x00b3, CryptoException -> 0x00b8, TryCatch #13 {CryptoException -> 0x00b8, IllegalStateException -> 0x00b3, blocks: (B:132:0x0229, B:47:0x00b0, B:57:0x00c3, B:59:0x00c7, B:61:0x00cd, B:66:0x00e8, B:67:0x00f7, B:71:0x0104, B:73:0x010a, B:122:0x0206, B:124:0x020c, B:125:0x020f, B:127:0x0215, B:129:0x0219, B:75:0x0116, B:77:0x011d, B:78:0x012b, B:80:0x013b, B:84:0x014a, B:85:0x014c, B:88:0x0152, B:90:0x0156, B:92:0x0160, B:94:0x016a, B:95:0x0192, B:96:0x019a, B:97:0x019b, B:99:0x01a2, B:101:0x01aa, B:103:0x01b2, B:104:0x01b9, B:109:0x01cc, B:111:0x01d8, B:116:0x01ef, B:120:0x01fa, B:114:0x01df, B:121:0x01fd, B:137:0x0238, B:139:0x0245, B:140:0x0250, B:142:0x0254, B:148:0x0260, B:152:0x026e, B:154:0x0274, B:156:0x027c, B:158:0x0286, B:160:0x028e, B:161:0x0291, B:162:0x0296, B:163:0x0297, B:165:0x029b, B:167:0x029f, B:169:0x02a3, B:170:0x02a6, B:173:0x02b9, B:175:0x02c7, B:176:0x02cb, B:178:0x02cf, B:179:0x02d6, B:181:0x02da, B:183:0x02e0, B:184:0x02e4, B:186:0x02ee, B:187:0x02fd, B:191:0x0309, B:197:0x0318, B:199:0x0326, B:201:0x032a, B:203:0x032e, B:205:0x033a, B:210:0x0345, B:213:0x0353, B:206:0x033d, B:208:0x0341), top: B:403:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01a2 A[Catch: IllegalStateException -> 0x00b3, CryptoException -> 0x00b8, TryCatch #13 {CryptoException -> 0x00b8, IllegalStateException -> 0x00b3, blocks: (B:132:0x0229, B:47:0x00b0, B:57:0x00c3, B:59:0x00c7, B:61:0x00cd, B:66:0x00e8, B:67:0x00f7, B:71:0x0104, B:73:0x010a, B:122:0x0206, B:124:0x020c, B:125:0x020f, B:127:0x0215, B:129:0x0219, B:75:0x0116, B:77:0x011d, B:78:0x012b, B:80:0x013b, B:84:0x014a, B:85:0x014c, B:88:0x0152, B:90:0x0156, B:92:0x0160, B:94:0x016a, B:95:0x0192, B:96:0x019a, B:97:0x019b, B:99:0x01a2, B:101:0x01aa, B:103:0x01b2, B:104:0x01b9, B:109:0x01cc, B:111:0x01d8, B:116:0x01ef, B:120:0x01fa, B:114:0x01df, B:121:0x01fd, B:137:0x0238, B:139:0x0245, B:140:0x0250, B:142:0x0254, B:148:0x0260, B:152:0x026e, B:154:0x0274, B:156:0x027c, B:158:0x0286, B:160:0x028e, B:161:0x0291, B:162:0x0296, B:163:0x0297, B:165:0x029b, B:167:0x029f, B:169:0x02a3, B:170:0x02a6, B:173:0x02b9, B:175:0x02c7, B:176:0x02cb, B:178:0x02cf, B:179:0x02d6, B:181:0x02da, B:183:0x02e0, B:184:0x02e4, B:186:0x02ee, B:187:0x02fd, B:191:0x0309, B:197:0x0318, B:199:0x0326, B:201:0x032a, B:203:0x032e, B:205:0x033a, B:210:0x0345, B:213:0x0353, B:206:0x033d, B:208:0x0341), top: B:403:0x0035 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r27v0, types: [gm60, q170] */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.media.MediaFormat, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [java.lang.Object, java.lang.Throwable, java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v2 */
    @Override // defpackage.gm60
    public void o(long j, long j2) throws zzhs {
        ?? r13;
        int i;
        boolean z;
        ?? r5;
        zzry zzryVarD;
        int i2;
        StackTraceElement[] stackTrace;
        vj60 vj60Var;
        ?? r3;
        boolean z2;
        f000 f000Var;
        int iS;
        vj60 vj60Var2;
        char c;
        int i3;
        r670 r670Var;
        long j3;
        r670 r670Var2;
        nz6 nz6Var;
        ArrayDeque arrayDeque;
        nz6 nz6Var2;
        f000 f000Var2;
        vj60 vj60Var3;
        int i4;
        int i5;
        char c2;
        int i6;
        ByteBuffer byteBuffer;
        ArrayDeque arrayDeque2 = this.z;
        f170 f170Var = this.x;
        vj60 vj60Var4 = this.v;
        nz6 nz6Var3 = vj60Var4.c;
        int i7 = 1;
        try {
            try {
                if (this.L1) {
                    i0();
                    return;
                }
                byte b = 2;
                if (this.B != null || R(2)) {
                    E();
                    boolean z3 = this.y1;
                    char c3 = 0;
                    char c4 = 0;
                    f000 f000Var3 = this.d;
                    i = 4;
                    byte b2 = -5;
                    int i8 = -5;
                    ?? r14 = 0;
                    try {
                        try {
                            try {
                                if (!z3) {
                                    vj60 vj60Var5 = vj60Var4;
                                    ?? r4 = 0;
                                    boolean z4 = true;
                                    char c5 = 0;
                                    f000 f000Var4 = f000Var3;
                                    int i9 = 4;
                                    boolean z5 = false;
                                    if (this.G != null) {
                                        u();
                                        SystemClock.elapsedRealtime();
                                        Trace.beginSection("drainAndFeed");
                                        while (true) {
                                            g170 g170Var = this.G;
                                            if (g170Var == null) {
                                                throw r4;
                                            }
                                            boolean z6 = this.X >= 0 ? z4 : z5;
                                            MediaCodec.BufferInfo bufferInfo = this.y;
                                            if (!z6) {
                                                int iA = g170Var.A(bufferInfo);
                                                if (iA >= 0) {
                                                    if (!this.S) {
                                                        if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                                                            b0();
                                                            arrayDeque = arrayDeque2;
                                                            nz6Var2 = nz6Var3;
                                                            f000Var2 = f000Var4;
                                                            i4 = -1;
                                                            vj60Var3 = vj60Var5;
                                                            i5 = i9;
                                                            break;
                                                        }
                                                        this.X = iA;
                                                        ByteBuffer byteBufferY = g170Var.y(iA);
                                                        this.Y = byteBufferY;
                                                        if (byteBufferY != null) {
                                                            byteBufferY.position(bufferInfo.offset);
                                                            this.Y.limit(bufferInfo.offset + bufferInfo.size);
                                                        }
                                                        long j4 = bufferInfo.presentationTimeUs;
                                                        nz6Var = nz6Var3;
                                                        this.Z = j4 < this.m ? z4 : z5;
                                                        long j5 = this.J1;
                                                        this.i1 = (j5 == -9223372036854775807L || j5 > j4) ? z5 : z4;
                                                        r670 r670Var3 = (r670) this.O1.d.k(j4);
                                                        if (r670Var3 == null && this.Q1 && this.I != null) {
                                                            r670Var3 = (r670) this.O1.d.j();
                                                        }
                                                        if (r670Var3 != null) {
                                                            this.C = r670Var3;
                                                        } else if (this.J && (r670Var3 = this.C) != null) {
                                                        }
                                                        g0(r670Var3, this.I);
                                                        this.J = z5;
                                                        this.Q1 = z5;
                                                    } else {
                                                        this.S = z5;
                                                        g170Var.B(iA);
                                                    }
                                                } else {
                                                    if (iA != -2) {
                                                        if (this.T && (this.K1 || this.D1 == b)) {
                                                            b0();
                                                        }
                                                        long j6 = this.U;
                                                        if (j6 != -9223372036854775807L) {
                                                            long j7 = j6 + 100;
                                                            u();
                                                            if (j7 < System.currentTimeMillis()) {
                                                                b0();
                                                            }
                                                        }
                                                        arrayDeque = arrayDeque2;
                                                        nz6Var2 = nz6Var3;
                                                        f000Var2 = f000Var4;
                                                        i4 = -1;
                                                        vj60Var3 = vj60Var5;
                                                        i5 = i9;
                                                        break;
                                                    }
                                                    this.H1 = z4;
                                                    g170 g170Var2 = this.G;
                                                    if (g170Var2 == null) {
                                                        throw r4;
                                                    }
                                                    MediaFormat mediaFormatI = g170Var2.i();
                                                    if (this.O != 0 && mediaFormatI.getInteger("width") == 32 && mediaFormatI.getInteger("height") == 32) {
                                                        this.S = z4;
                                                    } else {
                                                        this.I = mediaFormatI;
                                                        this.J = z4;
                                                    }
                                                }
                                            } else {
                                                nz6Var = nz6Var3;
                                            }
                                            f000 f000Var5 = f000Var4;
                                            ByteBuffer byteBuffer2 = this.Y;
                                            int i10 = this.X;
                                            int i11 = bufferInfo.flags;
                                            nz6 nz6Var4 = nz6Var;
                                            long j8 = bufferInfo.presentationTimeUs;
                                            boolean z7 = this.Z;
                                            vj60 vj60Var6 = vj60Var5;
                                            boolean z8 = this.i1;
                                            r670 r670Var4 = this.C;
                                            if (r670Var4 == null) {
                                                throw null;
                                            }
                                            arrayDeque = arrayDeque2;
                                            nz6Var2 = nz6Var4;
                                            f000Var2 = f000Var5;
                                            vj60Var3 = vj60Var6;
                                            if (!j0(j, j2, g170Var, byteBuffer2, i10, i11, 1, j8, z7, z8, r670Var4)) {
                                                i4 = -1;
                                                r4 = 0;
                                                i5 = 4;
                                                break;
                                            }
                                            F(bufferInfo.presentationTimeUs);
                                            i5 = 4;
                                            boolean z9 = (bufferInfo.flags & 4) != 0;
                                            if (!z9 && this.G1 && this.i1) {
                                                u();
                                                this.U = System.currentTimeMillis();
                                            }
                                            i4 = -1;
                                            this.X = -1;
                                            r4 = 0;
                                            r4 = 0;
                                            this.Y = null;
                                            if (z9) {
                                                b0();
                                                break;
                                            }
                                            i9 = 4;
                                            arrayDeque2 = arrayDeque;
                                            nz6Var3 = nz6Var2;
                                            f000Var4 = f000Var2;
                                            vj60Var5 = vj60Var3;
                                            z4 = true;
                                            z5 = false;
                                            b = 2;
                                            c5 = 0;
                                        }
                                        while (true) {
                                            g170 g170Var3 = this.G;
                                            if (g170Var3 != null && this.D1 != 2 && !this.K1) {
                                                if (this.W < 0) {
                                                    int iB = g170Var3.b();
                                                    this.W = iB;
                                                    if (iB >= 0) {
                                                        vj60Var3 = vj60Var3;
                                                        vj60Var3.d = g170Var3.g(iB);
                                                        vj60Var3.a();
                                                    }
                                                } else {
                                                    vj60Var3 = vj60Var3;
                                                }
                                                i = 1;
                                                if (this.D1 == 1) {
                                                    if (!this.T) {
                                                        this.G1 = true;
                                                        g170Var3.r(this.W, 0L, 0, 4);
                                                        this.W = i4;
                                                        vj60Var3.d = r4;
                                                    }
                                                    this.D1 = (byte) 2;
                                                    Trace.endSection();
                                                } else {
                                                    try {
                                                        if (this.R) {
                                                            this.R = false;
                                                            ByteBuffer byteBuffer3 = vj60Var3.d;
                                                            if (byteBuffer3 == null) {
                                                                throw r4;
                                                            }
                                                            byteBuffer3.put(T1);
                                                            g170Var3.r(this.W, 0L, 38, 0);
                                                            this.W = i4;
                                                            vj60Var3.d = r4;
                                                            this.F1 = true;
                                                        } else {
                                                            b2 = 0;
                                                            i8 = 0;
                                                            b2 = 0;
                                                            i8 = 0;
                                                            if (this.C1 == 1) {
                                                                int i12 = 0;
                                                                while (true) {
                                                                    r670 r670Var5 = this.H;
                                                                    if (r670Var5 == null) {
                                                                        throw r4;
                                                                    }
                                                                    if (i12 >= r670Var5.p.size()) {
                                                                        this.C1 = (byte) 2;
                                                                        break;
                                                                    }
                                                                    byte[] bArr = (byte[]) this.H.p.get(i12);
                                                                    ByteBuffer byteBuffer4 = vj60Var3.d;
                                                                    if (byteBuffer4 == null) {
                                                                        throw r4;
                                                                    }
                                                                    byteBuffer4.put(bArr);
                                                                    i12++;
                                                                }
                                                            }
                                                            ByteBuffer byteBuffer5 = vj60Var3.d;
                                                            if (byteBuffer5 == null) {
                                                                throw r4;
                                                            }
                                                            int iPosition = byteBuffer5.position();
                                                            f000 f000Var6 = f000Var2;
                                                            f000Var6.d = r4;
                                                            f000Var6.c = r4;
                                                            try {
                                                                int iS2 = s(f000Var6, vj60Var3, 0);
                                                                if (iS2 != -3) {
                                                                    if (iS2 == -5) {
                                                                        if (this.C1 == 2) {
                                                                            vj60Var3.a();
                                                                            this.C1 = (byte) 1;
                                                                        }
                                                                        V(f000Var6);
                                                                    } else if (vj60Var3.b(i5)) {
                                                                        this.J1 = this.I1;
                                                                        if (this.C1 == 2) {
                                                                            vj60Var3.a();
                                                                            this.C1 = (byte) 1;
                                                                        }
                                                                        this.K1 = true;
                                                                        if (!this.F1) {
                                                                            b0();
                                                                        } else if (!this.T) {
                                                                            this.G1 = true;
                                                                            g170Var3.r(this.W, 0L, 0, 4);
                                                                            this.W = i4;
                                                                            vj60Var3.d = r4;
                                                                        }
                                                                    } else if (!this.F1 && !vj60Var3.c()) {
                                                                        vj60Var3.a();
                                                                        if (this.C1 == 2) {
                                                                            this.C1 = (byte) 1;
                                                                        }
                                                                    } else if (N(vj60Var3)) {
                                                                        vj60Var3.a();
                                                                        this.N1.e++;
                                                                    } else {
                                                                        boolean zF = vj60Var3.f();
                                                                        if (zF) {
                                                                            nz6Var2 = nz6Var2;
                                                                            nz6Var2.a(iPosition);
                                                                        } else {
                                                                            nz6Var2 = nz6Var2;
                                                                        }
                                                                        long j9 = vj60Var3.f;
                                                                        if (this.M1) {
                                                                            if (arrayDeque.isEmpty()) {
                                                                                quy quyVar = this.O1.d;
                                                                                r670 r670Var6 = this.B;
                                                                                if (r670Var6 == null) {
                                                                                    throw r4;
                                                                                }
                                                                                quyVar.l(j9, r670Var6);
                                                                            } else {
                                                                                quy quyVar2 = ((p170) arrayDeque.peekLast()).d;
                                                                                r670 r670Var7 = this.B;
                                                                                if (r670Var7 == null) {
                                                                                    throw r4;
                                                                                }
                                                                                quyVar2.l(j9, r670Var7);
                                                                            }
                                                                            this.M1 = false;
                                                                        }
                                                                        long jMax = Math.max(this.I1, j9);
                                                                        this.I1 = jMax;
                                                                        if (m()) {
                                                                            c2 = 0;
                                                                        } else {
                                                                            c2 = 0;
                                                                            if (vj60Var3.b(536870912)) {
                                                                            }
                                                                            vj60Var3.e();
                                                                            if (vj60Var3.b(268435456)) {
                                                                                c0(vj60Var3);
                                                                            }
                                                                            G();
                                                                            l0();
                                                                            i6 = this.W;
                                                                            if (zF) {
                                                                                g170Var3.m(i6, nz6Var2, j9);
                                                                            } else {
                                                                                byteBuffer = vj60Var3.d;
                                                                                if (byteBuffer != null) {
                                                                                    throw r4;
                                                                                }
                                                                                g170Var3.r(i6, j9, byteBuffer.limit(), 0);
                                                                            }
                                                                            this.W = i4;
                                                                            vj60Var3.d = r4;
                                                                            this.F1 = true;
                                                                            this.C1 = (byte) 0;
                                                                            this.N1.d++;
                                                                            f000Var2 = f000Var6;
                                                                            i5 = 4;
                                                                        }
                                                                        this.J1 = jMax;
                                                                        vj60Var3.e();
                                                                        if (vj60Var3.b(268435456)) {
                                                                            c0(vj60Var3);
                                                                        }
                                                                        G();
                                                                        l0();
                                                                        i6 = this.W;
                                                                        if (zF) {
                                                                            g170Var3.m(i6, nz6Var2, j9);
                                                                        } else {
                                                                            byteBuffer = vj60Var3.d;
                                                                            if (byteBuffer != null) {
                                                                                throw r4;
                                                                            }
                                                                            g170Var3.r(i6, j9, byteBuffer.limit(), 0);
                                                                        }
                                                                        this.W = i4;
                                                                        vj60Var3.d = r4;
                                                                        this.F1 = true;
                                                                        this.C1 = (byte) 0;
                                                                        this.N1.d++;
                                                                        f000Var2 = f000Var6;
                                                                        i5 = 4;
                                                                    }
                                                                    f000Var2 = f000Var6;
                                                                } else if (m()) {
                                                                    this.J1 = this.I1;
                                                                }
                                                                Trace.endSection();
                                                            } catch (zzgz e) {
                                                                d0(e);
                                                                R(0);
                                                                a0();
                                                            }
                                                        }
                                                    } catch (IllegalStateException e2) {
                                                        e = e2;
                                                    }
                                                }
                                                e = e2;
                                                i8 = 0;
                                            }
                                            Trace.endSection();
                                        }
                                    } else {
                                        zh8 zh8Var = this.N1;
                                        int i13 = zh8Var.e;
                                        o470 o470Var = this.j;
                                        o470Var.getClass();
                                        zh8Var.e = i13 + o470Var.a(j - this.l);
                                        R(1);
                                    }
                                    this.N1.a();
                                    return;
                                }
                                try {
                                    try {
                                        Trace.beginSection("bypassRender");
                                        while (true) {
                                            i150.f((this.L1 ? 1 : 0) ^ i7);
                                            try {
                                                if (f170Var.i()) {
                                                    ByteBuffer byteBuffer6 = f170Var.d;
                                                    int i14 = this.X;
                                                    int i15 = f170Var.j;
                                                    vj60 vj60Var7 = vj60Var4;
                                                    long j10 = f170Var.f;
                                                    boolean zQ = Q(this.m, f170Var.i);
                                                    ?? r6 = r14;
                                                    boolean zB = f170Var.b(i);
                                                    r670 r670Var8 = this.C;
                                                    if (r670Var8 == null) {
                                                        throw r6;
                                                    }
                                                    vj60Var = vj60Var7;
                                                    if (j0(j, j2, null, byteBuffer6, i14, 0, i15, j10, zQ, zB, r670Var8)) {
                                                        F(f170Var.i);
                                                        f170Var.a();
                                                        r3 = 0;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    z2 = false;
                                                    break;
                                                }
                                                vj60Var = vj60Var4;
                                                r3 = r14;
                                                if (!this.K1) {
                                                    i7 = 1;
                                                    try {
                                                        boolean z10 = this.z1;
                                                        vj60 vj60Var8 = this.w;
                                                        if (z10) {
                                                            i150.f(f170Var.h(vj60Var8));
                                                            z2 = false;
                                                            this.z1 = false;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        if (!this.A1) {
                                                            i150.f(!this.K1);
                                                            f000Var = f000Var3;
                                                            f000Var.d = r3;
                                                            f000Var.c = r3;
                                                            vj60Var8.a();
                                                            while (true) {
                                                                vj60Var8.a();
                                                                iS = s(f000Var, vj60Var8, z2 ? 1 : 0);
                                                                if (iS != -5) {
                                                                    vj60Var2 = vj60Var;
                                                                    c = 0;
                                                                    i3 = 4;
                                                                    V(f000Var);
                                                                    break;
                                                                }
                                                                if (iS != -4) {
                                                                    if (m()) {
                                                                        this.J1 = this.I1;
                                                                    }
                                                                    vj60Var2 = vj60Var;
                                                                    c = 0;
                                                                    i3 = 4;
                                                                    break;
                                                                }
                                                                if (vj60Var8.b(4)) {
                                                                    this.K1 = true;
                                                                    this.J1 = this.I1;
                                                                    i3 = 4;
                                                                    vj60Var2 = vj60Var;
                                                                    c = 0;
                                                                    break;
                                                                }
                                                                long jMax2 = Math.max(this.I1, vj60Var8.f);
                                                                this.I1 = jMax2;
                                                                if (m()) {
                                                                    vj60Var2 = vj60Var;
                                                                    c = 0;
                                                                } else {
                                                                    vj60Var2 = vj60Var;
                                                                    c = 0;
                                                                    if (vj60Var2.b(536870912)) {
                                                                    }
                                                                    if (this.M1) {
                                                                        r670Var2 = this.B;
                                                                        if (r670Var2 != null) {
                                                                            throw r3;
                                                                        }
                                                                        this.C = r670Var2;
                                                                        if (Objects.equals(r670Var2.m, "audio/opus") && !this.C.p.isEmpty()) {
                                                                            byte[] bArr2 = (byte[]) this.C.p.get(z2 ? 1 : 0);
                                                                            int i16 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                                                                            r570 r570VarA = this.C.a();
                                                                            r570VarA.E = i16;
                                                                            this.C = new r670(r570VarA);
                                                                        }
                                                                        g0(this.C, r3);
                                                                        this.M1 = z2;
                                                                    }
                                                                    vj60Var8.e();
                                                                    r670Var = this.C;
                                                                    if (r670Var == null && Objects.equals(r670Var.m, "audio/opus")) {
                                                                        if (vj60Var8.b(268435456)) {
                                                                            vj60Var8.b = this.C;
                                                                            c0(vj60Var8);
                                                                        }
                                                                        i3 = 4;
                                                                        if (this.m - vj60Var8.f <= 80000 ? true : z2 ? 1 : 0) {
                                                                            this.A.b(vj60Var8, this.C.p);
                                                                        }
                                                                    } else {
                                                                        i3 = 4;
                                                                    }
                                                                    if (!f170Var.i()) {
                                                                        j3 = this.m;
                                                                        if (Q(j3, f170Var.i) == Q(j3, vj60Var8.f)) {
                                                                        }
                                                                        this.z1 = true;
                                                                        break;
                                                                    }
                                                                    if (!f170Var.h(vj60Var8)) {
                                                                        this.z1 = true;
                                                                        break;
                                                                    }
                                                                    vj60Var = vj60Var2;
                                                                }
                                                                this.J1 = jMax2;
                                                                if (this.M1) {
                                                                    r670Var2 = this.B;
                                                                    if (r670Var2 != null) {
                                                                        throw r3;
                                                                    }
                                                                    this.C = r670Var2;
                                                                    if (Objects.equals(r670Var2.m, "audio/opus")) {
                                                                        byte[] bArr3 = (byte[]) this.C.p.get(z2 ? 1 : 0);
                                                                        int i17 = (bArr3[10] & 255) | ((bArr3[11] & 255) << 8);
                                                                        r570 r570VarA2 = this.C.a();
                                                                        r570VarA2.E = i17;
                                                                        this.C = new r670(r570VarA2);
                                                                    }
                                                                    g0(this.C, r3);
                                                                    this.M1 = z2;
                                                                }
                                                                vj60Var8.e();
                                                                r670Var = this.C;
                                                                if (r670Var == null) {
                                                                    i3 = 4;
                                                                } else {
                                                                    i3 = 4;
                                                                }
                                                                if (!f170Var.i()) {
                                                                    j3 = this.m;
                                                                    if (Q(j3, f170Var.i) == Q(j3, vj60Var8.f)) {
                                                                    }
                                                                    this.z1 = true;
                                                                    break;
                                                                }
                                                                if (!f170Var.h(vj60Var8)) {
                                                                    this.z1 = true;
                                                                    break;
                                                                }
                                                                vj60Var = vj60Var2;
                                                            }
                                                            if (f170Var.i()) {
                                                                f170Var.e();
                                                            }
                                                            if (f170Var.i() && !this.K1 && !this.A1) {
                                                                break;
                                                            }
                                                            vj60Var4 = vj60Var2;
                                                            f000Var3 = f000Var;
                                                            c4 = c;
                                                            i = i3;
                                                            c3 = 0;
                                                            r14 = r3;
                                                        } else {
                                                            if (!f170Var.i()) {
                                                                W();
                                                                this.A1 = z2;
                                                                E();
                                                                if (!this.y1) {
                                                                    break;
                                                                }
                                                                i150.f(!this.K1);
                                                                f000Var = f000Var3;
                                                                f000Var.d = r3;
                                                                f000Var.c = r3;
                                                                vj60Var8.a();
                                                                while (true) {
                                                                    vj60Var8.a();
                                                                    iS = s(f000Var, vj60Var8, z2 ? 1 : 0);
                                                                    if (iS != -5) {
                                                                        vj60Var2 = vj60Var;
                                                                        c = 0;
                                                                        i3 = 4;
                                                                        V(f000Var);
                                                                        break;
                                                                    }
                                                                    if (iS != -4) {
                                                                        if (m()) {
                                                                            this.J1 = this.I1;
                                                                        }
                                                                        vj60Var2 = vj60Var;
                                                                        c = 0;
                                                                        i3 = 4;
                                                                        break;
                                                                    }
                                                                    if (vj60Var8.b(4)) {
                                                                        this.K1 = true;
                                                                        this.J1 = this.I1;
                                                                        i3 = 4;
                                                                        vj60Var2 = vj60Var;
                                                                        c = 0;
                                                                        break;
                                                                    }
                                                                    long jMax3 = Math.max(this.I1, vj60Var8.f);
                                                                    this.I1 = jMax3;
                                                                    if (m()) {
                                                                        vj60Var2 = vj60Var;
                                                                        c = 0;
                                                                        if (vj60Var2.b(536870912)) {
                                                                        }
                                                                        if (this.M1) {
                                                                            r670Var2 = this.B;
                                                                            if (r670Var2 != null) {
                                                                                throw r3;
                                                                            }
                                                                            this.C = r670Var2;
                                                                            if (Objects.equals(r670Var2.m, "audio/opus")) {
                                                                                byte[] bArr4 = (byte[]) this.C.p.get(z2 ? 1 : 0);
                                                                                int i18 = (bArr4[10] & 255) | ((bArr4[11] & 255) << 8);
                                                                                r570 r570VarA3 = this.C.a();
                                                                                r570VarA3.E = i18;
                                                                                this.C = new r670(r570VarA3);
                                                                            }
                                                                            g0(this.C, r3);
                                                                            this.M1 = z2;
                                                                        }
                                                                        vj60Var8.e();
                                                                        r670Var = this.C;
                                                                        if (r670Var == null) {
                                                                            i3 = 4;
                                                                        } else {
                                                                            i3 = 4;
                                                                        }
                                                                        if (!f170Var.i()) {
                                                                            j3 = this.m;
                                                                            if (Q(j3, f170Var.i) == Q(j3, vj60Var8.f)) {
                                                                            }
                                                                            this.z1 = true;
                                                                            break;
                                                                        }
                                                                        if (!f170Var.h(vj60Var8)) {
                                                                            this.z1 = true;
                                                                            break;
                                                                        }
                                                                        vj60Var = vj60Var2;
                                                                    } else {
                                                                        vj60Var2 = vj60Var;
                                                                        c = 0;
                                                                    }
                                                                    this.J1 = jMax3;
                                                                    if (this.M1) {
                                                                        r670Var2 = this.B;
                                                                        if (r670Var2 != null) {
                                                                            throw r3;
                                                                        }
                                                                        this.C = r670Var2;
                                                                        if (Objects.equals(r670Var2.m, "audio/opus")) {
                                                                            byte[] bArr5 = (byte[]) this.C.p.get(z2 ? 1 : 0);
                                                                            int i19 = (bArr5[10] & 255) | ((bArr5[11] & 255) << 8);
                                                                            r570 r570VarA4 = this.C.a();
                                                                            r570VarA4.E = i19;
                                                                            this.C = new r670(r570VarA4);
                                                                        }
                                                                        g0(this.C, r3);
                                                                        this.M1 = z2;
                                                                    }
                                                                    vj60Var8.e();
                                                                    r670Var = this.C;
                                                                    if (r670Var == null) {
                                                                        i3 = 4;
                                                                    } else {
                                                                        i3 = 4;
                                                                    }
                                                                    if (!f170Var.i()) {
                                                                        j3 = this.m;
                                                                        if (Q(j3, f170Var.i) == Q(j3, vj60Var8.f)) {
                                                                        }
                                                                        this.z1 = true;
                                                                        break;
                                                                    }
                                                                    if (!f170Var.h(vj60Var8)) {
                                                                        this.z1 = true;
                                                                        break;
                                                                    }
                                                                    vj60Var = vj60Var2;
                                                                }
                                                                if (f170Var.i()) {
                                                                    f170Var.e();
                                                                }
                                                                if (f170Var.i()) {
                                                                }
                                                                vj60Var4 = vj60Var2;
                                                                f000Var3 = f000Var;
                                                                c4 = c;
                                                                i = i3;
                                                                c3 = 0;
                                                            } else {
                                                                f000Var3 = f000Var3;
                                                                vj60Var4 = vj60Var;
                                                                c3 = 0;
                                                                c4 = 0;
                                                                i = 4;
                                                            }
                                                            r14 = r3;
                                                        }
                                                        this.N1.a();
                                                        return;
                                                    } catch (IllegalStateException e3) {
                                                        e = e3;
                                                        i7 = 0;
                                                        i = i7;
                                                        i8 = i7;
                                                        z = e instanceof MediaCodec.CodecException;
                                                        if (!z) {
                                                            stackTrace = e.getStackTrace();
                                                            if (stackTrace.length > 0) {
                                                            }
                                                            throw e;
                                                        }
                                                        d0(e);
                                                        if (z) {
                                                            r5 = i8;
                                                        } else {
                                                            r5 = i8;
                                                        }
                                                        if (r5 != 0) {
                                                            H();
                                                        }
                                                        zzryVarD = D(e, this.N);
                                                        if (zzryVarD.b == 1101) {
                                                            i2 = 4006;
                                                        } else {
                                                            i2 = 4003;
                                                        }
                                                        throw t(zzryVarD, this.B, r5, i2);
                                                    }
                                                }
                                                i7 = 1;
                                                try {
                                                    this.L1 = true;
                                                    z2 = false;
                                                    break;
                                                } catch (IllegalStateException e4) {
                                                    e = e4;
                                                    i = 1;
                                                }
                                            } catch (IllegalStateException e5) {
                                                e = e5;
                                                i7 = 1;
                                            }
                                        }
                                        Trace.endSection();
                                        this.N1.a();
                                        return;
                                    } catch (IllegalStateException e6) {
                                        e = e6;
                                        i7 = i7;
                                    }
                                } catch (MediaCodec.CryptoException e7) {
                                    e = e7;
                                    i7 = 0;
                                    r13 = i7;
                                    throw t(e, this.B, r13, vi50.p(e.getErrorCode()));
                                }
                            } catch (IllegalStateException e8) {
                                e = e8;
                                i = 1;
                            }
                        } catch (MediaCodec.CryptoException e9) {
                            e = e9;
                            r13 = b2;
                            throw t(e, this.B, r13, vi50.p(e.getErrorCode()));
                        } catch (IllegalStateException e10) {
                            e = e10;
                        }
                    } catch (MediaCodec.CryptoException e11) {
                        e = e11;
                    } catch (IllegalStateException e12) {
                        e = e12;
                    }
                    z = e instanceof MediaCodec.CodecException;
                    if (!z) {
                        stackTrace = e.getStackTrace();
                        if (stackTrace.length > 0 || !stackTrace[i8].getClassName().equals("android.media.MediaCodec")) {
                            throw e;
                        }
                    }
                    d0(e);
                    if (z || !((MediaCodec.CodecException) e).isRecoverable()) {
                        r5 = i8;
                    } else {
                        r5 = i;
                    }
                    if (r5 != 0) {
                        H();
                    }
                    zzryVarD = D(e, this.N);
                    if (zzryVarD.b == 1101) {
                        i2 = 4006;
                    } else {
                        i2 = 4003;
                    }
                    throw t(zzryVarD, this.B, r5, i2);
                }
            } catch (IllegalStateException e13) {
                e = e13;
                i = 1;
            }
        } catch (MediaCodec.CryptoException e14) {
            e = e14;
            r13 = 0;
        }
    }

    @Override // defpackage.gm60
    public boolean q() {
        boolean zC;
        if (this.B == null) {
            return false;
        }
        if (m()) {
            zC = this.o;
        } else {
            o470 o470Var = this.j;
            o470Var.getClass();
            zC = o470Var.c();
        }
        if (zC || this.X >= 0) {
            return true;
        }
        if (this.V == -9223372036854775807L) {
            return false;
        }
        this.h.getClass();
        return SystemClock.elapsedRealtime() < this.V;
    }

    @Override // defpackage.gm60
    public final int r(r670 r670Var) throws zzhs {
        try {
            return T(r670Var);
        } catch (zzsn e) {
            throw t(e, r670Var, false, 4002);
        }
    }

    @Override // defpackage.gm60
    public void z() {
        this.B = null;
        O(p170.e);
        this.z.clear();
        K();
    }

    public void G() {
    }

    public void l0() {
    }
}
