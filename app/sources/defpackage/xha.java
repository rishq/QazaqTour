package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class xha {
    public static final uha Companion = new uha();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new qba(9))};
    public final wha a;

    public /* synthetic */ xha(int i, wha whaVar) {
        if (1 == (i & 1)) {
            this.a = whaVar;
        } else {
            waj.j0(i, 1, tha.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xha) && this.a == ((xha) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Request(resourceType=" + this.a + ")";
    }

    public xha(wha whaVar) {
        whaVar.getClass();
        this.a = whaVar;
    }
}
