package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class yp00 implements Cloneable {
    public sp00 b = j4n.c;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final yp00 clone() {
        try {
            return (yp00) super.clone();
        } catch (CloneNotSupportedException e) {
            i1f.q(e);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof yp00) {
            return this.b.equals(((yp00) obj).b);
        }
        return false;
    }
}
