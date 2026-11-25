package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gqv {
    public static final List j = Arrays.asList(1, 5, 3);
    public final ArrayList a;
    public final vu2 b;
    public final List c;
    public final List d;
    public final List e;
    public final cqv f;
    public final y74 g;
    public final int h;
    public final InputConfiguration i;

    public gqv(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, y74 y74Var, cqv cqvVar, InputConfiguration inputConfiguration, int i, vu2 vu2Var) {
        this.a = arrayList;
        this.c = Collections.unmodifiableList(arrayList2);
        this.d = Collections.unmodifiableList(arrayList3);
        this.e = Collections.unmodifiableList(arrayList4);
        this.f = cqvVar;
        this.g = y74Var;
        this.i = inputConfiguration;
        this.h = i;
        this.b = vu2Var;
    }

    public static gqv a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        zgl zglVarJ = zgl.j();
        ArrayList arrayList5 = new ArrayList();
        yhl yhlVarA = yhl.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        ebo eboVarI = ebo.i(zglVarJ);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        f6y f6yVar = f6y.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = yhlVarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new gqv(arrayList, arrayList2, arrayList3, arrayList4, new y74(arrayList6, eboVarI, -1, false, arrayList7, false, new f6y(arrayMap), null), null, null, 0, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        for (vu2 vu2Var : this.a) {
            arrayList.add(vu2Var.a);
            Iterator it = vu2Var.b.iterator();
            while (it.hasNext()) {
                arrayList.add((bt8) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
