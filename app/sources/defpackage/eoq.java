package defpackage;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eoq implements foq {
    public final tfg a;

    public eoq(tfg tfgVar) {
        tfgVar.getClass();
        this.a = tfgVar;
    }

    public final boolean a() {
        tfg<qnq> tfgVar = this.a;
        if (tfgVar != null && tfgVar.isEmpty()) {
            return false;
        }
        for (qnq qnqVar : tfgVar) {
            if ((qnqVar instanceof inq) && ((inq) qnqVar).c != null) {
                return true;
            }
        }
        return false;
    }

    public final mnq b() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            if (obj instanceof mnq) {
                arrayList.add(obj);
            }
        }
        return (mnq) CollectionsKt.firstOrNull(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eoq) && Intrinsics.f(this.a, ((eoq) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.a, "Ready(sections=", ")");
    }
}
