package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kfw implements nuu {
    public final Object a;
    public final nnl b;
    public final List c;
    public final List d;
    public final gh5 e = new gh5(true, -322904035, new sau(this, (byte) 19));

    public kfw(Object obj, nnl nnlVar, List list) {
        this.a = obj;
        this.b = nnlVar;
        this.c = list;
        this.d = a.c(nnlVar);
    }

    @Override // defpackage.nuu
    public final List b() {
        return this.d;
    }

    @Override // defpackage.nuu
    public final List c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kfw.class == obj.getClass()) {
            kfw kfwVar = (kfw) obj;
            if (Intrinsics.f(this.a, kfwVar.a) && Intrinsics.f(this.b, kfwVar.b) && Intrinsics.f(this.c, kfwVar.c) && Intrinsics.f(this.d, kfwVar.d)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.nuu
    public final gh5 getContent() {
        return this.e;
    }

    @Override // defpackage.nuu
    public final Object getKey() {
        return this.a;
    }

    public final int hashCode() {
        return (this.d.hashCode() * 31) + (this.c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SinglePaneScene(key=");
        sb.append(this.a);
        sb.append(", entry=");
        sb.append(this.b);
        sb.append(", previousEntries=");
        sb.append(this.c);
        sb.append(", entries=");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.d, sb);
    }
}
