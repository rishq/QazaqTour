package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vx30 {
    public final Uri a;
    public final o160 b;

    static {
        int i = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
    }

    public vx30(Uri uri, o160 o160Var) {
        List list = Collections.EMPTY_LIST;
        this.a = uri;
        ArrayList arrayList = x540.a;
        this.b = o160Var;
        m160 m160Var = o160.c;
        v060.a(4, "initialCapacity");
        Object[] objArr = new Object[4];
        if (o160Var.size() <= 0) {
            o160.s(0, objArr);
        } else {
            o160Var.get(0).getClass();
            rbc.f();
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vx30)) {
            return false;
        }
        vx30 vx30Var = (vx30) obj;
        if (!this.a.equals(vx30Var.a)) {
            return false;
        }
        int i = vi50.a;
        Object obj2 = Collections.EMPTY_LIST;
        if (!obj2.equals(obj2) || !this.b.equals(vx30Var.b)) {
            return false;
        }
        Object obj3 = -9223372036854775807L;
        return obj3.equals(obj3);
    }

    public final int hashCode() {
        return (int) ((((long) ((this.b.hashCode() + fbu.b(this.a.hashCode() * 923521, 961, Collections.EMPTY_LIST)) * 31)) * 31) - Long.MAX_VALUE);
    }
}
