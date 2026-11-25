package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class see {
    public static final /* synthetic */ see a = new see();
    public static final List b;
    public static final ArrayList c;

    static {
        List listJ = iz4.j(lee.b, nee.b, oee.b, xee.b, zee.b, afe.b, ffe.b, lfe.b, ife.b, jfe.b, ufe.b, age.b, ofe.b, nfe.b, bfe.b, xfe.b, rfe.b, ree.b, zfe.b, qfe.b, yee.b, kfe.b, cfe.b, efe.b, tfe.b, mfe.b, vee.b, uee.b, dfe.b, yfe.b, pfe.b, gfe.b, wee.b);
        List listJ2 = iz4.j(mee.b, tee.b);
        b = listJ2;
        c = CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(listJ, listJ2), iz4.j(hfe.b, wfe.b)), a.c(qee.b));
    }

    public static bge a(String str) {
        Object next;
        str.getClass();
        Iterator it = c.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((bge) next).getSerializedName().equals(str)) {
                return (bge) next;
            }
        }
        next = null;
        return (bge) next;
    }

    public final egh serializer() {
        return cge.a;
    }
}
