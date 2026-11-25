package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d9v implements f9v {
    public final tfg a;

    public d9v(tfg tfgVar) {
        this.a = tfgVar;
    }

    @Override // defpackage.f9v
    public final boolean a(String str) {
        List list = this.a.b;
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.L(((c9v) it.next()).a, str, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d9v) && this.a.equals(((d9v) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.a, "ButtonRow(buttons=", ")");
    }
}
