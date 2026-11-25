package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class j8j implements f8j {
    public static final i8j Companion = new i8j();
    public final double a;
    public final double b;
    public final double c;
    public final v2y d;

    public /* synthetic */ j8j(double d, double d2, double d3, int i) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, h8j.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
        this.c = d3;
        final byte b = 1;
        this.d = myh.b(new Function0(this) { // from class: g8j
            public final /* synthetic */ j8j c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                j8j j8jVar = this.c;
                switch (b2) {
                    case 0:
                        break;
                }
                return s9j.v(j8jVar);
            }
        });
    }

    @Override // defpackage.f8j
    public final double a() {
        return this.a;
    }

    @Override // defpackage.f8j
    public final id20 c() {
        return (id20) this.d.getValue();
    }

    @Override // defpackage.f8j
    public final double d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j8j)) {
            return false;
        }
        j8j j8jVar = (j8j) obj;
        return j8jVar.a == this.a && j8jVar.b == this.b && j8jVar.c == this.c;
    }

    @Override // defpackage.f8j
    public final double f() {
        return this.c;
    }

    public final int hashCode() {
        return b0f.v(Double.valueOf(this.a), Double.valueOf(this.b), Double.valueOf(this.c));
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("Location(latitude=", this.a, ", longitude=");
        sbT.append(this.b);
        return coi.l(sbT, ", elevation=", this.c, ")");
    }

    @Override // defpackage.f8j
    public final j8j e() {
        return this;
    }

    public j8j(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        final byte b = 0;
        this.d = myh.b(new Function0(this) { // from class: g8j
            public final /* synthetic */ j8j c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                j8j j8jVar = this.c;
                switch (b2) {
                    case 0:
                        break;
                }
                return s9j.v(j8jVar);
            }
        });
    }
}
