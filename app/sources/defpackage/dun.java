package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dun implements eun {
    public final String a;

    public dun(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dun) && Intrinsics.f(this.a, ((dun) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.observation_safety_show_original) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return jwo.j(R.string.observation_safety_show_original, "Translated(description=", this.a, ", buttonLabel=", ")");
    }
}
