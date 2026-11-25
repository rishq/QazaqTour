package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lwro;", "Lw7l;", "Lzro;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class wro extends w7l {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final Function1 g;

    public wro(float f, float f2, float f3, float f4, Function1 function1) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = function1;
        boolean z = true;
        boolean z2 = (f >= 0.0f || Float.isNaN(f)) & (f2 >= 0.0f || Float.isNaN(f2)) & (f3 >= 0.0f || Float.isNaN(f3));
        if (f4 < 0.0f && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            emg.a("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        wro wroVar = obj instanceof wro ? (wro) obj : null;
        return wroVar != null && fp9.b(this.c, wroVar.c) && fp9.b(this.d, wroVar.d) && fp9.b(this.e, wroVar.e) && fp9.b(this.f, wroVar.f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + h18.b(h18.b(h18.b(Float.hashCode(this.c) * 31, this.d, 31), this.e, 31), this.f, 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        zro zroVar = new zro();
        zroVar.p = this.c;
        zroVar.q = this.d;
        zroVar.r = this.e;
        zroVar.s = this.f;
        zroVar.t = true;
        return zroVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        this.g.invoke(logVar);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        zro zroVar = (zro) n7lVar;
        zroVar.p = this.c;
        zroVar.q = this.d;
        zroVar.r = this.e;
        zroVar.s = this.f;
        zroVar.t = true;
    }
}
