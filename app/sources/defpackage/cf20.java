package defpackage;

import android.content.res.Resources;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.Style;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cf20 extends vpj implements tzj {
    public final Resources e;
    public final io6 f;
    public final io6 g;
    public final ofy h;
    public final df20 i;
    public final fha j;
    public final xg9 k;
    public final g9q l;
    public bf20 m;
    public mj6 n;
    public y1x o;
    public boolean p;

    public cf20(Resources resources, xak xakVar, io6 io6Var, io6 io6Var2, ofy ofyVar) {
        resources.getClass();
        xakVar.getClass();
        io6Var.getClass();
        io6Var2.getClass();
        ofyVar.getClass();
        this.e = resources;
        this.f = io6Var;
        this.g = io6Var2;
        this.h = ofyVar;
        rtj rtjVar = rtj.StaticContent;
        this.i = new df20(rtjVar);
        this.j = new fha(rtjVar);
        this.k = new xg9(rtjVar);
        this.l = new g9q(rtjVar, xakVar);
    }

    @Override // defpackage.wtj
    public final void a(Style style) {
        tfj.i(this.h.a(), "VerifiedMapFeatureMapController", "disintegrate", null, 12);
        Iterator it = c().iterator();
        while (it.hasNext()) {
            ((gzj) it.next()).a(style);
        }
        y1x y1xVar = this.o;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        mj6 mj6Var = this.n;
        if (mj6Var != null) {
            al6.Z(mj6Var, cn3.c("disintegrate: " + this, null));
        }
        this.n = null;
    }

    @Override // defpackage.wtj
    public final void b(Style style) {
        mj6 mj6Var = this.n;
        if (mj6Var != null) {
            al6.Z(mj6Var, null);
        }
        this.n = al6.J(this.f);
        tfj.i(this.h.a(), "VerifiedMapFeatureMapController", "integrate: " + c() + ", verifiedMap: " + (this.m == null), null, 12);
        Iterator it = c().iterator();
        while (it.hasNext()) {
            ((gzj) it.next()).e(style, this.e);
        }
        ArrayList arrayListC = c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListC) {
            if (obj instanceof fha) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((fha) it2.next()).l(xna.All);
        }
        boolean z = !style.styleLayerExists("offline-base-grid");
        Iterator it3 = iz4.j(this.i, this.k, this.j).iterator();
        while (it3.hasNext()) {
            ((gzj) it3.next()).f(style, z);
        }
        h(style);
        bf20 bf20Var = this.m;
        if (bf20Var != null) {
            f(bf20Var.getMap());
        }
    }

    @Override // defpackage.tzj
    public final boolean d(Feature feature) {
        feature.getClass();
        ArrayList arrayListC = c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListC) {
            if (obj instanceof tzj) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((tzj) it.next()).d(feature)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.vpj
    public final void g() {
        ej3 bounds;
        CoordinateBounds coordinateBoundsExtend;
        CoordinateBounds coordinateBoundsExtend2;
        CoordinateBounds coordinateBoundsExtend3;
        super.g();
        bf20 bf20Var = this.m;
        if (bf20Var != null) {
            Iterator<T> it = bf20Var.getVerifierSegments().iterator();
            y1x y1xVar = null;
            CoordinateBounds coordinateBoundsY = null;
            while (it.hasNext()) {
                Iterator<T> it2 = ((bf20.c) it.next()).getSubSegments().iterator();
                while (it2.hasNext()) {
                    for (bf20.b bVar : ((bf20.d) it2.next()).getPoints()) {
                        Point pointFromLngLat = Point.fromLngLat(bVar.getLongitude(), bVar.getLatitude());
                        pointFromLngLat.getClass();
                        coordinateBoundsY = hzg.Y(coordinateBoundsY, pointFromLngLat);
                    }
                }
            }
            if (coordinateBoundsY != null) {
                CoordinateBounds coordinateBounds = this.d;
                if (coordinateBounds == null || (coordinateBoundsExtend2 = coordinateBounds.extend(coordinateBoundsY)) == null) {
                    coordinateBoundsExtend2 = coordinateBoundsY;
                }
                this.d = coordinateBoundsExtend2;
                CoordinateBounds coordinateBounds2 = this.c;
                if (coordinateBounds2 != null && (coordinateBoundsExtend3 = coordinateBounds2.extend(coordinateBoundsY)) != null) {
                    coordinateBoundsY = coordinateBoundsExtend3;
                }
                this.c = coordinateBoundsY;
            }
            if (this.d == null && (bounds = bf20Var.getMap().getBounds()) != null) {
                CoordinateBounds coordinateBoundsO = s7j.O(bounds);
                this.d = coordinateBoundsO;
                CoordinateBounds coordinateBounds3 = this.c;
                if (coordinateBounds3 != null && (coordinateBoundsExtend = coordinateBounds3.extend(coordinateBoundsO)) != null) {
                    coordinateBoundsO = coordinateBoundsExtend;
                }
                this.c = coordinateBoundsO;
            }
            y1x y1xVar2 = this.o;
            if (y1xVar2 != null) {
                y1xVar2.a(null);
            }
            mj6 mj6Var = this.n;
            this.o = mj6Var != null ? ln1.f0(mj6Var, null, null, new qs00((Object) this, (Object) bf20Var, (Continuation) y1xVar, (byte) 27), 3) : null;
        }
    }

    public final void h(Style style) {
        if (this.p) {
            Iterator it = iz4.j(this.i, this.k).iterator();
            while (it.hasNext()) {
                ((gzj) it.next()).f(style, false);
            }
        }
    }

    @Override // defpackage.vpj
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final ArrayList c() {
        return w52.v(new gzj[]{this.j, this.i, this.k, this.l});
    }
}
