package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zbj {
    public final Object a;
    public final Function0 b;

    public zbj(Object obj, Function0 function0) {
        this.a = obj;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zbj.class == obj.getClass() && this.a.equals(((zbj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
