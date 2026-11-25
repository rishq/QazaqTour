package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class iv30 implements s340 {
    public final ArrayList a;

    public iv30(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((hv30) arrayList.get(0)).b;
            for (int i = 1; i < arrayList.size(); i++) {
                if (((hv30) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                }
                j = ((hv30) arrayList.get(i)).b;
            }
        }
        i150.d(!z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iv30.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((iv30) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.a.toString());
    }

    @Override // defpackage.s340
    public final /* synthetic */ void a(p18 p18Var) {
    }
}
