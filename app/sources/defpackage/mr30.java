package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mr30 {
    public final String a;
    public final String b;

    static {
        int i = vi50.a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public mr30(String str, String str2) {
        this.a = vi50.a(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mr30.class == obj.getClass()) {
            mr30 mr30Var = (mr30) obj;
            String str = mr30Var.a;
            int i = vi50.a;
            if (Objects.equals(this.a, str) && Objects.equals(this.b, mr30Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
