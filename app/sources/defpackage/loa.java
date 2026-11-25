package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class loa implements wgh {
    public final Object b;
    public final int c;
    public final int d;
    public final Class e;
    public final Class f;
    public final wgh g;
    public final uu3 h;
    public final bbo i;
    public int j;

    public loa(Object obj, wgh wghVar, int i, int i2, uu3 uu3Var, Class cls, Class cls2, bbo bboVar) {
        mcj.I(obj, "Argument must not be null");
        this.b = obj;
        this.g = wghVar;
        this.c = i;
        this.d = i2;
        this.h = uu3Var;
        this.e = cls;
        mcj.I(cls2, "Transcode class must not be null");
        this.f = cls2;
        this.i = bboVar;
    }

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        if (!(obj instanceof loa)) {
            return false;
        }
        loa loaVar = (loa) obj;
        return this.b.equals(loaVar.b) && this.g.equals(loaVar.g) && this.d == loaVar.d && this.c == loaVar.c && this.h.equals(loaVar.h) && this.e.equals(loaVar.e) && this.f.equals(loaVar.f) && this.i.equals(loaVar.i);
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        int i = this.j;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.b.hashCode();
        this.j = iHashCode;
        int iHashCode2 = ((((this.g.hashCode() + (iHashCode * 31)) * 31) + this.c) * 31) + this.d;
        this.j = iHashCode2;
        int iHashCode3 = this.h.hashCode() + (iHashCode2 * 31);
        this.j = iHashCode3;
        int iHashCode4 = this.e.hashCode() + (iHashCode3 * 31);
        this.j = iHashCode4;
        int iHashCode5 = this.f.hashCode() + (iHashCode4 * 31);
        this.j = iHashCode5;
        int iHashCode6 = this.i.b.hashCode() + (iHashCode5 * 31);
        this.j = iHashCode6;
        return iHashCode6;
    }

    public final String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + CoreConstants.CURLY_RIGHT;
    }
}
