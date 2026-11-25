package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import ch.qos.logback.classic.Level;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mn8 implements v1j {
    public static final xk8 x = new xk8((byte) 16);
    public final kx50 b;
    public final bwf c;
    public final pv5 d;
    public kt9 g;
    public mq50 h;
    public Handler i;
    public vvf j;
    public nl8 k;
    public yvf l;
    public ParserException m;
    public ivf n;
    public sfg o;
    public sfg p;
    public sfg q;
    public sfg r;
    public Uri s;
    public uvf t;
    public Uri u;
    public boolean v;
    public final CopyOnWriteArrayList f = new CopyOnWriteArrayList();
    public final HashMap e = new HashMap();
    public long w = -9223372036854775807L;

    public mn8(kx50 kx50Var, pv5 pv5Var, bwf bwfVar) {
        this.b = kx50Var;
        this.c = bwfVar;
        this.d = pv5Var;
    }

    public final void a(List list, boolean z) {
        for (int i = 0; i < list.size(); i++) {
            ewf ewfVar = (ewf) list.get(i);
            ln8 ln8Var = new ln8(this, ewfVar, z);
            oc10 it = cgg.t(ewfVar.b.values()).iterator();
            while (it.hasNext()) {
                this.e.put((Uri) it.next(), ln8Var);
            }
        }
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
        this.d.getClass();
        this.g.b(yziVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final uvf c(boolean z, Uri uri) {
        HashMap map = this.e;
        ln8 ln8Var = (ln8) map.get(uri);
        if (ln8Var == null) {
            return null;
        }
        uvf uvfVarB = ln8Var.b(uri);
        if (uvfVarB != null && z) {
            j(false, uri);
            ln8 ln8Var2 = (ln8) map.get(uri);
            ln8Var2.getClass();
            HashMap map2 = ln8Var2.b;
            ln1.F(map2.containsKey(uri));
            kn8 kn8Var = (kn8) map2.get(uri);
            kn8Var.getClass();
            if (!kn8Var.m) {
                ln1.F(map2.containsKey(uri));
                kn8 kn8Var2 = (kn8) map2.get(uri);
                kn8Var2.getClass();
                kn8Var2.m = true;
                uvf uvfVarB2 = ln8Var2.b(uri);
                if (uvfVarB2 != null && !uvfVarB2.o) {
                    ln8Var2.e(true, uri);
                }
            }
        }
        return uvfVarB;
    }

    public final sfg d(int i) {
        if (i == 0) {
            return this.o;
        }
        if (i == 1) {
            return this.p;
        }
        if (i == 2) {
            return this.q;
        }
        if (i != 3) {
            return null;
        }
        return this.r;
    }

    public final Uri e(Uri uri) {
        qvf qvfVar;
        uvf uvfVar = this.t;
        if (uvfVar == null || !uvfVar.v.e || (qvfVar = (qvf) ((hqs) uvfVar.t).get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(qvfVar.b));
        int i = qvfVar.c;
        if (i != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return builderBuildUpon.build();
    }

    public final boolean f(ewf ewfVar, long j) {
        ln8 ln8Var = (ln8) this.e.get(ewfVar.b());
        if (ln8Var == null) {
            return false;
        }
        Iterator it = ln8Var.b.values().iterator();
        boolean z = true;
        while (it.hasNext()) {
            z &= j <= ((kn8) it.next()).j;
        }
        return z;
    }

    @Override // defpackage.v1j
    public final void g(x1j x1jVar, long j, long j2) {
        yvf yvfVar;
        hpp hppVar = (hpp) x1jVar;
        zvf zvfVar = (zvf) hppVar.f;
        boolean z = zvfVar instanceof uvf;
        if (z) {
            String str = zvfVar.a;
            yvf yvfVar2 = yvf.m;
            Uri uri = Uri.parse(str);
            nud nudVar = new nud();
            nudVar.a = "0";
            nudVar.n = b4l.n("application/x-mpegURL");
            List listSingletonList = Collections.singletonList(new xvf(uri, new a(nudVar), null, null, null, null, null, null));
            List list = Collections.EMPTY_LIST;
            yvfVar = new yvf("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
        } else {
            yvfVar = (yvf) zvfVar;
        }
        this.l = yvfVar;
        cf7 cf7Var = new cf7(yvfVar);
        try {
            cf7Var.f();
            this.o = (sfg) cf7Var.g;
            this.p = cf7Var.d(1);
            this.q = cf7Var.d(2);
            this.r = cf7Var.d(3);
            ijc ijcVar = this.l.l;
            if (ijcVar != null) {
                kx50 kx50Var = this.b;
                ox50 ox50Var = new ox50((Object) this, (byte) 17);
                nl8 nl8Var = this.k;
                nl8Var.getClass();
                ivf ivfVar = new ivf(kx50Var, this, ox50Var, nl8Var);
                this.n = ivfVar;
                Uri uri2 = (Uri) ijcVar.b;
                String str2 = (String) ijcVar.c;
                kt9 kt9Var = this.g;
                if (str2 != null) {
                    ln1.F(((HashSet) ivfVar.l).contains(str2));
                    ivfVar.b = str2;
                }
                ivfVar.c = true;
                ivfVar.i(-9223372036854775807L);
                vl40 vl40Var = (vl40) ivfVar.d;
                xp30 xp30Var = new xp30(ivfVar);
                vl40Var.f = uri2;
                vl40Var.g = xp30Var;
                vl40Var.h = kt9Var;
                vl40Var.j = new n3y(new Handler(va20.x(), null));
                vl40Var.k = new mq50("SteeringManifestTracker");
                vl40Var.b = true;
                vl40Var.b();
            }
            this.s = ((ewf) this.o.get(0)).b();
            this.f.add(new jn8(this));
            a(this.o, true);
            a(this.p, false);
            a(this.q, false);
            a(this.r, false);
            xzi xziVar = new xzi(hppVar.a, hppVar.b, j);
            a8x a8xVar = hppVar.d;
            xziVar.f = a8xVar.d;
            xziVar.g = a8xVar.e;
            xziVar.c = j2;
            xziVar.d = a8xVar.c;
            yzi yziVar = new yzi(xziVar);
            ln8 ln8Var = (ln8) this.e.get(this.s);
            ln8Var.getClass();
            if (z) {
                Uri uri3 = hppVar.d.d;
                HashMap map = ln8Var.b;
                ln1.F(map.containsKey(uri3));
                kn8 kn8Var = (kn8) map.get(uri3);
                kn8Var.getClass();
                kn8Var.e((uvf) zvfVar, yziVar);
            } else {
                ln8Var.e(false, this.s);
            }
            this.d.getClass();
            this.g.c(yziVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } catch (ParserException e) {
            this.m = e;
        }
    }

    public final boolean h(Uri uri, long j) {
        ln8 ln8Var = (ln8) this.e.get(uri);
        if (ln8Var != null) {
            return ln8Var.c(uri, j);
        }
        return false;
    }

    public final boolean i(Uri uri) {
        int i;
        ln8 ln8Var = (ln8) this.e.get(uri);
        if (ln8Var == null) {
            return false;
        }
        HashMap map = ln8Var.b;
        ln1.F(map.containsKey(uri));
        kn8 kn8Var = (kn8) map.get(uri);
        kn8Var.getClass();
        if (kn8Var.f == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(30000L, va20.c0(kn8Var.f.u));
        uvf uvfVar = kn8Var.f;
        return uvfVar.o || (i = uvfVar.d) == 2 || i == 1 || kn8Var.g + jMax > jElapsedRealtime;
    }

    public final void j(boolean z, Uri uri) {
        if (uri.equals(this.s)) {
            return;
        }
        HashMap map = this.e;
        ln8 ln8Var = (ln8) map.get(uri);
        boolean z2 = false;
        if (ln8Var != null ? ln8Var.c : false) {
            uvf uvfVar = this.t;
            if (uvfVar == null || !uvfVar.o) {
                ln8 ln8Var2 = (ln8) map.get(uri);
                ln8Var2.getClass();
                uvf uvfVarB = ln8Var2.b(uri);
                if (uvfVarB != null && uvfVarB.o) {
                    z2 = true;
                }
                if (!z2 && z) {
                    ln8Var2.d(uri, e(uri));
                    this.u = uri;
                    return;
                }
                this.s = uri;
                if (!z2) {
                    ln8Var2.d(uri, e(uri));
                } else {
                    this.t = uvfVarB;
                    this.j.t(uvfVarB);
                }
            }
        }
    }

    public final void k(Uri uri) {
        ln8 ln8Var = (ln8) this.e.get(uri);
        if (ln8Var != null) {
            HashMap map = ln8Var.b;
            ln1.F(map.containsKey(uri));
            kn8 kn8Var = (kn8) map.get(uri);
            kn8Var.getClass();
            mq50 mq50Var = kn8Var.d;
            IOException iOException = (IOException) mq50Var.e;
            if (iOException != null) {
                throw iOException;
            }
            w1j w1jVar = (w1j) mq50Var.d;
            if (w1jVar != null) {
                int i = w1jVar.b;
                IOException iOException2 = w1jVar.f;
                if (iOException2 != null && w1jVar.g > i) {
                    throw iOException2;
                }
            }
            IOException iOException3 = kn8Var.l;
            if (iOException3 != null) {
                throw iOException3;
            }
        }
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
        this.g.f(new yzi(xziVar), hppVar.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // defpackage.v1j
    public final tsg u(x1j x1jVar, long j, long j2, IOException iOException, int i) {
        long jMin;
        hpp hppVar = (hpp) x1jVar;
        xzi xziVar = new xzi(hppVar.a, hppVar.b, j);
        a8x a8xVar = hppVar.d;
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = a8xVar.c;
        yzi yziVar = new yzi(xziVar);
        byte b = hppVar.c;
        this.d.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i - 1) * 1000, Level.TRACE_INT);
                break;
            }
            if ((cause instanceof ParserException) || (cause instanceof FileNotFoundException) || (cause instanceof HttpDataSource$CleartextNotPermittedException) || (cause instanceof Loader$UnexpectedLoaderException) || ((cause instanceof DataSourceException) && ((DataSourceException) cause).b == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        boolean z = jMin == -9223372036854775807L;
        this.g.e(yziVar, b, iOException, z);
        return z ? mq50.i : new tsg(0, jMin);
    }
}
