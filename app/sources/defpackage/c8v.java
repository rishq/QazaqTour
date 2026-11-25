package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c8v {
    public final f8v a;
    public final q9v b;
    public final fp9 c;
    public final gh5 d;
    public final LinkedHashMap e;

    public c8v(f8v f8vVar, q9v q9vVar, fp9 fp9Var, gh5 gh5Var) {
        f8vVar.getClass();
        q9vVar.getClass();
        this.a = f8vVar;
        this.b = q9vVar;
        this.c = fp9Var;
        this.d = gh5Var;
        this.e = new LinkedHashMap();
    }

    public final f8v a(f7w f7wVar) {
        Object obj;
        f7wVar.getClass();
        f8v f8vVarH = vzd.H(f7wVar);
        Set setKeySet = this.e.keySet();
        setKeySet.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : setKeySet) {
            if (((f8v) obj2).getOrder$infra_ui_denali() <= f8vVarH.getOrder$infra_ui_denali()) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int order$infra_ui_denali = ((f8v) next).getOrder$infra_ui_denali();
                do {
                    Object next2 = it.next();
                    int order$infra_ui_denali2 = ((f8v) next2).getOrder$infra_ui_denali();
                    if (order$infra_ui_denali < order$infra_ui_denali2) {
                        next = next2;
                        order$infra_ui_denali = order$infra_ui_denali2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (f8v) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c8v) {
            c8v c8vVar = (c8v) obj;
            return this.a == c8vVar.a && Intrinsics.f(this.b, c8vVar.b) && Intrinsics.f(this.c, c8vVar.c) && this.d == c8vVar.d;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        fp9 fp9Var = this.c;
        return this.d.hashCode() + ((iHashCode + (fp9Var == null ? 0 : Float.hashCode(fp9Var.b))) * 31);
    }

    public final String toString() {
        return "Section(breakpoint=" + this.a + ", mode=" + this.b + ", maxHeight=" + this.c + ", content=" + this.d + ")";
    }
}
