package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s7r {
    public final a a;
    public final List b;

    public s7r(a aVar, List list) {
        aVar.getClass();
        list.getClass();
        this.a = aVar;
        this.b = list;
    }

    public final a a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s7r)) {
            return false;
        }
        s7r s7rVar = (s7r) obj;
        return Intrinsics.f(this.a, s7rVar.a) && Intrinsics.f(this.b, s7rVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PrivacyPreferenceOptions(currentLevel=" + this.a + ", levels=" + this.b + ")";
    }
}
