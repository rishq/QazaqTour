package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ll5 implements qro {
    public final List a;
    public final String b;

    public ll5(List list, String str) {
        list.getClass();
        this.a = list;
        this.b = str;
        list.size();
        CollectionsKt.Q0(list).size();
    }

    @Override // defpackage.qro
    public final boolean a(evd evdVar) {
        evdVar.getClass();
        List list = this.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!cn1.U((qro) it.next(), evdVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.qro
    public final List b(evd evdVar) {
        evdVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            cn1.E((qro) it.next(), evdVar, arrayList);
        }
        return CollectionsKt.M0(arrayList);
    }

    @Override // defpackage.qro
    public final void c(evd evdVar, ArrayList arrayList) {
        evdVar.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            cn1.E((qro) it.next(), evdVar, arrayList);
        }
    }

    @Override // defpackage.qro
    public final Collection j(evd evdVar, Function1 function1) {
        evdVar.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((qro) it.next()).j(evdVar, function1));
        }
        return hashSet;
    }

    public final String toString() {
        return this.b;
    }
}
