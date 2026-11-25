package defpackage;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qf implements sf {
    public final long a;
    public final String b;
    public final int c;

    public qf(int i, long j, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = i;
    }

    @Override // defpackage.sf
    public final String a() {
        return this.b;
    }

    @Override // defpackage.sf
    public final boolean b() {
        return true;
    }

    @Override // defpackage.sf
    public final int c() {
        return this.c;
    }

    public final String d(int i, Context context) {
        context.getClass();
        ri1.a.getClass();
        return new oeg(ri1.a(context), "maps/" + this.a + "/photos/" + i, eeg.c, tdg.b, "", false, null, false, false, null, null, null, null, null, null, 65504).p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qf)) {
            return false;
        }
        qf qfVar = (qf) obj;
        return this.a == qfVar.a && Intrinsics.f(this.b, qfVar.b) && this.c == qfVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "RemoteImages(mapRemoteId=", ", staticMapUrl=", this.b);
        sbS.append(", numImages=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
