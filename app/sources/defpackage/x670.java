package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.internal.ads.zzabb;
import com.google.android.gms.internal.ads.zzhs;
import com.google.android.gms.internal.ads.zzry;
import com.google.android.gms.internal.ads.zzzl;
import com.google.android.gms.internal.ads.zzzt;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x670 extends q170 {
    public static final int[] B2 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean C2;
    public static boolean D2;
    public boolean A2;
    public final Context U1;
    public final boolean V1;
    public final ir30 W1;
    public final boolean X1;
    public final br30 Y1;
    public final vj3 Z1;
    public t6 a2;
    public boolean b2;
    public boolean c2;
    public xq50 d2;
    public boolean e2;
    public List f2;
    public Surface g2;
    public zzzt h2;
    public ie50 i2;
    public boolean j2;
    public int k2;
    public int l2;
    public long m2;
    public int n2;
    public int o2;
    public int p2;
    public long q2;
    public int r2;
    public long s2;
    public gs40 t2;
    public gs40 u2;
    public int v2;
    public int w2;
    public wp60 x2;
    public long y2;
    public long z2;

    public x670(Context context, i51 i51Var, Handler handler, tp60 tp60Var) {
        super(2, i51Var, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.U1 = applicationContext;
        this.d2 = null;
        this.W1 = new ir30(handler, tp60Var);
        this.V1 = true;
        this.Y1 = new br30(applicationContext, this);
        this.Z1 = new vj3((byte) 4);
        this.X1 = "NVIDIA".equals(vi50.c);
        this.i2 = ie50.c;
        this.k2 = 1;
        this.l2 = 0;
        this.t2 = gs40.d;
        this.w2 = 0;
        this.u2 = null;
        this.v2 = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        this.y2 = -9223372036854775807L;
        this.z2 = -9223372036854775807L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x012e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0138  */
    /* JADX WARN: Code duplicated, block: B:107:0x0142  */
    /* JADX WARN: Code duplicated, block: B:110:0x014c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0156  */
    /* JADX WARN: Code duplicated, block: B:116:0x0160  */
    /* JADX WARN: Code duplicated, block: B:119:0x016a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0174  */
    /* JADX WARN: Code duplicated, block: B:125:0x017e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0188  */
    /* JADX WARN: Code duplicated, block: B:131:0x0192  */
    /* JADX WARN: Code duplicated, block: B:134:0x019c  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:164:0x0200  */
    /* JADX WARN: Code duplicated, block: B:167:0x020a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0214  */
    /* JADX WARN: Code duplicated, block: B:173:0x021e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0228  */
    /* JADX WARN: Code duplicated, block: B:179:0x0232  */
    /* JADX WARN: Code duplicated, block: B:182:0x023c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0246  */
    /* JADX WARN: Code duplicated, block: B:188:0x0250  */
    /* JADX WARN: Code duplicated, block: B:191:0x025a  */
    /* JADX WARN: Code duplicated, block: B:194:0x0264  */
    /* JADX WARN: Code duplicated, block: B:197:0x026e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0278  */
    /* JADX WARN: Code duplicated, block: B:203:0x0282  */
    /* JADX WARN: Code duplicated, block: B:206:0x028c  */
    /* JADX WARN: Code duplicated, block: B:209:0x0296  */
    /* JADX WARN: Code duplicated, block: B:212:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:215:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:218:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:221:0x02be  */
    /* JADX WARN: Code duplicated, block: B:224:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:227:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:230:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:233:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:236:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:239:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:242:0x0304  */
    /* JADX WARN: Code duplicated, block: B:245:0x030e  */
    /* JADX WARN: Code duplicated, block: B:248:0x0318  */
    /* JADX WARN: Code duplicated, block: B:251:0x0322  */
    /* JADX WARN: Code duplicated, block: B:254:0x032c  */
    /* JADX WARN: Code duplicated, block: B:257:0x0336  */
    /* JADX WARN: Code duplicated, block: B:260:0x0340  */
    /* JADX WARN: Code duplicated, block: B:263:0x034a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0354  */
    /* JADX WARN: Code duplicated, block: B:269:0x035e  */
    /* JADX WARN: Code duplicated, block: B:272:0x0368  */
    /* JADX WARN: Code duplicated, block: B:275:0x0372  */
    /* JADX WARN: Code duplicated, block: B:278:0x037c  */
    /* JADX WARN: Code duplicated, block: B:281:0x0386  */
    /* JADX WARN: Code duplicated, block: B:284:0x0390  */
    /* JADX WARN: Code duplicated, block: B:287:0x039a  */
    /* JADX WARN: Code duplicated, block: B:290:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:293:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:296:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:299:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:302:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:305:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:308:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:311:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:314:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:317:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:320:0x0408  */
    /* JADX WARN: Code duplicated, block: B:323:0x0412  */
    /* JADX WARN: Code duplicated, block: B:326:0x041c  */
    /* JADX WARN: Code duplicated, block: B:329:0x0426  */
    /* JADX WARN: Code duplicated, block: B:332:0x0430  */
    /* JADX WARN: Code duplicated, block: B:335:0x043a  */
    /* JADX WARN: Code duplicated, block: B:338:0x0444  */
    /* JADX WARN: Code duplicated, block: B:341:0x044e  */
    /* JADX WARN: Code duplicated, block: B:344:0x0458  */
    /* JADX WARN: Code duplicated, block: B:347:0x0462  */
    /* JADX WARN: Code duplicated, block: B:350:0x046c  */
    /* JADX WARN: Code duplicated, block: B:353:0x0476  */
    /* JADX WARN: Code duplicated, block: B:356:0x0480  */
    /* JADX WARN: Code duplicated, block: B:359:0x048a  */
    /* JADX WARN: Code duplicated, block: B:362:0x0494  */
    /* JADX WARN: Code duplicated, block: B:365:0x049e  */
    /* JADX WARN: Code duplicated, block: B:368:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:371:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:374:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:377:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:380:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:383:0x04da  */
    /* JADX WARN: Code duplicated, block: B:386:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:389:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:392:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:395:0x0502  */
    /* JADX WARN: Code duplicated, block: B:398:0x050c  */
    /* JADX WARN: Code duplicated, block: B:401:0x0516  */
    /* JADX WARN: Code duplicated, block: B:404:0x0520  */
    /* JADX WARN: Code duplicated, block: B:407:0x052a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:410:0x0534  */
    /* JADX WARN: Code duplicated, block: B:413:0x053e  */
    /* JADX WARN: Code duplicated, block: B:416:0x0548  */
    /* JADX WARN: Code duplicated, block: B:419:0x0552  */
    /* JADX WARN: Code duplicated, block: B:422:0x055c  */
    /* JADX WARN: Code duplicated, block: B:425:0x0566  */
    /* JADX WARN: Code duplicated, block: B:428:0x0570  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073 A[Catch: all -> 0x006c, TRY_ENTER, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x0018, B:507:0x066a, B:42:0x0073, B:45:0x007e, B:77:0x00dd, B:500:0x0656, B:508:0x066e), top: B:513:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:431:0x057a  */
    /* JADX WARN: Code duplicated, block: B:434:0x0584  */
    /* JADX WARN: Code duplicated, block: B:437:0x058e  */
    /* JADX WARN: Code duplicated, block: B:440:0x0598  */
    /* JADX WARN: Code duplicated, block: B:443:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:446:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:449:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:452:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:455:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:458:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e A[Catch: all -> 0x006c, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x0018, B:507:0x066a, B:42:0x0073, B:45:0x007e, B:77:0x00dd, B:500:0x0656, B:508:0x066e), top: B:513:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:461:0x05de  */
    /* JADX WARN: Code duplicated, block: B:464:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:467:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:470:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:473:0x0604  */
    /* JADX WARN: Code duplicated, block: B:476:0x060d  */
    /* JADX WARN: Code duplicated, block: B:479:0x0616  */
    /* JADX WARN: Code duplicated, block: B:482:0x061f  */
    /* JADX WARN: Code duplicated, block: B:485:0x0628  */
    /* JADX WARN: Code duplicated, block: B:488:0x0631  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:491:0x063a  */
    /* JADX WARN: Code duplicated, block: B:494:0x0643  */
    /* JADX WARN: Code duplicated, block: B:497:0x064c  */
    /* JADX WARN: Code duplicated, block: B:500:0x0656 A[Catch: all -> 0x006c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x0018, B:507:0x066a, B:42:0x0073, B:45:0x007e, B:77:0x00dd, B:500:0x0656, B:508:0x066e), top: B:513:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:504:0x0660  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd A[Catch: all -> 0x006c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x0018, B:507:0x066a, B:42:0x0073, B:45:0x007e, B:77:0x00dd, B:500:0x0656, B:508:0x066e), top: B:513:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:92:0x0110  */
    /* JADX WARN: Code duplicated, block: B:95:0x011a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0124  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:504:0x0660
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final boolean p0(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 2286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x670.p0(java.lang.String):boolean");
    }

    public static List r0(Context context, r670 r670Var, boolean z, boolean z2) {
        List listB;
        String str = r670Var.m;
        if (str == null) {
            m160 m160Var = o160.c;
            return g260.f;
        }
        if (vi50.a >= 26 && "video/dolby-vision".equals(str) && !a050.b(context)) {
            String strA = u170.a(r670Var);
            if (strA == null) {
                m160 m160Var2 = o160.c;
                listB = g260.f;
            } else {
                listB = u170.b(strA, z, z2);
            }
            if (!listB.isEmpty()) {
                return listB;
            }
        }
        return u170.c(r670Var, z, z2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
    
        if (r3.equals("video/x-vnd.on2.vp8") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a2, code lost:
    
        if (r3.equals("video/mp4v-es") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ba, code lost:
    
        if (r3.equals("video/av01") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c3, code lost:
    
        if (r3.equals("video/3gpp") != false) goto L57;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int s0(defpackage.h170 r8, defpackage.r670 r9) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x670.s0(h170, r670):int");
    }

    public static int t0(h170 h170Var, r670 r670Var) {
        int i = r670Var.n;
        List list = r670Var.p;
        if (i == -1) {
            return s0(h170Var, r670Var);
        }
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += ((byte[]) list.get(i2)).length;
        }
        return r670Var.n + length;
    }

    @Override // defpackage.gm60
    public final void A(boolean z, boolean z2) {
        this.N1 = new zh8((byte) 1);
        w();
        zh8 zh8Var = this.N1;
        ir30 ir30Var = this.W1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            handler.post(new gr30(ir30Var, (Object) zh8Var, (byte) 3));
        }
        boolean z3 = this.e2;
        br30 br30Var = this.Y1;
        if (!z3) {
            if (this.f2 != null && this.d2 == null) {
                x46 x46Var = new x46(this.U1, br30Var);
                we50 we50Var = this.h;
                we50Var.getClass();
                x46Var.h = we50Var;
                i150.f(!x46Var.b);
                if (((zq30) x46Var.f) == null) {
                    y670 y670Var = (y670) x46Var.e;
                    if (y670Var == null) {
                        y670Var = new y670();
                        x46Var.e = y670Var;
                    }
                    x46Var.f = new zq30(y670Var);
                }
                ar30 ar30Var = new ar30(x46Var);
                x46Var.b = true;
                SparseArray sparseArray = ar30Var.d;
                i150.f(!(sparseArray.indexOfKey(0) >= 0));
                xq50 xq50Var = new xq50(ar30Var, ar30Var.a);
                ar30Var.h.add(xq50Var);
                sparseArray.put(0, xq50Var);
                this.d2 = xq50Var;
            }
            this.e2 = true;
        }
        xq50 xq50Var2 = this.d2;
        if (xq50Var2 == null) {
            we50 we50Var2 = this.h;
            we50Var2.getClass();
            br30Var.i = we50Var2;
            br30Var.d = z2 ? 1 : 0;
            return;
        }
        wp60 wp60Var = this.x2;
        if (wp60Var != null) {
            xq50Var2.o(wp60Var);
        }
        if (this.g2 != null && !this.i2.equals(ie50.c)) {
            this.d2.k(this.g2, this.i2);
        }
        this.d2.j(this.l2);
        this.d2.l(this.E);
        List list = this.f2;
        if (list != null) {
            this.d2.n(list);
        }
        ((ar30) this.d2.e).f.a.d = z2 ? 1 : 0;
    }

    @Override // defpackage.q170, defpackage.gm60
    public final void B(long j, boolean z) {
        xq50 xq50Var = this.d2;
        if (xq50Var != null) {
            if (!z) {
                xq50Var.h(true);
            }
            this.d2.m(this.O1.b, -this.y2, this.m);
            this.A2 = true;
        }
        super.B(j, z);
        xq50 xq50Var2 = this.d2;
        br30 br30Var = this.Y1;
        if (xq50Var2 == null) {
            er30 er30Var = br30Var.b;
            er30Var.m = 0L;
            er30Var.p = -1L;
            er30Var.n = -1L;
            br30Var.g = -9223372036854775807L;
            br30Var.e = -9223372036854775807L;
            br30Var.e(1);
        }
        if (z) {
            xq50 xq50Var3 = this.d2;
            if (xq50Var3 != null) {
                xq50Var3.i(false);
            } else {
                br30Var.getClass();
            }
        }
        this.o2 = 0;
    }

    @Override // defpackage.q170
    public final float C(float f, r670[] r670VarArr) {
        float fMax = -1.0f;
        for (r670 r670Var : r670VarArr) {
            float f2 = r670Var.v;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    @Override // defpackage.q170
    public final zzry D(IllegalStateException illegalStateException, h170 h170Var) {
        Surface surface = this.g2;
        zzzl zzzlVar = new zzzl(illegalStateException, h170Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return zzzlVar;
    }

    @Override // defpackage.q170
    public final void F(long j) {
        super.F(j);
        this.p2--;
    }

    @Override // defpackage.q170
    public final void G() {
        this.p2++;
        int i = vi50.a;
    }

    @Override // defpackage.q170
    public final void I() {
        super.I();
        this.p2 = 0;
    }

    @Override // defpackage.q170
    public final boolean L(r670 r670Var) throws zzhs {
        xq50 xq50Var = this.d2;
        if (xq50Var == null) {
            return true;
        }
        try {
            xq50Var.c(r670Var);
            throw null;
        } catch (zzabb e) {
            throw t(e, r670Var, false, 7000);
        }
    }

    @Override // defpackage.q170
    public final boolean M(h170 h170Var) {
        return w0(h170Var);
    }

    @Override // defpackage.q170
    public final boolean N(vj60 vj60Var) {
        if (!vj60Var.b(67108864) || m() || vj60Var.b(536870912)) {
            return false;
        }
        long j = this.z2;
        return j != -9223372036854775807L && j - (vj60Var.f - this.O1.c) > 100000 && !vj60Var.b(Pow2.MAX_POW2) && vj60Var.f < this.m;
    }

    @Override // defpackage.q170
    public final int T(r670 r670Var) {
        boolean z;
        if (!x540.j(r670Var.m)) {
            return 128;
        }
        int i = 0;
        boolean z2 = r670Var.q != null;
        Context context = this.U1;
        List listR0 = r0(context, r670Var, z2, false);
        if (z2 && listR0.isEmpty()) {
            listR0 = r0(context, r670Var, false, false);
        }
        if (listR0.isEmpty()) {
            return 129;
        }
        if (r670Var.J != 0) {
            return 130;
        }
        h170 h170Var = (h170) listR0.get(0);
        boolean zC = h170Var.c(r670Var);
        if (!zC) {
            int i2 = 1;
            while (true) {
                if (i2 >= listR0.size()) {
                    z = true;
                    break;
                }
                h170 h170Var2 = (h170) listR0.get(i2);
                if (h170Var2.c(r670Var)) {
                    zC = true;
                    z = false;
                    h170Var = h170Var2;
                    break;
                }
                i2++;
            }
        } else {
            z = true;
            break;
        }
        int i3 = true != zC ? 3 : 4;
        int i4 = true != h170Var.d(r670Var) ? 8 : 16;
        int i5 = true != h170Var.g ? 0 : 64;
        int i6 = true != z ? 0 : 128;
        if (vi50.a >= 26 && "video/dolby-vision".equals(r670Var.m) && !a050.b(context)) {
            i6 = 256;
        }
        if (zC) {
            List listR1 = r0(context, r670Var, z2, true);
            if (!listR1.isEmpty()) {
                HashMap map = u170.a;
                ArrayList arrayList = new ArrayList(listR1);
                Collections.sort(arrayList, new pv20(new zv60(r670Var), (byte) 2));
                h170 h170Var3 = (h170) arrayList.get(0);
                if (h170Var3.c(r670Var) && h170Var3.d(r670Var)) {
                    i = 32;
                }
            }
        }
        return i3 | i4 | i | i5 | i6;
    }

    @Override // defpackage.q170
    public final km60 U(h170 h170Var, r670 r670Var, r670 r670Var2) {
        int i;
        int i2;
        km60 km60VarA = h170Var.a(r670Var, r670Var2);
        int i3 = km60VarA.e;
        t6 t6Var = this.a2;
        t6Var.getClass();
        if (r670Var2.t > t6Var.a || r670Var2.u > t6Var.b) {
            i3 |= 256;
        }
        if (t0(h170Var, r670Var2) > t6Var.c) {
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
        km60 km60VarV = super.V(f000Var);
        r670 r670Var = (r670) f000Var.c;
        r670Var.getClass();
        ir30 ir30Var = this.W1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            handler.post(new c86((Object) ir30Var, (Object) r670Var, (Object) km60VarV, (byte) 8));
        }
        return km60VarV;
    }

    @Override // defpackage.q170
    public final f2w Y(h170 h170Var, r670 r670Var, float f) {
        int iMax;
        int iMax2;
        ur60 ur60Var;
        Point point;
        int i;
        int i2;
        int i3;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        byte b;
        int i4;
        int iS0;
        r670[] r670VarArr = this.k;
        r670VarArr.getClass();
        int length = r670VarArr.length;
        int iT0 = t0(h170Var, r670Var);
        float f2 = r670Var.v;
        ur60 ur60Var2 = r670Var.A;
        int i5 = r670Var.t;
        int i6 = r670Var.u;
        if (length == 1) {
            if (iT0 != -1 && (iS0 = s0(h170Var, r670Var)) != -1) {
                iT0 = Math.min((int) (iT0 * 1.5f), iS0);
            }
            ur60Var = ur60Var2;
            iMax = i5;
            iMax2 = i6;
        } else {
            iMax = i5;
            iMax2 = i6;
            int i7 = 0;
            boolean z = false;
            while (i7 < length) {
                r670 r670Var2 = r670VarArr[i7];
                r670[] r670VarArr2 = r670VarArr;
                if (ur60Var2 != null && r670Var2.A == null) {
                    r570 r570Var = new r570(r670Var2);
                    r570Var.z = ur60Var2;
                    r670Var2 = new r670(r570Var);
                }
                km60 km60VarA = h170Var.a(r670Var, r670Var2);
                int i8 = length;
                int i9 = r670Var2.u;
                if (km60VarA.d != 0) {
                    int i10 = r670Var2.t;
                    b = -1;
                    z |= i10 == -1 || i9 == -1;
                    iMax = Math.max(iMax, i10);
                    iMax2 = Math.max(iMax2, i9);
                    iT0 = Math.max(iT0, t0(h170Var, r670Var2));
                } else {
                    b = -1;
                }
                length = i8;
                i7++;
                r670VarArr = r670VarArr2;
            }
            if (z) {
                uwm.T("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                boolean z2 = i6 > i5;
                int i11 = z2 ? i6 : i5;
                int i12 = true == z2 ? i5 : i6;
                ur60Var = ur60Var2;
                int i13 = 0;
                while (true) {
                    Point pointF = null;
                    if (i13 < 9) {
                        float f3 = i12;
                        int i14 = i13;
                        float f4 = i11;
                        int i15 = B2[i14];
                        float f5 = i15;
                        if (i15 > i11 && (i = (int) (f5 * (f3 / f4))) > i12) {
                            if (true != z2) {
                                i = i15;
                            }
                            int i16 = true == z2 ? i15 : i;
                            boolean z3 = z2;
                            MediaCodecInfo.CodecCapabilities codecCapabilities = h170Var.d;
                            if (codecCapabilities != null && (videoCapabilities = codecCapabilities.getVideoCapabilities()) != null) {
                                pointF = h170.f(videoCapabilities, i, i16);
                            }
                            point = pointF;
                            if (point != null) {
                                i2 = i11;
                                i3 = i12;
                                if (h170Var.e(f2, point.x, point.y)) {
                                    break;
                                }
                            } else {
                                i2 = i11;
                                i3 = i12;
                            }
                            i13 = i14 + 1;
                            z2 = z3;
                            i11 = i2;
                            i12 = i3;
                        }
                    }
                    point = null;
                    break;
                }
                if (point != null) {
                    iMax = Math.max(iMax, point.x);
                    iMax2 = Math.max(iMax2, point.y);
                    r570 r570Var2 = new r570(r670Var);
                    r570Var2.s = iMax;
                    r570Var2.t = iMax2;
                    iT0 = Math.max(iT0, s0(h170Var, new r670(r570Var2)));
                    uwm.T("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                }
            } else {
                ur60Var = ur60Var2;
            }
        }
        String str = h170Var.c;
        this.a2 = new t6(iMax, iMax2, iT0);
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i5);
        mediaFormat.setInteger("height", i6);
        ja50.b(mediaFormat, r670Var.p);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        ja50.a(mediaFormat, "rotation-degrees", r670Var.w);
        if (ur60Var != null) {
            ur60 ur60Var3 = ur60Var;
            ja50.a(mediaFormat, "color-transfer", ur60Var3.c);
            ja50.a(mediaFormat, "color-standard", ur60Var3.a);
            ja50.a(mediaFormat, "color-range", ur60Var3.b);
            byte[] bArr = ur60Var3.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(r670Var.m)) {
            HashMap map = u170.a;
            Pair pairA = i250.a(r670Var);
            if (pairA != null) {
                ja50.a(mediaFormat, "profile", ((Integer) pairA.first).intValue());
            }
        }
        mediaFormat.setInteger("max-width", iMax);
        mediaFormat.setInteger("max-height", iMax2);
        ja50.a(mediaFormat, "max-input-size", iT0);
        int i17 = vi50.a;
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (this.X1) {
            mediaFormat.setInteger("no-post-process", 1);
            i4 = 0;
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            i4 = 0;
        }
        if (vi50.a >= 35) {
            mediaFormat.setInteger("importance", Math.max(i4, -this.v2));
        }
        Surface surfaceQ0 = q0(h170Var);
        if (this.d2 != null && !vi50.d(this.U1)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new f2w(h170Var, mediaFormat, r670Var, surfaceQ0, null, (byte) 27);
    }

    @Override // defpackage.q170
    public final ArrayList Z(r670 r670Var) {
        List listR0 = r0(this.U1, r670Var, false, false);
        HashMap map = u170.a;
        ArrayList arrayList = new ArrayList(listR0);
        Collections.sort(arrayList, new pv20(new zv60(r670Var), (byte) 2));
        return arrayList;
    }

    @Override // defpackage.ct60
    public final void a(int i, Object obj) {
        if (i == 1) {
            v0(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            wp60 wp60Var = (wp60) obj;
            this.x2 = wp60Var;
            xq50 xq50Var = this.d2;
            if (xq50Var != null) {
                xq50Var.o(wp60Var);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.w2 != iIntValue) {
                this.w2 = iIntValue;
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.k2 = iIntValue2;
            g170 g170Var = this.G;
            if (g170Var != null) {
                g170Var.z(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.l2 = iIntValue3;
            xq50 xq50Var2 = this.d2;
            if (xq50Var2 != null) {
                xq50Var2.j(iIntValue3);
                return;
            }
            er30 er30Var = this.Y1.b;
            if (er30Var.j == iIntValue3) {
                return;
            }
            er30Var.j = iIntValue3;
            er30Var.d(true);
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            this.f2 = list;
            xq50 xq50Var3 = this.d2;
            if (xq50Var3 != null) {
                xq50Var3.n(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            ie50 ie50Var = (ie50) obj;
            if (ie50Var.a == 0 || ie50Var.b == 0) {
                return;
            }
            this.i2 = ie50Var;
            xq50 xq50Var4 = this.d2;
            if (xq50Var4 != null) {
                Surface surface = this.g2;
                i150.c(surface);
                xq50Var4.k(surface, ie50Var);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.v2 = ((Integer) obj).intValue();
            g170 g170Var2 = this.G;
            if (g170Var2 == null || vi50.a < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.v2));
            g170Var2.D(bundle);
            return;
        }
        if (i == 17) {
            Surface surface2 = this.g2;
            v0(null);
            obj.getClass();
            ((x670) obj).a(1, surface2);
            return;
        }
        if (i == 11) {
            nq60 nq60Var = (nq60) obj;
            nq60Var.getClass();
            this.D = nq60Var;
        }
    }

    @Override // defpackage.gm60
    public final void c() {
        xq50 xq50Var = this.d2;
        if (xq50Var == null || !this.V1) {
            return;
        }
        ar30 ar30Var = (ar30) xq50Var.e;
        if (ar30Var.k == 2) {
            return;
        }
        ch50 ch50Var = ar30Var.i;
        if (ch50Var != null) {
            ch50Var.a.removeCallbacksAndMessages(null);
        }
        ar30Var.j = null;
        ar30Var.k = (byte) 2;
    }

    @Override // defpackage.q170
    public final void c0(vj60 vj60Var) {
        if (this.c2) {
            ByteBuffer byteBuffer = vj60Var.g;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        g170 g170Var = this.G;
                        g170Var.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        g170Var.D(bundle);
                    }
                }
            }
        }
    }

    @Override // defpackage.gm60
    public final void d() {
        try {
            try {
                W();
                H();
                this.S1 = null;
                this.e2 = false;
                this.y2 = -9223372036854775807L;
                zzzt zzztVar = this.h2;
                if (zzztVar != null) {
                    zzztVar.release();
                    this.h2 = null;
                }
            } catch (Throwable th) {
                this.S1 = null;
                throw th;
            }
        } catch (Throwable th2) {
            this.e2 = false;
            this.y2 = -9223372036854775807L;
            zzzt zzztVar2 = this.h2;
            if (zzztVar2 != null) {
                zzztVar2.release();
                this.h2 = null;
            }
            throw th2;
        }
    }

    @Override // defpackage.q170
    public final void d0(Exception exc) {
        uwm.R("MediaCodecVideoRenderer", "Video codec error", exc);
        ir30 ir30Var = this.W1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            handler.post(new gr30(ir30Var, (Object) exc, (byte) 2));
        }
    }

    @Override // defpackage.gm60
    public final void e() {
        this.n2 = 0;
        this.h.getClass();
        this.m2 = SystemClock.elapsedRealtime();
        this.q2 = 0L;
        this.r2 = 0;
        xq50 xq50Var = this.d2;
        if (xq50Var != null) {
            ((ar30) xq50Var.e).f.a.b();
        } else {
            this.Y1.b();
        }
    }

    @Override // defpackage.q170
    public final void e0(long j, long j2, String str) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        ir30 ir30Var = this.W1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            str2 = str;
            handler.post(new gr30(ir30Var, str2, j, j2));
        } else {
            str2 = str;
        }
        this.b2 = p0(str2);
        h170 h170Var = this.N;
        h170Var.getClass();
        boolean z = false;
        if (vi50.a >= 29 && "video/x-vnd.on2.vp9".equals(h170Var.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = h170Var.d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        this.c2 = z;
    }

    @Override // defpackage.gm60
    public final void f() {
        int i = this.n2;
        ir30 ir30Var = this.W1;
        if (i > 0) {
            this.h.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.m2;
            int i2 = this.n2;
            Handler handler = ir30Var.a;
            if (handler != null) {
                handler.post(new nq5((byte) 1, i2, j, ir30Var));
            }
            this.n2 = 0;
            this.m2 = jElapsedRealtime;
        }
        int i3 = this.r2;
        if (i3 != 0) {
            long j2 = this.q2;
            Handler handler2 = ir30Var.a;
            if (handler2 != null) {
                handler2.post(new gr30(ir30Var, j2, i3));
            }
            this.q2 = 0L;
            this.r2 = 0;
        }
        xq50 xq50Var = this.d2;
        if (xq50Var != null) {
            ((ar30) xq50Var.e).f.a.c();
        } else {
            this.Y1.c();
        }
    }

    @Override // defpackage.q170
    public final void f0(String str) {
        ir30 ir30Var = this.W1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            handler.post(new gr30(ir30Var, (Object) str, (byte) 4));
        }
    }

    @Override // defpackage.q170, defpackage.gm60
    public final void g(r670[] r670VarArr, long j, long j2, z270 z270Var) {
        super.g(r670VarArr, j, j2, z270Var);
        if (this.y2 == -9223372036854775807L) {
            this.y2 = j;
        }
        ci40 ci40Var = this.q;
        if (ci40Var.o()) {
            this.z2 = -9223372036854775807L;
        } else {
            this.z2 = ci40Var.n(z270Var.a, new tg40()).d;
        }
    }

    @Override // defpackage.q170
    public final void g0(r670 r670Var, MediaFormat mediaFormat) {
        g170 g170Var = this.G;
        if (g170Var != null) {
            g170Var.z(this.k2);
        }
        mediaFormat.getClass();
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f = r670Var.x;
        int i = r670Var.w;
        if (i == 90 || i == 270) {
            f = 1.0f / f;
            int i2 = integer2;
            integer2 = integer;
            integer = i2;
        }
        this.t2 = new gs40(integer, f, integer2);
        xq50 xq50Var = this.d2;
        if (xq50Var == null || !this.A2) {
            float f2 = r670Var.v;
            er30 er30Var = this.Y1.b;
            er30Var.f = f2;
            kk60 kk60Var = er30Var.a;
            ((h5d) kk60Var.d).e();
            ((h5d) kk60Var.e).e();
            kk60Var.a = false;
            kk60Var.b = -9223372036854775807L;
            kk60Var.c = 0;
            er30Var.c();
            this.A2 = false;
            return;
        }
        r570 r570Var = new r570(r670Var);
        r570Var.s = integer;
        r570Var.t = integer2;
        r570Var.w = f;
        r670 r670Var2 = new r670(r570Var);
        Iterable iterable = this.f2;
        if (iterable == null) {
            m160 m160Var = o160.c;
            iterable = g260.f;
        }
        i150.f(false);
        l160 l160Var = new l160(4);
        l160Var.c(iterable);
        l160Var.c(((ar30) xq50Var.e).e);
        xq50Var.c = l160Var.f();
        xq50Var.d = r670Var2;
        r570 r570Var2 = new r570(r670Var2);
        ur60 ur60Var = r670Var2.A;
        if (ur60Var == null || !ur60Var.d()) {
            ur60Var = ur60.h;
        }
        r570Var2.z = ur60Var;
        new r670(r570Var2);
        i150.c(null);
        throw null;
    }

    @Override // defpackage.q170
    public final void h0() {
        xq50 xq50Var = this.d2;
        if (xq50Var != null) {
            xq50Var.b();
            this.d2.m(this.O1.b, -this.y2, this.m);
        } else {
            this.Y1.e(2);
        }
        this.A2 = true;
    }

    @Override // defpackage.q170
    public final void i0() {
        xq50 xq50Var = this.d2;
        if (xq50Var != null) {
            xq50Var.b();
        }
    }

    @Override // defpackage.q170
    public final boolean j0(long j, long j2, g170 g170Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, r670 r670Var) {
        g170Var.getClass();
        p170 p170Var = this.O1;
        long j4 = p170Var.c;
        if (this.d2 != null) {
            i150.f(false);
        } else {
            int iA = this.Y1.a(j3, j, j2, p170Var.b, z2, this.Z1);
            if (iA != 4) {
                if (z && !z2) {
                    m0(g170Var, i);
                    return true;
                }
                Surface surface = this.g2;
                vj3 vj3Var = this.Z1;
                if (surface == null) {
                    long j5 = vj3Var.b;
                    if (j5 < 0 || (j5 < 30000 && iA != 5)) {
                        m0(g170Var, i);
                        o0(vj3Var.b);
                        return true;
                    }
                } else {
                    if (iA == 0) {
                        this.h.getClass();
                        u0(g170Var, i, System.nanoTime());
                        o0(vj3Var.b);
                        return true;
                    }
                    if (iA == 1) {
                        long j6 = vj3Var.c;
                        long j7 = vj3Var.b;
                        if (j6 == this.s2) {
                            m0(g170Var, i);
                        } else {
                            u0(g170Var, i, j6);
                        }
                        o0(j7);
                        this.s2 = j6;
                        return true;
                    }
                    if (iA == 2) {
                        Trace.beginSection("dropVideoBuffer");
                        g170Var.B(i);
                        Trace.endSection();
                        n0(0, 1);
                        o0(vj3Var.b);
                        return true;
                    }
                    if (iA == 3) {
                        m0(g170Var, i);
                        o0(vj3Var.b);
                        return true;
                    }
                    if (iA != 5) {
                        k530.f(String.valueOf(iA));
                        return false;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.q170, defpackage.gm60
    public final void l(float f, float f2) {
        super.l(f, f2);
        xq50 xq50Var = this.d2;
        if (xq50Var != null) {
            xq50Var.l(f);
        } else {
            this.Y1.d(f);
        }
    }

    @Override // defpackage.q170
    public final void l0() {
        int i = vi50.a;
    }

    public final void m0(g170 g170Var, int i) {
        Trace.beginSection("skipVideoBuffer");
        g170Var.B(i);
        Trace.endSection();
        this.N1.g++;
    }

    @Override // defpackage.gm60
    public final String n() {
        return "MediaCodecVideoRenderer";
    }

    public final void n0(int i, int i2) {
        zh8 zh8Var = this.N1;
        zh8Var.i += i;
        int i3 = i + i2;
        zh8Var.h += i3;
        this.n2 += i3;
        int i4 = this.o2 + i3;
        this.o2 = i4;
        zh8Var.j = Math.max(i4, zh8Var.j);
    }

    @Override // defpackage.q170, defpackage.gm60
    public final void o(long j, long j2) throws zzhs {
        xq50 xq50Var = this.d2;
        if (xq50Var != null) {
            try {
                w670 w670Var = ((ar30) xq50Var.e).f;
                try {
                    w670Var.c.a(j, j2);
                } catch (zzhs e) {
                    throw new zzabb(e, w670Var.e);
                }
            } catch (zzabb e2) {
                throw t(e2, e2.b, false, 7001);
            }
        }
        super.o(j, j2);
    }

    public final void o0(long j) {
        zh8 zh8Var = this.N1;
        zh8Var.l += j;
        zh8Var.m++;
        this.q2 += j;
        this.r2++;
    }

    @Override // defpackage.gm60
    public final boolean p() {
        return this.L1 && this.d2 == null;
    }

    @Override // defpackage.q170, defpackage.gm60
    public final boolean q() {
        boolean zQ = super.q();
        xq50 xq50Var = this.d2;
        if (xq50Var != null) {
            ((ar30) xq50Var.e).f.a.getClass();
            return false;
        }
        if (zQ && (this.G == null || this.g2 == null)) {
            return true;
        }
        br30 br30Var = this.Y1;
        if (zQ) {
            return br30Var.d == 3;
        }
        br30Var.getClass();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Surface q0(h170 h170Var) {
        boolean z;
        tdq tdqVar;
        int i;
        RuntimeException runtimeException;
        Error error;
        boolean z2 = false;
        zzzt zzztVar = null;
        if (this.d2 != null) {
            i150.f(false);
            i150.c(null);
            throw null;
        }
        Surface surface = this.g2;
        if (surface != null) {
            return surface;
        }
        if (vi50.a >= 35 && h170Var.h) {
            return null;
        }
        byte b = 1;
        i150.f(!p0(h170Var.a) && (!h170Var.f || zzzt.a(this.U1)));
        zzzt zzztVar2 = this.h2;
        if (zzztVar2 != null) {
            if (zzztVar2.b != h170Var.f) {
                if (zzztVar2 != null) {
                    zzztVar2.release();
                    this.h2 = null;
                } else {
                    zzztVar = zzztVar2;
                }
                zzztVar2 = zzztVar;
            }
        }
        if (zzztVar2 != null) {
            return zzztVar2;
        }
        Context context = this.U1;
        boolean z3 = h170Var.f;
        if (z3) {
            if (!zzzt.a(context)) {
                z = false;
            }
            i150.f(z);
            tdqVar = new tdq("ExoPlayer:PlaceholderSurface", b);
            if (z3) {
                i = zzzt.e;
            } else {
                i = 0;
            }
            tdqVar.start();
            Handler handler = new Handler(tdqVar.getLooper(), tdqVar);
            tdqVar.c = handler;
            tdqVar.f = new qx9(handler, (byte) 1);
            synchronized (tdqVar) {
                tdqVar.c.obtainMessage(1, i, 0).sendToTarget();
                while (((zzzt) tdqVar.g) == null && tdqVar.e == null && tdqVar.d == null) {
                    try {
                        tdqVar.wait();
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            runtimeException = tdqVar.e;
            if (runtimeException == null) {
                throw runtimeException;
            }
            error = tdqVar.d;
            if (error == null) {
                throw error;
            }
            zzzt zzztVar3 = (zzzt) tdqVar.g;
            zzztVar3.getClass();
            this.h2 = zzztVar3;
            return zzztVar3;
        }
        int i2 = zzzt.e;
        z = true;
        i150.f(z);
        tdqVar = new tdq("ExoPlayer:PlaceholderSurface", b);
        if (z3) {
            i = zzzt.e;
        } else {
            i = 0;
        }
        tdqVar.start();
        Handler handler2 = new Handler(tdqVar.getLooper(), tdqVar);
        tdqVar.c = handler2;
        tdqVar.f = new qx9(handler2, (byte) 1);
        synchronized (tdqVar) {
            tdqVar.c.obtainMessage(1, i, 0).sendToTarget();
            while (((zzzt) tdqVar.g) == null) {
                tdqVar.wait();
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            runtimeException = tdqVar.e;
            if (runtimeException == null) {
                throw runtimeException;
            }
            error = tdqVar.d;
            if (error == null) {
                throw error;
            }
            zzzt zzztVar4 = (zzzt) tdqVar.g;
            zzztVar4.getClass();
            this.h2 = zzztVar4;
            return zzztVar4;
        }
    }

    public final void u0(g170 g170Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        g170Var.w(i, j);
        Trace.endSection();
        this.N1.f++;
        this.o2 = 0;
        if (this.d2 == null) {
            gs40 gs40Var = this.t2;
            boolean zEquals = gs40Var.equals(gs40.d);
            ir30 ir30Var = this.W1;
            if (!zEquals && !gs40Var.equals(this.u2)) {
                this.u2 = gs40Var;
                ir30Var.a(gs40Var);
            }
            br30 br30Var = this.Y1;
            int i2 = br30Var.d;
            br30Var.d = 3;
            br30Var.i.getClass();
            br30Var.f = vi50.t(SystemClock.elapsedRealtime());
            if (i2 == 3 || (surface = this.g2) == null) {
                return;
            }
            Handler handler = ir30Var.a;
            if (handler != null) {
                handler.post(new hr30(ir30Var, surface, SystemClock.elapsedRealtime()));
            }
            this.j2 = true;
        }
    }

    public final void v0(Object obj) {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.g2;
        ir30 ir30Var = this.W1;
        if (surface2 == surface) {
            if (surface != null) {
                gs40 gs40Var = this.u2;
                if (gs40Var != null) {
                    ir30Var.a(gs40Var);
                }
                Surface surface3 = this.g2;
                if (surface3 == null || !this.j2 || (handler = ir30Var.a) == null) {
                    return;
                }
                handler.post(new hr30(ir30Var, surface3, SystemClock.elapsedRealtime()));
                return;
            }
            return;
        }
        this.g2 = surface;
        xq50 xq50Var = this.d2;
        br30 br30Var = this.Y1;
        if (xq50Var == null) {
            er30 er30Var = br30Var.b;
            if (er30Var.e != surface) {
                er30Var.b();
                er30Var.e = surface;
                er30Var.d(true);
            }
            br30Var.e(1);
        }
        this.j2 = false;
        byte b = this.i;
        g170 g170Var = this.G;
        if (g170Var != null && this.d2 == null) {
            h170 h170Var = this.N;
            h170Var.getClass();
            boolean zW0 = w0(h170Var);
            int i = vi50.a;
            if (!zW0 || this.b2) {
                H();
                E();
            } else {
                Surface surfaceQ0 = q0(h170Var);
                if (surfaceQ0 != null) {
                    g170Var.l(surfaceQ0);
                } else {
                    if (vi50.a < 35) {
                        ea20.q();
                        return;
                    }
                    g170Var.e();
                }
            }
        }
        if (surface == null) {
            this.u2 = null;
            xq50 xq50Var2 = this.d2;
            if (xq50Var2 != null) {
                ar30 ar30Var = (ar30) xq50Var2.e;
                int i2 = ie50.c.a;
                ar30Var.j = null;
                return;
            }
            return;
        }
        gs40 gs40Var2 = this.u2;
        if (gs40Var2 != null) {
            ir30Var.a(gs40Var2);
        }
        if (b == 2) {
            xq50 xq50Var3 = this.d2;
            if (xq50Var3 != null) {
                xq50Var3.i(true);
            } else {
                br30Var.getClass();
            }
        }
    }

    public final boolean w0(h170 h170Var) {
        if (this.d2 != null) {
            return true;
        }
        Surface surface = this.g2;
        if (surface != null && surface.isValid()) {
            return true;
        }
        if (vi50.a >= 35 && h170Var.h) {
            return true;
        }
        if (p0(h170Var.a)) {
            return false;
        }
        return !h170Var.f || zzzt.a(this.U1);
    }

    @Override // defpackage.gm60
    public final void y() {
        xq50 xq50Var = this.d2;
        if (xq50Var != null) {
            br30 br30Var = ((ar30) xq50Var.e).f.a;
            if (br30Var.d == 0) {
                br30Var.d = 1;
                return;
            }
            return;
        }
        br30 br30Var2 = this.Y1;
        if (br30Var2.d == 0) {
            br30Var2.d = 1;
        }
    }

    @Override // defpackage.q170, defpackage.gm60
    public final void z() {
        zh8 zh8Var;
        ir30 ir30Var = this.W1;
        this.u2 = null;
        this.z2 = -9223372036854775807L;
        xq50 xq50Var = this.d2;
        if (xq50Var != null) {
            ((ar30) xq50Var.e).f.a.e(0);
        } else {
            this.Y1.e(0);
        }
        this.j2 = false;
        byte b = 16;
        try {
            super.z();
            zh8Var = this.N1;
            ir30Var.getClass();
            synchronized (zh8Var) {
            }
        } finally {
            zh8Var = this.N1;
            ir30Var.getClass();
            synchronized (zh8Var) {
                Handler handler = ir30Var.a;
                if (handler != null) {
                    handler.post(new b6e(ir30Var, zh8Var, b));
                }
                ir30Var.a(gs40.d);
            }
        }
    }
}
