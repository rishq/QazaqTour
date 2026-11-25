package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hcw extends n7l implements suh, zhv {
    public int A;
    public byte B;
    public y31 C;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public long v;
    public rwv w;
    public boolean x;
    public long y;
    public long z;

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        if (this.x) {
            jiv.m(mivVar, this.w);
        }
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        jdq jdqVarS = znkVar.S(j);
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new ba1(jdqVarS, this, (byte) 4));
    }

    @Override // defpackage.zhv
    public final boolean h() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.p);
        sb.append(", scaleY=");
        sb.append(this.q);
        sb.append(", alpha = ");
        sb.append(this.r);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.s);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb.append(this.t);
        sb.append(", cameraDistance=");
        sb.append(this.u);
        sb.append(", transformOrigin=");
        sb.append((Object) fo00.b(this.v));
        sb.append(", shape=");
        sb.append(this.w);
        sb.append(", clip=");
        sb.append(this.x);
        sb.append(", renderEffect=null, ambientShadowColor=");
        coi.u(sb, ", spotShadowColor=", this.y);
        coi.u(sb, ", compositingStrategy=", this.z);
        sb.append((Object) ul5.a(this.A));
        sb.append(", blendMode=");
        sb.append((Object) de3.a(this.B));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }
}
