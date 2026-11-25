package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ojr {
    public final String a;
    public final Map b;
    public final k9p c;
    public final List d;

    public ojr(String str, Map map, k9p k9pVar, List list) {
        str.getClass();
        map.getClass();
        this.a = str;
        this.b = map;
        this.c = k9pVar;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ojr)) {
            return false;
        }
        ojr ojrVar = (ojr) obj;
        return Intrinsics.f(this.a, ojrVar.a) && Intrinsics.f(this.b, ojrVar.b) && this.c.equals(ojrVar.c) && this.d.equals(ojrVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + yjx.a(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "PromptRequest(layerUid=" + this.a + ", mapLayerDownload=" + this.b + ", park=" + this.c + ", areas=" + this.d + ")";
    }
}
