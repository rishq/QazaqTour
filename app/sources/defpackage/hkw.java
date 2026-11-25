package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hkw implements e2l {
    public final ArrayList a;

    public hkw(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((gkw) arrayList.get(0)).b;
            for (int i = 1; i < arrayList.size(); i++) {
                if (((gkw) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                }
                j = ((gkw) arrayList.get(i)).b;
            }
        }
        ln1.w(!z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hkw.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((hkw) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }
}
