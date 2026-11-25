package com.alltrails.shared.privacy.level.domain.android;

import com.alltrails.alltrails.community.service.privacy.PrivacyPreferenceType;
import defpackage.a7r;
import defpackage.am8;
import defpackage.bm8;
import defpackage.cm8;
import defpackage.d7r;
import defpackage.i1f;
import defpackage.iz4;
import defpackage.k530;
import defpackage.ko8;
import defpackage.le;
import defpackage.lo8;
import defpackage.mjg;
import defpackage.mo8;
import defpackage.njg;
import defpackage.no8;
import defpackage.oe30;
import defpackage.of5;
import defpackage.ojg;
import defpackage.pf5;
import defpackage.pjg;
import defpackage.qe30;
import defpackage.qjg;
import defpackage.re30;
import defpackage.rf5;
import defpackage.rjg;
import defpackage.sf5;
import defpackage.sis;
import defpackage.sjg;
import defpackage.t7r;
import defpackage.tis;
import defpackage.tjg;
import defpackage.tpd;
import defpackage.uis;
import defpackage.ujg;
import defpackage.upd;
import defpackage.vei;
import defpackage.vjg;
import defpackage.w7r;
import defpackage.ys8;
import defpackage.zs8;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final w7r a;
    public static final w7r b;
    public static final w7r c;
    public static final w7r d;
    public static final w7r e;
    public static final w7r f;
    public static final w7r g;
    public static final w7r h;

    static {
        pf5 pf5Var = pf5.h;
        List listJ = iz4.j(tpd.e, upd.e);
        le leVar = le.i;
        a7r a7rVar = a7r.d;
        a = new w7r(pf5Var, listJ, leVar, a7rVar);
        b = new w7r(pf5.m, iz4.j(re30.e, oe30.e, qe30.e), le.n, a7rVar);
        c = new w7r(pf5.d, iz4.j(sf5.e, of5.e, rf5.e), le.e, a7rVar);
        d = new w7r(pf5.l, iz4.j(uis.e, sis.e, tis.e), le.d, a7rVar);
        e = new w7r(pf5.k, iz4.j(vjg.e, tjg.e, ujg.e), le.m, a7rVar);
        f = new w7r(pf5.e, iz4.j(cm8.e, am8.e, bm8.e), le.f, a7rVar);
        g = new w7r(pf5.i, iz4.j(ojg.e, njg.e, mjg.e), le.j, a7rVar);
        h = new w7r(pf5.g, iz4.j(zs8.e, ys8.e), le.h, a7rVar);
    }

    public static w7r a(PrivacyPreferenceType privacyPreferenceType, PrivacyPreferenceChooserConfiguration privacyPreferenceChooserConfiguration) {
        le leVar;
        privacyPreferenceType.getClass();
        if (privacyPreferenceType instanceof PrivacyPreferenceType.CommunityFollowerRequests) {
            return a;
        }
        if (privacyPreferenceType instanceof PrivacyPreferenceType.YourCommunity) {
            return b;
        }
        if (privacyPreferenceType instanceof PrivacyPreferenceType.CompletedTrailsDefault) {
            return c;
        }
        if (privacyPreferenceType instanceof PrivacyPreferenceType.RecordingsDefault) {
            return d;
        }
        if (privacyPreferenceType instanceof PrivacyPreferenceType.MapsDefault) {
            return f;
        }
        if (privacyPreferenceType instanceof PrivacyPreferenceType.ListsDefault) {
            pf5 pf5Var = pf5.f;
            vei veiVarB = kotlin.collections.a.b();
            veiVarB.add(no8.e);
            veiVarB.add(mo8.e);
            veiVarB.add(lo8.e);
            return new w7r(pf5Var, kotlin.collections.a.a(veiVarB), le.g, ko8.d);
        }
        if (privacyPreferenceType instanceof PrivacyPreferenceType.WaypointsDefault) {
            return h;
        }
        if (!(privacyPreferenceType instanceof PrivacyPreferenceType.List) && !(privacyPreferenceType instanceof PrivacyPreferenceType.FavoritesList)) {
            if (privacyPreferenceType instanceof PrivacyPreferenceType.Recording) {
                return e;
            }
            if (privacyPreferenceType instanceof PrivacyPreferenceType.Map) {
                return g;
            }
            i1f.w("The privacy preference type: ", privacyPreferenceType, " doesn't have a defined UI config.");
            return null;
        }
        PrivacyPreferenceChooserConfiguration.List list = privacyPreferenceChooserConfiguration instanceof PrivacyPreferenceChooserConfiguration.List ? (PrivacyPreferenceChooserConfiguration.List) privacyPreferenceChooserConfiguration : null;
        boolean z = list != null ? list.f : false;
        t7r t7rVar = list != null ? list.e : t7r.Apply;
        pf5 pf5Var2 = pf5.j;
        vei veiVarB2 = kotlin.collections.a.b();
        veiVarB2.add(sjg.e);
        if (!z) {
            veiVarB2.add(qjg.e);
        }
        if (z) {
            veiVarB2.add(pjg.e);
        } else {
            veiVarB2.add(rjg.e);
        }
        vei veiVarA = kotlin.collections.a.a(veiVarB2);
        int i = d7r.a[t7rVar.ordinal()];
        if (i == 1) {
            leVar = le.l;
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            leVar = le.k;
        }
        return new w7r(pf5Var2, veiVarA, leVar, a7r.d);
    }
}
