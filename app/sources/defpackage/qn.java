package defpackage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qn implements rn {
    public final String a;
    public final File b;
    public final float c;

    public qn(String str, File file, float f) {
        str.getClass();
        file.getClass();
        this.a = str;
        this.b = file;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn)) {
            return false;
        }
        qn qnVar = (qn) obj;
        return Intrinsics.f(this.a, qnVar.a) && Intrinsics.f(this.b, qnVar.b) && Float.compare(this.c, qnVar.c) == 0;
    }

    @Override // defpackage.rn
    public final String getKey() {
        return this.a;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Uploading(key=");
        sb.append(this.a);
        sb.append(", localFile=");
        sb.append(this.b);
        sb.append(", uploadedFraction=");
        return cy3.g(this.c, ")", sb);
    }
}
