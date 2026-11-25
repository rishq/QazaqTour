package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.SystemClock;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ngu {
    public long a;
    public int b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;

    public ngu(mq50 mq50Var) {
        this.c = mq50Var;
        synchronized (mq50Var) {
            ((qo8) mq50Var.e).c.getClass();
        }
        this.b = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        this.d = new lop(32);
        kl8 kl8Var = new kl8(0L, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        this.e = kl8Var;
        this.f = kl8Var;
        this.g = kl8Var;
    }

    public static kl8 c(kl8 kl8Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= kl8Var.c) {
            kl8Var = (kl8) kl8Var.e;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (kl8Var.c - j));
            g30 g30Var = (g30) kl8Var.d;
            byteBuffer.put(g30Var.a, ((int) (j - kl8Var.b)) + g30Var.b, iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == kl8Var.c) {
                kl8Var = (kl8) kl8Var.e;
            }
        }
        return kl8Var;
    }

    public static kl8 d(kl8 kl8Var, long j, byte[] bArr, int i) {
        while (j >= kl8Var.c) {
            kl8Var = (kl8) kl8Var.e;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (kl8Var.c - j));
            g30 g30Var = (g30) kl8Var.d;
            System.arraycopy(g30Var.a, ((int) (j - kl8Var.b)) + g30Var.b, bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == kl8Var.c) {
                kl8Var = (kl8) kl8Var.e;
            }
        }
        return kl8Var;
    }

    public static kl8 e(kl8 kl8Var, ai8 ai8Var, v42 v42Var, lop lopVar) {
        if (ai8Var.e(Pow2.MAX_POW2)) {
            long j = v42Var.d;
            int iG = 1;
            lopVar.J(1);
            kl8 kl8VarD = d(kl8Var, j, lopVar.a, 1);
            long j2 = j + 1;
            byte b = lopVar.a[0];
            boolean z = (b & 128) != 0;
            int i = b & 127;
            nz6 nz6Var = ai8Var.e;
            byte[] bArr = nz6Var.a;
            if (bArr == null) {
                nz6Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            kl8Var = d(kl8VarD, j2, nz6Var.a, i);
            long j3 = j2 + ((long) i);
            if (z) {
                lopVar.J(2);
                kl8Var = d(kl8Var, j3, lopVar.a, 2);
                j3 += 2;
                iG = lopVar.G();
            }
            int[] iArr = nz6Var.d;
            if (iArr == null || iArr.length < iG) {
                iArr = new int[iG];
            }
            int[] iArr2 = nz6Var.e;
            if (iArr2 == null || iArr2.length < iG) {
                iArr2 = new int[iG];
            }
            if (z) {
                int i2 = iG * 6;
                lopVar.J(i2);
                kl8Var = d(kl8Var, j3, lopVar.a, i2);
                j3 += (long) i2;
                lopVar.M(0);
                for (int i3 = 0; i3 < iG; i3++) {
                    iArr[i3] = lopVar.G();
                    iArr2[i3] = lopVar.D();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = v42Var.c - ((int) (j3 - v42Var.d));
            }
            ibz ibzVar = (ibz) v42Var.e;
            String str = va20.a;
            byte[] bArr2 = ibzVar.b;
            byte[] bArr3 = nz6Var.a;
            int i4 = ibzVar.a;
            int i5 = ibzVar.c;
            int i6 = ibzVar.d;
            nz6Var.f = iG;
            nz6Var.d = iArr;
            nz6Var.e = iArr2;
            nz6Var.b = bArr2;
            nz6Var.a = bArr3;
            nz6Var.c = i4;
            nz6Var.g = i5;
            nz6Var.h = i6;
            MediaCodec.CryptoInfo cryptoInfo = nz6Var.i;
            cryptoInfo.numSubSamples = iG;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i4;
            zk60 zk60Var = (zk60) nz6Var.j;
            MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) zk60Var.d;
            pattern.set(i5, i6);
            ((MediaCodec.CryptoInfo) zk60Var.c).setPattern(pattern);
            long j4 = v42Var.d;
            int i7 = (int) (j3 - j4);
            v42Var.d = j4 + ((long) i7);
            v42Var.c -= i7;
        }
        if (!ai8Var.e(268435456)) {
            ai8Var.i(v42Var.c);
            return c(kl8Var, v42Var.d, ai8Var.f, v42Var.c);
        }
        lopVar.J(4);
        kl8 kl8VarD2 = d(kl8Var, v42Var.d, lopVar.a, 4);
        int iD = lopVar.D();
        v42Var.d += 4;
        v42Var.c -= 4;
        ai8Var.i(iD);
        kl8 kl8VarC = c(kl8VarD2, v42Var.d, ai8Var.f, iD);
        v42Var.d += (long) iD;
        int i8 = v42Var.c - iD;
        v42Var.c = i8;
        ByteBuffer byteBuffer = ai8Var.i;
        if (byteBuffer == null || byteBuffer.capacity() < i8) {
            ai8Var.i = ByteBuffer.allocate(i8);
        } else {
            ai8Var.i.clear();
        }
        return c(kl8VarC, v42Var.d, ai8Var.i, v42Var.c);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0048 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(long r7) {
        /*
            r6 = this;
            r0 = -1
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            goto L5d
        L7:
            java.lang.Object r0 = r6.e
            kl8 r0 = (defpackage.kl8) r0
            long r1 = r0.c
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 < 0) goto L4f
            java.lang.Object r1 = r6.c
            mq50 r1 = (defpackage.mq50) r1
            java.lang.Object r0 = r0.d
            g30 r0 = (defpackage.g30) r0
            monitor-enter(r1)
            java.lang.Object r2 = r1.e     // Catch: java.lang.Throwable -> L48
            qo8 r2 = (defpackage.qo8) r2     // Catch: java.lang.Throwable -> L48
            m13 r2 = r2.c     // Catch: java.lang.Throwable -> L48
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L48
            java.lang.Object r3 = r2.d     // Catch: java.lang.Throwable -> L4a
            g30[] r3 = (defpackage.g30[]) r3     // Catch: java.lang.Throwable -> L4a
            int r4 = r2.c     // Catch: java.lang.Throwable -> L4a
            int r5 = r4 + 1
            r2.c = r5     // Catch: java.lang.Throwable -> L4a
            r3[r4] = r0     // Catch: java.lang.Throwable -> L4a
            int r3 = r2.b     // Catch: java.lang.Throwable -> L4a
            int r3 = r3 + (-1)
            r2.b = r3     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L48
            r1.A(r0)     // Catch: java.lang.Throwable -> L48
            monitor-exit(r1)
            java.lang.Object r0 = r6.e
            kl8 r0 = (defpackage.kl8) r0
            r1 = 0
            r0.d = r1
            java.lang.Object r2 = r0.e
            kl8 r2 = (defpackage.kl8) r2
            r0.e = r1
            r6.e = r2
            goto L7
        L48:
            r6 = move-exception
            goto L4d
        L4a:
            r6 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4a
            throw r6     // Catch: java.lang.Throwable -> L48
        L4d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L48
            throw r6
        L4f:
            java.lang.Object r7 = r6.f
            kl8 r7 = (defpackage.kl8) r7
            long r7 = r7.b
            long r1 = r0.b
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 >= 0) goto L5d
            r6.f = r0
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ngu.a(long):void");
    }

    public int b(int i) {
        g30 g30VarA;
        kl8 kl8Var = (kl8) this.g;
        if (((g30) kl8Var.d) == null) {
            mq50 mq50Var = (mq50) this.c;
            synchronized (mq50Var) {
                g30VarA = ((qo8) mq50Var.e).c.a();
                ((HashMap) mq50Var.c).put(g30VarA, (tiq) mq50Var.d);
                po8 po8Var = (po8) ((qo8) mq50Var.e).o.get((tiq) mq50Var.d);
                if (po8Var != null) {
                    synchronized (po8Var) {
                        po8Var.d++;
                    }
                }
            }
            kl8 kl8Var2 = new kl8(((kl8) this.g).c, this.b);
            kl8Var.d = g30VarA;
            kl8Var.e = kl8Var2;
        }
        return Math.min(i, (int) (((kl8) this.g).c - this.a));
    }

    public x560 f(final Object obj, final Bundle bundle, final boolean z) {
        ds50 ds50VarA = cs50.a(8, (Context) this.c);
        ds50VarA.e();
        Set<om50> set = (Set) this.d;
        final ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        qa40 qa40Var = xa40.qb;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (!((String) wa40Var.a(qa40Var)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) wa40Var2.a(qa40Var)).split(","));
        }
        List list = arrayList2;
        g470.A.getClass();
        this.a = SystemClock.elapsedRealtime();
        final Bundle bundle2 = new Bundle();
        if (((Boolean) wa40Var2.a(xa40.b2)).booleanValue() && bundle != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (obj instanceof k050) {
                bundle.putLong(fa50.CLIENT_SIGNALS_START.zza(), jCurrentTimeMillis);
            } else {
                bundle.putLong(fa50.GMS_SIGNALS_START.zza(), jCurrentTimeMillis);
            }
        }
        for (om50 om50Var : set) {
            if (!list.contains(String.valueOf(om50Var.b()))) {
                g470.A.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                lpi lpiVarG = om50Var.g();
                lpiVarG.k(new tl30(this, om50Var, jElapsedRealtime, bundle2, (byte) 2), qp40.g);
                arrayList.add(lpiVarG);
            }
        }
        o160 o160VarT = o160.t(arrayList);
        Callable callable = new Callable() { // from class: pm50
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object obj2;
                Bundle bundle3;
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    obj2 = obj;
                    if (!zHasNext) {
                        break;
                    }
                    nm50 nm50Var = (nm50) ((lpi) it.next()).get();
                    if (nm50Var != null) {
                        nm50Var.c(obj2);
                        if (z) {
                            nm50Var.a(obj2);
                        }
                    }
                }
                if (((Boolean) qb40.d.c.a(xa40.b2)).booleanValue() && (bundle3 = bundle) != null) {
                    g470.A.getClass();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    boolean z2 = obj2 instanceof k050;
                    Bundle bundle4 = bundle2;
                    if (z2) {
                        bundle3.putLong(fa50.CLIENT_SIGNALS_END.zza(), jCurrentTimeMillis2);
                        bundle3.putBundle("client_sig_latency_key", bundle4);
                        return obj2;
                    }
                    bundle3.putLong(fa50.GMS_SIGNALS_END.zza(), jCurrentTimeMillis2);
                    bundle3.putBundle("gms_sig_latency_key", bundle4);
                }
                return obj2;
            }
        };
        pp40 pp40Var = (pp40) this.e;
        x560 x560Var = new x560(o160VarT, true, false);
        x560Var.q = new w560(x560Var, callable, pp40Var);
        x560Var.w();
        if (is50.a()) {
            gs50.d(x560Var, (hs50) this.f, ds50VarA, false);
        }
        return x560Var;
    }

    public ngu(Context context, pp40 pp40Var, Set set, hs50 hs50Var, pa50 pa50Var) {
        this.a = 0L;
        this.b = 0;
        this.c = context;
        this.e = pp40Var;
        this.d = set;
        this.f = hs50Var;
        this.g = pa50Var;
    }
}
