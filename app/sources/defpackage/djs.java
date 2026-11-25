package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class djs implements xg6 {
    public final /* synthetic */ byte a = 0;
    public final jb1 b;
    public final boolean c;
    public final Object d;
    public final rb1 e;
    public final rb1 f;

    public djs(String str, rb1 rb1Var, ib1 ib1Var, jb1 jb1Var, boolean z) {
        this.d = str;
        this.e = rb1Var;
        this.f = ib1Var;
        this.b = jb1Var;
        this.c = z;
    }

    @Override // defpackage.xg6
    public final ja6 a(ylj yljVar, elj eljVar, v33 v33Var) {
        switch (this.a) {
            case 0:
                return new cjs(yljVar, v33Var, this);
            default:
                return new at00(v33Var, this);
        }
    }

    public final String toString() {
        byte b = this.a;
        rb1 rb1Var = this.f;
        rb1 rb1Var2 = this.e;
        switch (b) {
            case 0:
                return "RectangleShape{position=" + rb1Var2 + ", size=" + rb1Var + CoreConstants.CURLY_RIGHT;
            default:
                return "Trim Path: {start: " + this.b + ", end: " + ((jb1) rb1Var2) + ", offset: " + ((jb1) rb1Var) + "}";
        }
    }

    public djs(String str, sxv sxvVar, jb1 jb1Var, jb1 jb1Var2, jb1 jb1Var3, boolean z) {
        this.d = sxvVar;
        this.b = jb1Var;
        this.e = jb1Var2;
        this.f = jb1Var3;
        this.c = z;
    }
}
