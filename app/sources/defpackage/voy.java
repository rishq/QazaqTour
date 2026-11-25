package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class voy extends cpy {
    public final int a;
    public final cpy[] b;

    public voy(int i, cpy... cpyVarArr) {
        this.a = i;
        this.b = cpyVarArr;
    }

    public final cpy[] d() {
        return this.b;
    }

    public final int e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!voy.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        voy voyVar = (voy) obj;
        return this.a == voyVar.a && Arrays.equals(this.b, voyVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.a * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.b);
        string.getClass();
        return "HtmlFormatted(res=" + this.a + ", args=" + string + ")";
    }
}
