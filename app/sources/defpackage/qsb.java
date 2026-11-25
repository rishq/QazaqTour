package defpackage;

import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.LocationFilter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qsb {
    public final ofy a;
    public j5v b;

    public qsb(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
        this.b = j5v.None;
    }

    public final j5v a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    public final void b(sbb sbbVar, sbb sbbVar2) {
        boolean z;
        j5v j5vVar;
        Filter filter;
        LocationFilter location = (sbbVar == null || (filter = sbbVar.a) == null) ? null : filter.getLocation();
        LocationFilter location2 = sbbVar2.a.getLocation();
        boolean z2 = false;
        if ((location != null ? location.getExploreLocation() : null) != null) {
            z = false;
        } else {
            if ((location2 != null ? location2.getExploreLocation() : null) != null) {
                z = true;
            } else {
                z = false;
            }
        }
        if ((location != null ? location.getAroundPoint() : null) == null) {
            if ((location2 != null ? location2.getAroundPoint() : null) != null) {
                z2 = true;
            }
        }
        ofy ofyVar = this.a;
        tfj.i(ofyVar.a(), "ExploreSearchStateUseCase", "old location filter: " + location, null, 12);
        tfj.i(ofyVar.a(), "ExploreSearchStateUseCase", "new location filter: " + location2, null, 12);
        if (z) {
            j5vVar = j5v.SpecificLocationOrPlace;
        } else {
            j5vVar = z2 ? j5v.Nearby : null;
        }
        tfj tfjVarA = ofyVar.a();
        j5v j5vVar2 = this.b;
        StringBuilder sbE = phd.e("Updating search state: new explore location: ", z, ", new center location: ", z2, ", previous search state: ");
        sbE.append(j5vVar2);
        sbE.append(", new search state: ");
        sbE.append(j5vVar);
        tfj.i(tfjVarA, "ExploreSearchStateUseCase", sbE.toString(), null, 12);
        if (j5vVar != null) {
            this.b = j5vVar;
        }
    }
}
