package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class spj extends x0 {
    public final a8k d;
    public final List e;
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public spj(a8k a8kVar, String str, List list) {
        super(ph3.i, (byte) 11);
        a8kVar.getClass();
        list.getClass();
        str.getClass();
        this.d = a8kVar;
        this.e = list;
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof spj)) {
            return false;
        }
        spj spjVar = (spj) obj;
        return Intrinsics.f(this.d, spjVar.d) && Intrinsics.f(this.e, spjVar.e) && Intrinsics.f(this.f, spjVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.b(this.d.hashCode() * 31, 31, this.e);
    }

    @Override // defpackage.x0
    public final String toString() {
        StringBuilder sb = new StringBuilder("MapPhotos(selectedPhoto=");
        sb.append(this.d);
        sb.append(", photos=");
        sb.append(this.e);
        sb.append(", selectionKey=");
        return u.p(sb, this.f, ")");
    }
}
