package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zgq {
    public final String a;
    public final int b;
    public final Function0 c;

    public zgq(String str, int i, Function0 function0) {
        this.a = str;
        this.b = i;
        this.c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zgq)) {
            return false;
        }
        zgq zgqVar = (zgq) obj;
        return this.a.equals(zgqVar.a) && this.b == zgqVar.b && this.c.equals(zgqVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.b, "ClickableIcon(contentDescription=", this.a, ", icon=", ", onClicked=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
