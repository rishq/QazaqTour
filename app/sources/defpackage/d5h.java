package defpackage;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class d5h {
    public static final Map a = sjk.e(new Pair("PACKAGE", EnumSet.noneOf(umh.class)), new Pair("TYPE", EnumSet.of(umh.CLASS, umh.FILE)), new Pair("ANNOTATION_TYPE", EnumSet.of(umh.ANNOTATION_CLASS)), new Pair("TYPE_PARAMETER", EnumSet.of(umh.TYPE_PARAMETER)), new Pair("FIELD", EnumSet.of(umh.FIELD)), new Pair("LOCAL_VARIABLE", EnumSet.of(umh.LOCAL_VARIABLE)), new Pair("PARAMETER", EnumSet.of(umh.VALUE_PARAMETER)), new Pair("CONSTRUCTOR", EnumSet.of(umh.CONSTRUCTOR)), new Pair("METHOD", EnumSet.of(umh.FUNCTION, umh.PROPERTY_GETTER, umh.PROPERTY_SETTER)), new Pair("TYPE_USE", EnumSet.of(umh.TYPE)));
    public static final Map b = sjk.e(new Pair("RUNTIME", smh.RUNTIME), new Pair("CLASS", smh.BINARY), new Pair("SOURCE", smh.SOURCE));

    public static p52 a(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof qns) {
                arrayList.add(obj);
            }
        }
        ArrayList<umh> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) a.get(ckl.e(((qns) it.next()).b.name()).b());
            if (iterable == null) {
                iterable = jaa.b;
            }
            oz4.w(arrayList2, iterable);
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        for (umh umhVar : arrayList2) {
            evd evdVar = j2x.u;
            evdVar.getClass();
            arrayList3.add(new fsa(new jn4(evdVar.b(), evdVar.a.g()), ckl.e(umhVar.name())));
        }
        return new p52(arrayList3, x4h.d);
    }
}
