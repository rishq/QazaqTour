package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m9c {
    public final Object a;
    public final gh5 b;

    public m9c(how howVar, gh5 gh5Var) {
        this.a = howVar;
        this.b = gh5Var;
    }

    public final Object a() {
        return this.a;
    }

    public final y3e b() {
        return this.b;
    }

    public final Object c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m9c) {
            m9c m9cVar = (m9c) obj;
            return Intrinsics.f(this.a, m9cVar.a) && this.b == m9cVar.b;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.a + ", transition=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
