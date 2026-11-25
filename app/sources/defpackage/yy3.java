package defpackage;

import android.os.SystemClock;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class yy3 implements xz30 {
    public long b;
    public long c;
    public Object d;

    public yy3(long j, byte b) {
        switch (b) {
            case 5:
                this.c = Long.MIN_VALUE;
                this.d = new Object();
                this.b = j;
                break;
            default:
                this.d = new LinkedHashMap(100, 0.75f, true);
                this.b = j;
                break;
        }
    }

    public long a() {
        long j = this.c;
        long j2 = this.b;
        if (j <= 0) {
            return j2;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        return j2 + (jCurrentTimeMillis >= 0 ? jCurrentTimeMillis : 0L);
    }

    @Override // defpackage.xz30
    public long b() {
        return this.c;
    }

    public synchronized Object c(Object obj) {
        nnj nnjVar;
        nnjVar = (nnj) ((LinkedHashMap) this.d).get(obj);
        return nnjVar != null ? nnjVar.a : null;
    }

    @Override // defpackage.xz30
    public void d(MessageDigest[] messageDigestArr, long j, int i) throws IOException {
        MappedByteBuffer map = ((FileChannel) this.d).map(FileChannel.MapMode.READ_ONLY, this.b + j, i);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    public int e() {
        if (!((az3) this.d).c()) {
            return 700;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.c;
        if (j == -1) {
            this.c = jUptimeMillis;
            j = jUptimeMillis;
        }
        long j2 = jUptimeMillis - j;
        if (j2 <= 120000) {
            return 1000;
        }
        return j2 <= 300000 ? 2000 : 4000;
    }

    public int f() {
        boolean zC = ((az3) this.d).c();
        long j = this.b;
        if (zC) {
            if (j > 0) {
                return Math.min((int) j, 1800000);
            }
            return 1800000;
        }
        if (j > 0) {
            return Math.min((int) j, 10000);
        }
        return 10000;
    }

    public int g(Object obj) {
        return 1;
    }

    public synchronized Object i(Object obj, Object obj2) {
        int iG = g(obj2);
        long j = iG;
        if (j >= this.b) {
            h(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.c += j;
        }
        nnj nnjVar = (nnj) ((LinkedHashMap) this.d).put(obj, obj2 == null ? null : new nnj(iG, obj2));
        if (nnjVar != null) {
            this.c -= (long) nnjVar.b;
            if (!nnjVar.a.equals(obj2)) {
                h(obj, nnjVar.a);
            }
        }
        j(this.b);
        return nnjVar != null ? nnjVar.a : null;
    }

    public synchronized void j(long j) {
        while (this.c > j) {
            Iterator it = ((LinkedHashMap) this.d).entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            nnj nnjVar = (nnj) entry.getValue();
            this.c -= (long) nnjVar.b;
            Object key = entry.getKey();
            it.remove();
            h(key, nnjVar.a);
        }
    }

    public void k(Exception exc) {
        boolean z;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.d) == null) {
            this.d = exc;
        }
        if (this.b == -9223372036854775807L) {
            synchronized (o070.Z) {
                z = o070.b0 > 0;
            }
            if (!z) {
                this.b = 200 + jElapsedRealtime;
            }
        }
        long j = this.b;
        if (j == -9223372036854775807L || jElapsedRealtime < j) {
            this.c = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.d;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.d;
        this.d = null;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        throw exc3;
    }

    public yy3(FileChannel fileChannel, long j, long j2) {
        this.d = fileChannel;
        this.b = j;
        this.c = j2;
    }

    public yy3() {
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
    }

    public void h(Object obj, Object obj2) {
    }
}
