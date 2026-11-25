package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d3v extends u84 {
    public final /* synthetic */ e3v u;

    public d3v(e3v e3vVar) {
        this.u = e3vVar;
    }

    @Override // defpackage.u84
    public final void t(ufu ufuVar, Object obj) {
        b3v b3vVar = (b3v) obj;
        ufuVar.getClass();
        b3vVar.getClass();
        ufuVar.p(1, b3vVar.getId());
        ufuVar.I(2, b3vVar.getName());
        ufuVar.I(3, b3vVar.getSubtext());
        oeb oebVar = this.u.c;
        ufuVar.I(4, oebVar.toString(b3vVar.getType()));
        ufuVar.I(5, b3vVar.getAlgoliaId());
        ufuVar.p(6, b3vVar.getCreatedAt());
        String strFromItemSubType = oebVar.fromItemSubType(b3vVar.getSubType());
        if (strFromItemSubType == null) {
            ufuVar.t(7);
        } else {
            ufuVar.I(7, strFromItemSubType);
        }
        String filterAttribute = b3vVar.getFilterAttribute();
        if (filterAttribute == null) {
            ufuVar.t(8);
        } else {
            ufuVar.I(8, filterAttribute);
        }
        String string = oebVar.toString(b3vVar.getGuideSearchInfo());
        if (string == null) {
            ufuVar.t(9);
        } else {
            ufuVar.I(9, string);
        }
        List<yob.b> relatedGuides = b3vVar.getRelatedGuides();
        String string2 = relatedGuides == null ? null : oebVar.toString(relatedGuides);
        if (string2 == null) {
            ufuVar.t(10);
        } else {
            ufuVar.I(10, string2);
        }
        String areaType = b3vVar.getAreaType();
        if (areaType == null) {
            ufuVar.t(11);
        } else {
            ufuVar.I(11, areaType);
        }
        String stateName = b3vVar.getStateName();
        if (stateName == null) {
            ufuVar.t(12);
        } else {
            ufuVar.I(12, stateName);
        }
        String countryName = b3vVar.getCountryName();
        if (countryName == null) {
            ufuVar.t(13);
        } else {
            ufuVar.I(13, countryName);
        }
        String string3 = oebVar.toString(b3vVar.getReviewItem());
        if (string3 == null) {
            ufuVar.t(14);
        } else {
            ufuVar.I(14, string3);
        }
        String string4 = oebVar.toString(b3vVar.getSponsoredListInfo());
        if (string4 == null) {
            ufuVar.t(15);
        } else {
            ufuVar.I(15, string4);
        }
        String string5 = oebVar.toString(b3vVar.getExploreCollectionInfo());
        if (string5 == null) {
            ufuVar.t(16);
        } else {
            ufuVar.I(16, string5);
        }
    }
}
