package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class irw {
    public final qw2 a;
    public final uiy b;
    public final float c;

    public irw(qw2 qw2Var, uiy uiyVar, float f) {
        qw2Var.getClass();
        uiyVar.getClass();
        this.a = qw2Var;
        this.b = uiyVar;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof irw)) {
            return false;
        }
        irw irwVar = (irw) obj;
        return this.a == irwVar.a && this.b == irwVar.b && fp9.b(this.c, irwVar.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String strC = fp9.c(this.c);
        StringBuilder sb = new StringBuilder("SocialProofSpecs(avatarSize=");
        sb.append(this.a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", padding=");
        return u.p(sb, strC, ")");
    }
}
