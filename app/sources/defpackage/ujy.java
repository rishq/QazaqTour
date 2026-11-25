package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ujy {
    public static final ujy b = new ujy(0);
    public static final ujy c = new ujy(1);
    public static final ujy d = new ujy(2);
    public final int a;

    public ujy(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ujy) {
            return this.a == ((ujy) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        int i = this.a;
        if (i == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return u.o(new StringBuilder("TextDecoration["), ioi.b(62, ", ", arrayList, null), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}
