package defpackage;

import android.graphics.Path;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xwv implements xg6 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;
    public final ib1 d;
    public final ib1 e;
    public final boolean f;

    public xwv(String str, boolean z, Path.FillType fillType, ib1 ib1Var, ib1 ib1Var2, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = ib1Var;
        this.e = ib1Var2;
        this.f = z2;
    }

    @Override // defpackage.xg6
    public final ja6 a(ylj yljVar, elj eljVar, v33 v33Var) {
        return new dyc(yljVar, v33Var, this);
    }

    public final String toString() {
        return fbu.n(new StringBuilder("ShapeFill{color=, fillEnabled="), this.a, CoreConstants.CURLY_RIGHT);
    }
}
