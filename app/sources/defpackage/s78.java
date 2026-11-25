package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s78 implements kgz {
    public final v78 a;

    public s78(v78 v78Var) {
        this.a = v78Var;
    }

    @Override // defpackage.kgz
    public final ArrayList a(long j) {
        jgz jgzVar = this.a.g;
        jgzVar.getClass();
        osx osxVar = new osx("trail_attributes");
        osxVar.b = jgz.b;
        String[] strArr = {String.valueOf(j)};
        osxVar.c = "EXISTS ( SELECT 1 FROM trail_x_attributes WHERE trail_x_attributes.attribute_id = trail_attributes._id AND trail_x_attributes.trail_canonical_id = ?)";
        osxVar.d = strArr;
        ArrayList arrayListB = jgz.b(jgzVar.a.o(osxVar.a()));
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            ggz ggzVarQ = c88.q((igz) it.next());
            if (ggzVarQ != null) {
                arrayList.add(ggzVarQ);
            }
        }
        return arrayList;
    }
}
