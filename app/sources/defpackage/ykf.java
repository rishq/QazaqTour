package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ykf implements alf {
    public final cpy a;
    public final riy b;
    public final int c;

    public ykf(cpy cpyVar, riy riyVar, int i) {
        cpyVar.getClass();
        riyVar.getClass();
        this.a = cpyVar;
        this.b = riyVar;
        this.c = i;
    }

    @Override // defpackage.alf
    public final int a() {
        return this.c;
    }

    @Override // defpackage.alf
    public final riy b() {
        return this.b;
    }

    @Override // defpackage.alf
    public final float c() {
        return 88.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykf)) {
            return false;
        }
        ykf ykfVar = (ykf) obj;
        return Intrinsics.f(this.a, ykfVar.a) && this.b == ykfVar.b && this.c == ykfVar.c;
    }

    @Override // defpackage.alf
    public final cpy getTitle() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String strE = pny.e(this.c);
        StringBuilder sb = new StringBuilder("SmallSize(title=");
        sb.append(this.a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", textOverflow=");
        return u.p(sb, strE, ")");
    }
}
