package defpackage;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eua extends wcg {
    public final Drawable a;
    public final rcg b;
    public final Throwable c;

    public eua(Drawable drawable, rcg rcgVar, Throwable th) {
        this.a = drawable;
        this.b = rcgVar;
        this.c = th;
    }

    @Override // defpackage.wcg
    public final Drawable a() {
        return this.a;
    }

    @Override // defpackage.wcg
    public final rcg b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eua)) {
            return false;
        }
        eua euaVar = (eua) obj;
        return Intrinsics.f(this.a, euaVar.a) && Intrinsics.f(this.b, euaVar.b) && this.c.equals(euaVar.c);
    }

    public final int hashCode() {
        Drawable drawable = this.a;
        int iHashCode = drawable != null ? drawable.hashCode() : 0;
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }
}
