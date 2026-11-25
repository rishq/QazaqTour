package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n1z implements f9v {
    public final String a;
    public final w8g b;
    public final Function0 c;
    public final List d;

    public n1z(String str, w8g w8gVar, Function0 function0, List list) {
        str.getClass();
        function0.getClass();
        list.getClass();
        this.a = str;
        this.b = w8gVar;
        this.c = function0;
        this.d = list;
    }

    @Override // defpackage.f9v
    public final boolean a(String str) {
        Object next;
        if (!StringsKt.L(this.a, str, true)) {
            Iterator it = this.d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.L((String) next, str, true));
            if (((String) next) == null) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n1z) {
            n1z n1zVar = (n1z) obj;
            if (Intrinsics.f(this.a, n1zVar.a) && this.b == n1zVar.b && Intrinsics.f(this.c, n1zVar.c) && Intrinsics.f(this.d, n1zVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ToolboxButton(text=" + this.a + ", icon=" + this.b + ", onClick=" + this.c + ", additionalSearchTerms=" + this.d + ")";
    }
}
