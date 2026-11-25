package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t6y implements sy0, xa0 {
    public final String a;

    public t6y(String str) {
        this.a = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        u.C(this.a, "activity id", linkedHashMapW);
        gb0Var.b("tagalong add pet tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TagalongAddPetTapped : ", d6e.w("activity_id", this.a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t6y) && this.a.equals(((t6y) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("TagalongAddPetTappedEvent(activity_id=", this.a, ")");
    }
}
