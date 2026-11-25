package defpackage;

import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ch10 {
    public final /* synthetic */ sng a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ File c;
    public final /* synthetic */ File d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ dt8 h;
    public final /* synthetic */ c6x i;

    public ch10(sng sngVar, Uri uri, File file, File file2, int i, int i2, boolean z, dt8 dt8Var, c6x c6xVar) {
        uri.getClass();
        file.getClass();
        this.a = sngVar;
        this.b = uri;
        this.c = file;
        this.d = file2;
        this.e = i;
        this.f = i2;
        this.g = z;
        this.h = dt8Var;
        this.i = c6xVar;
    }

    public final boolean a() {
        xh10 xh10Var;
        c6x c6xVar = this.i;
        if (c6xVar == null || (xh10Var = (xh10) c6xVar.getValue()) == null) {
            return false;
        }
        return (xh10Var instanceof wh10) || (xh10Var instanceof th10) || (xh10Var instanceof rh10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ch10)) {
            return false;
        }
        ch10 ch10Var = (ch10) obj;
        return Intrinsics.f(this.a, ch10Var.a) && Intrinsics.f(this.b, ch10Var.b) && Intrinsics.f(this.c, ch10Var.c) && Intrinsics.f(this.d, ch10Var.d) && this.e == ch10Var.e && this.f == ch10Var.f && this.g == ch10Var.g && Intrinsics.f(this.h, ch10Var.h) && Intrinsics.f(this.i, ch10Var.i);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        File file = this.d;
        int iB = jg3.b(d6e.a(this.f, d6e.a(this.e, (iHashCode + (file == null ? 0 : file.hashCode())) * 31, 31), 31), 31, this.g);
        dt8 dt8Var = this.h;
        int iHashCode2 = (iB + (dt8Var == null ? 0 : dt8Var.hashCode())) * 31;
        c6x c6xVar = this.i;
        return iHashCode2 + (c6xVar != null ? c6xVar.hashCode() : 0);
    }

    public final String toString() {
        return "UploadInfo(inputStandardization=" + this.a + ", remoteUri=" + this.b + ", inputFile=" + this.c + ", standardizedFile=" + this.d + ", chunkSize=" + this.e + ", retriesPerChunk=" + this.f + ", optOut=" + this.g + ", uploadJob=" + this.h + ", statusFlow=" + this.i + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ ch10(Uri uri, File file, int i, int i2, boolean z) {
        this(new sng(), uri, file, null, i, i2, z, null, null);
    }
}
