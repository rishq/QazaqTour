package co.datadome.sdk;

import defpackage.n5g;
import defpackage.pjf;
import defpackage.rj30;
import defpackage.ul6;
import defpackage.vl6;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements vl6 {
    public final vl6 b;
    public final DataDomeSDK.Builder c;

    public b(vl6 vl6Var, DataDomeSDK.Builder builder) {
        this.b = vl6Var;
        this.c = builder;
    }

    @Override // defpackage.vl6
    public final void g(n5g n5gVar, List list) {
        rj30.a("saveFromResponse cookies: " + list);
        this.b.g(n5gVar, list);
    }

    @Override // defpackage.vl6
    public final List k(n5g n5gVar) {
        List listK = this.b.k(n5gVar);
        String strQ = this.c.q();
        Pattern pattern = ul6.j;
        ul6 ul6VarM = pjf.M(n5gVar, strQ);
        if (ul6VarM != null) {
            ArrayList arrayList = new ArrayList(listK);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((ul6) arrayList.get(i)).a.equals("datadome")) {
                    rj30.a("removing old DataDome cookie " + ((ul6) arrayList.get(i)).b + " from DataDomeCookieJar");
                    arrayList.remove(i);
                    break;
                }
            }
            arrayList.add(ul6VarM);
            listK = arrayList;
        }
        rj30.a("loadForRequest cookies: " + listK);
        return listK;
    }
}
