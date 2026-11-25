package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c720 {
    public final ArrayList a;

    public c720(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final ArrayList a(int i) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            if (i == ((a720) obj).b) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ArrayList b(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            a720 a720Var = (a720) obj;
            if (i == a720Var.b && i2 == a720Var.c) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c720) && this.a.equals(((c720) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return coi.j("UserStats(stats=", ")", this.a);
    }
}
