package defpackage;

import android.graphics.drawable.Drawable;
import coil.memory.MemoryCache$Key;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rox extends wcg {
    public final Drawable a;
    public final rcg b;
    public final b98 c;
    public final MemoryCache$Key d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public rox(Drawable drawable, rcg rcgVar, b98 b98Var, MemoryCache$Key memoryCache$Key, String str, boolean z, boolean z2) {
        this.a = drawable;
        this.b = rcgVar;
        this.c = b98Var;
        this.d = memoryCache$Key;
        this.e = str;
        this.f = z;
        this.g = z2;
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
        if (!(obj instanceof rox)) {
            return false;
        }
        rox roxVar = (rox) obj;
        return Intrinsics.f(this.a, roxVar.a) && Intrinsics.f(this.b, roxVar.b) && this.c == roxVar.c && Intrinsics.f(this.d, roxVar.d) && Intrinsics.f(this.e, roxVar.e) && this.f == roxVar.f && this.g == roxVar.g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        MemoryCache$Key memoryCache$Key = this.d;
        int iHashCode2 = (iHashCode + (memoryCache$Key != null ? memoryCache$Key.hashCode() : 0)) * 31;
        String str = this.e;
        return Boolean.hashCode(this.g) + jg3.b((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f);
    }
}
