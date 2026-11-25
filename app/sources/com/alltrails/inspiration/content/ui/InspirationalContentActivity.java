package com.alltrails.inspiration.content.ui;

import android.os.Build;
import android.os.Bundle;
import defpackage.aqu;
import defpackage.bsg;
import defpackage.caz;
import defpackage.dsg;
import defpackage.duy;
import defpackage.dy9;
import defpackage.ejf;
import defpackage.f3y;
import defpackage.ftu;
import defpackage.g4y;
import defpackage.gh5;
import defpackage.jaa;
import defpackage.laz;
import defpackage.mg5;
import defpackage.mk1;
import defpackage.myh;
import defpackage.nqg;
import defpackage.ofy;
import defpackage.p61;
import defpackage.prg;
import defpackage.ps00;
import defpackage.qi9;
import defpackage.qog;
import defpackage.sj0;
import defpackage.tz0;
import defpackage.uqg;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.ve8;
import defpackage.x5;
import defpackage.zog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class InspirationalContentActivity extends mk1 implements ejf, ve8 {
    public static final /* synthetic */ int f = 0;
    public aqu c;
    public qi9 d;
    public final v2y e = myh.b(new x5(this, this, 28));

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        qi9 qi9Var = this.d;
        if (qi9Var != null) {
            return qi9Var;
        }
        Intrinsics.l("dispatchingAndroidInjector");
        throw null;
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        dy9.b(this, new f3y(0, 0, 0, new ftu((byte) 21)), 1);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        ut3.w0(this);
        super.onCreate(bundle);
        mg5.a(this, new gh5(true, -1525335768, new qog(this, (byte) 0)));
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void onPause() throws Exception {
        Long l;
        uqg uqgVar = (uqg) this.e.getValue();
        Object value = uqgVar.n.b.getValue();
        prg prgVar = value instanceof prg ? (prg) value : null;
        zog zogVar = prgVar != null ? prgVar.k : null;
        ps00 ps00Var = uqgVar.r;
        String strE6 = uqgVar.E6();
        String str = zogVar != null ? zogVar.b : null;
        Long l2 = 0L;
        caz cazVar = (caz) ps00Var.e;
        ofy ofyVar = (ofy) ps00Var.c;
        LinkedHashMap linkedHashMap = (LinkedHashMap) ps00Var.i;
        strE6.getClass();
        ((duy) ((g4y) ps00Var.d)).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l3 = (Long) ps00Var.g;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) ps00Var.f;
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            linkedHashMap.put(Integer.valueOf(iIntValue), Long.valueOf(((Number) linkedHashMap.getOrDefault(Integer.valueOf(iIntValue), l2)).longValue() + (jCurrentTimeMillis - ((Number) entry.getValue()).longValue())));
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            int iIntValue2 = ((Number) entry2.getKey()).intValue();
            long jLongValue = ((Number) entry2.getValue()).longValue() / 1000;
            if (iIntValue2 == 0 && ps00Var.a) {
                ofyVar.f(cazVar);
                try {
                    l = l2;
                    new laz(ofyVar, cazVar).a(new tz0(new bsg(Long.valueOf(jLongValue), str, strE6, l2, sj0.HeaderMedia)));
                    ofyVar.c(cazVar);
                } catch (Exception e) {
                    ofyVar.e(cazVar);
                    throw e;
                }
            } else {
                l = l2;
                nqg nqgVar = (nqg) ((Map) ps00Var.j).get(Integer.valueOf(iIntValue2));
                if (nqgVar != null) {
                    ofyVar.f(cazVar);
                    try {
                        new laz(ofyVar, cazVar).a(new tz0(new bsg(Long.valueOf(jLongValue), str, strE6, Long.valueOf(iIntValue2), ps00.y(nqgVar))));
                        ofyVar.c(cazVar);
                    } catch (Exception e2) {
                        ofyVar.e(cazVar);
                        throw e2;
                    }
                } else {
                    continue;
                }
            }
            l2 = l;
        }
        if (l3 != null) {
            long jLongValue2 = (jCurrentTimeMillis - l3.longValue()) / 1000;
            ofyVar.f(cazVar);
            try {
                new laz(ofyVar, cazVar).a(new tz0(new dsg(Long.valueOf(jLongValue2), str, strE6)));
                ofyVar.c(cazVar);
            } catch (Exception e3) {
                ofyVar.e(cazVar);
                throw e3;
            }
        }
        ps00Var.g = null;
        ps00Var.h = jaa.b;
        linkedHashMap2.clear();
        linkedHashMap.clear();
        ps00Var.a = false;
        super.onPause();
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        ps00 ps00Var = ((uqg) this.e.getValue()).r;
        ((duy) ((g4y) ps00Var.d)).getClass();
        ps00Var.g = Long.valueOf(System.currentTimeMillis());
        ps00Var.h = jaa.b;
        ((LinkedHashMap) ps00Var.f).clear();
        ((LinkedHashMap) ps00Var.i).clear();
    }
}
