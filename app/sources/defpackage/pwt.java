package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class pwt {
    public static final owt a = a(50);

    public static final owt a(int i) {
        pup pupVarD = eo1.d(i);
        return new owt(pupVarD, pupVarD, pupVarD, pupVarD);
    }

    public static final owt b(float f) {
        gp9 gp9Var = new gp9(f);
        return new owt(gp9Var, gp9Var, gp9Var, gp9Var);
    }

    public static final owt c(float f, float f2, float f3, float f4) {
        return new owt(new gp9(f), new gp9(f2), new gp9(f3), new gp9(f4));
    }

    public static owt d(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return c(f, f2, f3, f4);
    }
}
