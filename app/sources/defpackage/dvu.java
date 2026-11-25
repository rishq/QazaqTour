package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dvu {
    public final ArrayList a;
    public final ArrayList b;
    public final nuu c;
    public final ArrayList d;

    public dvu(ArrayList arrayList, ArrayList arrayList2, nuu nuuVar, ArrayList arrayList3) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = nuuVar;
        this.d = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dvu.class != obj.getClass()) {
            return false;
        }
        dvu dvuVar = (dvu) obj;
        return this.a.equals(dvuVar.a) && this.b.equals(dvuVar.b) && Intrinsics.f(this.c, dvuVar.c) && this.d.equals(dvuVar.d);
    }

    public final int hashCode() {
        return (this.d.hashCode() * 31) + (this.c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SceneState(entries=" + this.a + ", overlayScenes=" + this.b + ", currentScene=" + this.c + ", previousScenes=" + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
