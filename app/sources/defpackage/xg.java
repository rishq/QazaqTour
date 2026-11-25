package defpackage;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xg implements zg {
    public final String a;

    public xg(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.zg
    public final Object a(Context context) {
        context.getClass();
        return new File(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xg) && Intrinsics.f(this.a, ((xg) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return d6e.B("Local(path=", this.a, ", cacheKey=null)");
    }
}
