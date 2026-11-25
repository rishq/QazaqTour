package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aar implements sy0, xa0 {
    public final ArrayList a;

    public aar(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((mo0) it.next()).getAnalyticsValue());
        }
        rr4.D(arrayList2, linkedHashMapW, "completed tutorials");
        gb0Var.b("pro onboarding profile menu feature cta tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ProOnboardingProfileMenuFeatureCTATapped : ", rjk.b(new Pair("completed_tutorials", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aar) && this.a.equals(((aar) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return coi.j("ProOnboardingProfileMenuFeatureCTATappedEvent(completed_tutorials=", ")", this.a);
    }
}
