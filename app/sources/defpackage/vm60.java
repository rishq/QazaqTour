package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vm60 implements mr60 {
    public final m670 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final HashMap g;
    public long h;

    public vm60() {
        m670 m670Var = new m670();
        k("bufferForPlaybackMs", 1000, 0, "0");
        k("bufferForPlaybackAfterRebufferMs", 2000, 0, "0");
        k("minBufferMs", 50000, 1000, "bufferForPlaybackMs");
        k("minBufferMs", 50000, 2000, "bufferForPlaybackAfterRebufferMs");
        k("maxBufferMs", 50000, 50000, "minBufferMs");
        k("backBufferDurationMs", 0, 0, "0");
        this.a = m670Var;
        long jT = vi50.t(50000L);
        this.b = jT;
        this.c = jT;
        this.d = vi50.t(1000L);
        this.e = vi50.t(2000L);
        this.f = vi50.t(0L);
        this.g = new HashMap();
        this.h = -1L;
    }

    public static void k(String str, int i, int i2, String str2) {
        i150.e(d6e.B(str, " cannot be less than ", str2), i >= i2);
    }

    @Override // defpackage.mr60
    public final m670 a() {
        return this.a;
    }

    @Override // defpackage.mr60
    public final boolean b(kr60 kr60Var) {
        int i;
        boolean z = kr60Var.d;
        long jRound = kr60Var.b;
        float f = kr60Var.c;
        int i2 = vi50.a;
        if (f != 1.0f) {
            jRound = Math.round(jRound / ((double) f));
        }
        long jMin = z ? this.e : this.d;
        long j = kr60Var.e;
        if (j != -9223372036854775807L) {
            jMin = Math.min(j / 2, jMin);
        }
        if (jMin <= 0 || jRound >= jMin) {
            return true;
        }
        m670 m670Var = this.a;
        synchronized (m670Var) {
            i = m670Var.b * AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        return i >= j();
    }

    @Override // defpackage.mr60
    public final void c(ix60 ix60Var) {
        long id = Thread.currentThread().getId();
        long j = this.h;
        boolean z = true;
        if (j != -1 && j != id) {
            z = false;
        }
        if (!z) {
            k530.f("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
            return;
        }
        this.h = id;
        HashMap map = this.g;
        if (!map.containsKey(ix60Var)) {
            map.put(ix60Var, new sm60());
        }
        sm60 sm60Var = (sm60) map.get(ix60Var);
        sm60Var.getClass();
        sm60Var.b = 13107200;
        sm60Var.a = false;
    }

    @Override // defpackage.mr60
    public final boolean d(kr60 kr60Var) {
        int i;
        long j = this.c;
        sm60 sm60Var = (sm60) this.g.get(kr60Var.a);
        sm60Var.getClass();
        m670 m670Var = this.a;
        synchronized (m670Var) {
            i = m670Var.b * AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int iJ = j();
        long jMin = this.b;
        float f = kr60Var.c;
        if (f > 1.0f) {
            jMin = Math.min(vi50.s(jMin, f), j);
        }
        long j2 = kr60Var.b;
        if (j2 < Math.max(jMin, 500000L)) {
            boolean z = i < iJ;
            sm60Var.a = z;
            if (!z && j2 < 500000) {
                uwm.T("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= j || i >= iJ) {
            sm60Var.a = false;
        }
        return sm60Var.a;
    }

    @Override // defpackage.mr60
    public final boolean e() {
        Iterator it = this.g.values().iterator();
        while (it.hasNext()) {
            if (((sm60) it.next()).a) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.mr60
    public final void f(kr60 kr60Var, b670[] b670VarArr) {
        sm60 sm60Var = (sm60) this.g.get(kr60Var.a);
        sm60Var.getClass();
        int length = b670VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 13107200;
            if (i >= length) {
                break;
            }
            b670 b670Var = b670VarArr[i];
            if (b670Var != null) {
                int i4 = b670Var.f().c;
                if (i4 != -1) {
                    if (i4 == 0) {
                        i3 = 144310272;
                    } else if (i4 != 1) {
                        i3 = i4 != 2 ? 131072 : 131072000;
                    }
                }
                i2 += i3;
            }
            i++;
        }
        sm60Var.b = Math.max(13107200, i2);
        boolean zIsEmpty = this.g.isEmpty();
        m670 m670Var = this.a;
        if (!zIsEmpty) {
            m670Var.a(j());
        } else {
            synchronized (m670Var) {
                m670Var.a(0);
            }
        }
    }

    @Override // defpackage.mr60
    public final long g() {
        return this.f;
    }

    @Override // defpackage.mr60
    public final void h(ix60 ix60Var) {
        if (this.g.remove(ix60Var) != null) {
            boolean zIsEmpty = this.g.isEmpty();
            m670 m670Var = this.a;
            if (zIsEmpty) {
                synchronized (m670Var) {
                    m670Var.a(0);
                }
            } else {
                m670Var.a(j());
            }
        }
        if (this.g.isEmpty()) {
            this.h = -1L;
        }
    }

    @Override // defpackage.mr60
    public final void i(ix60 ix60Var) {
        if (this.g.remove(ix60Var) != null) {
            boolean zIsEmpty = this.g.isEmpty();
            m670 m670Var = this.a;
            if (!zIsEmpty) {
                m670Var.a(j());
            } else {
                synchronized (m670Var) {
                    m670Var.a(0);
                }
            }
        }
    }

    public final int j() {
        Iterator it = this.g.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((sm60) it.next()).b;
        }
        return i;
    }
}
