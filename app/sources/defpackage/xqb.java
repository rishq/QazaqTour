package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xqb extends yqb {
    public final Integer d;
    public final Integer e;
    public final Integer f;

    public xqb(Integer num, Integer num2, Integer num3) {
        super(null, null, null);
        this.d = num;
        this.e = num2;
        this.f = num3;
    }

    @Override // defpackage.yqb
    public final Integer a() {
        return this.e;
    }

    @Override // defpackage.yqb
    public final Integer b() {
        return this.f;
    }

    @Override // defpackage.yqb
    public final Integer c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xqb)) {
            return false;
        }
        xqb xqbVar = (xqb) obj;
        return Intrinsics.f(this.d, xqbVar.d) && Intrinsics.f(this.e, xqbVar.e) && Intrinsics.f(this.f, xqbVar.f);
    }

    public final int hashCode() {
        Integer num = this.d;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.e;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UnconstrainedRecordTypeLimits(trail=");
        sb.append(this.d);
        sb.append(", area=");
        sb.append(this.e);
        sb.append(", poi=");
        return jwo.l(sb, this.f, ")");
    }

    public /* synthetic */ xqb() {
        this(null, null, null);
    }
}
