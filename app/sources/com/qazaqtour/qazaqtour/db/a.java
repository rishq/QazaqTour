package com.qazaqtour.qazaqtour.db;

import com.google.gson.Gson;
import defpackage.cn1;
import defpackage.db1;
import defpackage.e1r;
import defpackage.e42;
import defpackage.ggz;
import defpackage.hvp;
import defpackage.j0b;
import defpackage.ln1;
import defpackage.pi9;
import defpackage.qgn;
import defpackage.qin;
import defpackage.rr4;
import defpackage.um2;
import defpackage.v78;
import defpackage.vo6;
import defpackage.vz;
import defpackage.w52;
import defpackage.y;
import defpackage.yf10;
import defpackage.yn8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final e1r a;
    public final Gson b;
    public final v78 c;

    static {
        new MetadataUpdater$Companion(null);
    }

    public a(e1r e1rVar, Gson gson, v78 v78Var) {
        this.a = e1rVar;
        this.b = gson;
        this.c = v78Var;
    }

    public final void a(MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr, ggz.b bVar) {
        ArrayList arrayList = new ArrayList(this.c.getAllTrailAttributeUidsExceptDefault(bVar.getDbValue()));
        ArrayList arrayList2 = new ArrayList();
        hvp hvpVar = new hvp("MetadataUpdater", rr4.l("processAttributes: ", bVar.name()));
        hvpVar.e(metadataUpdater$UidNameItemArr.length + " attributes found in preload");
        cn1.k0(new qin(qgn.t(w52.r(metadataUpdater$UidNameItemArr)), new e42(new db1(bVar, this, arrayList2, hvpVar, (byte) 1), (byte) 23), (byte) 0), new um2(arrayList, bVar, (byte) 12), null, new j0b((byte) 15), 2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            ggz ggzVar = (ggz) obj;
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ggz ggzVar2 = (ggz) it.next();
                        if (Intrinsics.f(ggzVar2.getUid(), ggzVar.getUid()) && ggzVar2.getAttributeType() == ggzVar.getAttributeType()) {
                            break;
                        }
                    }
                }
            }
            arrayList3.add(obj);
        }
        hvpVar.e("Deactivating " + arrayList3.size() + " attributes of type " + bVar);
        cn1.k0(new qin(qgn.t(arrayList3), new e42(new um2(this, hvpVar), (byte) 24), (byte) 0), new vz(bVar, (byte) 17), null, new j0b((byte) 16), 2);
        hvpVar.b("");
    }

    public final void b(MetadataUpdater$MetadataCountry[] metadataUpdater$MetadataCountryArr) {
        y.e("MetadataUpdater", "Found " + metadataUpdater$MetadataCountryArr.length + " countries to update");
        List list = (List) new qin(qgn.t(w52.r(metadataUpdater$MetadataCountryArr)), new e42(new j0b((byte) 14), (byte) 22), (byte) 0).I().d();
        list.getClass();
        this.c.checkCountriesExist(list);
    }

    public final Object c(yf10 yf10Var) {
        pi9 pi9Var = pi9.a;
        Object objK0 = ln1.K0(yn8.b, new MetadataUpdater$update$2(this, null), yf10Var);
        return objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
    }
}
