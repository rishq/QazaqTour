package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class anp implements jnp {
    public final gnp a;
    public final ArrayList b;

    public anp(ArrayList arrayList) {
        gnp gnpVar = gnp.Contact;
        gnpVar.getClass();
        this.a = gnpVar;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof anp)) {
            return false;
        }
        anp anpVar = (anp) obj;
        return this.a == anpVar.a && this.b.equals(anpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Contact(sectionType=" + this.a + ", links=" + this.b + ")";
    }
}
