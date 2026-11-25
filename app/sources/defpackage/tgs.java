package defpackage;

import android.content.res.Resources;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.Style;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tgs extends vpj implements tzj {
    public final Resources e;
    public final xak f;
    public final mj6 g;
    public final rtj h;
    public final muq i;
    public boolean j;
    public volatile sgs k;

    public tgs(Resources resources, xak xakVar) {
        resources.getClass();
        xakVar.getClass();
        this.e = resources;
        this.f = xakVar;
        pi9 pi9Var = pi9.a;
        this.g = al6.J(yn8.b);
        rtj rtjVar = rtj.Recording;
        this.h = rtjVar;
        this.i = new muq(rtjVar);
        this.k = sgs.NOT_INTEGRATED;
    }

    @Override // defpackage.wtj
    public final void a(Style style) {
        y.a("RecordingMapFeatureMapController", "disintegrate");
        Iterator it = c().iterator();
        while (it.hasNext()) {
            ((gzj) it.next()).a(style);
        }
        this.k = sgs.NOT_INTEGRATED;
        al6.Z(this.g, cn3.c("disintegrate: " + this, null));
    }

    @Override // defpackage.wtj
    public final void b(Style style) {
        y.a("RecordingMapFeatureMapController", "integrate");
        this.k = sgs.INTEGRATING;
        Iterator it = c().iterator();
        while (it.hasNext()) {
            ((gzj) it.next()).e(style, this.e);
        }
        i();
        this.k = sgs.WAS_INTEGRATED;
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
    public final CoordinateBounds e() {
        return null;
    }

    @Override // defpackage.vpj
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final ArrayList c() {
        rtj rtjVar = this.h;
        return w52.v(new gzj[]{this.i, new fha(rtjVar), new g9q(rtjVar, this.f)});
    }

    public final void i() {
        xna xnaVar = this.j ? xna.AllExceptFinalEndpoint : xna.All;
        ArrayList arrayListC = c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListC) {
            if (obj instanceof fha) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((fha) it.next()).l(xnaVar);
        }
    }
}
