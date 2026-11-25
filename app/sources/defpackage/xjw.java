package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class xjw {
    public static final List a = iz4.j(new wjw(21, "#ADFF2F"), new wjw(24, "#FFFF00"), new wjw(28, "#FFA500"), new wjw(30, "#FF4500"), new wjw(35, "#DC0000"), new wjw(41, "#800080"), new wjw(51, "#0000FF"), new wjw(61, "#000000"));

    public static pho a() {
        List list = a;
        byte b = ((wjw) CollectionsKt.U(list)).a;
        int i = ((wjw) CollectionsKt.d0(list)).a - b;
        qlo qloVar = qlo.SlopeAngleOverlay;
        List<wjw> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (wjw wjwVar : list2) {
            arrayList.add(new d05(wjwVar.b, (wjwVar.a - b) / i));
        }
        return new pho(qloVar, arrayList, new n3f(iyi.O(b, i, list), iyi.O(b, i, list)), 1426063359);
    }
}
