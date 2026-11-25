package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nag {
    public final String a;
    public final String b;
    public final ug5 c;
    public final File d;
    public final String e;
    public final zgj f;

    public nag(String str, String str2, ug5 ug5Var, File file, String str3, zgj zgjVar) {
        str.getClass();
        ug5Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = ug5Var;
        this.d = file;
        this.e = str3;
        this.f = zgjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nag)) {
            return false;
        }
        nag nagVar = (nag) obj;
        return Intrinsics.f(this.a, nagVar.a) && this.b.equals(nagVar.b) && Intrinsics.f(this.c, nagVar.c) && this.d.equals(nagVar.d) && this.e.equals(nagVar.e) && Intrinsics.f(this.f, nagVar.f);
    }

    public final int hashCode() {
        int iA = fbu.a((this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 961, this.b)) * 31)) * 31, 31, this.e);
        zgj zgjVar = this.f;
        return iA + (zgjVar == null ? 0 : zgjVar.hashCode());
    }

    public final String toString() {
        return "IdentityConfiguration(instanceName=" + this.a + ", apiKey=" + this.b + ", experimentApiKey=null, identityStorageProvider=" + this.c + ", storageDirectory=" + this.d + ", fileName=" + this.e + ", logger=" + this.f + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
