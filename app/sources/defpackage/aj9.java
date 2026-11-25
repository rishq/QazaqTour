package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aj9 implements rhw {
    public final Context b;

    public aj9(Context context) {
        this.b = context;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aj9) {
            return Intrinsics.f(this.b, ((aj9) obj).b);
        }
        return false;
    }

    @Override // defpackage.rhw
    public final Object g(t1s t1sVar) {
        DisplayMetrics displayMetrics = this.b.getResources().getDisplayMetrics();
        cg9 cg9Var = new cg9(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        return new dhw(cg9Var, cg9Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
