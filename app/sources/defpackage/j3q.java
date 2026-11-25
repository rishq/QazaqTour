package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j3q {
    public CharSequence a;
    public String b;
    public String c;
    public boolean d;
    public boolean e;

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof j3q)) {
            return false;
        }
        j3q j3qVar = (j3q) obj;
        String str = this.c;
        String str2 = j3qVar.c;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.a), Objects.toString(j3qVar.a)) && Objects.equals(this.b, j3qVar.b) && Boolean.valueOf(this.d).equals(Boolean.valueOf(j3qVar.d)) && Boolean.valueOf(this.e).equals(Boolean.valueOf(j3qVar.e));
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.c;
        return str != null ? str.hashCode() : Objects.hash(this.a, this.b, Boolean.valueOf(this.d), Boolean.valueOf(this.e));
    }
}
