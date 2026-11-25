package defpackage;

import com.alltrails.model.filter.Filter;
import com.alltrails.model.filter.conversion.FilterToExploreLocationKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ncj {
    public final io6 a;
    public final ofy b;
    public final oil c;

    public ncj(ofy ofyVar, io6 io6Var) {
        io6Var.getClass();
        ofyVar.getClass();
        this.a = io6Var;
        this.b = ofyVar;
        this.c = uq50.f();
    }

    public final void a(xsb xsbVar, sbb sbbVar) {
        wsb wsbVar;
        ofy ofyVar = this.b;
        ofyVar.f(xsbVar);
        ofyVar.m(new dvp("is_user_driven", Boolean.valueOf(sbbVar.b)), xsbVar);
        Filter filter = sbbVar.a;
        filter.getClass();
        Object exploreSearchRequestLocation = FilterToExploreLocationKt.toExploreSearchRequestLocation(filter);
        if (gct.b(exploreSearchRequestLocation) == null) {
            switch (phd.u((sqb) exploreSearchRequestLocation)) {
                case 0:
                    wsbVar = wsb.Place;
                    break;
                case 1:
                    wsbVar = wsb.Center;
                    break;
                case 2:
                    wsbVar = wsb.BoundingBox;
                    break;
                case 3:
                    wsbVar = wsb.BoundedPlace;
                    break;
                case 4:
                    wsbVar = wsb.Polygon;
                    break;
                case 5:
                    wsbVar = wsb.PolygonWithBounds;
                    break;
                case 6:
                    wsbVar = wsb.None;
                    break;
                default:
                    k530.a();
                    return;
            }
        } else {
            wsbVar = wsb.Unknown;
        }
        ofyVar.m(new dvp(wsb.Value, wsbVar.getStringValue()), xsbVar);
    }
}
