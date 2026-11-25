package defpackage;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dfz {
    public HashSet a;

    public final boolean a(String str) {
        return !this.a.contains(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dfz.class.equals(obj.getClass())) {
            return ((dfz) obj).a.equals(this.a);
        }
        return false;
    }
}
