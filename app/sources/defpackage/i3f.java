package defpackage;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i3f implements xg6 {
    public final w3f a;
    public final Path.FillType b;
    public final kb1 c;
    public final ib1 d;
    public final ib1 e;
    public final ib1 f;
    public final String g;
    public final boolean h;

    public i3f(String str, w3f w3fVar, Path.FillType fillType, kb1 kb1Var, ib1 ib1Var, ib1 ib1Var2, ib1 ib1Var3, boolean z) {
        this.a = w3fVar;
        this.b = fillType;
        this.c = kb1Var;
        this.d = ib1Var;
        this.e = ib1Var2;
        this.f = ib1Var3;
        this.g = str;
        this.h = z;
    }

    @Override // defpackage.xg6
    public final ja6 a(ylj yljVar, elj eljVar, v33 v33Var) {
        return new j3f(yljVar, eljVar, v33Var, this);
    }
}
