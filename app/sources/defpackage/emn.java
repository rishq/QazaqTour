package defpackage;

import android.location.Location;
import android.os.VibrationEffect;
import ch.qos.logback.classic.Level;
import java.io.File;
import java.time.ZonedDateTime;
import java.util.Date;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class emn extends bl20 {
    public final zdk A;
    public final g1s B;
    public final e6x C;
    public final g1s D;
    public final e6x E;
    public final m4w F;
    public final e1s G;
    public final mq50 c;
    public final bpe d;
    public final anc e;
    public final ynn f;
    public final dsn g;
    public final fvn h;
    public final kpe i;
    public final g830 j;
    public final pn3 k;
    public final x7s l;
    public final unm m;
    public final yuf n;
    public final v9w o;
    public final tnt p;
    public final xvn q;
    public final wvp r;
    public final arn s;
    public final t5z t;
    public final io6 u;
    public final oon v;
    public final ofy w;
    public final ene x;
    public final zxm y;
    public final VibrationEffect z;

    public emn(mq50 mq50Var, bpe bpeVar, anc ancVar, ynn ynnVar, dsn dsnVar, qxn qxnVar, fvn fvnVar, kpe kpeVar, g830 g830Var, pn3 pn3Var, x7s x7sVar, unm unmVar, yuf yufVar, v9w v9wVar, tnt tntVar, xvn xvnVar, wvp wvpVar, arn arnVar, t5z t5zVar, io6 io6Var, oon oonVar, ofy ofyVar, ene eneVar, zxm zxmVar) {
        bpeVar.getClass();
        dsnVar.getClass();
        kpeVar.getClass();
        g830Var.getClass();
        x7sVar.getClass();
        arnVar.getClass();
        t5zVar.getClass();
        io6Var.getClass();
        oonVar.getClass();
        ofyVar.getClass();
        eneVar.getClass();
        this.c = mq50Var;
        this.d = bpeVar;
        this.e = ancVar;
        this.f = ynnVar;
        this.g = dsnVar;
        this.h = fvnVar;
        this.i = kpeVar;
        this.j = g830Var;
        this.k = pn3Var;
        this.l = x7sVar;
        this.m = unmVar;
        this.n = yufVar;
        this.o = v9wVar;
        this.p = tntVar;
        this.q = xvnVar;
        this.r = wvpVar;
        this.s = arnVar;
        this.t = t5zVar;
        this.u = io6Var;
        this.v = oonVar;
        this.w = ofyVar;
        this.x = eneVar;
        this.y = zxmVar;
        this.z = pn3.a(pn3Var);
        zdk zdkVarA = qxnVar.a.a(a930.G(this), qxn.b);
        this.A = zdkVarA;
        this.B = (g1s) zdkVarA.e;
        e6x e6xVarO = al6.O(new fmn(null, false, false, false, null, null, false, true, false, false, null, true));
        this.C = e6xVarO;
        this.D = oo3.s(e6xVarO);
        Continuation continuation = null;
        this.E = al6.O(null);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.F = m4wVarC;
        this.G = oo3.r(m4wVarC);
        ln1.f0(a930.G(this), null, null, new zln(this, continuation, (byte) 2), 3);
        ln1.f0(a930.G(this), null, null, new zln(this, continuation, (byte) 4), 3);
        ln1.f0(a930.G(this), null, null, new zln(this, continuation, (byte) 6), 3);
        ln1.f0(a930.G(this), null, null, new zln(this, continuation, (byte) 7), 3);
        ln1.f0(a930.G(this), null, null, new zln(this, continuation, (byte) 8), 3);
        byte b = 1;
        ln1.f0(a930.G(this), null, null, new amn(this, continuation, b), 3);
        ln1.f0(a930.G(this), null, null, new zln(this, continuation, b), 3);
    }

    public final void B6() {
        if (((fmn) this.C.getValue()).h) {
            C6();
        }
        this.f.a(false);
    }

    public final void C6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.C;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, fmn.a((fmn) value, null, false, null, null, false, false, false, false, null, 8187)));
        this.f.a(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D6(File file, int i, yk6 yk6Var) throws Throwable {
        bmn bmnVar;
        int i2;
        k1b k1bVar;
        k1b k1bVar2;
        if (yk6Var instanceof bmn) {
            bmnVar = (bmn) yk6Var;
            int i3 = bmnVar.l;
            if ((i3 & Level.ALL_INT) != 0) {
                bmnVar.l = i3 - Level.ALL_INT;
            } else {
                bmnVar = new bmn(this, yk6Var);
            }
        } else {
            bmnVar = new bmn(this, yk6Var);
        }
        Object obj = bmnVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = bmnVar.l;
        if (i4 == 0) {
            hzg.W(obj);
            k1b k1bVar3 = new k1b(file.getAbsolutePath());
            if (i == 0) {
                i2 = 1;
            } else if (i == 90) {
                i2 = 6;
            } else if (i != 180) {
                i2 = i != 270 ? 0 : 8;
            } else {
                i2 = 3;
            }
            k1bVar3.K("Orientation", String.valueOf(i2));
            k1bVar3.L(new Long(ZonedDateTime.now().toInstant().toEpochMilli()));
            bmnVar.h = k1bVar3;
            bmnVar.i = k1bVar3;
            bmnVar.l = 1;
            Object objT = this.e.t(bmnVar);
            if (objT == vo6Var) {
                return vo6Var;
            }
            k1bVar = k1bVar3;
            obj = objT;
            k1bVar2 = k1bVar;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            k1bVar2 = bmnVar.i;
            k1bVar = bmnVar.h;
            hzg.W(obj);
        }
        vie vieVar = (vie) obj;
        Location locationM = vieVar != null ? c0f.M(vieVar) : null;
        k1bVar2.getClass();
        if (locationM != null) {
            k1bVar2.K("GPSProcessingMethod", locationM.getProvider());
            k1bVar2.M(locationM.getLatitude(), locationM.getLongitude());
            k1bVar2.J(locationM.getAltitude());
            k1bVar2.K("GPSSpeedRef", "K");
            k1bVar2.K("GPSSpeed", i1b.b((locationM.getSpeed() * 3600.0f) / 1000.0f).toString());
            String[] strArrSplit = k1b.R.format(new Date(locationM.getTime())).split("\\s+", -1);
            k1bVar2.K("GPSDateStamp", strArrSplit[0]);
            k1bVar2.K("GPSTimeStamp", strArrSplit[1]);
        }
        k1bVar.F();
        return Unit.a;
    }

    public final void E6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.C;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, fmn.a((fmn) value, null, false, null, null, false, false, false, false, null, 7679)));
    }
}
