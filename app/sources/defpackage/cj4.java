package defpackage;

import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cj4 implements dj4 {
    public final Parcelable a;

    public final boolean equals(Object obj) {
        if (obj instanceof cj4) {
            return this.a.equals(((cj4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(value=" + this.a + ")";
    }
}
