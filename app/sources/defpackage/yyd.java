package defpackage;

import android.media.MediaCodec;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yyd {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public final Object f;

    public yyd(m670 m670Var) {
        this.f = m670Var;
        this.b = new rd50(32);
        kl8 kl8Var = new kl8(0L);
        this.c = kl8Var;
        this.d = kl8Var;
        this.e = kl8Var;
    }

    public static ViewPager2 a(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        qfu.h(parent, "Expected ViewPager2 instance. Got: ");
        return null;
    }

    public static kl8 e(kl8 kl8Var, long j, ByteBuffer byteBuffer, int i) {
        while (j >= kl8Var.c) {
            kl8Var = (kl8) kl8Var.e;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (kl8Var.c - j));
            d670 d670Var = (d670) kl8Var.d;
            byte[] bArr = d670Var.a;
            long j2 = j - kl8Var.b;
            d670Var.getClass();
            byteBuffer.put(bArr, (int) j2, iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == kl8Var.c) {
                kl8Var = (kl8) kl8Var.e;
            }
        }
        return kl8Var;
    }

    public static kl8 f(kl8 kl8Var, long j, byte[] bArr, int i) {
        while (j >= kl8Var.c) {
            kl8Var = (kl8) kl8Var.e;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (kl8Var.c - j));
            d670 d670Var = (d670) kl8Var.d;
            byte[] bArr2 = d670Var.a;
            long j2 = j - kl8Var.b;
            d670Var.getClass();
            System.arraycopy(bArr2, (int) j2, bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == kl8Var.c) {
                kl8Var = (kl8) kl8Var.e;
            }
        }
        return kl8Var;
    }

    public static kl8 g(kl8 kl8Var, vj60 vj60Var, v42 v42Var, rd50 rd50Var) {
        if (vj60Var.b(Pow2.MAX_POW2)) {
            long j = v42Var.d;
            int iX = 1;
            rd50Var.g(1);
            kl8 kl8VarF = f(kl8Var, j, rd50Var.a, 1);
            long j2 = j + 1;
            byte b = rd50Var.a[0];
            int i = b & 128;
            int i2 = b & 127;
            nz6 nz6Var = vj60Var.c;
            byte[] bArr = nz6Var.a;
            if (bArr == null) {
                nz6Var.a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            boolean z = i != 0;
            kl8Var = f(kl8VarF, j2, nz6Var.a, i2);
            long j3 = j2 + ((long) i2);
            if (z) {
                rd50Var.g(2);
                kl8Var = f(kl8Var, j3, rd50Var.a, 2);
                j3 += 2;
                iX = rd50Var.x();
            }
            int[] iArr = nz6Var.d;
            if (iArr == null || iArr.length < iX) {
                iArr = new int[iX];
            }
            int[] iArr2 = nz6Var.e;
            if (iArr2 == null || iArr2.length < iX) {
                iArr2 = new int[iX];
            }
            if (z) {
                int i3 = iX * 6;
                rd50Var.g(i3);
                kl8Var = f(kl8Var, j3, rd50Var.a, i3);
                j3 += (long) i3;
                rd50Var.j(0);
                for (int i4 = 0; i4 < iX; i4++) {
                    iArr[i4] = rd50Var.x();
                    iArr2[i4] = rd50Var.w();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = v42Var.c - ((int) (j3 - v42Var.d));
            }
            ws30 ws30Var = (ws30) v42Var.e;
            int i5 = vi50.a;
            byte[] bArr2 = ws30Var.b;
            byte[] bArr3 = nz6Var.a;
            int i6 = ws30Var.a;
            int i7 = ws30Var.c;
            int i8 = ws30Var.d;
            nz6Var.f = iX;
            nz6Var.d = iArr;
            nz6Var.e = iArr2;
            nz6Var.b = bArr2;
            nz6Var.a = bArr3;
            nz6Var.c = i6;
            nz6Var.g = i7;
            nz6Var.h = i8;
            MediaCodec.CryptoInfo cryptoInfo = nz6Var.i;
            cryptoInfo.numSubSamples = iX;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i6;
            if (vi50.a >= 24) {
                ne20 ne20Var = (ne20) nz6Var.j;
                ne20Var.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) ne20Var.d;
                pattern.set(i7, i8);
                ((MediaCodec.CryptoInfo) ne20Var.c).setPattern(pattern);
            }
            long j4 = v42Var.d;
            int i9 = (int) (j3 - j4);
            v42Var.d = j4 + ((long) i9);
            v42Var.c -= i9;
        }
        if (!vj60Var.b(268435456)) {
            vj60Var.d(v42Var.c);
            return e(kl8Var, v42Var.d, vj60Var.d, v42Var.c);
        }
        rd50Var.g(4);
        kl8 kl8VarF2 = f(kl8Var, v42Var.d, rd50Var.a, 4);
        int iW = rd50Var.w();
        v42Var.d += 4;
        v42Var.c -= 4;
        vj60Var.d(iW);
        kl8 kl8VarE = e(kl8VarF2, v42Var.d, vj60Var.d, iW);
        v42Var.d += (long) iW;
        int i10 = v42Var.c - iW;
        v42Var.c = i10;
        ByteBuffer byteBuffer = vj60Var.g;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            vj60Var.g = ByteBuffer.allocate(i10);
        } else {
            vj60Var.g.clear();
        }
        return e(kl8VarE, v42Var.d, vj60Var.g, v42Var.c);
    }

    public void b(boolean z) {
        int currentItem;
        Fragment fragment;
        zyd zydVar = (zyd) this.f;
        pxm pxmVar = zydVar.h;
        qjj qjjVar = zydVar.d;
        y yVar = zydVar.c;
        if (yVar.T() || ((ViewPager2) this.e).getScrollState() != 0 || qjjVar.e() || zydVar.getItemCount() == 0 || (currentItem = ((ViewPager2) this.e).getCurrentItem()) >= zydVar.getItemCount()) {
            return;
        }
        long j = currentItem;
        if ((j != this.a || z) && (fragment = (Fragment) qjjVar.c(j)) != null && fragment.isAdded()) {
            this.a = j;
            a aVarD = rr4.d(yVar, yVar);
            ArrayList<List> arrayList = new ArrayList();
            Fragment fragment2 = null;
            for (int i = 0; i < qjjVar.i(); i++) {
                long jF = qjjVar.f(i);
                Fragment fragment3 = (Fragment) qjjVar.j(i);
                if (fragment3.isAdded()) {
                    if (jF != this.a) {
                        aVarD.p(fragment3, k7i.STARTED);
                        pxmVar.getClass();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = ((CopyOnWriteArrayList) pxmVar.b).iterator();
                        if (it.hasNext()) {
                            throw u.e(it);
                        }
                        arrayList.add(arrayList2);
                    } else {
                        fragment2 = fragment3;
                    }
                    fragment3.setMenuVisibility(jF == this.a);
                }
            }
            if (fragment2 != null) {
                aVarD.p(fragment2, k7i.RESUMED);
                pxmVar.getClass();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = ((CopyOnWriteArrayList) pxmVar.b).iterator();
                if (it2.hasNext()) {
                    throw u.e(it2);
                }
                arrayList.add(arrayList3);
            }
            if (aVarD.a.isEmpty()) {
                return;
            }
            aVarD.i();
            Collections.reverse(arrayList);
            for (List list : arrayList) {
                pxmVar.getClass();
                pxm.n(list);
            }
        }
    }

    public void c(long j) {
        kl8 kl8Var;
        if (j != -1) {
            while (true) {
                kl8Var = (kl8) this.c;
                if (j < kl8Var.c) {
                    break;
                }
                m670 m670Var = (m670) this.f;
                d670 d670Var = (d670) kl8Var.d;
                synchronized (m670Var) {
                    d670[] d670VarArr = m670Var.d;
                    int i = m670Var.c;
                    m670Var.c = i + 1;
                    d670VarArr[i] = d670Var;
                    m670Var.b--;
                    m670Var.notifyAll();
                }
                kl8 kl8Var2 = (kl8) this.c;
                kl8Var2.d = null;
                kl8 kl8Var3 = (kl8) kl8Var2.e;
                kl8Var2.e = null;
                this.c = kl8Var3;
            }
            if (((kl8) this.d).b < kl8Var.b) {
                this.d = kl8Var;
            }
        }
    }

    public int d(int i) {
        d670 d670Var;
        kl8 kl8Var = (kl8) this.e;
        if (((d670) kl8Var.d) == null) {
            m670 m670Var = (m670) this.f;
            synchronized (m670Var) {
                try {
                    int i2 = m670Var.b + 1;
                    m670Var.b = i2;
                    int i3 = m670Var.c;
                    if (i3 > 0) {
                        d670[] d670VarArr = m670Var.d;
                        int i4 = i3 - 1;
                        m670Var.c = i4;
                        d670Var = d670VarArr[i4];
                        if (d670Var == null) {
                            throw null;
                        }
                        d670VarArr[i4] = null;
                    } else {
                        d670Var = new d670(new byte[AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM]);
                        d670[] d670VarArr2 = m670Var.d;
                        int length = d670VarArr2.length;
                        if (i2 > length) {
                            m670Var.d = (d670[]) Arrays.copyOf(d670VarArr2, length + length);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            kl8 kl8Var2 = new kl8(((kl8) this.e).c);
            kl8Var.d = d670Var;
            kl8Var.e = kl8Var2;
        }
        return Math.min(i, (int) (((kl8) this.e).c - this.a));
    }

    public yyd(zyd zydVar) {
        this.f = zydVar;
        this.a = -1L;
    }
}
