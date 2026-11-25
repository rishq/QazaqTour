package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bt2 extends y6c {
    public final Integer a;

    public bt2(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y6c)) {
            return false;
        }
        Integer num = this.a;
        bt2 bt2Var = (bt2) ((y6c) obj);
        if (num == null) {
            return bt2Var.a == null;
        }
        return num.equals(bt2Var.a);
    }

    public final int hashCode() {
        Integer num = this.a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return jwo.l(new StringBuilder("ExternalPRequestContext{originAssociatedProductId="), this.a, "}");
    }
}
