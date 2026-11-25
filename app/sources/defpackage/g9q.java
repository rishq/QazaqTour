package defpackage;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.Style;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g9q extends hev implements nuj {
    public final rtj f;
    public final xak g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final ArrayList l;

    /* JADX WARN: Illegal instructions before constructor call */
    public g9q(rtj rtjVar, xak xakVar) {
        rtjVar.getClass();
        xakVar.getClass();
        h98 h98Var = h98.Photos;
        super(rtjVar.dataSourceId(h98Var), xakVar);
        this.f = rtjVar;
        this.g = xakVar;
        this.h = rtjVar.dataSourceId(h98Var);
        this.i = rtjVar.layerId(cuh.PhotosUnselected);
        this.j = rtjVar.layerId(cuh.PhotosSelected);
        this.k = rtjVar.layerId(cuh.PhotosTitle);
        this.l = new ArrayList();
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        this.e.d();
        String str = this.i;
        if (style.removeStyleLayer(str).isValue()) {
            y.e("PhotoDataFactory", "Removed layer " + str);
        }
        String str2 = this.j;
        if (style.removeStyleLayer(str2).isValue()) {
            y.e("PhotoDataFactory", "Removed layer " + str2);
        }
        String str3 = this.k;
        if (style.removeStyleLayer(str3).isValue()) {
            y.e("PhotoDataFactory", "Removed layer " + str3);
        }
        String str4 = this.h;
        if (style.removeStyleSource(str4).isValue()) {
            y.e("PhotoDataFactory", "Removed source " + str4);
        }
    }

    @Override // defpackage.nuj
    public final CoordinateBounds c(b40 b40Var, dgc dgcVar) {
        b40Var.getClass();
        dgcVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        copyOnWriteArrayList.clear();
        ArrayList arrayList = this.l;
        arrayList.clear();
        List<a8k> mapPhotos = b40Var.getMapPhotos();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : mapPhotos) {
            if (((a8k) obj).getLocation() != null) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
        ArrayList<Pair> arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            a8k a8kVar = (a8k) it.next();
            k8j location = a8kVar.getLocation();
            Pair pair = location != null ? new Pair(a8kVar, hzg.b0(location)) : null;
            if (pair != null) {
                arrayList3.add(pair);
            }
        }
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
        for (Pair pair2 : arrayList3) {
            a8k a8kVar2 = (a8k) pair2.b;
            Point point = (Point) pair2.c;
            Feature featureFromGeometry = Feature.fromGeometry(point, (JsonObject) null, UUID.randomUUID().toString());
            featureFromGeometry.getClass();
            featureFromGeometry.getClass();
            featureFromGeometry.addBooleanProperty("selected", Boolean.FALSE);
            featureFromGeometry.addStringProperty("path", this.b);
            featureFromGeometry.addNumberProperty("local_id", Long.valueOf(a8kVar2.getLocalId()));
            featureFromGeometry.addNumberProperty("remote_id", Long.valueOf(a8kVar2.getRemoteId()));
            arrayList4.add(new Pair(featureFromGeometry, point));
        }
        ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add((Feature) ((Pair) it2.next()).b);
        }
        copyOnWriteArrayList.addAll(arrayList5);
        j();
        ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList4));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList6.add((Point) ((Pair) it3.next()).c);
        }
        if (arrayList6.isEmpty()) {
            return null;
        }
        CoordinateBounds coordinateBoundsSingleton = CoordinateBounds.singleton((Point) arrayList6.get(0));
        Iterator it4 = arrayList6.iterator();
        while (it4.hasNext()) {
            coordinateBoundsSingleton = coordinateBoundsSingleton.extend((Point) it4.next());
        }
        return coordinateBoundsSingleton;
    }

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        resources.getClass();
        al5 al5Var = this.e;
        al5Var.d();
        xak xakVar = this.g;
        al5Var.a(cn1.k0(xakVar.a(), null, null, new f3v(this, (byte) 1), 3));
        al5Var.a(cn1.k0(xakVar.b, new ftu((byte) 11), null, new m79(1, this, hev.class, "handleSelectionRequest", "handleSelectionRequest(Lcom/qazaqtour/qazaqtour/ui/map/util/mapevents/MapSelection;)V", 0, (byte) 4), 2));
        f9q f9qVar = f9q.PHOTO;
        rtj rtjVar = this.f;
        cn3.n(style, f9qVar.fullId(rtjVar), R.drawable.ic_map_track_photo_default, resources, ms9.MAP_MARKER_SELECTED);
        cn3.n(style, f9q.PHOTO_SELECTED.fullId(rtjVar), R.drawable.ic_map_track_photo_selected, resources, ms9.MAP_MARKER_SELECTED);
        List<String> listJ = iz4.j(this.i, this.j, this.k);
        String strAnchorLayerId = rtjVar.anchorLayerId();
        egn egnVar = new egn((Object) this, (byte) 19);
        String str = this.h;
        str.getClass();
        listJ.getClass();
        strAnchorLayerId.getClass();
        pkk.g(this, style, str);
        for (String str2 : listJ) {
            str2.getClass();
            pkk.h(style, str, str2, strAnchorLayerId, true, egnVar);
        }
    }

    @Override // defpackage.hev
    public final xak l() {
        return this.g;
    }

    @Override // defpackage.hev
    public final void n(Feature feature) {
        Object next;
        a8k a8kVar;
        feature.getClass();
        long jLongValue = feature.getNumberProperty("remote_id").longValue();
        long jLongValue2 = feature.getNumberProperty("local_id").longValue();
        ArrayList arrayList = this.l;
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            a8kVar = (a8k) next;
            if (a8kVar.getRemoteId() != 0 && a8kVar.getRemoteId() == jLongValue) {
                break;
            }
        } while (a8kVar.getLocalId() != jLongValue2);
        a8k a8kVar2 = (a8k) next;
        if (a8kVar2 == null) {
            return;
        }
        this.g.a.g(new mak(a8kVar2, this.h, arrayList));
    }
}
