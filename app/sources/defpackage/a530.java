package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class a530 extends z430 {
    public zng t;
    public zng u;
    public zng v;

    public a530(i530 i530Var, WindowInsets windowInsets) {
        super(i530Var, windowInsets);
        this.t = null;
        this.u = null;
        this.v = null;
    }

    @Override // defpackage.f530
    public zng k() {
        zng zngVar = this.u;
        if (zngVar != null) {
            return zngVar;
        }
        zng zngVarD = zng.d(this.c.getMandatorySystemGestureInsets());
        this.u = zngVarD;
        return zngVarD;
    }

    @Override // defpackage.f530
    public zng m() {
        zng zngVar = this.t;
        if (zngVar != null) {
            return zngVar;
        }
        zng zngVarD = zng.d(this.c.getSystemGestureInsets());
        this.t = zngVarD;
        return zngVarD;
    }

    @Override // defpackage.f530
    public zng o() {
        zng zngVar = this.v;
        if (zngVar != null) {
            return zngVar;
        }
        zng zngVarD = zng.d(this.c.getTappableElementInsets());
        this.v = zngVarD;
        return zngVarD;
    }

    @Override // defpackage.x430, defpackage.f530
    public i530 r(int i, int i2, int i3, int i4) {
        return i530.h(this.c.inset(i, i2, i3, i4), null);
    }

    public a530(i530 i530Var, a530 a530Var) {
        super(i530Var, a530Var);
        this.t = null;
        this.u = null;
        this.v = null;
    }

    @Override // defpackage.y430, defpackage.f530
    public void z(zng zngVar) {
    }
}
