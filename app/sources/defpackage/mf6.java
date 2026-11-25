package defpackage;

import java.util.UUID;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mf6 extends kg6 {
    public final String b;
    public final oy5 c;
    public final boolean d;

    /* JADX WARN: Illegal instructions before constructor call */
    public mf6(String str, oy5 oy5Var, boolean z) {
        byte[] bytes = "content-list-description-field".getBytes(Charsets.UTF_8);
        bytes.getClass();
        super(UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits());
        this.b = str;
        this.c = oy5Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf6)) {
            return false;
        }
        mf6 mf6Var = (mf6) obj;
        return this.b.equals(mf6Var.b) && this.c.equals(mf6Var.c) && this.d == mf6Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentListDescriptionField(descriptionText=");
        sb.append(this.b);
        sb.append(", onDescriptionClicked=");
        sb.append(this.c);
        sb.append(", showDescriptionText=");
        return u.m(")", sb, this.d);
    }
}
