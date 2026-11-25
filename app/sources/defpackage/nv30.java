package defpackage;

import android.util.SparseArray;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.util.FileSize;
import com.google.android.gms.internal.ads.zzaz;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nv30 implements cs30 {
    public static final byte[] f0 = {49, 10, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA, 48, 48, 48, HttpConstants.SP, 45, 45, 62, HttpConstants.SP, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA, 48, 48, 48, 10};
    public static final byte[] g0;
    public static final byte[] h0;
    public static final byte[] i0;
    public static final UUID j0;
    public static final Map k0;
    public boolean A;
    public long B;
    public long C;
    public long D;
    public oij E;
    public oij F;
    public boolean G;
    public boolean H;
    public byte I;
    public long J;
    public long K;
    public int L;
    public int M;
    public int[] N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public long T;
    public int U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final dd20 a;
    public short a0;
    public final SparseArray b;
    public byte b0;
    public final boolean c;
    public boolean c0;
    public final boolean d;
    public es30 d0;
    public final jx30 e;
    public final lm8 e0;
    public final rd50 f;
    public final rd50 g;
    public final rd50 h;
    public final rd50 i;
    public final rd50 j;
    public final rd50 k;
    public final rd50 l;
    public final rd50 m;
    public final rd50 n;
    public final rd50 o;
    public ByteBuffer p;
    public long q;
    public long r;
    public long s;
    public long t;
    public long u;
    public boolean v;
    public mv30 w;
    public boolean x;
    public int y;
    public long z;

    static {
        int i = vi50.a;
        g0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        h0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, HttpConstants.COLON, HttpConstants.SP, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA};
        i0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, 46, 48, 48, 48, HttpConstants.SP, 45, 45, 62, HttpConstants.SP, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, 46, 48, 48, 48, 10};
        j0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        rr4.z(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        rr4.z(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        k0 = Collections.unmodifiableMap(map);
    }

    public nv30(lm8 lm8Var, int i, jx30 jx30Var) {
        this.r = -1L;
        this.s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.B = -1L;
        this.C = -1L;
        this.D = -9223372036854775807L;
        this.e0 = lm8Var;
        lm8Var.g = new yg20(this, (byte) 3);
        this.e = jx30Var;
        this.c = true;
        this.d = (i & 2) == 0;
        this.a = new dd20((byte) 1);
        this.b = new SparseArray();
        this.h = new rd50(4);
        this.i = new rd50(ByteBuffer.allocate(4).putInt(-1).array());
        this.j = new rd50(4);
        this.f = new rd50(cm60.s);
        this.g = new rd50(4);
        this.k = new rd50();
        this.l = new rd50();
        this.m = new rd50(8);
        this.n = new rd50();
        this.o = new rd50();
        this.N = new int[1];
    }

    public static byte[] j(long j, long j2, String str) {
        i150.d(j != -9223372036854775807L);
        Locale locale = Locale.US;
        int i = (int) (j / 3600000000L);
        Integer numValueOf = Integer.valueOf(i);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        Integer numValueOf2 = Integer.valueOf(i2);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        String str2 = String.format(locale, str, numValueOf, numValueOf2, Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2)));
        int i4 = vi50.a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:195:0x039d  */
    /* JADX WARN: Code duplicated, block: B:197:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:198:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:200:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:201:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:203:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:204:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:206:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:207:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:209:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:210:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:212:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:213:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:215:0x03de  */
    /* JADX WARN: Code duplicated, block: B:216:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:218:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:219:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:221:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:222:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:224:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:225:0x0400  */
    /* JADX WARN: Code duplicated, block: B:227:0x0406  */
    /* JADX WARN: Code duplicated, block: B:228:0x040a  */
    /* JADX WARN: Code duplicated, block: B:230:0x0410  */
    /* JADX WARN: Code duplicated, block: B:231:0x0414  */
    /* JADX WARN: Code duplicated, block: B:233:0x041a  */
    /* JADX WARN: Code duplicated, block: B:234:0x041e  */
    /* JADX WARN: Code duplicated, block: B:236:0x0424  */
    /* JADX WARN: Code duplicated, block: B:237:0x0428  */
    /* JADX WARN: Code duplicated, block: B:239:0x0430  */
    /* JADX WARN: Code duplicated, block: B:240:0x0433  */
    /* JADX WARN: Code duplicated, block: B:242:0x043b  */
    /* JADX WARN: Code duplicated, block: B:243:0x043e  */
    /* JADX WARN: Code duplicated, block: B:245:0x0446  */
    /* JADX WARN: Code duplicated, block: B:246:0x0449  */
    /* JADX WARN: Code duplicated, block: B:248:0x0451  */
    /* JADX WARN: Code duplicated, block: B:249:0x0455  */
    /* JADX WARN: Code duplicated, block: B:251:0x045d  */
    /* JADX WARN: Code duplicated, block: B:252:0x0461  */
    /* JADX WARN: Code duplicated, block: B:254:0x0469  */
    /* JADX WARN: Code duplicated, block: B:255:0x046d  */
    /* JADX WARN: Code duplicated, block: B:257:0x0475  */
    /* JADX WARN: Code duplicated, block: B:258:0x0479  */
    /* JADX WARN: Code duplicated, block: B:260:0x0481  */
    /* JADX WARN: Code duplicated, block: B:261:0x0485  */
    /* JADX WARN: Code duplicated, block: B:263:0x048d  */
    /* JADX WARN: Code duplicated, block: B:264:0x0490  */
    /* JADX WARN: Code duplicated, block: B:266:0x0498  */
    /* JADX WARN: Code duplicated, block: B:267:0x049b  */
    /* JADX WARN: Code duplicated, block: B:269:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:270:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:272:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:273:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:275:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:276:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:278:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:279:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:281:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:282:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:284:0x04da  */
    /* JADX WARN: Code duplicated, block: B:285:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:287:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:288:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:290:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:291:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:293:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:294:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:297:0x0516  */
    /* JADX WARN: Code duplicated, block: B:299:0x051e  */
    /* JADX WARN: Code duplicated, block: B:303:0x0535  */
    /* JADX WARN: Code duplicated, block: B:305:0x053a  */
    /* JADX WARN: Code duplicated, block: B:306:0x0546  */
    /* JADX WARN: Code duplicated, block: B:307:0x054a  */
    /* JADX WARN: Code duplicated, block: B:308:0x055a  */
    /* JADX WARN: Code duplicated, block: B:309:0x055e  */
    /* JADX WARN: Code duplicated, block: B:311:0x0566  */
    /* JADX WARN: Code duplicated, block: B:312:0x056a  */
    /* JADX WARN: Code duplicated, block: B:314:0x0582  */
    /* JADX WARN: Code duplicated, block: B:316:0x058c  */
    /* JADX WARN: Code duplicated, block: B:318:0x0590  */
    /* JADX WARN: Code duplicated, block: B:320:0x0594  */
    /* JADX WARN: Code duplicated, block: B:322:0x0598  */
    /* JADX WARN: Code duplicated, block: B:324:0x059c  */
    /* JADX WARN: Code duplicated, block: B:325:0x059f  */
    /* JADX WARN: Code duplicated, block: B:327:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:328:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:329:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:331:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:332:0x05de  */
    /* JADX WARN: Code duplicated, block: B:335:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:336:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:338:0x05fa A[Catch: ArrayIndexOutOfBoundsException -> 0x0640, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x0640, blocks: (B:333:0x05ed, B:338:0x05fa, B:340:0x060d), top: B:593:0x05ed }] */
    /* JADX WARN: Code duplicated, block: B:340:0x060d A[Catch: ArrayIndexOutOfBoundsException -> 0x0640, TRY_LEAVE, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x0640, blocks: (B:333:0x05ed, B:338:0x05fa, B:340:0x060d), top: B:593:0x05ed }] */
    /* JADX WARN: Code duplicated, block: B:345:0x0621  */
    /* JADX WARN: Code duplicated, block: B:349:0x0648  */
    /* JADX WARN: Code duplicated, block: B:350:0x0656  */
    /* JADX WARN: Code duplicated, block: B:351:0x065c  */
    /* JADX WARN: Code duplicated, block: B:352:0x0662  */
    /* JADX WARN: Code duplicated, block: B:353:0x0670  */
    /* JADX WARN: Code duplicated, block: B:354:0x0676  */
    /* JADX WARN: Code duplicated, block: B:355:0x067c  */
    /* JADX WARN: Code duplicated, block: B:358:0x0684  */
    /* JADX WARN: Code duplicated, block: B:359:0x0689  */
    /* JADX WARN: Code duplicated, block: B:362:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:364:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:367:0x0707  */
    /* JADX WARN: Code duplicated, block: B:370:0x0712 A[Catch: ArrayIndexOutOfBoundsException -> 0x0751, LOOP:3: B:368:0x0709->B:370:0x0712, LOOP_END, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0751, blocks: (B:365:0x0702, B:368:0x0709, B:370:0x0712, B:371:0x0715, B:372:0x0717, B:374:0x071e, B:375:0x0721, B:377:0x0727, B:379:0x0732, B:381:0x0738), top: B:595:0x0702 }] */
    /* JADX WARN: Code duplicated, block: B:374:0x071e A[Catch: ArrayIndexOutOfBoundsException -> 0x0751, LOOP:4: B:372:0x0717->B:374:0x071e, LOOP_END, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0751, blocks: (B:365:0x0702, B:368:0x0709, B:370:0x0712, B:371:0x0715, B:372:0x0717, B:374:0x071e, B:375:0x0721, B:377:0x0727, B:379:0x0732, B:381:0x0738), top: B:595:0x0702 }] */
    /* JADX WARN: Code duplicated, block: B:377:0x0727 A[Catch: ArrayIndexOutOfBoundsException -> 0x0751, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0751, blocks: (B:365:0x0702, B:368:0x0709, B:370:0x0712, B:371:0x0715, B:372:0x0717, B:374:0x071e, B:375:0x0721, B:377:0x0727, B:379:0x0732, B:381:0x0738), top: B:595:0x0702 }] */
    /* JADX WARN: Code duplicated, block: B:379:0x0732 A[Catch: ArrayIndexOutOfBoundsException -> 0x0751, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0751, blocks: (B:365:0x0702, B:368:0x0709, B:370:0x0712, B:371:0x0715, B:372:0x0717, B:374:0x071e, B:375:0x0721, B:377:0x0727, B:379:0x0732, B:381:0x0738), top: B:595:0x0702 }] */
    /* JADX WARN: Code duplicated, block: B:381:0x0738 A[Catch: ArrayIndexOutOfBoundsException -> 0x0751, TRY_LEAVE, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0751, blocks: (B:365:0x0702, B:368:0x0709, B:370:0x0712, B:371:0x0715, B:372:0x0717, B:374:0x071e, B:375:0x0721, B:377:0x0727, B:379:0x0732, B:381:0x0738), top: B:595:0x0702 }] */
    /* JADX WARN: Code duplicated, block: B:384:0x0753  */
    /* JADX WARN: Code duplicated, block: B:387:0x0759 A[Catch: ArrayIndexOutOfBoundsException -> 0x076b, TryCatch #3 {ArrayIndexOutOfBoundsException -> 0x076b, blocks: (B:385:0x0754, B:386:0x0758, B:387:0x0759, B:388:0x075e, B:389:0x075f, B:390:0x0764, B:391:0x0765, B:392:0x076a), top: B:600:0x0705 }] */
    /* JADX WARN: Code duplicated, block: B:389:0x075f A[Catch: ArrayIndexOutOfBoundsException -> 0x076b, TryCatch #3 {ArrayIndexOutOfBoundsException -> 0x076b, blocks: (B:385:0x0754, B:386:0x0758, B:387:0x0759, B:388:0x075e, B:389:0x075f, B:390:0x0764, B:391:0x0765, B:392:0x076a), top: B:600:0x0705 }] */
    /* JADX WARN: Code duplicated, block: B:391:0x0765 A[Catch: ArrayIndexOutOfBoundsException -> 0x076b, TryCatch #3 {ArrayIndexOutOfBoundsException -> 0x076b, blocks: (B:385:0x0754, B:386:0x0758, B:387:0x0759, B:388:0x075e, B:389:0x075f, B:390:0x0764, B:391:0x0765, B:392:0x076a), top: B:600:0x0705 }] */
    /* JADX WARN: Code duplicated, block: B:395:0x0770  */
    /* JADX WARN: Code duplicated, block: B:396:0x0774  */
    /* JADX WARN: Code duplicated, block: B:399:0x0793 A[Catch: ArrayIndexOutOfBoundsException -> 0x079e, TRY_LEAVE, TryCatch #5 {ArrayIndexOutOfBoundsException -> 0x079e, blocks: (B:397:0x0785, B:399:0x0793, B:406:0x07a8, B:412:0x07b8, B:413:0x07be, B:415:0x07c3, B:417:0x07c9, B:419:0x07cd, B:421:0x07d4, B:423:0x07dc, B:429:0x07f8), top: B:603:0x0785 }] */
    /* JADX WARN: Code duplicated, block: B:404:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:406:0x07a8 A[Catch: ArrayIndexOutOfBoundsException -> 0x079e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {ArrayIndexOutOfBoundsException -> 0x079e, blocks: (B:397:0x0785, B:399:0x0793, B:406:0x07a8, B:412:0x07b8, B:413:0x07be, B:415:0x07c3, B:417:0x07c9, B:419:0x07cd, B:421:0x07d4, B:423:0x07dc, B:429:0x07f8), top: B:603:0x0785 }] */
    /* JADX WARN: Code duplicated, block: B:410:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:412:0x07b8 A[Catch: ArrayIndexOutOfBoundsException -> 0x079e, TRY_ENTER, TryCatch #5 {ArrayIndexOutOfBoundsException -> 0x079e, blocks: (B:397:0x0785, B:399:0x0793, B:406:0x07a8, B:412:0x07b8, B:413:0x07be, B:415:0x07c3, B:417:0x07c9, B:419:0x07cd, B:421:0x07d4, B:423:0x07dc, B:429:0x07f8), top: B:603:0x0785 }] */
    /* JADX WARN: Code duplicated, block: B:415:0x07c3 A[Catch: ArrayIndexOutOfBoundsException -> 0x079e, TryCatch #5 {ArrayIndexOutOfBoundsException -> 0x079e, blocks: (B:397:0x0785, B:399:0x0793, B:406:0x07a8, B:412:0x07b8, B:413:0x07be, B:415:0x07c3, B:417:0x07c9, B:419:0x07cd, B:421:0x07d4, B:423:0x07dc, B:429:0x07f8), top: B:603:0x0785 }] */
    /* JADX WARN: Code duplicated, block: B:417:0x07c9 A[Catch: ArrayIndexOutOfBoundsException -> 0x079e, TryCatch #5 {ArrayIndexOutOfBoundsException -> 0x079e, blocks: (B:397:0x0785, B:399:0x0793, B:406:0x07a8, B:412:0x07b8, B:413:0x07be, B:415:0x07c3, B:417:0x07c9, B:419:0x07cd, B:421:0x07d4, B:423:0x07dc, B:429:0x07f8), top: B:603:0x0785 }] */
    /* JADX WARN: Code duplicated, block: B:424:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:431:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:435:0x081c  */
    /* JADX WARN: Code duplicated, block: B:437:0x083d  */
    /* JADX WARN: Code duplicated, block: B:438:0x0859  */
    /* JADX WARN: Code duplicated, block: B:440:0x085f  */
    /* JADX WARN: Code duplicated, block: B:441:0x0861  */
    /* JADX WARN: Code duplicated, block: B:443:0x0869  */
    /* JADX WARN: Code duplicated, block: B:444:0x086f  */
    /* JADX WARN: Code duplicated, block: B:446:0x0875  */
    /* JADX WARN: Code duplicated, block: B:447:0x0877  */
    /* JADX WARN: Code duplicated, block: B:449:0x087f  */
    /* JADX WARN: Code duplicated, block: B:451:0x0885  */
    /* JADX WARN: Code duplicated, block: B:452:0x0887  */
    /* JADX WARN: Code duplicated, block: B:454:0x088f  */
    /* JADX WARN: Code duplicated, block: B:457:0x0899  */
    /* JADX WARN: Code duplicated, block: B:462:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:463:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:466:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:467:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:469:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:471:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:473:0x08de  */
    /* JADX WARN: Code duplicated, block: B:476:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:478:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:481:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:484:0x0900  */
    /* JADX WARN: Code duplicated, block: B:487:0x0905  */
    /* JADX WARN: Code duplicated, block: B:489:0x090b  */
    /* JADX WARN: Code duplicated, block: B:507:0x0941  */
    /* JADX WARN: Code duplicated, block: B:510:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:513:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:518:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:536:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:538:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:540:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:555:0x0a8e  */
    /* JADX WARN: Code duplicated, block: B:560:0x0aa2  */
    /* JADX WARN: Code duplicated, block: B:561:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:608:0x0715 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x0721 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x07f1 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0213, code lost:
    
        if (r2.equals("A_EAC3") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x021a, code lost:
    
        if (r2.equals("V_MPEG2") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0221, code lost:
    
        if (r2.equals("S_TEXT/UTF8") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0228, code lost:
    
        if (r2.equals("S_TEXT/WEBVTT") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x022f, code lost:
    
        if (r2.equals("V_MPEGH/ISO/HEVC") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0236, code lost:
    
        if (r2.equals("S_TEXT/ASS") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x023d, code lost:
    
        if (r2.equals("A_PCM/INT/LIT") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0244, code lost:
    
        if (r2.equals("A_PCM/INT/BIG") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x024b, code lost:
    
        if (r2.equals("A_PCM/FLOAT/IEEE") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0252, code lost:
    
        if (r2.equals("A_DTS/EXPRESS") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0259, code lost:
    
        if (r2.equals("V_THEORA") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0260, code lost:
    
        if (r2.equals("S_HDMV/PGS") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0267, code lost:
    
        if (r2.equals("V_VP9") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0200, code lost:
    
        if (r2.equals("A_OPUS") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x020c, code lost:
    
        if (r2.equals("A_FLAC") != false) goto L95;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:312:0x056a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:328:0x05a6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:331:0x05c7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:345:0x0621, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v44, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r3v59 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r51) throws com.google.android.gms.internal.ads.zzaz {
        /*
            Method dump skipped, instruction units count: 3254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nv30.a(int):void");
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0165  */
    /* JADX WARN: Type inference failed for: r5v61, types: [int, short] */
    public final int b(ds30 ds30Var, mv30 mv30Var, int i, boolean z) throws zzaz {
        int iD;
        int iD2;
        int i2;
        short s;
        if ("S_TEXT/UTF8".equals(mv30Var.c)) {
            i(ds30Var, f0, i);
            int i3 = this.V;
            h();
            return i3;
        }
        if ("S_TEXT/ASS".equals(mv30Var.c)) {
            i(ds30Var, h0, i);
            int i4 = this.V;
            h();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(mv30Var.c)) {
            i(ds30Var, i0, i);
            int i5 = this.V;
            h();
            return i5;
        }
        xs30 xs30Var = mv30Var.Z;
        boolean z2 = this.X;
        rd50 rd50Var = this.k;
        int i6 = 2;
        if (!z2) {
            boolean z3 = mv30Var.i;
            rd50 rd50Var2 = this.h;
            if (z3) {
                this.Q &= -1073741825;
                if (!this.Y) {
                    ds30Var.D(rd50Var2.a, 0, 1);
                    this.U++;
                    byte b = rd50Var2.a[0];
                    if ((b & 128) == 128) {
                        throw zzaz.a(null, "Extension bit is set in signal byte");
                    }
                    this.b0 = b;
                    this.Y = true;
                }
                byte b2 = this.b0;
                if ((b2 & 1) == 1) {
                    int i7 = b2 & 2;
                    this.Q |= Pow2.MAX_POW2;
                    if (!this.c0) {
                        rd50 rd50Var3 = this.m;
                        ds30Var.D(rd50Var3.a, 0, 8);
                        this.U += 8;
                        this.c0 = true;
                        rd50Var2.a[0] = (byte) ((i7 != 2 ? 0 : 128) | 8);
                        rd50Var2.j(0);
                        xs30Var.a(rd50Var2, 1, 1);
                        this.V++;
                        rd50Var3.j(0);
                        xs30Var.a(rd50Var3, 8, 1);
                        this.V += 8;
                    }
                    if (i7 == 2) {
                        if (!this.Z) {
                            ds30Var.D(rd50Var2.a, 0, 1);
                            this.U++;
                            rd50Var2.j(0);
                            this.a0 = rd50Var2.t();
                            this.Z = true;
                        }
                        int i8 = this.a0 * 4;
                        rd50Var2.g(i8);
                        ds30Var.D(rd50Var2.a, 0, i8);
                        this.U += i8;
                        int i9 = (this.a0 >> 1) + 1;
                        int i10 = (i9 * 6) + 2;
                        ByteBuffer byteBuffer = this.p;
                        if (byteBuffer == null || byteBuffer.capacity() < i10) {
                            this.p = ByteBuffer.allocate(i10);
                        }
                        this.p.position(0);
                        this.p.putShort((short) i9);
                        int i11 = 0;
                        int i12 = 0;
                        while (true) {
                            s = this.a0;
                            if (i11 >= s) {
                                break;
                            }
                            int iW = rd50Var2.w();
                            int i13 = iW - i12;
                            int i14 = i11 % 2;
                            int i15 = i6;
                            ByteBuffer byteBuffer2 = this.p;
                            if (i14 == 0) {
                                byteBuffer2.putShort((short) i13);
                            } else {
                                byteBuffer2.putInt(i13);
                            }
                            i11++;
                            i12 = iW;
                            i6 = i15;
                        }
                        i2 = i6;
                        int i16 = (i - this.U) - i12;
                        int i17 = s & 1;
                        ByteBuffer byteBuffer3 = this.p;
                        if (i17 == 1) {
                            byteBuffer3.putInt(i16);
                        } else {
                            byteBuffer3.putShort((short) i16);
                            this.p.putInt(0);
                        }
                        byte[] bArrArray = this.p.array();
                        rd50 rd50Var4 = this.n;
                        rd50Var4.h(i10, bArrArray);
                        xs30Var.a(rd50Var4, i10, 1);
                        this.V += i10;
                    } else {
                        i2 = 2;
                    }
                } else {
                    i2 = 2;
                }
            } else {
                i2 = 2;
                byte[] bArr = mv30Var.j;
                if (bArr != null) {
                    rd50Var.h(bArr.length, bArr);
                }
            }
            if (!"A_OPUS".equals(mv30Var.c) ? mv30Var.g > 0 : z) {
                this.Q |= 268435456;
                this.o.g(0);
                int i18 = (rd50Var.c + i) - this.U;
                rd50Var2.g(4);
                byte[] bArr2 = rd50Var2.a;
                bArr2[0] = (byte) ((i18 >> 24) & 255);
                bArr2[1] = (byte) ((i18 >> 16) & 255);
                bArr2[i2] = (byte) ((i18 >> 8) & 255);
                bArr2[3] = (byte) (i18 & 255);
                xs30Var.a(rd50Var2, 4, i2);
                this.V += 4;
            }
            this.X = true;
        }
        int i19 = i + rd50Var.c;
        if (!"V_MPEG4/ISO/AVC".equals(mv30Var.c) && !"V_MPEGH/ISO/HEVC".equals(mv30Var.c)) {
            if (mv30Var.V != null) {
                i150.f(rd50Var.c == 0);
                mv30Var.V.f(ds30Var);
            }
            while (true) {
                int i20 = this.U;
                if (i20 >= i19) {
                    break;
                }
                int i21 = i19 - i20;
                int iN = rd50Var.n();
                if (iN > 0) {
                    iD2 = Math.min(i21, iN);
                    xs30Var.b(iD2, rd50Var);
                } else {
                    iD2 = xs30Var.d(ds30Var, i21, false);
                }
                this.U += iD2;
                this.V += iD2;
            }
        } else {
            rd50 rd50Var5 = this.g;
            byte[] bArr3 = rd50Var5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i22 = mv30Var.a0;
            int i23 = 4 - i22;
            while (this.U < i19) {
                int i24 = this.W;
                if (i24 == 0) {
                    int iMin = Math.min(i22, rd50Var.n());
                    ds30Var.D(bArr3, i23 + iMin, i22 - iMin);
                    if (iMin > 0) {
                        rd50Var.f(bArr3, i23, iMin);
                    }
                    this.U += i22;
                    rd50Var5.j(0);
                    this.W = rd50Var5.w();
                    rd50 rd50Var6 = this.f;
                    rd50Var6.j(0);
                    xs30Var.b(4, rd50Var6);
                    this.V += 4;
                } else {
                    int iN2 = rd50Var.n();
                    if (iN2 > 0) {
                        iD = Math.min(i24, iN2);
                        xs30Var.b(iD, rd50Var);
                    } else {
                        iD = xs30Var.d(ds30Var, i24, false);
                    }
                    this.U += iD;
                    this.V += iD;
                    this.W -= iD;
                }
            }
        }
        if ("A_VORBIS".equals(mv30Var.c)) {
            rd50 rd50Var7 = this.i;
            rd50Var7.j(0);
            xs30Var.b(4, rd50Var7);
            this.V += 4;
        }
        int i25 = this.V;
        h();
        return i25;
    }

    public final long c(long j) throws zzaz {
        long j2 = this.s;
        if (j2 != -9223372036854775807L) {
            return vi50.v(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw zzaz.a(null, "Can't scale timecode prior to timecodeScale being set.");
    }

    public final void d(int i) throws zzaz {
        if (this.E == null || this.F == null) {
            throw zzaz.a(null, "Element " + i + " must be in a Cues");
        }
    }

    public final void e(int i) throws zzaz {
        if (this.w != null) {
            return;
        }
        throw zzaz.a(null, "Element " + i + " must be in a TrackEntry");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7 A[LOOP:0: B:34:0x00a9->B:39:0x00b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3 A[SYNTHETIC] */
    public final void f(mv30 mv30Var, long j, int i, int i2, int i3) {
        byte[] bArrJ;
        int i4;
        int i5;
        int i6;
        vz00 vz00Var = mv30Var.V;
        if (vz00Var != null) {
            vz00Var.e(mv30Var.Z, j, i, i2, i3, mv30Var.k);
        } else {
            if ("S_TEXT/UTF8".equals(mv30Var.c) || "S_TEXT/ASS".equals(mv30Var.c) || "S_TEXT/WEBVTT".equals(mv30Var.c)) {
                if (this.M > 1) {
                    uwm.T("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.K;
                    if (j2 != -9223372036854775807L) {
                        String str = mv30Var.c;
                        rd50 rd50Var = this.l;
                        byte[] bArr = rd50Var.a;
                        int iHashCode = str.hashCode();
                        if (iHashCode == 738597099) {
                            if (str.equals("S_TEXT/ASS")) {
                                bArrJ = j(j2, 10000L, "%01d:%02d:%02d:%02d");
                                i4 = 21;
                                System.arraycopy(bArrJ, 0, bArr, i4, bArrJ.length);
                                for (i5 = rd50Var.b; i5 < rd50Var.c; i5++) {
                                    if (rd50Var.a[i5] == 0) {
                                        rd50Var.i(i5);
                                        break;
                                    }
                                }
                                mv30Var.Z.b(rd50Var.c, rd50Var);
                                i6 = i2 + rd50Var.c;
                            }
                            qfu.e();
                            return;
                        }
                        if (iHashCode == 1045209816) {
                            if (str.equals("S_TEXT/WEBVTT")) {
                                bArrJ = j(j2, 1000L, "%02d:%02d:%02d.%03d");
                                i4 = 25;
                                System.arraycopy(bArrJ, 0, bArr, i4, bArrJ.length);
                                while (i5 < rd50Var.c) {
                                    if (rd50Var.a[i5] == 0) {
                                        rd50Var.i(i5);
                                        break;
                                    }
                                }
                                mv30Var.Z.b(rd50Var.c, rd50Var);
                                i6 = i2 + rd50Var.c;
                            }
                            qfu.e();
                            return;
                        }
                        if (iHashCode == 1422270023 && str.equals("S_TEXT/UTF8")) {
                            bArrJ = j(j2, 1000L, "%02d:%02d:%02d,%03d");
                            i4 = 19;
                            System.arraycopy(bArrJ, 0, bArr, i4, bArrJ.length);
                            while (i5 < rd50Var.c) {
                                if (rd50Var.a[i5] == 0) {
                                    rd50Var.i(i5);
                                    break;
                                }
                            }
                            mv30Var.Z.b(rd50Var.c, rd50Var);
                            i6 = i2 + rd50Var.c;
                        }
                        qfu.e();
                        return;
                    }
                    uwm.T("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                }
                i6 = i2;
            } else {
                i6 = i2;
            }
            if ((i & 268435456) != 0) {
                int i7 = this.M;
                rd50 rd50Var2 = this.o;
                if (i7 > 1) {
                    rd50Var2.g(0);
                } else {
                    int i8 = rd50Var2.c;
                    mv30Var.Z.a(rd50Var2, i8, 2);
                    i6 += i8;
                }
            }
            mv30Var.Z.c(j, i, i6, i3, mv30Var.k);
        }
        this.H = true;
    }

    public final void g(ds30 ds30Var, int i) {
        rd50 rd50Var = this.h;
        if (rd50Var.c >= i) {
            return;
        }
        byte[] bArr = rd50Var.a;
        if (bArr.length < i) {
            int length = bArr.length;
            rd50Var.e(Math.max(length + length, i));
        }
        byte[] bArr2 = rd50Var.a;
        int i2 = rd50Var.c;
        ds30Var.D(bArr2, i2, i - i2);
        rd50Var.i(i);
    }

    public final void h() {
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.a0 = (short) 0;
        this.b0 = (byte) 0;
        this.c0 = false;
        this.k.g(0);
    }

    public final void i(ds30 ds30Var, byte[] bArr, int i) {
        int length = bArr.length;
        int i2 = length + i;
        rd50 rd50Var = this.l;
        byte[] bArr2 = rd50Var.a;
        if (bArr2.length < i2) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2 + i);
            rd50Var.h(bArrCopyOf.length, bArrCopyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        ds30Var.D(rd50Var.a, length, i);
        rd50Var.j(0);
        rd50Var.i(i2);
    }

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02df  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:134:0x0307  */
    /* JADX WARN: Code duplicated, block: B:135:0x0314  */
    /* JADX WARN: Code duplicated, block: B:137:0x031e  */
    /* JADX WARN: Code duplicated, block: B:139:0x032f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0335  */
    /* JADX WARN: Code duplicated, block: B:142:0x0338  */
    /* JADX WARN: Code duplicated, block: B:145:0x033c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0350  */
    /* JADX WARN: Code duplicated, block: B:150:0x0365  */
    /* JADX WARN: Code duplicated, block: B:151:0x0368  */
    /* JADX WARN: Code duplicated, block: B:154:0x036c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0378  */
    /* JADX WARN: Code duplicated, block: B:158:0x0384  */
    /* JADX WARN: Code duplicated, block: B:160:0x0387  */
    /* JADX WARN: Code duplicated, block: B:163:0x0392  */
    /* JADX WARN: Code duplicated, block: B:167:0x03ae A[LOOP:5: B:164:0x0394->B:167:0x03ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:169:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:171:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:174:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:176:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:179:0x03db  */
    /* JADX WARN: Code duplicated, block: B:184:0x03fe A[LOOP:8: B:182:0x03fa->B:184:0x03fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:187:0x0421  */
    /* JADX WARN: Code duplicated, block: B:189:0x042e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0430 A[LOOP:7: B:177:0x03d7->B:190:0x0430, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:194:0x044d  */
    /* JADX WARN: Code duplicated, block: B:207:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:209:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:211:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:213:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:214:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:215:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:221:0x04d1 A[LOOP:9: B:221:0x04d1->B:223:0x04d7, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:223:0x04d7 A[LOOP:9: B:221:0x04d1->B:223:0x04d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:225:0x0506 A[LOOP:10: B:225:0x0506->B:227:0x050d, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:227:0x050d A[LOOP:10: B:225:0x0506->B:227:0x050d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:232:0x0547  */
    /* JADX WARN: Code duplicated, block: B:234:0x054b  */
    /* JADX WARN: Code duplicated, block: B:236:0x054f  */
    /* JADX WARN: Code duplicated, block: B:238:0x0553  */
    /* JADX WARN: Code duplicated, block: B:240:0x0557  */
    /* JADX WARN: Code duplicated, block: B:242:0x055b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0560  */
    /* JADX WARN: Code duplicated, block: B:246:0x0565  */
    /* JADX WARN: Code duplicated, block: B:248:0x056a  */
    /* JADX WARN: Code duplicated, block: B:257:0x0580  */
    /* JADX WARN: Code duplicated, block: B:258:0x0592  */
    /* JADX WARN: Code duplicated, block: B:259:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:267:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:268:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:269:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:270:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:271:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:272:0x0642  */
    /* JADX WARN: Code duplicated, block: B:276:0x0655  */
    /* JADX WARN: Code duplicated, block: B:278:0x0658  */
    /* JADX WARN: Code duplicated, block: B:279:0x065b  */
    /* JADX WARN: Code duplicated, block: B:281:0x0665  */
    /* JADX WARN: Code duplicated, block: B:283:0x066b A[LOOP:11: B:280:0x0663->B:283:0x066b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:287:0x0677  */
    /* JADX WARN: Code duplicated, block: B:289:0x067b  */
    /* JADX WARN: Code duplicated, block: B:291:0x067f  */
    /* JADX WARN: Code duplicated, block: B:294:0x0686  */
    /* JADX WARN: Code duplicated, block: B:295:0x068e  */
    /* JADX WARN: Code duplicated, block: B:296:0x0696  */
    /* JADX WARN: Code duplicated, block: B:304:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:310:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:312:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:314:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:315:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:317:0x0700  */
    /* JADX WARN: Code duplicated, block: B:319:0x070b  */
    /* JADX WARN: Code duplicated, block: B:320:0x0714  */
    /* JADX WARN: Code duplicated, block: B:322:0x0724  */
    /* JADX WARN: Code duplicated, block: B:323:0x0729  */
    /* JADX WARN: Code duplicated, block: B:325:0x0734  */
    /* JADX WARN: Code duplicated, block: B:326:0x0739  */
    /* JADX WARN: Code duplicated, block: B:328:0x0740  */
    /* JADX WARN: Code duplicated, block: B:331:0x0745  */
    /* JADX WARN: Code duplicated, block: B:332:0x074a  */
    /* JADX WARN: Code duplicated, block: B:333:0x0750  */
    /* JADX WARN: Code duplicated, block: B:334:0x0753  */
    /* JADX WARN: Code duplicated, block: B:335:0x075c  */
    /* JADX WARN: Code duplicated, block: B:337:0x0762  */
    /* JADX WARN: Code duplicated, block: B:339:0x0765  */
    /* JADX WARN: Code duplicated, block: B:341:0x0768  */
    /* JADX WARN: Code duplicated, block: B:344:0x076d  */
    /* JADX WARN: Code duplicated, block: B:345:0x0772  */
    /* JADX WARN: Code duplicated, block: B:346:0x0777  */
    /* JADX WARN: Code duplicated, block: B:347:0x077c  */
    /* JADX WARN: Code duplicated, block: B:349:0x0784  */
    /* JADX WARN: Code duplicated, block: B:350:0x0787  */
    /* JADX WARN: Code duplicated, block: B:351:0x0791  */
    /* JADX WARN: Code duplicated, block: B:352:0x079a  */
    /* JADX WARN: Code duplicated, block: B:353:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:354:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:355:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:357:0x07be  */
    /* JADX WARN: Code duplicated, block: B:358:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:360:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:361:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:362:0x07de  */
    /* JADX WARN: Code duplicated, block: B:363:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:365:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:367:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:369:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:372:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:373:0x0800  */
    /* JADX WARN: Code duplicated, block: B:374:0x0806  */
    /* JADX WARN: Code duplicated, block: B:375:0x080d  */
    /* JADX WARN: Code duplicated, block: B:376:0x0814  */
    /* JADX WARN: Code duplicated, block: B:377:0x081b  */
    /* JADX WARN: Code duplicated, block: B:382:0x0838  */
    /* JADX WARN: Code duplicated, block: B:387:0x0857  */
    /* JADX WARN: Code duplicated, block: B:392:0x0874  */
    /* JADX WARN: Code duplicated, block: B:399:0x0897  */
    /* JADX WARN: Code duplicated, block: B:404:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:405:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:406:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:408:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:409:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:410:0x08db  */
    /* JADX WARN: Code duplicated, block: B:411:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:412:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:413:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:414:0x0905  */
    /* JADX WARN: Code duplicated, block: B:415:0x090f  */
    /* JADX WARN: Code duplicated, block: B:416:0x0919  */
    /* JADX WARN: Code duplicated, block: B:417:0x0921  */
    /* JADX WARN: Code duplicated, block: B:419:0x0925  */
    /* JADX WARN: Code duplicated, block: B:420:0x0927  */
    /* JADX WARN: Code duplicated, block: B:422:0x0931  */
    /* JADX WARN: Code duplicated, block: B:423:0x093b  */
    /* JADX WARN: Code duplicated, block: B:428:0x0957  */
    /* JADX WARN: Code duplicated, block: B:453:0x04c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:454:0x0472 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:455:0x046a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:0x06d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:0x09a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x0821 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x0840 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:0x085e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x089f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x0940 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x098b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:475:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x0522 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x064e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:0x06e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x03b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x047a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:490:0x043d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x03e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x041a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x0501 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x051d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:496:0x066d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0107 A[LOOP:1: B:6:0x001e->B:54:0x0107, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x013b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:68:0x014a  */
    /* JADX WARN: Code duplicated, block: B:70:0x014e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0151  */
    /* JADX WARN: Code duplicated, block: B:73:0x0156  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:75:0x016a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0173  */
    /* JADX WARN: Code duplicated, block: B:77:0x017c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0185  */
    /* JADX WARN: Code duplicated, block: B:79:0x018e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0197  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24, types: [int] */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v7, types: [rd50] */
    /* JADX WARN: Type inference failed for: r15v10, types: [int[]] */
    /* JADX WARN: Type inference failed for: r1v24, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v8 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v118 */
    /* JADX WARN: Type inference failed for: r3v119, types: [int] */
    /* JADX WARN: Type inference failed for: r3v120 */
    /* JADX WARN: Type inference failed for: r3v122 */
    /* JADX WARN: Type inference failed for: r3v126 */
    /* JADX WARN: Type inference failed for: r3v127 */
    /* JADX WARN: Type inference failed for: r3v128 */
    /* JADX WARN: Type inference failed for: r3v129 */
    /* JADX WARN: Type inference failed for: r3v130, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v131, types: [int] */
    /* JADX WARN: Type inference failed for: r3v132, types: [int] */
    /* JADX WARN: Type inference failed for: r3v133, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v135 */
    /* JADX WARN: Type inference failed for: r3v138 */
    /* JADX WARN: Type inference failed for: r3v139 */
    /* JADX WARN: Type inference failed for: r3v140 */
    /* JADX WARN: Type inference failed for: r3v141 */
    /* JADX WARN: Type inference failed for: r3v142 */
    /* JADX WARN: Type inference failed for: r3v143 */
    /* JADX WARN: Type inference failed for: r3v144 */
    /* JADX WARN: Type inference failed for: r3v145 */
    /* JADX WARN: Type inference failed for: r3v146 */
    /* JADX WARN: Type inference failed for: r3v147 */
    /* JADX WARN: Type inference failed for: r3v148 */
    /* JADX WARN: Type inference failed for: r3v149 */
    /* JADX WARN: Type inference failed for: r3v150 */
    /* JADX WARN: Type inference failed for: r3v151 */
    /* JADX WARN: Type inference failed for: r3v152 */
    /* JADX WARN: Type inference failed for: r3v153 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v6, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v96 */
    /* JADX WARN: Type inference failed for: r5v1, types: [dd20] */
    /* JADX WARN: Type inference failed for: r5v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Type inference failed for: r5v75, types: [int] */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r5v80 */
    /* JADX WARN: Type inference failed for: r5v86, types: [int] */
    /* JADX WARN: Type inference failed for: r6v10, types: [dd20] */
    /* JADX WARN: Type inference failed for: r6v32, types: [tr30] */
    /* JADX WARN: Type inference failed for: r6v38, types: [tr30] */
    /* JADX WARN: Type inference failed for: r6v47, types: [tr30] */
    /* JADX WARN: Type inference failed for: r6v51, types: [tr30] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29, types: [int] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36, types: [int] */
    /* JADX WARN: Type inference failed for: r7v49, types: [tr30] */
    /* JADX WARN: Type inference failed for: r7v54, types: [tr30] */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v9, types: [tr30] */
    /* JADX WARN: Type inference failed for: r8v29, types: [tr30] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [int] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v3, types: [rd50] */
    /* JADX WARN: Type inference failed for: r9v8, types: [tr30] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz, EOFException, InterruptedIOException {
        boolean z;
        int i;
        nv30 nv30Var;
        RuntimeException runtimeException;
        long j;
        long jC;
        ?? r3;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int iB;
        int iA;
        ?? r5;
        long j2;
        int i5;
        byte[] bArr;
        String str;
        int i6;
        ?? r4;
        long j3;
        int i7;
        long j4;
        nv30 nv30Var2;
        byte b;
        long j5;
        int i8;
        ?? r6;
        SparseArray sparseArray;
        ?? r9;
        mv30 mv30Var;
        int i9;
        int i10;
        ?? r7;
        int i11;
        int i12;
        int[] iArr;
        int length;
        ?? r12;
        int i13;
        ?? r8;
        ?? r10;
        int i14;
        ?? r33;
        int[] iArr2;
        int i15;
        int i16;
        int i17;
        ?? r11;
        long j6;
        int i18;
        int i19;
        int i20;
        int i21;
        long j7;
        ?? r13;
        int i22;
        ?? r14;
        int i23;
        ?? r15;
        int i24;
        ?? r16;
        int i25;
        int i26;
        int i27;
        ?? r34;
        ?? r17;
        ?? r18;
        int[] iArr3;
        int length2;
        long j8;
        int i28;
        long jC2;
        double dLongBitsToDouble;
        long j9;
        ?? r19;
        int i29;
        int iC;
        ?? r20 = 0;
        this.H = false;
        while (!this.H) {
            lm8 lm8Var = this.e0;
            ?? r21 = (dd20) lm8Var.f;
            byte[] bArr2 = lm8Var.a;
            ArrayDeque arrayDeque = lm8Var.b;
            i150.c((yg20) lm8Var.g);
            while (true) {
                lv30 lv30Var = (lv30) arrayDeque.peek();
                if (lv30Var == null || ((tr30) ds30Var).e < lv30Var.b) {
                    byte b2 = lm8Var.c;
                    if (b2 != 0) {
                        z = true;
                        if (b2 == 1) {
                        }
                        yg20 yg20Var = (yg20) lm8Var.g;
                        i = lm8Var.d;
                        nv30Var = (nv30) yg20Var.c;
                        runtimeException = null;
                        switch (i) {
                            case 131:
                            case SyslogConstants.LOG_LOCAL1 /* 136 */:
                            case 155:
                            case 159:
                            case SyslogConstants.LOG_LOCAL6 /* 176 */:
                            case 179:
                            case 186:
                            case 215:
                            case 231:
                            case 238:
                            case 241:
                            case 251:
                            case 16871:
                            case 16980:
                            case 17029:
                            case 17143:
                            case 18401:
                            case 18408:
                            case 20529:
                            case 20530:
                            case 21420:
                            case 21432:
                            case 21680:
                            case 21682:
                            case 21690:
                            case 21930:
                            case 21938:
                            case 21945:
                            case 21946:
                            case 21947:
                            case 21948:
                            case 21949:
                            case 21998:
                            case 22186:
                            case 22203:
                            case 25188:
                            case 30114:
                            case 30321:
                            case 2352003:
                            case 2807729:
                                j = lm8Var.e;
                                if (j <= 8) {
                                    throw zzaz.a(null, "Invalid integer size: " + j);
                                }
                                jC = lm8Var.c(ds30Var, (int) j);
                                if (i != 20529) {
                                    if (i != 20530) {
                                        switch (i) {
                                            case 131:
                                                nv30Var.e(i);
                                                nv30Var.w.e = (int) jC;
                                                break;
                                            case SyslogConstants.LOG_LOCAL1 /* 136 */:
                                                if (jC == 1) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                nv30Var.e(i);
                                                nv30Var.w.X = z2;
                                                break;
                                            case 155:
                                                nv30Var.K = nv30Var.c(jC);
                                                break;
                                            case 159:
                                                nv30Var.e(i);
                                                nv30Var.w.Q = (int) jC;
                                                break;
                                            case SyslogConstants.LOG_LOCAL6 /* 176 */:
                                                nv30Var.e(i);
                                                nv30Var.w.n = (int) jC;
                                                break;
                                            case 179:
                                                nv30Var.d(i);
                                                nv30Var.E.e(nv30Var.c(jC));
                                                break;
                                            case 186:
                                                nv30Var.e(i);
                                                nv30Var.w.o = (int) jC;
                                                break;
                                            case 215:
                                                nv30Var.e(i);
                                                nv30Var.w.d = (int) jC;
                                                break;
                                            case 231:
                                                nv30Var.D = nv30Var.c(jC);
                                                break;
                                            case 238:
                                                nv30Var.R = (int) jC;
                                                break;
                                            case 241:
                                                if (!nv30Var.G) {
                                                    nv30Var.d(i);
                                                    nv30Var.F.e(jC);
                                                    nv30Var.G = true;
                                                }
                                                break;
                                            case 251:
                                                nv30Var.S = true;
                                                break;
                                            case 16871:
                                                nv30Var.e(i);
                                                nv30Var.w.h = (int) jC;
                                                break;
                                            case 16980:
                                                if (jC != 3) {
                                                    throw zzaz.a(null, "ContentCompAlgo " + jC + " not supported");
                                                }
                                                break;
                                            case 17029:
                                                if (jC >= 1 || jC > 2) {
                                                    throw zzaz.a(null, "DocTypeReadVersion " + jC + " not supported");
                                                }
                                                break;
                                            case 17143:
                                                if (jC != 1) {
                                                    throw zzaz.a(null, "EBMLReadVersion " + jC + " not supported");
                                                }
                                                break;
                                            case 18401:
                                                if (jC != 5) {
                                                    throw zzaz.a(null, "ContentEncAlgo " + jC + " not supported");
                                                }
                                                break;
                                            case 18408:
                                                if (jC != 1) {
                                                    throw zzaz.a(null, "AESSettingsCipherMode " + jC + " not supported");
                                                }
                                                break;
                                            case 21420:
                                                nv30Var.z = jC + nv30Var.r;
                                                break;
                                            case 21432:
                                                i2 = (int) jC;
                                                nv30Var.e(i);
                                                if (i2 != 0) {
                                                    z3 = false;
                                                    nv30Var.w.y = 0;
                                                    r3 = z3;
                                                    lm8Var.c = r3;
                                                    r4 = r3;
                                                } else if (i2 != 1) {
                                                    nv30Var.w.y = 2;
                                                } else if (i2 != 3) {
                                                    nv30Var.w.y = 1;
                                                } else if (i2 == 15) {
                                                    nv30Var.w.y = 3;
                                                }
                                                break;
                                            case 21680:
                                                nv30Var.e(i);
                                                nv30Var.w.q = (int) jC;
                                                break;
                                            case 21682:
                                                nv30Var.e(i);
                                                nv30Var.w.s = (int) jC;
                                                break;
                                            case 21690:
                                                nv30Var.e(i);
                                                nv30Var.w.r = (int) jC;
                                                break;
                                            case 21930:
                                                if (jC == 1) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                nv30Var.e(i);
                                                nv30Var.w.W = z4;
                                                break;
                                            case 21938:
                                                int i30 = (int) jC;
                                                nv30Var.e(i);
                                                mv30 mv30Var2 = nv30Var.w;
                                                mv30Var2.z = true;
                                                mv30Var2.p = i30;
                                                break;
                                            case 21998:
                                                nv30Var.e(i);
                                                nv30Var.w.g = (int) jC;
                                                break;
                                            case 22186:
                                                nv30Var.e(i);
                                                nv30Var.w.T = jC;
                                                break;
                                            case 22203:
                                                nv30Var.e(i);
                                                nv30Var.w.U = jC;
                                                break;
                                            case 25188:
                                                nv30Var.e(i);
                                                nv30Var.w.R = (int) jC;
                                                break;
                                            case 30114:
                                                nv30Var.T = jC;
                                                break;
                                            case 30321:
                                                i3 = (int) jC;
                                                nv30Var.e(i);
                                                if (i3 != 0) {
                                                    z3 = false;
                                                    nv30Var.w.t = 0;
                                                    r3 = z3;
                                                    lm8Var.c = r3;
                                                    r4 = r3;
                                                } else if (i3 != 1) {
                                                    nv30Var.w.t = 1;
                                                } else if (i3 != 2) {
                                                    nv30Var.w.t = 2;
                                                } else if (i3 == 3) {
                                                    nv30Var.w.t = 3;
                                                }
                                                break;
                                            case 2352003:
                                                nv30Var.e(i);
                                                nv30Var.w.f = (int) jC;
                                                break;
                                            case 2807729:
                                                nv30Var.s = jC;
                                                break;
                                            default:
                                                switch (i) {
                                                    case 21945:
                                                        i4 = (int) jC;
                                                        nv30Var.e(i);
                                                        if (i4 != 1) {
                                                            nv30Var.w.C = 2;
                                                        } else if (i4 == 2) {
                                                            nv30Var.w.C = 1;
                                                        }
                                                        break;
                                                    case 21946:
                                                        nv30Var.e(i);
                                                        iB = ur60.b((int) jC);
                                                        if (iB != -1) {
                                                            nv30Var.w.B = iB;
                                                        }
                                                        break;
                                                    case 21947:
                                                        nv30Var.e(i);
                                                        nv30Var.w.z = true;
                                                        iA = ur60.a((int) jC);
                                                        if (iA != -1) {
                                                            nv30Var.w.A = iA;
                                                        }
                                                        break;
                                                    case 21948:
                                                        nv30Var.e(i);
                                                        nv30Var.w.D = (int) jC;
                                                        break;
                                                    case 21949:
                                                        nv30Var.e(i);
                                                        nv30Var.w.E = (int) jC;
                                                        break;
                                                }
                                                break;
                                        }
                                    } else if (jC != 1) {
                                        throw zzaz.a(null, "ContentEncodingScope " + jC + " not supported");
                                    }
                                } else if (jC != 0) {
                                    throw zzaz.a(null, "ContentEncodingOrder " + jC + " not supported");
                                }
                                r3 = 0;
                                lm8Var.c = r3;
                                r4 = r3;
                                break;
                                break;
                            case 134:
                            case 17026:
                            case 21358:
                            case 2274716:
                                r5 = r20;
                                j2 = lm8Var.e;
                                if (j2 <= 2147483647L) {
                                    throw zzaz.a(null, "String element size: " + j2);
                                }
                                i5 = (int) j2;
                                if (i5 == 0) {
                                    str = "";
                                } else {
                                    bArr = new byte[i5];
                                    ((tr30) ds30Var).A(bArr, r5 == true ? 1 : 0, i5, r5);
                                    while (i5 > 0) {
                                        i6 = i5 - 1;
                                        if (bArr[i6] == 0) {
                                            i5 = i6;
                                        } else {
                                            str = new String(bArr, r5 == true ? 1 : 0, i5);
                                        }
                                    }
                                    str = new String(bArr, r5 == true ? 1 : 0, i5);
                                }
                                if (i != 134) {
                                    nv30Var.e(i);
                                    nv30Var.w.c = str;
                                } else if (i != 17026) {
                                    if ("webm".equals(str) && !"matroska".equals(str)) {
                                        throw zzaz.a(null, "DocType " + str + " not supported");
                                    }
                                    nv30Var.v = str.equals("webm");
                                } else if (i != 21358) {
                                    nv30Var.e(i);
                                    nv30Var.w.b = str;
                                } else if (i == 2274716) {
                                    nv30Var.e(i);
                                    nv30Var.w.Y = str;
                                }
                                r4 = 0;
                                lm8Var.c = (byte) 0;
                                break;
                                break;
                            case SyslogConstants.LOG_LOCAL4 /* 160 */:
                            case 166:
                            case 174:
                            case 183:
                            case 187:
                            case 224:
                            case 225:
                            case 16868:
                            case 18407:
                            case 19899:
                            case 20532:
                            case 20533:
                            case 21936:
                            case 21968:
                            case 25152:
                            case 28032:
                            case 30113:
                            case 30320:
                            case 290298740:
                            case 357149030:
                            case 374648427:
                            case 408125543:
                            case 440786851:
                            case 475249515:
                            case 524531317:
                                j3 = ((tr30) ds30Var).e;
                                arrayDeque.push(new lv30(i, lm8Var.e + j3));
                                yg20 yg20Var2 = (yg20) lm8Var.g;
                                i7 = lm8Var.d;
                                j4 = lm8Var.e;
                                nv30Var2 = (nv30) yg20Var2.c;
                                i150.c(nv30Var2.d0);
                                if (i7 != 160) {
                                    if (i7 != 174) {
                                        mv30 mv30Var3 = new mv30();
                                        mv30Var3.n = -1;
                                        mv30Var3.o = -1;
                                        mv30Var3.p = -1;
                                        mv30Var3.q = -1;
                                        mv30Var3.r = -1;
                                        mv30Var3.s = 0;
                                        mv30Var3.t = -1;
                                        mv30Var3.u = 0.0f;
                                        mv30Var3.v = 0.0f;
                                        mv30Var3.w = 0.0f;
                                        mv30Var3.x = null;
                                        mv30Var3.y = -1;
                                        mv30Var3.z = false;
                                        mv30Var3.A = -1;
                                        mv30Var3.B = -1;
                                        mv30Var3.C = -1;
                                        mv30Var3.D = 1000;
                                        mv30Var3.E = 200;
                                        mv30Var3.F = -1.0f;
                                        mv30Var3.G = -1.0f;
                                        mv30Var3.H = -1.0f;
                                        mv30Var3.I = -1.0f;
                                        mv30Var3.J = -1.0f;
                                        mv30Var3.K = -1.0f;
                                        mv30Var3.L = -1.0f;
                                        mv30Var3.M = -1.0f;
                                        mv30Var3.N = -1.0f;
                                        mv30Var3.O = -1.0f;
                                        mv30Var3.Q = 1;
                                        mv30Var3.R = -1;
                                        mv30Var3.S = 8000;
                                        mv30Var3.T = 0L;
                                        mv30Var3.U = 0L;
                                        mv30Var3.X = true;
                                        mv30Var3.Y = "eng";
                                        nv30Var2.w = mv30Var3;
                                        mv30Var3.a = nv30Var2.v;
                                    } else if (i7 != 187) {
                                        nv30Var2.G = false;
                                        b = 0;
                                    } else if (i7 != 19899) {
                                        nv30Var2.y = -1;
                                        nv30Var2.z = -1L;
                                    } else if (i7 != 20533) {
                                        nv30Var2.e(i7);
                                        nv30Var2.w.i = true;
                                    } else if (i7 != 21968) {
                                        nv30Var2.e(i7);
                                        nv30Var2.w.z = true;
                                    } else if (i7 != 408125543) {
                                        j5 = nv30Var2.r;
                                        if (j5 == -1 && j5 != j3) {
                                            throw zzaz.a(null, "Multiple Segment elements not supported");
                                        }
                                        nv30Var2.r = j3;
                                        nv30Var2.q = j4;
                                    } else if (i7 != 475249515) {
                                        nv30Var2.E = new oij(32, (byte) 1);
                                        nv30Var2.F = new oij(32, (byte) 1);
                                    } else if (i7 == 524531317 && !nv30Var2.x) {
                                        if (nv30Var2.c || nv30Var2.B == -1) {
                                            nv30Var2.d0.w(new gs30(nv30Var2.u, 0L));
                                            nv30Var2.x = true;
                                        } else {
                                            nv30Var2.A = true;
                                        }
                                    }
                                    b = 0;
                                } else {
                                    b = 0;
                                    nv30Var2.S = false;
                                    nv30Var2.T = 0L;
                                }
                                lm8Var.c = b;
                                r4 = b;
                                break;
                            case 161:
                            case 163:
                            case 165:
                            case 16877:
                            case 16981:
                            case 18402:
                            case 21419:
                            case 25506:
                            case 30322:
                                i8 = (int) lm8Var.e;
                                r6 = nv30Var.a;
                                rd50 rd50Var = nv30Var.o;
                                sparseArray = nv30Var.b;
                                ?? r110 = nv30Var.j;
                                r9 = nv30Var.h;
                                if (i != 161 || i == 163) {
                                    if (nv30Var.I == 0) {
                                        nv30Var.O = (int) r6.d(ds30Var, r20, true, 8);
                                        nv30Var.P = r6.c;
                                        nv30Var.K = -9223372036854775807L;
                                        nv30Var.I = (byte) 1;
                                        r9.g(r20);
                                    }
                                    mv30Var = (mv30) sparseArray.get(nv30Var.O);
                                    if (mv30Var == null) {
                                        ((tr30) ds30Var).e(i8 - nv30Var.P);
                                        nv30Var.I = r20;
                                        r7 = r20;
                                    } else {
                                        mv30Var.Z.getClass();
                                        if (nv30Var.I == 1) {
                                            nv30Var.g(ds30Var, 3);
                                            i11 = (r9.a[2] & 6) >> 1;
                                            if (i11 == 0) {
                                                nv30Var.M = 1;
                                                iArr3 = nv30Var.N;
                                                if (iArr3 == null) {
                                                    iArr3 = new int[1];
                                                } else {
                                                    length2 = iArr3.length;
                                                    if (length2 < 1) {
                                                        iArr3 = new int[Math.max(length2 + length2, 1)];
                                                    }
                                                }
                                                nv30Var.N = iArr3;
                                                iArr3[r20] = (i8 - nv30Var.P) - 3;
                                            } else {
                                                nv30Var.g(ds30Var, 4);
                                                i12 = (r9.a[3] & 255) + 1;
                                                nv30Var.M = i12;
                                                iArr = nv30Var.N;
                                                if (iArr == null) {
                                                    iArr = new int[i12];
                                                } else {
                                                    length = iArr.length;
                                                    if (length < i12) {
                                                        iArr = new int[Math.max(length + length, i12)];
                                                    }
                                                }
                                                nv30Var.N = iArr;
                                                if (i11 == 2) {
                                                    int i31 = (i8 - nv30Var.P) - 4;
                                                    int i32 = nv30Var.M;
                                                    Arrays.fill(iArr, (int) r20, i32, i31 / i32);
                                                } else {
                                                    if (i11 == 1) {
                                                        ?? r22 = r20;
                                                        r14 = r22;
                                                        i23 = 4;
                                                        r15 = r22;
                                                        while (true) {
                                                            i24 = nv30Var.M - 1;
                                                            r16 = nv30Var.N;
                                                            if (r15 < i24) {
                                                                r16[r15] = r20;
                                                                while (true) {
                                                                    i25 = i23 + 1;
                                                                    nv30Var.g(ds30Var, i25);
                                                                    i26 = r9.a[i23] & 255;
                                                                    int[] iArr4 = nv30Var.N;
                                                                    i27 = iArr4[r15] + i26;
                                                                    iArr4[r15] = i27;
                                                                    if (i26 != 255) {
                                                                    }
                                                                    i23 = i25;
                                                                    break;
                                                                }
                                                                i23 = i25;
                                                                r15++;
                                                                r14 += i27;
                                                            } else {
                                                                r16[i24] = ((i8 - nv30Var.P) - i23) - r14;
                                                            }
                                                        }
                                                    } else {
                                                        if (i11 != 3) {
                                                            throw zzaz.a(null, "Unexpected lacing value: 2");
                                                        }
                                                        ?? r23 = r20;
                                                        r12 = r23;
                                                        i13 = 4;
                                                        r10 = r20;
                                                        r8 = r23;
                                                        while (true) {
                                                            i14 = nv30Var.M - 1;
                                                            r33 = r10;
                                                            iArr2 = nv30Var.N;
                                                            if (r8 < i14) {
                                                                iArr2[r8] = r33 == true ? 1 : 0;
                                                                i15 = i13 + 1;
                                                                nv30Var.g(ds30Var, i15);
                                                                if (r9.a[i13] == 0) {
                                                                    throw zzaz.a(runtimeException, "No valid varint length mask found");
                                                                }
                                                                i16 = r33 == true ? 1 : 0;
                                                                while (true) {
                                                                    if (i16 < 8) {
                                                                        i18 = 1 << (7 - i16);
                                                                        if ((r9.a[i13] & i18) != 0) {
                                                                            i19 = i15 + i16;
                                                                            nv30Var.g(ds30Var, i19);
                                                                            i20 = i15;
                                                                            int i33 = r9.a[i13] & 255 & (~i18);
                                                                            i21 = i16;
                                                                            j7 = i33;
                                                                            r13 = r12;
                                                                            while (true) {
                                                                                i22 = i20;
                                                                                if (i22 < i19) {
                                                                                    i20 = i22 + 1;
                                                                                    j7 = (j7 << 8) | ((long) (r9.a[i22] & 255));
                                                                                    r13 = r13 == true ? 1 : 0;
                                                                                    i8 = i8;
                                                                                    i19 = i19;
                                                                                } else {
                                                                                    i17 = i8;
                                                                                    int i34 = i19;
                                                                                    r11 = r13;
                                                                                    if (r8 > 0) {
                                                                                        j6 = j7 - ((1 << (((i21 == true ? 1 : 0) * 7) + 6)) - 1);
                                                                                    } else {
                                                                                        j6 = j7;
                                                                                    }
                                                                                    i13 = i34;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            boolean z5 = r12 == true ? 1 : 0;
                                                                            i16 = (i16 == true ? 1 : 0) + 1;
                                                                            i8 = i8;
                                                                        }
                                                                    } else {
                                                                        i17 = i8;
                                                                        r11 = r12 == true ? 1 : 0;
                                                                        j6 = 0;
                                                                        i13 = i15;
                                                                    }
                                                                }
                                                                if (j6 >= -2147483648L || j6 > 2147483647L) {
                                                                    throw zzaz.a(null, "EBML lacing sample size out of range.");
                                                                }
                                                                int[] iArr5 = nv30Var.N;
                                                                int i35 = (int) j6;
                                                                if (r8 != 0) {
                                                                    i35 += iArr5[r8 - 1];
                                                                }
                                                                iArr5[r8] = i35;
                                                                int i36 = r11 + i35;
                                                                i8 = i17;
                                                                r10 = r33 == true ? 1 : 0;
                                                                runtimeException = null;
                                                                r8++;
                                                                r12 = i36;
                                                            } else {
                                                                iArr2[i14] = ((i8 - nv30Var.P) - i13) - (r12 == true ? 1 : 0 ? 1 : 0);
                                                                r34 = r33;
                                                            }
                                                        }
                                                    }
                                                    byte[] bArr3 = r9.a;
                                                    int i37 = bArr3[r34] << 8;
                                                    nv30Var.J = nv30Var.c((bArr3[1] & 255) | i37) + nv30Var.D;
                                                    if (mv30Var.e != 2) {
                                                        r17 = 1;
                                                    } else if (i == 163) {
                                                        if ((r9.a[2] & 128) == 128) {
                                                            r18 = 1;
                                                        } else {
                                                            r18 = r34;
                                                        }
                                                        i = 163;
                                                        r17 = r18;
                                                    } else {
                                                        r17 = r34;
                                                    }
                                                    nv30Var.Q = r17;
                                                    nv30Var.I = (byte) 2;
                                                    nv30Var.L = r34 == true ? 1 : 0;
                                                }
                                            }
                                            r34 = r20;
                                            byte[] bArr4 = r9.a;
                                            int i38 = bArr4[r34] << 8;
                                            nv30Var.J = nv30Var.c((bArr4[1] & 255) | i38) + nv30Var.D;
                                            if (mv30Var.e != 2) {
                                                r17 = 1;
                                            } else if (i == 163) {
                                                if ((r9.a[2] & 128) == 128) {
                                                    r18 = 1;
                                                } else {
                                                    r18 = r34;
                                                }
                                                i = 163;
                                                r17 = r18;
                                            } else {
                                                r17 = r34;
                                            }
                                            nv30Var.Q = r17;
                                            nv30Var.I = (byte) 2;
                                            nv30Var.L = r34 == true ? 1 : 0;
                                        }
                                        if (i == 163) {
                                            while (true) {
                                                i10 = nv30Var.L;
                                                if (i10 < nv30Var.M) {
                                                    nv30Var.f(mv30Var, nv30Var.J + ((long) ((nv30Var.L * mv30Var.f) / 1000)), nv30Var.Q, nv30Var.b(ds30Var, mv30Var, nv30Var.N[i10], false), 0);
                                                    nv30Var.L++;
                                                } else {
                                                    r7 = 0;
                                                    nv30Var.I = (byte) 0;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i9 = nv30Var.L;
                                                if (i9 < nv30Var.M) {
                                                    int[] iArr6 = nv30Var.N;
                                                    iArr6[i9] = nv30Var.b(ds30Var, mv30Var, iArr6[i9], true);
                                                    nv30Var.L++;
                                                } else {
                                                    r7 = 0;
                                                }
                                            }
                                        }
                                    }
                                } else if (i != 165) {
                                    if (i == 16877) {
                                        nv30Var.e(i);
                                        mv30 mv30Var4 = nv30Var.w;
                                        int i39 = mv30Var4.h;
                                        if (i39 == 1685485123 || i39 == 1685480259) {
                                            byte[] bArr5 = new byte[i8];
                                            mv30Var4.P = bArr5;
                                            ((tr30) ds30Var).A(bArr5, r20, i8, r20);
                                            r7 = r20;
                                        } else {
                                            ((tr30) ds30Var).e(i8);
                                            r7 = r20;
                                        }
                                    } else if (i == 16981) {
                                        nv30Var.e(i);
                                        byte[] bArr6 = new byte[i8];
                                        nv30Var.w.j = bArr6;
                                        ((tr30) ds30Var).A(bArr6, r20, i8, r20);
                                        r7 = r20;
                                    } else if (i == 18402) {
                                        byte[] bArr7 = new byte[i8];
                                        ((tr30) ds30Var).A(bArr7, r20, i8, r20);
                                        nv30Var.e(i);
                                        nv30Var.w.k = new ws30(1, r20, r20, bArr7);
                                        r7 = r20;
                                    } else if (i == 21419) {
                                        Arrays.fill(r110.a, (byte) r20);
                                        ((tr30) ds30Var).A(r110.a, 4 - i8, i8, r20);
                                        r110.j(r20);
                                        nv30Var.y = (int) r110.B();
                                        r7 = r20;
                                    } else if (i == 25506) {
                                        nv30Var.e(i);
                                        byte[] bArr8 = new byte[i8];
                                        nv30Var.w.l = bArr8;
                                        ((tr30) ds30Var).A(bArr8, r20, i8, r20);
                                        r7 = r20;
                                    } else {
                                        if (i != 30322) {
                                            throw zzaz.a(null, "Unexpected id: " + i);
                                        }
                                        nv30Var.e(i);
                                        byte[] bArr9 = new byte[i8];
                                        nv30Var.w.x = bArr9;
                                        ((tr30) ds30Var).A(bArr9, r20, i8, r20);
                                        r7 = r20;
                                    }
                                } else if (nv30Var.I != 2) {
                                    r7 = 0;
                                } else {
                                    mv30 mv30Var5 = (mv30) sparseArray.get(nv30Var.O);
                                    if (nv30Var.R == 4 && "V_VP9".equals(mv30Var5.c)) {
                                        rd50Var.g(i8);
                                        ((tr30) ds30Var).A(rd50Var.a, r20, i8, r20);
                                        r7 = r20;
                                    } else {
                                        ((tr30) ds30Var).e(i8);
                                        r7 = r20;
                                    }
                                }
                                lm8Var.c = r7;
                                r4 = r7;
                                break;
                            case 181:
                            case 17545:
                            case 21969:
                            case 21970:
                            case 21971:
                            case 21972:
                            case 21973:
                            case 21974:
                            case 21975:
                            case 21976:
                            case 21977:
                            case 21978:
                            case 30323:
                            case 30324:
                            case 30325:
                                j8 = lm8Var.e;
                                if (j8 == 4 && j8 != 8) {
                                    throw zzaz.a(null, "Invalid float size: " + j8);
                                }
                                i28 = (int) j8;
                                jC2 = lm8Var.c(ds30Var, i28);
                                if (i28 == 4) {
                                    dLongBitsToDouble = Float.intBitsToFloat((int) jC2);
                                } else {
                                    dLongBitsToDouble = Double.longBitsToDouble(jC2);
                                }
                                if (i != 181) {
                                    nv30Var.e(i);
                                    nv30Var.w.S = (int) dLongBitsToDouble;
                                } else if (i != 17545) {
                                    switch (i) {
                                        case 21969:
                                            nv30Var.e(i);
                                            nv30Var.w.F = (float) dLongBitsToDouble;
                                            break;
                                        case 21970:
                                            nv30Var.e(i);
                                            nv30Var.w.G = (float) dLongBitsToDouble;
                                            break;
                                        case 21971:
                                            nv30Var.e(i);
                                            nv30Var.w.H = (float) dLongBitsToDouble;
                                            break;
                                        case 21972:
                                            nv30Var.e(i);
                                            nv30Var.w.I = (float) dLongBitsToDouble;
                                            break;
                                        case 21973:
                                            nv30Var.e(i);
                                            nv30Var.w.J = (float) dLongBitsToDouble;
                                            break;
                                        case 21974:
                                            nv30Var.e(i);
                                            nv30Var.w.K = (float) dLongBitsToDouble;
                                            break;
                                        case 21975:
                                            nv30Var.e(i);
                                            nv30Var.w.L = (float) dLongBitsToDouble;
                                            break;
                                        case 21976:
                                            nv30Var.e(i);
                                            nv30Var.w.M = (float) dLongBitsToDouble;
                                            break;
                                        case 21977:
                                            nv30Var.e(i);
                                            nv30Var.w.N = (float) dLongBitsToDouble;
                                            break;
                                        case 21978:
                                            nv30Var.e(i);
                                            nv30Var.w.O = (float) dLongBitsToDouble;
                                            break;
                                        default:
                                            switch (i) {
                                                case 30323:
                                                    nv30Var.e(i);
                                                    nv30Var.w.u = (float) dLongBitsToDouble;
                                                    break;
                                                case 30324:
                                                    nv30Var.e(i);
                                                    nv30Var.w.v = (float) dLongBitsToDouble;
                                                    break;
                                                case 30325:
                                                    nv30Var.e(i);
                                                    nv30Var.w.w = (float) dLongBitsToDouble;
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    nv30Var.t = (long) dLongBitsToDouble;
                                }
                                lm8Var.c = r20;
                                r4 = r20;
                                break;
                                break;
                            default:
                                ((tr30) ds30Var).e((int) lm8Var.e);
                                lm8Var.c = r20;
                                break;
                        }
                    } else {
                        long jD = r21.d(ds30Var, true, r20, 4);
                        if (jD == -2) {
                            ((tr30) ds30Var).g = r20;
                            while (true) {
                                r19 = (tr30) ds30Var;
                                r19.B(bArr2, r20, 4, r20);
                                byte b3 = bArr2[r20];
                                ?? r24 = r20;
                                while (true) {
                                    if (r24 < 8) {
                                        int i40 = r24 + 1;
                                        if ((dd20.e[r24] & ((long) b3)) != 0) {
                                            i29 = i40;
                                        } else {
                                            r24 = i40;
                                        }
                                    } else {
                                        i29 = -1;
                                    }
                                }
                                if (i29 != -1 && i29 <= 4) {
                                    iC = (int) dd20.c(bArr2, i29, r20);
                                    Object obj = ((yg20) lm8Var.g).c;
                                    if (iC != 357149030 && iC != 524531317 && iC != 475249515) {
                                        if (iC == 374648427) {
                                            iC = 374648427;
                                        }
                                    }
                                }
                                r19.e(1);
                            }
                            r19.e(i29);
                            j9 = iC;
                        } else {
                            j9 = jD;
                        }
                        if (j9 == -1) {
                            while (true) {
                                ?? r1 = this.b;
                                if (r20 >= r1.size()) {
                                    return -1;
                                }
                                mv30 mv30Var6 = (mv30) r1.valueAt(r20);
                                mv30Var6.Z.getClass();
                                vz00 vz00Var = mv30Var6.V;
                                if (vz00Var != null) {
                                    vz00Var.d(mv30Var6.Z, mv30Var6.k);
                                }
                                r20++;
                            }
                        } else {
                            lm8Var.d = (int) j9;
                            z = true;
                            lm8Var.c = (byte) 1;
                        }
                    }
                    lm8Var.e = r21.d(ds30Var, r20, z, 8);
                    lm8Var.c = (byte) 2;
                    yg20 yg20Var3 = (yg20) lm8Var.g;
                    i = lm8Var.d;
                    nv30Var = (nv30) yg20Var3.c;
                    runtimeException = null;
                    switch (i) {
                        case 131:
                        case SyslogConstants.LOG_LOCAL1 /* 136 */:
                        case 155:
                        case 159:
                        case SyslogConstants.LOG_LOCAL6 /* 176 */:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 241:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21938:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30114:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            j = lm8Var.e;
                            if (j <= 8) {
                                throw zzaz.a(null, "Invalid integer size: " + j);
                            }
                            jC = lm8Var.c(ds30Var, (int) j);
                            if (i != 20529) {
                                if (i != 20530) {
                                    switch (i) {
                                        case 131:
                                            nv30Var.e(i);
                                            nv30Var.w.e = (int) jC;
                                            break;
                                        case SyslogConstants.LOG_LOCAL1 /* 136 */:
                                            if (jC == 1) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            nv30Var.e(i);
                                            nv30Var.w.X = z2;
                                            break;
                                        case 155:
                                            nv30Var.K = nv30Var.c(jC);
                                            break;
                                        case 159:
                                            nv30Var.e(i);
                                            nv30Var.w.Q = (int) jC;
                                            break;
                                        case SyslogConstants.LOG_LOCAL6 /* 176 */:
                                            nv30Var.e(i);
                                            nv30Var.w.n = (int) jC;
                                            break;
                                        case 179:
                                            nv30Var.d(i);
                                            nv30Var.E.e(nv30Var.c(jC));
                                            break;
                                        case 186:
                                            nv30Var.e(i);
                                            nv30Var.w.o = (int) jC;
                                            break;
                                        case 215:
                                            nv30Var.e(i);
                                            nv30Var.w.d = (int) jC;
                                            break;
                                        case 231:
                                            nv30Var.D = nv30Var.c(jC);
                                            break;
                                        case 238:
                                            nv30Var.R = (int) jC;
                                            break;
                                        case 241:
                                            if (!nv30Var.G) {
                                                nv30Var.d(i);
                                                nv30Var.F.e(jC);
                                                nv30Var.G = true;
                                            }
                                            break;
                                        case 251:
                                            nv30Var.S = true;
                                            break;
                                        case 16871:
                                            nv30Var.e(i);
                                            nv30Var.w.h = (int) jC;
                                            break;
                                        case 16980:
                                            if (jC != 3) {
                                                throw zzaz.a(null, "ContentCompAlgo " + jC + " not supported");
                                            }
                                            break;
                                        case 17029:
                                            if (jC >= 1) {
                                            }
                                            throw zzaz.a(null, "DocTypeReadVersion " + jC + " not supported");
                                        case 17143:
                                            if (jC != 1) {
                                                throw zzaz.a(null, "EBMLReadVersion " + jC + " not supported");
                                            }
                                            break;
                                        case 18401:
                                            if (jC != 5) {
                                                throw zzaz.a(null, "ContentEncAlgo " + jC + " not supported");
                                            }
                                            break;
                                        case 18408:
                                            if (jC != 1) {
                                                throw zzaz.a(null, "AESSettingsCipherMode " + jC + " not supported");
                                            }
                                            break;
                                        case 21420:
                                            nv30Var.z = jC + nv30Var.r;
                                            break;
                                        case 21432:
                                            i2 = (int) jC;
                                            nv30Var.e(i);
                                            if (i2 != 0) {
                                                z3 = false;
                                                nv30Var.w.y = 0;
                                                r3 = z3;
                                                lm8Var.c = r3;
                                                r4 = r3;
                                            } else if (i2 != 1) {
                                                nv30Var.w.y = 2;
                                            } else if (i2 != 3) {
                                                nv30Var.w.y = 1;
                                            } else if (i2 == 15) {
                                                nv30Var.w.y = 3;
                                            }
                                            break;
                                        case 21680:
                                            nv30Var.e(i);
                                            nv30Var.w.q = (int) jC;
                                            break;
                                        case 21682:
                                            nv30Var.e(i);
                                            nv30Var.w.s = (int) jC;
                                            break;
                                        case 21690:
                                            nv30Var.e(i);
                                            nv30Var.w.r = (int) jC;
                                            break;
                                        case 21930:
                                            if (jC == 1) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            nv30Var.e(i);
                                            nv30Var.w.W = z4;
                                            break;
                                        case 21938:
                                            int i310 = (int) jC;
                                            nv30Var.e(i);
                                            mv30 mv30Var7 = nv30Var.w;
                                            mv30Var7.z = true;
                                            mv30Var7.p = i310;
                                            break;
                                        case 21998:
                                            nv30Var.e(i);
                                            nv30Var.w.g = (int) jC;
                                            break;
                                        case 22186:
                                            nv30Var.e(i);
                                            nv30Var.w.T = jC;
                                            break;
                                        case 22203:
                                            nv30Var.e(i);
                                            nv30Var.w.U = jC;
                                            break;
                                        case 25188:
                                            nv30Var.e(i);
                                            nv30Var.w.R = (int) jC;
                                            break;
                                        case 30114:
                                            nv30Var.T = jC;
                                            break;
                                        case 30321:
                                            i3 = (int) jC;
                                            nv30Var.e(i);
                                            if (i3 != 0) {
                                                z3 = false;
                                                nv30Var.w.t = 0;
                                                r3 = z3;
                                                lm8Var.c = r3;
                                                r4 = r3;
                                            } else if (i3 != 1) {
                                                nv30Var.w.t = 1;
                                            } else if (i3 != 2) {
                                                nv30Var.w.t = 2;
                                            } else if (i3 == 3) {
                                                nv30Var.w.t = 3;
                                            }
                                            break;
                                        case 2352003:
                                            nv30Var.e(i);
                                            nv30Var.w.f = (int) jC;
                                            break;
                                        case 2807729:
                                            nv30Var.s = jC;
                                            break;
                                        default:
                                            switch (i) {
                                                case 21945:
                                                    i4 = (int) jC;
                                                    nv30Var.e(i);
                                                    if (i4 != 1) {
                                                        nv30Var.w.C = 2;
                                                    } else if (i4 == 2) {
                                                        nv30Var.w.C = 1;
                                                    }
                                                    break;
                                                case 21946:
                                                    nv30Var.e(i);
                                                    iB = ur60.b((int) jC);
                                                    if (iB != -1) {
                                                        nv30Var.w.B = iB;
                                                    }
                                                    break;
                                                case 21947:
                                                    nv30Var.e(i);
                                                    nv30Var.w.z = true;
                                                    iA = ur60.a((int) jC);
                                                    if (iA != -1) {
                                                        nv30Var.w.A = iA;
                                                    }
                                                    break;
                                                case 21948:
                                                    nv30Var.e(i);
                                                    nv30Var.w.D = (int) jC;
                                                    break;
                                                case 21949:
                                                    nv30Var.e(i);
                                                    nv30Var.w.E = (int) jC;
                                                    break;
                                            }
                                            break;
                                    }
                                } else if (jC != 1) {
                                    throw zzaz.a(null, "ContentEncodingScope " + jC + " not supported");
                                }
                            } else if (jC != 0) {
                                throw zzaz.a(null, "ContentEncodingOrder " + jC + " not supported");
                            }
                            r3 = 0;
                            lm8Var.c = r3;
                            r4 = r3;
                            break;
                            break;
                        case 134:
                        case 17026:
                        case 21358:
                        case 2274716:
                            r5 = r20;
                            j2 = lm8Var.e;
                            if (j2 <= 2147483647L) {
                                throw zzaz.a(null, "String element size: " + j2);
                            }
                            i5 = (int) j2;
                            if (i5 == 0) {
                                str = "";
                            } else {
                                bArr = new byte[i5];
                                ((tr30) ds30Var).A(bArr, r5 == true ? 1 : 0, i5, r5);
                                while (i5 > 0) {
                                    i6 = i5 - 1;
                                    if (bArr[i6] == 0) {
                                        i5 = i6;
                                    } else {
                                        str = new String(bArr, r5 == true ? 1 : 0, i5);
                                    }
                                }
                                str = new String(bArr, r5 == true ? 1 : 0, i5);
                            }
                            if (i != 134) {
                                nv30Var.e(i);
                                nv30Var.w.c = str;
                            } else if (i != 17026) {
                                if ("webm".equals(str)) {
                                }
                                nv30Var.v = str.equals("webm");
                                break;
                            } else if (i != 21358) {
                                nv30Var.e(i);
                                nv30Var.w.b = str;
                            } else if (i == 2274716) {
                                nv30Var.e(i);
                                nv30Var.w.Y = str;
                            }
                            r4 = 0;
                            lm8Var.c = (byte) 0;
                            break;
                            break;
                        case SyslogConstants.LOG_LOCAL4 /* 160 */:
                        case 166:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            j3 = ((tr30) ds30Var).e;
                            arrayDeque.push(new lv30(i, lm8Var.e + j3));
                            yg20 yg20Var4 = (yg20) lm8Var.g;
                            i7 = lm8Var.d;
                            j4 = lm8Var.e;
                            nv30Var2 = (nv30) yg20Var4.c;
                            i150.c(nv30Var2.d0);
                            if (i7 != 160) {
                                if (i7 != 174) {
                                    mv30 mv30Var8 = new mv30();
                                    mv30Var8.n = -1;
                                    mv30Var8.o = -1;
                                    mv30Var8.p = -1;
                                    mv30Var8.q = -1;
                                    mv30Var8.r = -1;
                                    mv30Var8.s = 0;
                                    mv30Var8.t = -1;
                                    mv30Var8.u = 0.0f;
                                    mv30Var8.v = 0.0f;
                                    mv30Var8.w = 0.0f;
                                    mv30Var8.x = null;
                                    mv30Var8.y = -1;
                                    mv30Var8.z = false;
                                    mv30Var8.A = -1;
                                    mv30Var8.B = -1;
                                    mv30Var8.C = -1;
                                    mv30Var8.D = 1000;
                                    mv30Var8.E = 200;
                                    mv30Var8.F = -1.0f;
                                    mv30Var8.G = -1.0f;
                                    mv30Var8.H = -1.0f;
                                    mv30Var8.I = -1.0f;
                                    mv30Var8.J = -1.0f;
                                    mv30Var8.K = -1.0f;
                                    mv30Var8.L = -1.0f;
                                    mv30Var8.M = -1.0f;
                                    mv30Var8.N = -1.0f;
                                    mv30Var8.O = -1.0f;
                                    mv30Var8.Q = 1;
                                    mv30Var8.R = -1;
                                    mv30Var8.S = 8000;
                                    mv30Var8.T = 0L;
                                    mv30Var8.U = 0L;
                                    mv30Var8.X = true;
                                    mv30Var8.Y = "eng";
                                    nv30Var2.w = mv30Var8;
                                    mv30Var8.a = nv30Var2.v;
                                } else if (i7 != 187) {
                                    nv30Var2.G = false;
                                    b = 0;
                                } else if (i7 != 19899) {
                                    nv30Var2.y = -1;
                                    nv30Var2.z = -1L;
                                } else if (i7 != 20533) {
                                    nv30Var2.e(i7);
                                    nv30Var2.w.i = true;
                                } else if (i7 != 21968) {
                                    nv30Var2.e(i7);
                                    nv30Var2.w.z = true;
                                } else if (i7 != 408125543) {
                                    j5 = nv30Var2.r;
                                    if (j5 == -1) {
                                    }
                                    nv30Var2.r = j3;
                                    nv30Var2.q = j4;
                                    break;
                                } else if (i7 != 475249515) {
                                    nv30Var2.E = new oij(32, (byte) 1);
                                    nv30Var2.F = new oij(32, (byte) 1);
                                } else if (i7 == 524531317) {
                                    if (nv30Var2.c) {
                                        nv30Var2.d0.w(new gs30(nv30Var2.u, 0L));
                                        nv30Var2.x = true;
                                    } else {
                                        nv30Var2.d0.w(new gs30(nv30Var2.u, 0L));
                                        nv30Var2.x = true;
                                    }
                                }
                                b = 0;
                            } else {
                                b = 0;
                                nv30Var2.S = false;
                                nv30Var2.T = 0L;
                            }
                            lm8Var.c = b;
                            r4 = b;
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            i8 = (int) lm8Var.e;
                            r6 = nv30Var.a;
                            rd50 rd50Var2 = nv30Var.o;
                            sparseArray = nv30Var.b;
                            ?? r111 = nv30Var.j;
                            r9 = nv30Var.h;
                            if (i != 161) {
                                if (nv30Var.I == 0) {
                                    nv30Var.O = (int) r6.d(ds30Var, r20, true, 8);
                                    nv30Var.P = r6.c;
                                    nv30Var.K = -9223372036854775807L;
                                    nv30Var.I = (byte) 1;
                                    r9.g(r20);
                                }
                                mv30Var = (mv30) sparseArray.get(nv30Var.O);
                                if (mv30Var == null) {
                                    ((tr30) ds30Var).e(i8 - nv30Var.P);
                                    nv30Var.I = r20;
                                    r7 = r20;
                                } else {
                                    mv30Var.Z.getClass();
                                    if (nv30Var.I == 1) {
                                        nv30Var.g(ds30Var, 3);
                                        i11 = (r9.a[2] & 6) >> 1;
                                        if (i11 == 0) {
                                            nv30Var.M = 1;
                                            iArr3 = nv30Var.N;
                                            if (iArr3 == null) {
                                                iArr3 = new int[1];
                                            } else {
                                                length2 = iArr3.length;
                                                if (length2 < 1) {
                                                    iArr3 = new int[Math.max(length2 + length2, 1)];
                                                }
                                            }
                                            nv30Var.N = iArr3;
                                            iArr3[r20] = (i8 - nv30Var.P) - 3;
                                        } else {
                                            nv30Var.g(ds30Var, 4);
                                            i12 = (r9.a[3] & 255) + 1;
                                            nv30Var.M = i12;
                                            iArr = nv30Var.N;
                                            if (iArr == null) {
                                                iArr = new int[i12];
                                            } else {
                                                length = iArr.length;
                                                if (length < i12) {
                                                    iArr = new int[Math.max(length + length, i12)];
                                                }
                                            }
                                            nv30Var.N = iArr;
                                            if (i11 == 2) {
                                                int i311 = (i8 - nv30Var.P) - 4;
                                                int i312 = nv30Var.M;
                                                Arrays.fill(iArr, (int) r20, i312, i311 / i312);
                                            } else {
                                                if (i11 == 1) {
                                                    ?? r25 = r20;
                                                    r14 = r25;
                                                    i23 = 4;
                                                    r15 = r25;
                                                    while (true) {
                                                        i24 = nv30Var.M - 1;
                                                        r16 = nv30Var.N;
                                                        if (r15 < i24) {
                                                            r16[r15] = r20;
                                                            while (true) {
                                                                i25 = i23 + 1;
                                                                nv30Var.g(ds30Var, i25);
                                                                i26 = r9.a[i23] & 255;
                                                                int[] iArr7 = nv30Var.N;
                                                                i27 = iArr7[r15] + i26;
                                                                iArr7[r15] = i27;
                                                                if (i26 != 255) {
                                                                }
                                                                i23 = i25;
                                                                break;
                                                            }
                                                            i23 = i25;
                                                            r15++;
                                                            r14 += i27;
                                                        } else {
                                                            r16[i24] = ((i8 - nv30Var.P) - i23) - r14;
                                                        }
                                                    }
                                                } else {
                                                    if (i11 != 3) {
                                                        throw zzaz.a(null, "Unexpected lacing value: 2");
                                                    }
                                                    ?? r26 = r20;
                                                    r12 = r26;
                                                    i13 = 4;
                                                    r10 = r20;
                                                    r8 = r26;
                                                    while (true) {
                                                        i14 = nv30Var.M - 1;
                                                        r33 = r10;
                                                        iArr2 = nv30Var.N;
                                                        if (r8 < i14) {
                                                            iArr2[r8] = r33 == true ? 1 : 0;
                                                            i15 = i13 + 1;
                                                            nv30Var.g(ds30Var, i15);
                                                            if (r9.a[i13] == 0) {
                                                                throw zzaz.a(runtimeException, "No valid varint length mask found");
                                                            }
                                                            i16 = r33 == true ? 1 : 0;
                                                            while (true) {
                                                                if (i16 < 8) {
                                                                    i18 = 1 << (7 - i16);
                                                                    if ((r9.a[i13] & i18) != 0) {
                                                                        i19 = i15 + i16;
                                                                        nv30Var.g(ds30Var, i19);
                                                                        i20 = i15;
                                                                        int i313 = r9.a[i13] & 255 & (~i18);
                                                                        i21 = i16;
                                                                        j7 = i313;
                                                                        r13 = r12;
                                                                        while (true) {
                                                                            i22 = i20;
                                                                            if (i22 < i19) {
                                                                                i20 = i22 + 1;
                                                                                j7 = (j7 << 8) | ((long) (r9.a[i22] & 255));
                                                                                r13 = r13 == true ? 1 : 0;
                                                                                i8 = i8;
                                                                                i19 = i19;
                                                                            } else {
                                                                                i17 = i8;
                                                                                int i314 = i19;
                                                                                r11 = r13;
                                                                                if (r8 > 0) {
                                                                                    j6 = j7 - ((1 << (((i21 == true ? 1 : 0) * 7) + 6)) - 1);
                                                                                } else {
                                                                                    j6 = j7;
                                                                                }
                                                                                i13 = i314;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        boolean z6 = r12 == true ? 1 : 0;
                                                                        i16 = (i16 == true ? 1 : 0) + 1;
                                                                        i8 = i8;
                                                                    }
                                                                } else {
                                                                    i17 = i8;
                                                                    r11 = r12 == true ? 1 : 0;
                                                                    j6 = 0;
                                                                    i13 = i15;
                                                                }
                                                            }
                                                            if (j6 >= -2147483648L) {
                                                            }
                                                            throw zzaz.a(null, "EBML lacing sample size out of range.");
                                                        }
                                                        iArr2[i14] = ((i8 - nv30Var.P) - i13) - (r12 == true ? 1 : 0 ? 1 : 0);
                                                        r34 = r33;
                                                        iArr5[r8] = i35;
                                                        int i315 = r11 + i35;
                                                        i8 = i17;
                                                        r10 = r33 == true ? 1 : 0;
                                                        runtimeException = null;
                                                        r8++;
                                                        r12 = i315;
                                                    }
                                                }
                                                byte[] bArr10 = r9.a;
                                                int i316 = bArr10[r34] << 8;
                                                nv30Var.J = nv30Var.c((bArr10[1] & 255) | i316) + nv30Var.D;
                                                if (mv30Var.e != 2) {
                                                    r17 = 1;
                                                } else if (i == 163) {
                                                    if ((r9.a[2] & 128) == 128) {
                                                        r18 = 1;
                                                    } else {
                                                        r18 = r34;
                                                    }
                                                    i = 163;
                                                    r17 = r18;
                                                } else {
                                                    r17 = r34;
                                                }
                                                nv30Var.Q = r17;
                                                nv30Var.I = (byte) 2;
                                                nv30Var.L = r34 == true ? 1 : 0;
                                            }
                                        }
                                        r34 = r20;
                                        byte[] bArr11 = r9.a;
                                        int i317 = bArr11[r34] << 8;
                                        nv30Var.J = nv30Var.c((bArr11[1] & 255) | i317) + nv30Var.D;
                                        if (mv30Var.e != 2) {
                                            r17 = 1;
                                        } else if (i == 163) {
                                            if ((r9.a[2] & 128) == 128) {
                                                r18 = 1;
                                            } else {
                                                r18 = r34;
                                            }
                                            i = 163;
                                            r17 = r18;
                                        } else {
                                            r17 = r34;
                                        }
                                        nv30Var.Q = r17;
                                        nv30Var.I = (byte) 2;
                                        nv30Var.L = r34 == true ? 1 : 0;
                                    }
                                    if (i == 163) {
                                        while (true) {
                                            i10 = nv30Var.L;
                                            if (i10 < nv30Var.M) {
                                                nv30Var.f(mv30Var, nv30Var.J + ((long) ((nv30Var.L * mv30Var.f) / 1000)), nv30Var.Q, nv30Var.b(ds30Var, mv30Var, nv30Var.N[i10], false), 0);
                                                nv30Var.L++;
                                            } else {
                                                r7 = 0;
                                                nv30Var.I = (byte) 0;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i9 = nv30Var.L;
                                            if (i9 < nv30Var.M) {
                                                int[] iArr8 = nv30Var.N;
                                                iArr8[i9] = nv30Var.b(ds30Var, mv30Var, iArr8[i9], true);
                                                nv30Var.L++;
                                            } else {
                                                r7 = 0;
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (nv30Var.I == 0) {
                                    nv30Var.O = (int) r6.d(ds30Var, r20, true, 8);
                                    nv30Var.P = r6.c;
                                    nv30Var.K = -9223372036854775807L;
                                    nv30Var.I = (byte) 1;
                                    r9.g(r20);
                                }
                                mv30Var = (mv30) sparseArray.get(nv30Var.O);
                                if (mv30Var == null) {
                                    ((tr30) ds30Var).e(i8 - nv30Var.P);
                                    nv30Var.I = r20;
                                    r7 = r20;
                                } else {
                                    mv30Var.Z.getClass();
                                    if (nv30Var.I == 1) {
                                        nv30Var.g(ds30Var, 3);
                                        i11 = (r9.a[2] & 6) >> 1;
                                        if (i11 == 0) {
                                            nv30Var.M = 1;
                                            iArr3 = nv30Var.N;
                                            if (iArr3 == null) {
                                                iArr3 = new int[1];
                                            } else {
                                                length2 = iArr3.length;
                                                if (length2 < 1) {
                                                    iArr3 = new int[Math.max(length2 + length2, 1)];
                                                }
                                            }
                                            nv30Var.N = iArr3;
                                            iArr3[r20] = (i8 - nv30Var.P) - 3;
                                        } else {
                                            nv30Var.g(ds30Var, 4);
                                            i12 = (r9.a[3] & 255) + 1;
                                            nv30Var.M = i12;
                                            iArr = nv30Var.N;
                                            if (iArr == null) {
                                                iArr = new int[i12];
                                            } else {
                                                length = iArr.length;
                                                if (length < i12) {
                                                    iArr = new int[Math.max(length + length, i12)];
                                                }
                                            }
                                            nv30Var.N = iArr;
                                            if (i11 == 2) {
                                                int i318 = (i8 - nv30Var.P) - 4;
                                                int i319 = nv30Var.M;
                                                Arrays.fill(iArr, (int) r20, i319, i318 / i319);
                                            } else {
                                                if (i11 == 1) {
                                                    ?? r27 = r20;
                                                    r14 = r27;
                                                    i23 = 4;
                                                    r15 = r27;
                                                    while (true) {
                                                        i24 = nv30Var.M - 1;
                                                        r16 = nv30Var.N;
                                                        if (r15 < i24) {
                                                            r16[r15] = r20;
                                                            while (true) {
                                                                i25 = i23 + 1;
                                                                nv30Var.g(ds30Var, i25);
                                                                i26 = r9.a[i23] & 255;
                                                                int[] iArr9 = nv30Var.N;
                                                                i27 = iArr9[r15] + i26;
                                                                iArr9[r15] = i27;
                                                                if (i26 != 255) {
                                                                }
                                                                i23 = i25;
                                                                break;
                                                            }
                                                            i23 = i25;
                                                            r15++;
                                                            r14 += i27;
                                                        } else {
                                                            r16[i24] = ((i8 - nv30Var.P) - i23) - r14;
                                                        }
                                                    }
                                                } else {
                                                    if (i11 != 3) {
                                                        throw zzaz.a(null, "Unexpected lacing value: 2");
                                                    }
                                                    ?? r28 = r20;
                                                    r12 = r28;
                                                    i13 = 4;
                                                    r10 = r20;
                                                    r8 = r28;
                                                    while (true) {
                                                        i14 = nv30Var.M - 1;
                                                        r33 = r10;
                                                        iArr2 = nv30Var.N;
                                                        if (r8 < i14) {
                                                            iArr2[r8] = r33 == true ? 1 : 0;
                                                            i15 = i13 + 1;
                                                            nv30Var.g(ds30Var, i15);
                                                            if (r9.a[i13] == 0) {
                                                                throw zzaz.a(runtimeException, "No valid varint length mask found");
                                                            }
                                                            i16 = r33 == true ? 1 : 0;
                                                            while (true) {
                                                                if (i16 < 8) {
                                                                    i18 = 1 << (7 - i16);
                                                                    if ((r9.a[i13] & i18) != 0) {
                                                                        i19 = i15 + i16;
                                                                        nv30Var.g(ds30Var, i19);
                                                                        i20 = i15;
                                                                        int i3110 = r9.a[i13] & 255 & (~i18);
                                                                        i21 = i16;
                                                                        j7 = i3110;
                                                                        r13 = r12;
                                                                        while (true) {
                                                                            i22 = i20;
                                                                            if (i22 < i19) {
                                                                                i20 = i22 + 1;
                                                                                j7 = (j7 << 8) | ((long) (r9.a[i22] & 255));
                                                                                r13 = r13 == true ? 1 : 0;
                                                                                i8 = i8;
                                                                                i19 = i19;
                                                                            } else {
                                                                                i17 = i8;
                                                                                int i3111 = i19;
                                                                                r11 = r13;
                                                                                if (r8 > 0) {
                                                                                    j6 = j7 - ((1 << (((i21 == true ? 1 : 0) * 7) + 6)) - 1);
                                                                                } else {
                                                                                    j6 = j7;
                                                                                }
                                                                                i13 = i3111;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        boolean z7 = r12 == true ? 1 : 0;
                                                                        i16 = (i16 == true ? 1 : 0) + 1;
                                                                        i8 = i8;
                                                                    }
                                                                } else {
                                                                    i17 = i8;
                                                                    r11 = r12 == true ? 1 : 0;
                                                                    j6 = 0;
                                                                    i13 = i15;
                                                                }
                                                            }
                                                            if (j6 >= -2147483648L) {
                                                            }
                                                            throw zzaz.a(null, "EBML lacing sample size out of range.");
                                                        }
                                                        iArr2[i14] = ((i8 - nv30Var.P) - i13) - (r12 == true ? 1 : 0 ? 1 : 0);
                                                        r34 = r33;
                                                        iArr5[r8] = i35;
                                                        int i3112 = r11 + i35;
                                                        i8 = i17;
                                                        r10 = r33 == true ? 1 : 0;
                                                        runtimeException = null;
                                                        r8++;
                                                        r12 = i3112;
                                                    }
                                                }
                                                byte[] bArr12 = r9.a;
                                                int i3113 = bArr12[r34] << 8;
                                                nv30Var.J = nv30Var.c((bArr12[1] & 255) | i3113) + nv30Var.D;
                                                if (mv30Var.e != 2) {
                                                    r17 = 1;
                                                } else if (i == 163) {
                                                    if ((r9.a[2] & 128) == 128) {
                                                        r18 = 1;
                                                    } else {
                                                        r18 = r34;
                                                    }
                                                    i = 163;
                                                    r17 = r18;
                                                } else {
                                                    r17 = r34;
                                                }
                                                nv30Var.Q = r17;
                                                nv30Var.I = (byte) 2;
                                                nv30Var.L = r34 == true ? 1 : 0;
                                            }
                                        }
                                        r34 = r20;
                                        byte[] bArr13 = r9.a;
                                        int i3114 = bArr13[r34] << 8;
                                        nv30Var.J = nv30Var.c((bArr13[1] & 255) | i3114) + nv30Var.D;
                                        if (mv30Var.e != 2) {
                                            r17 = 1;
                                        } else if (i == 163) {
                                            if ((r9.a[2] & 128) == 128) {
                                                r18 = 1;
                                            } else {
                                                r18 = r34;
                                            }
                                            i = 163;
                                            r17 = r18;
                                        } else {
                                            r17 = r34;
                                        }
                                        nv30Var.Q = r17;
                                        nv30Var.I = (byte) 2;
                                        nv30Var.L = r34 == true ? 1 : 0;
                                    }
                                    if (i == 163) {
                                        while (true) {
                                            i10 = nv30Var.L;
                                            if (i10 < nv30Var.M) {
                                                nv30Var.f(mv30Var, nv30Var.J + ((long) ((nv30Var.L * mv30Var.f) / 1000)), nv30Var.Q, nv30Var.b(ds30Var, mv30Var, nv30Var.N[i10], false), 0);
                                                nv30Var.L++;
                                            } else {
                                                r7 = 0;
                                                nv30Var.I = (byte) 0;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i9 = nv30Var.L;
                                            if (i9 < nv30Var.M) {
                                                int[] iArr10 = nv30Var.N;
                                                iArr10[i9] = nv30Var.b(ds30Var, mv30Var, iArr10[i9], true);
                                                nv30Var.L++;
                                            } else {
                                                r7 = 0;
                                            }
                                        }
                                    }
                                }
                            }
                            lm8Var.c = r7;
                            r4 = r7;
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            j8 = lm8Var.e;
                            if (j8 == 4) {
                            }
                            i28 = (int) j8;
                            jC2 = lm8Var.c(ds30Var, i28);
                            if (i28 == 4) {
                                dLongBitsToDouble = Float.intBitsToFloat((int) jC2);
                            } else {
                                dLongBitsToDouble = Double.longBitsToDouble(jC2);
                            }
                            if (i != 181) {
                                nv30Var.e(i);
                                nv30Var.w.S = (int) dLongBitsToDouble;
                            } else if (i != 17545) {
                                switch (i) {
                                    case 21969:
                                        nv30Var.e(i);
                                        nv30Var.w.F = (float) dLongBitsToDouble;
                                        break;
                                    case 21970:
                                        nv30Var.e(i);
                                        nv30Var.w.G = (float) dLongBitsToDouble;
                                        break;
                                    case 21971:
                                        nv30Var.e(i);
                                        nv30Var.w.H = (float) dLongBitsToDouble;
                                        break;
                                    case 21972:
                                        nv30Var.e(i);
                                        nv30Var.w.I = (float) dLongBitsToDouble;
                                        break;
                                    case 21973:
                                        nv30Var.e(i);
                                        nv30Var.w.J = (float) dLongBitsToDouble;
                                        break;
                                    case 21974:
                                        nv30Var.e(i);
                                        nv30Var.w.K = (float) dLongBitsToDouble;
                                        break;
                                    case 21975:
                                        nv30Var.e(i);
                                        nv30Var.w.L = (float) dLongBitsToDouble;
                                        break;
                                    case 21976:
                                        nv30Var.e(i);
                                        nv30Var.w.M = (float) dLongBitsToDouble;
                                        break;
                                    case 21977:
                                        nv30Var.e(i);
                                        nv30Var.w.N = (float) dLongBitsToDouble;
                                        break;
                                    case 21978:
                                        nv30Var.e(i);
                                        nv30Var.w.O = (float) dLongBitsToDouble;
                                        break;
                                    default:
                                        switch (i) {
                                            case 30323:
                                                nv30Var.e(i);
                                                nv30Var.w.u = (float) dLongBitsToDouble;
                                                break;
                                            case 30324:
                                                nv30Var.e(i);
                                                nv30Var.w.v = (float) dLongBitsToDouble;
                                                break;
                                            case 30325:
                                                nv30Var.e(i);
                                                nv30Var.w.w = (float) dLongBitsToDouble;
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                nv30Var.t = (long) dLongBitsToDouble;
                            }
                            lm8Var.c = r20;
                            r4 = r20;
                            break;
                        default:
                            ((tr30) ds30Var).e((int) lm8Var.e);
                            lm8Var.c = r20;
                            break;
                    }
                } else {
                    ((nv30) ((yg20) lm8Var.g).c).a(((lv30) arrayDeque.pop()).a);
                    r4 = r20;
                }
            }
            long j10 = ((tr30) ds30Var).e;
            if (this.A) {
                this.C = j10;
                s5dVar.b = this.B;
                this.A = r4;
                return 1;
            }
            if (this.x) {
                long j11 = this.C;
                if (j11 != -1) {
                    s5dVar.b = j11;
                    this.C = -1L;
                    return 1;
                }
            }
            r20 = 0;
        }
        return r20 == true ? 1 : 0;
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        this.D = -9223372036854775807L;
        this.I = (byte) 0;
        lm8 lm8Var = this.e0;
        lm8Var.c = (byte) 0;
        lm8Var.b.clear();
        dd20 dd20Var = (dd20) lm8Var.f;
        dd20Var.b = false;
        dd20Var.c = 0;
        dd20 dd20Var2 = this.a;
        dd20Var2.b = false;
        dd20Var2.c = 0;
        h();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            vz00 vz00Var = ((mv30) sparseArray.valueAt(i)).V;
            if (vz00Var != null) {
                vz00Var.b = false;
                vz00Var.c = 0;
            }
            i++;
        }
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) throws EOFException, InterruptedIOException {
        kz2 kz2Var = new kz2(HttpConstants.CR);
        rd50 rd50Var = (rd50) kz2Var.d;
        tr30 tr30Var = (tr30) ds30Var;
        long j = tr30Var.d;
        long j2 = FileSize.KB_COEFFICIENT;
        if (j != -1 && j <= FileSize.KB_COEFFICIENT) {
            j2 = j;
        }
        tr30Var.B(rd50Var.a, 0, 4, false);
        kz2Var.c = 4;
        for (long jB = rd50Var.B(); jB != 440786851; jB = ((jB << 8) & (-256)) | ((long) (rd50Var.a[0] & 255))) {
            int i = (int) j2;
            int i2 = kz2Var.c + 1;
            kz2Var.c = i2;
            if (i2 == i) {
                return false;
            }
            tr30Var.B(rd50Var.a, 0, 1, false);
        }
        long jN = kz2Var.n(tr30Var);
        long j3 = kz2Var.c;
        if (jN != Long.MIN_VALUE) {
            long j4 = j3 + jN;
            if (j == -1 || j4 < j) {
                while (true) {
                    long j5 = kz2Var.c;
                    if (j5 < j4) {
                        if (kz2Var.n(tr30Var) == Long.MIN_VALUE) {
                            break;
                        }
                        long jN2 = kz2Var.n(tr30Var);
                        if (jN2 < 0) {
                            break;
                        }
                        if (jN2 != 0) {
                            int i3 = (int) jN2;
                            tr30Var.a(i3, false);
                            kz2Var.c += i3;
                        }
                    } else if (j5 == j4) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        if (this.d) {
            es30Var = new tnt(es30Var, this.e);
        }
        this.d0 = es30Var;
    }

    public nv30() {
        this(new lm8((byte) 1), 2, jx30.o1);
    }
}
