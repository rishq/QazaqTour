package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class slu {
    public final long a;
    public final int b;
    public final String c;

    public slu(int i, long j, String str) {
        this.a = j;
        this.b = i;
        this.c = str;
    }

    public final String a(wce wceVar) {
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        String str = this.c;
        if (str != null) {
            return str;
        }
        int i = this.b;
        long j = this.a;
        if (i > 0) {
            ri1.a.getClass();
            return new oeg(ri1.a(context), d6e.j(j, "maps/", "/profile_photo"), beg.c, new sdg(2), null, false, null, false, false, null, null, null, null, null, new ydg(414, 200), 32752).p;
        }
        if (j <= 0) {
            return null;
        }
        ri1.a.getClass();
        return nie.z(j, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="), null).b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof slu)) {
            return false;
        }
        slu sluVar = (slu) obj;
        return b40.a.m25equalsimpl0(this.a, sluVar.a) && this.b == sluVar.b && Intrinsics.f(this.c, sluVar.c);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, b40.a.m26hashCodeimpl(this.a) * 31, 31);
        String str = this.c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.p(u.s(this.b, "SavedDownloadImage(mapRemoteId=", b40.a.m27toStringimpl(this.a), ", photoCount=", ", localPhotoPath="), this.c, ")");
    }
}
