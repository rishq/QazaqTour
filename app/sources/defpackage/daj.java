package defpackage;

import android.location.Location;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class daj {
    public static final Location n = new Location("NONE");
    public final gbj a;
    public final ofy b;
    public final anc c;
    public final to6 d;
    public final ymg e;
    public final v93 f;
    public final zhd g;
    public final fpr h;
    public final lid i;
    public final fpr j;
    public final lid k;
    public Location l;
    public final fpr m;

    public daj(iid iidVar, gbj gbjVar, ofy ofyVar, qvu qvuVar, anc ancVar, to6 to6Var) {
        iidVar.getClass();
        gbjVar.getClass();
        ofyVar.getClass();
        qvuVar.getClass();
        to6Var.getClass();
        this.a = gbjVar;
        this.b = ofyVar;
        this.c = ancVar;
        this.d = to6Var;
        this.e = new ymg((byte) 3);
        fpr fprVar = new fpr();
        this.m = fprVar;
        Location location = n;
        v93 v93VarR = v93.r(location);
        this.f = v93VarR;
        final byte b = 1;
        this.g = new zhd(v93VarR, b);
        fpr fprVar2 = new fpr();
        this.h = fprVar2;
        final byte b2 = 0;
        wb wbVar = new wb(this) { // from class: z9j
            public final /* synthetic */ daj c;

            {
                this.c = this;
            }

            @Override // defpackage.wb
            public final void run() {
                byte b3 = b2;
                daj dajVar = this.c;
                switch (b3) {
                    case 0:
                        tfj.h(dajVar.b.a(), "LocationObservableBroker", "Accurate location buffer overflow — dropping oldest location", null, null, null, 28);
                        break;
                    default:
                        tfj.h(dajVar.b.a(), "LocationObservableBroker", "Map location buffer overflow — dropping oldest location", null, null, null, 28);
                        break;
                }
            }
        };
        ez2 ez2Var = ez2.DROP_OLDEST;
        this.i = fprVar2.m(wbVar, ez2Var);
        fpr fprVar3 = new fpr();
        this.j = fprVar3;
        this.k = fprVar3.m(new wb(this) { // from class: z9j
            public final /* synthetic */ daj c;

            {
                this.c = this;
            }

            @Override // defpackage.wb
            public final void run() {
                byte b3 = b;
                daj dajVar = this.c;
                switch (b3) {
                    case 0:
                        tfj.h(dajVar.b.a(), "LocationObservableBroker", "Accurate location buffer overflow — dropping oldest location", null, null, null, 28);
                        break;
                    default:
                        tfj.h(dajVar.b.a(), "LocationObservableBroker", "Map location buffer overflow — dropping oldest location", null, null, null, 28);
                        break;
                }
            }
        }, ez2Var);
        v93VarR.g(location);
        int i = 0;
        int i2 = 1;
        Class<daj> cls = daj.class;
        cn1.l0(iidVar, new xef(i2, this, cls, "onLocationSourceError", "onLocationSourceError(Ljava/lang/Throwable;)V", i, (byte) 29), new xef(i2, this, cls, "distributeLocation", "distributeLocation(Landroid/location/Location;)V", i, (byte) 28), 2);
        int i3 = 1;
        cn1.l0(fprVar.d(50L).h(new api(new r3j((byte) 2), (byte) 8)).k(100, false).j(qvuVar), new aaj(i3, this, cls, "onLocationSourceError", "onLocationSourceError(Ljava/lang/Throwable;)V", i, (byte) 1), new aaj(i3, this, cls, "performLocationRequest", "performLocationRequest(Ljava/util/List;)V", i, (byte) 0), 2);
        ln1.f0(to6Var, null, null, new lki(this, null, HttpConstants.CR), 3);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x005f, please report this as an issue */
    public final void a(Location location) {
        Object fctVar;
        if (location == null || location == n) {
            return;
        }
        if (location.getLatitude() == 0.0d && location.getLongitude() == 0.0d) {
            return;
        }
        this.m.g(caj.None);
        ln1.f0(this.d, null, null, new lki((Object) this, (Object) location, (Continuation) null, (byte) 14), 3);
        Location location2 = this.l;
        if (location2 != null) {
            try {
                ect ectVar = gct.c;
                fctVar = Boolean.valueOf(location.distanceTo(location2) < 500.0f);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (!(gct.b(fctVar) == null ? ((Boolean) fctVar).booleanValue() : false)) {
                y.e("LocationObservableBroker", "New approximate location - " + location);
                this.l = location;
                this.f.g(location);
            }
        } else {
            y.e("LocationObservableBroker", "New approximate location - " + location);
            this.l = location;
            this.f.g(location);
        }
        ymg ymgVar = this.e;
        ymgVar.getClass();
        try {
            if (!((ktg) ymgVar.c).test(location)) {
                return;
            }
        } catch (Exception e) {
            y.b("LocationSmoothingFilter", "Error checking filters", e);
        }
        this.h.g(location);
        this.j.g(location);
    }

    public final chd b() {
        return new chd(e(this.g, caj.Approximate), new moi(new gzh(this, (byte) 20), (byte) 8), cn1.f, cn1.e);
    }

    public final void c() {
        y.e("LocationObservableBroker", "refreshLocationService");
        gbj gbjVar = this.a;
        ln1.f0(gbjVar.d, null, null, new ebj(gbjVar, null, (byte) 0), 3);
    }

    public final void d(Location location) {
        location.getClass();
        y.e("LocationObservableBroker", "updateWithLocation");
        a(location);
    }

    public final ehd e(n2 n2Var, caj cajVar) {
        moi moiVar = new moi(new nwh((Object) this, (Object) cajVar, (byte) 20), (byte) 9);
        g5e g5eVar = cn1.e;
        n2Var.getClass();
        return new ehd(n2Var, moiVar, g5eVar);
    }
}
