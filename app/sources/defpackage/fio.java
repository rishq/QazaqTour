package defpackage;

import android.content.res.Resources;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.Style;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fio implements wtj, dio, tzj, ur4 {
    public final Resources b;
    public final kho c;
    public final long d;
    public final g4y e;
    public Style f;
    public final LinkedHashSet g;
    public final e6x h;

    public fio(Resources resources, xak xakVar, kho khoVar, long j, g4y g4yVar) {
        resources.getClass();
        xakVar.getClass();
        khoVar.getClass();
        g4yVar.getClass();
        this.b = resources;
        this.c = khoVar;
        this.d = j;
        this.e = g4yVar;
        this.g = new LinkedHashSet();
        this.h = al6.O(jaa.b);
    }

    @Override // defpackage.dio
    public final List R3() {
        LinkedHashSet linkedHashSet = this.g;
        ArrayList arrayList = new ArrayList(jz4.q(10, linkedHashSet));
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((gio) it.next()).getType());
        }
        return arrayList;
    }

    @Override // defpackage.wtj
    public final void a(Style style) {
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            ((gio) it.next()).a(style);
        }
        this.f = null;
    }

    @Override // defpackage.wtj
    public final void b(Style style) {
        if (Intrinsics.f(this.f, style)) {
            y.a("OverlayMapController", "style already integrated, ignoring");
            return;
        }
        this.f = style;
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            ((gio) it.next()).e(style, this.b);
        }
    }

    @Override // defpackage.ur4
    public final void c(Feature feature, List list) {
        feature.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.g) {
            if (obj instanceof ur4) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ur4) it.next()).c(feature, list);
        }
    }

    @Override // defpackage.tzj
    public final boolean d(Feature feature) {
        feature.getClass();
        for (gio gioVar : this.g) {
            if ((gioVar instanceof tzj) && ((tzj) gioVar).d(feature)) {
                y.a("OverlayMapController", "handleFeatureTap: " + gioVar);
                return true;
            }
        }
        return false;
    }

    public final void e() {
        LinkedHashSet linkedHashSet = this.g;
        ArrayList arrayList = new ArrayList(jz4.q(10, linkedHashSet));
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((gio) it.next()).getType());
        }
        this.h.l(CollectionsKt.Q0(arrayList));
    }

    public final void f(List list) {
        LinkedHashSet linkedHashSet;
        gzj gzjVarA;
        list.getClass();
        List list2 = list;
        ArrayList<qlo> arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashSet = this.g;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            qlo qloVar = (qlo) next;
            if (!linkedHashSet.isEmpty()) {
                Iterator it2 = linkedHashSet.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (((gio) it2.next()).getType() != qloVar);
            }
            arrayList.add(next);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : linkedHashSet) {
            gio gioVar = (gio) obj;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it3 = list2.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (gioVar.getType() != ((qlo) it3.next()));
            }
            arrayList2.add(obj);
        }
        y.a("OverlayMapController", "newOverlays: " + arrayList);
        y.a("OverlayMapController", "removedOverlays: " + arrayList2);
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            qlo type = ((gio) it4.next()).getType();
            type.getClass();
            ArrayList<gio> arrayList3 = new ArrayList();
            for (Object obj2 : linkedHashSet) {
                if (((gio) obj2).getType() == type) {
                    arrayList3.add(obj2);
                }
            }
            for (gio gioVar2 : arrayList3) {
                Style style = this.f;
                if (style != null) {
                    gioVar2.a(style);
                }
                linkedHashSet.remove(gioVar2);
            }
            e();
        }
        for (qlo qloVar2 : arrayList) {
            qloVar2.getClass();
            kho khoVar = this.c;
            String str = khoVar.f;
            g4y g4yVar = this.e;
            g4yVar.getClass();
            int i = jho.a[qloVar2.ordinal()];
            long j = this.d;
            switch (i) {
                case 1:
                    gzjVarA = khoVar.a.a(j);
                    break;
                case 2:
                    gzjVarA = new smf(khoVar.e, khoVar.g, (cmf) ((hmf) khoVar.h).a().b.getValue());
                    break;
                case 3:
                    gzjVarA = khoVar.b.a(j);
                    break;
                case 4:
                    gzjVarA = new c9d(qlo.YourWaypointsOverlay);
                    break;
                case 5:
                    gzjVarA = new c9d(qlo.CommunityWaypointsOverlay);
                    break;
                case 6:
                    gzjVarA = new c9d(qlo.CommunityWaypointsOvernightSpotsOverlay);
                    break;
                case 7:
                    gzjVarA = new c9d(qlo.CommunityWaypointsWaterSourcesOverlay);
                    break;
                case 8:
                    gzjVarA = new c9d(qlo.CommunityWaypointsLandmarksOverlay);
                    break;
                case 9:
                    gzjVarA = khoVar.c.a(j);
                    break;
                case 10:
                    Object obj3 = khoVar.d.get();
                    obj3.getClass();
                    gzjVarA = (gio) obj3;
                    break;
                case 11:
                    gzjVarA = new zqw(new t7k(g4yVar), str, (byte) 1);
                    break;
                case 12:
                    gzjVarA = new zqw(new t7k(g4yVar), str, (byte) 0);
                    break;
                case 13:
                    gzjVarA = new zxq(new t7k(g4yVar), khoVar.f);
                    break;
                case 14:
                    gzjVarA = new c9d(qlo.GroundConditionsOverlay);
                    break;
                case 15:
                    gzjVarA = new c9d(qlo.SurfaceTypeOverlay);
                    break;
                case 16:
                    gzjVarA = new c9d(qlo.PoiOverlay);
                    break;
                case 17:
                    gzjVarA = new c9d(qlo.LandBoundariesOverlay);
                    break;
                case 18:
                    gzjVarA = new c9d(qlo.PrivateLandsOverlay);
                    break;
                case 19:
                    gzjVarA = new c9d(qlo.SlopeAngleOverlay);
                    break;
                case 20:
                    gzjVarA = new c9d(qlo.HillshadeOverlay);
                    break;
                case 21:
                    gzjVarA = new c9d(qlo.LastSavedRouteOverlay);
                    break;
                case 22:
                    gzjVarA = new c9d(qlo.ActiveWildfireOverlay);
                    break;
                case 23:
                    gzjVarA = new c9d(qlo.FallFoliageOverlay);
                    break;
                case 24:
                    gzjVarA = new c9d(qlo.GroundReportsOverlay);
                    break;
                default:
                    k530.a();
                    return;
            }
            linkedHashSet.add(gzjVarA);
            Style style2 = this.f;
            if (style2 != null) {
                gzjVarA.e(style2, this.b);
            }
            e();
        }
        e();
    }
}
