package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class im6 {
    public final File a;
    public final boolean b;
    public final boolean c;

    public im6(File file, boolean z, boolean z2) {
        this.a = file;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof im6)) {
            return false;
        }
        im6 im6Var = (im6) obj;
        return this.a.equals(im6Var.a) && this.b == im6Var.b && this.c == im6Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CopiedImage(file=");
        sb.append(this.a);
        sb.append(", requestedOriginal=");
        sb.append(this.b);
        sb.append(", mediaLocationGranted=");
        return u.m(")", sb, this.c);
    }
}
