package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wf9 {
    public static final wf9 c;
    public final Map a;
    public final List b;

    static {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        c = new wf9(aaaVar, y9a.b);
    }

    public wf9(Map map, List list) {
        list.getClass();
        this.a = map;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf9)) {
            return false;
        }
        wf9 wf9Var = (wf9) obj;
        return this.a.equals(wf9Var.a) && Intrinsics.f(this.b, wf9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DifficultyReasons(difficultiesToReasons=" + this.a + ", allDifficultyReasons=" + this.b + ")";
    }
}
