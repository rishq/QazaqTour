package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser$DeltaUpdateException;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker$PlaylistResetException;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker$PlaylistStuckException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kn8 implements v1j {
    public final Uri b;
    public final HashSet c;
    public final mq50 d;
    public final d98 e;
    public uvf f;
    public long g;
    public long h;
    public long i;
    public long j;
    public boolean k;
    public IOException l;
    public boolean m;
    public final /* synthetic */ mn8 n;

    public kn8(mn8 mn8Var, Uri uri, String str) {
        this.n = mn8Var;
        this.b = uri;
        HashSet hashSet = new HashSet();
        this.c = hashSet;
        hashSet.add(str);
        this.d = new mq50("DefaultHlsPlaylistTracker:MediaPlaylist");
        this.e = ((a98) mn8Var.b.c).a();
    }

    public final Uri a() {
        uvf uvfVar = this.f;
        Uri uri = this.b;
        if (uvfVar != null) {
            tvf tvfVar = uvfVar.v;
            if (tvfVar.a != -9223372036854775807L || tvfVar.e) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                uvf uvfVar2 = this.f;
                if (uvfVar2.v.e) {
                    builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(uvfVar2.k + ((long) uvfVar2.r.size())));
                    uvf uvfVar3 = this.f;
                    if (uvfVar3.n != -9223372036854775807L) {
                        sfg sfgVar = uvfVar3.s;
                        int size = sfgVar.size();
                        if (!sfgVar.isEmpty() && ((pvf) si3.C(sfgVar)).n) {
                            size--;
                        }
                        builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                tvf tvfVar2 = this.f.v;
                if (tvfVar2.a != -9223372036854775807L) {
                    builderBuildUpon.appendQueryParameter("_HLS_skip", tvfVar2.b ? "v2" : "YES");
                }
                return builderBuildUpon.build();
            }
        }
        return uri;
    }

    @Override // defpackage.v1j
    public final void b(x1j x1jVar, long j, long j2, boolean z) {
        hpp hppVar = (hpp) x1jVar;
        xzi xziVar = new xzi(hppVar.a, hppVar.b, j);
        a8x a8xVar = hppVar.d;
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = a8xVar.c;
        yzi yziVar = new yzi(xziVar);
        mn8 mn8Var = this.n;
        mn8Var.d.getClass();
        mn8Var.g.b(yziVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0051  */
    public final void c(Uri uri) {
        mn8 mn8Var = this.n;
        gpp gppVarD = mn8Var.c.d(mn8Var.l, this.f);
        Map map = Collections.EMPTY_MAP;
        ln1.B(uri, "The uri must be set.");
        zdk zdkVar = new zdk(this.e, new j98(uri, 0L, 1, null, map, 0L, -1L, null, 1), gppVarD);
        ivf ivfVar = mn8Var.n;
        String str = null;
        if (ivfVar != null && ivfVar.c) {
            ln8 ln8Var = (ln8) mn8Var.e.get(this.b);
            HashSet hashSet = this.c;
            if (ln8Var != null) {
                String str2 = ln8Var.a.d;
                if (hashSet.contains(str2)) {
                    str = str2;
                } else {
                    str = (String) si3.B(hashSet, null);
                }
            } else {
                str = (String) si3.B(hashSet, null);
            }
        }
        zdkVar.e = str;
        hpp hppVar = new hpp(zdkVar);
        this.d.D(hppVar, this, mn8Var.d.g(hppVar.c));
    }

    public final void d(Uri uri) {
        this.j = 0L;
        if (this.k) {
            return;
        }
        mq50 mq50Var = this.d;
        if (mq50Var.v() || ((IOException) mq50Var.e) != null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.i;
        if (jElapsedRealtime >= j) {
            c(uri);
        } else {
            this.k = true;
            this.n.i.postDelayed(new om8(this, uri, (byte) 1), j - jElapsedRealtime);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0283  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:52:0x011f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0127  */
    /* JADX WARN: Code duplicated, block: B:55:0x012b  */
    /* JADX WARN: Code duplicated, block: B:56:0x012e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0131  */
    /* JADX WARN: Code duplicated, block: B:59:0x0133  */
    /* JADX WARN: Code duplicated, block: B:61:0x0140  */
    /* JADX WARN: Code duplicated, block: B:62:0x0147  */
    /* JADX WARN: Code duplicated, block: B:64:0x014a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.io.IOException, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.net.Uri, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    public final void e(uvf uvfVar, yzi yziVar) {
        boolean z;
        boolean z2;
        long j;
        sfg sfgVar;
        long j2;
        long j3;
        uvf uvfVar2;
        int i;
        int i2;
        sfg sfgVar2;
        rvf rvfVar;
        int i3;
        uvf uvfVar3;
        ?? r1;
        boolean z3;
        ?? hlsPlaylistTracker$PlaylistStuckException;
        int size;
        int size2;
        int size3;
        boolean z4 = uvfVar.o;
        sfg sfgVar3 = uvfVar.r;
        long j4 = uvfVar.k;
        uvf uvfVar4 = this.f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.g = jElapsedRealtime;
        mn8 mn8Var = this.n;
        CopyOnWriteArrayList copyOnWriteArrayList = mn8Var.f;
        if (uvfVar4 != null) {
            long j5 = uvfVar4.k;
            if (j4 <= j5 && (j4 < j5 || ((size = sfgVar3.size() - uvfVar4.r.size()) == 0 ? !((size2 = uvfVar.s.size()) > (size3 = uvfVar4.s.size()) || (size2 == size3 && z4 && !uvfVar4.o)) : size <= 0))) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        sfg sfgVar4 = uvfVar.r;
        long j6 = 0;
        if (z) {
            z2 = true;
            if (uvfVar.p) {
                j = uvfVar.h;
                sfgVar = sfgVar3;
            } else {
                uvf uvfVar5 = mn8Var.t;
                j = uvfVar5 != null ? uvfVar5.h : 0L;
                sfgVar = sfgVar3;
                if (uvfVar4 != null) {
                    long j7 = uvfVar4.h;
                    long j8 = uvfVar4.k;
                    sfg sfgVar5 = uvfVar4.r;
                    int size4 = sfgVar5.size();
                    j2 = j4;
                    int i4 = (int) (j2 - j8);
                    rvf rvfVar2 = i4 < sfgVar5.size() ? (rvf) sfgVar5.get(i4) : null;
                    if (rvfVar2 != null) {
                        j3 = rvfVar2.f;
                    } else if (size4 == j2 - j8) {
                        j3 = uvfVar4.u;
                    }
                    j = j7 + j3;
                }
                long j9 = j;
                if (uvfVar.i) {
                    i3 = uvfVar.j;
                } else {
                    uvfVar2 = mn8Var.t;
                    if (uvfVar2 != null) {
                        i = uvfVar2.j;
                    } else {
                        i = 0;
                    }
                    if (uvfVar4 == null) {
                        i2 = (int) (j2 - uvfVar4.k);
                        sfgVar2 = uvfVar4.r;
                        if (i2 < sfgVar2.size()) {
                            rvfVar = (rvf) sfgVar2.get(i2);
                        } else {
                            rvfVar = null;
                        }
                        if (rvfVar != null) {
                            i = (uvfVar4.j + rvfVar.e) - ((rvf) sfgVar4.get(0)).e;
                        }
                    }
                    i3 = i;
                }
                r1 = 0;
                uvfVar3 = new uvf(uvfVar.d, uvfVar.a, uvfVar.b, uvfVar.e, uvfVar.g, j9, true, i3, uvfVar.k, uvfVar.l, uvfVar.m, uvfVar.n, uvfVar.c, uvfVar.o, uvfVar.p, uvfVar.q, sfgVar4, uvfVar.s, uvfVar.v, uvfVar.t, uvfVar.w, uvfVar.x);
            }
            j2 = j4;
            long j10 = j;
            if (uvfVar.i) {
                i3 = uvfVar.j;
            } else {
                uvfVar2 = mn8Var.t;
                if (uvfVar2 != null) {
                    i = uvfVar2.j;
                } else {
                    i = 0;
                }
                if (uvfVar4 == null) {
                    i2 = (int) (j2 - uvfVar4.k);
                    sfgVar2 = uvfVar4.r;
                    if (i2 < sfgVar2.size()) {
                        rvfVar = (rvf) sfgVar2.get(i2);
                    } else {
                        rvfVar = null;
                    }
                    if (rvfVar != null) {
                        i = (uvfVar4.j + rvfVar.e) - ((rvf) sfgVar4.get(0)).e;
                    }
                }
                i3 = i;
            }
            r1 = 0;
            uvfVar3 = new uvf(uvfVar.d, uvfVar.a, uvfVar.b, uvfVar.e, uvfVar.g, j10, true, i3, uvfVar.k, uvfVar.l, uvfVar.m, uvfVar.n, uvfVar.c, uvfVar.o, uvfVar.p, uvfVar.q, sfgVar4, uvfVar.s, uvfVar.v, uvfVar.t, uvfVar.w, uvfVar.x);
        } else if (!z4) {
            z2 = true;
            sfgVar = sfgVar3;
            j2 = j4;
            uvfVar3 = uvfVar4;
            r1 = 0;
        } else if (uvfVar4.o) {
            sfgVar = sfgVar3;
            j2 = j4;
            uvfVar3 = uvfVar4;
            r1 = 0;
            z2 = true;
        } else {
            z2 = true;
            sfgVar = sfgVar3;
            uvfVar3 = new uvf(uvfVar4.d, uvfVar4.a, uvfVar4.b, uvfVar4.e, uvfVar4.g, uvfVar4.h, uvfVar4.i, uvfVar4.j, uvfVar4.k, uvfVar4.l, uvfVar4.m, uvfVar4.n, uvfVar4.c, true, uvfVar4.p, uvfVar4.q, uvfVar4.r, uvfVar4.s, uvfVar4.v, uvfVar4.t, uvfVar4.w, uvfVar4.x);
            r1 = 0;
            j2 = j4;
        }
        this.f = uvfVar3;
        Uri uri = this.b;
        if (uvfVar3 != uvfVar4) {
            this.l = r1;
            this.h = jElapsedRealtime;
            if (uri.equals(mn8Var.u)) {
                mn8Var.s = uri;
                mn8Var.u = r1;
            }
            if (uri.equals(mn8Var.s)) {
                if (mn8Var.t == null) {
                    mn8Var.v = !uvfVar3.o;
                    mn8Var.w = uvfVar3.h;
                }
                mn8Var.t = uvfVar3;
                mn8Var.j.t(uvfVar3);
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((cwf) it.next()).g();
            }
        } else if (!uvfVar3.o) {
            long size5 = j2 + ((long) sfgVar.size());
            uvf uvfVar6 = this.f;
            if (size5 < uvfVar6.k) {
                z3 = z2;
                hlsPlaylistTracker$PlaylistStuckException = new HlsPlaylistTracker$PlaylistResetException();
            } else {
                z3 = false;
                hlsPlaylistTracker$PlaylistStuckException = ((double) (jElapsedRealtime - this.h)) > ((double) va20.c0(uvfVar6.m)) * 3.5d ? new HlsPlaylistTracker$PlaylistStuckException() : r1;
            }
            if (hlsPlaylistTracker$PlaylistStuckException != 0) {
                this.l = hlsPlaylistTracker$PlaylistStuckException;
                kz2 kz2Var = new kz2((Object) hlsPlaylistTracker$PlaylistStuckException, z2 ? 1 : 0, (byte) 6);
                Iterator it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    ((cwf) it2.next()).b(uri, kz2Var, z3);
                }
            }
        }
        uvf uvfVar7 = this.f;
        tvf tvfVar = uvfVar7.v;
        long j11 = uvfVar7.m;
        if (tvfVar.e) {
            if (uvfVar7 == uvfVar4) {
                long j12 = uvfVar7.n;
                if (j12 != -9223372036854775807L) {
                    j6 = j12 / 2;
                } else {
                    j11 /= 2;
                }
            }
            this.i = (va20.c0(j6) + jElapsedRealtime) - yziVar.b;
            if (this.f.o) {
            }
            if (!uri.equals(mn8Var.s) || this.m) {
                d(a());
            }
            return;
        }
        if (uvfVar7 == uvfVar4) {
            j11 /= 2;
        }
        j6 = j11;
        this.i = (va20.c0(j6) + jElapsedRealtime) - yziVar.b;
        if (this.f.o) {
            if (uri.equals(mn8Var.s)) {
            }
            d(a());
        }
    }

    @Override // defpackage.v1j
    public final void g(x1j x1jVar, long j, long j2) {
        hpp hppVar = (hpp) x1jVar;
        zvf zvfVar = (zvf) hppVar.f;
        xzi xziVar = new xzi(hppVar.a, hppVar.b, j);
        a8x a8xVar = hppVar.d;
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = a8xVar.c;
        yzi yziVar = new yzi(xziVar);
        if (zvfVar instanceof uvf) {
            e((uvf) zvfVar, yziVar);
            this.n.g.c(yziVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else {
            ParserException parserExceptionB = ParserException.b("Loaded playlist has unexpected type.");
            this.l = parserExceptionB;
            this.n.g.e(yziVar, 4, parserExceptionB, true);
        }
        this.n.d.getClass();
    }

    @Override // defpackage.v1j
    public final void p(x1j x1jVar, long j, long j2, int i) {
        hpp hppVar = (hpp) x1jVar;
        xzi xziVar = new xzi(hppVar.a, hppVar.b, j);
        if (i != 0) {
            a8x a8xVar = hppVar.d;
            xziVar.f = a8xVar.d;
            xziVar.g = a8xVar.e;
            xziVar.c = j2;
            xziVar.d = a8xVar.c;
        }
        this.n.g.f(new yzi(xziVar), hppVar.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // defpackage.v1j
    public final tsg u(x1j x1jVar, long j, long j2, IOException iOException, int i) {
        hpp hppVar = (hpp) x1jVar;
        tsg tsgVar = mq50.h;
        long j3 = hppVar.a;
        byte b = hppVar.c;
        xzi xziVar = new xzi(j3, hppVar.b, j);
        a8x a8xVar = hppVar.d;
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = a8xVar.c;
        yzi yziVar = new yzi(xziVar);
        boolean z = true;
        boolean z2 = a8xVar.d.getQueryParameter("_HLS_msn") != null;
        boolean z3 = iOException instanceof HlsPlaylistParser$DeltaUpdateException;
        Uri uri = this.b;
        mn8 mn8Var = this.n;
        if (z2 || z3) {
            int i2 = iOException instanceof HttpDataSource$InvalidResponseCodeException ? ((HttpDataSource$InvalidResponseCodeException) iOException).d : Integer.MAX_VALUE;
            if (z3 || i2 == 400 || i2 == 503) {
                this.i = SystemClock.elapsedRealtime();
                d(uri);
                kt9 kt9Var = mn8Var.g;
                String str = va20.a;
                kt9Var.e(yziVar, b, iOException, true);
                return tsgVar;
            }
        }
        kz2 kz2Var = new kz2(iOException, i, (byte) 6);
        Iterator it = mn8Var.f.iterator();
        boolean z4 = false;
        while (it.hasNext()) {
            z4 |= !((cwf) it.next()).b(uri, kz2Var, false);
        }
        pv5 pv5Var = mn8Var.d;
        if (z4) {
            pv5Var.getClass();
            long jH = pv5.h(kz2Var);
            tsgVar = jH != -9223372036854775807L ? new tsg(0, jH) : mq50.i;
        }
        int i3 = tsgVar.a;
        if (i3 != 0 && i3 != 1) {
            z = false;
        }
        mn8Var.g.e(yziVar, b, iOException, !z);
        if (!z) {
            pv5Var.getClass();
        }
        return tsgVar;
    }
}
