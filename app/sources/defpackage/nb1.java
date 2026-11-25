package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nb1 implements rb1 {
    public final jb1 b;
    public final jb1 c;

    public nb1(jb1 jb1Var, jb1 jb1Var2) {
        this.b = jb1Var;
        this.c = jb1Var2;
    }

    @Override // defpackage.rb1
    public final t33 a0() {
        return new ixw(this.b.a0(), this.c.a0());
    }

    @Override // defpackage.rb1
    public final List d0() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // defpackage.rb1
    public final boolean f0() {
        return this.b.f0() && this.c.f0();
    }
}
