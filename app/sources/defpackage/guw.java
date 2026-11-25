package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class guw implements auw {
    public final byte[] a;
    public final byte[] b;
    public final x9z c;
    public final boolean d;
    public final boolean e;
    public final maz f;
    public final v2y g;
    public final v2y h;

    public guw(byte[] bArr, byte[] bArr2, x9z x9zVar, boolean z, boolean z2, maz mazVar) {
        bArr.getClass();
        bArr2.getClass();
        x9zVar.getClass();
        mazVar.getClass();
        this.a = bArr;
        this.b = bArr2;
        this.c = x9zVar;
        this.d = z;
        this.e = z2;
        this.f = mazVar;
        final byte b = 0;
        this.g = myh.b(new Function0(this) { // from class: fuw
            public final /* synthetic */ guw c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                guw guwVar = this.c;
                switch (b2) {
                    case 0:
                        return ta20.W(guwVar.a);
                    default:
                        return ta20.W(guwVar.b);
                }
            }
        });
        final byte b2 = 1;
        this.h = myh.b(new Function0(this) { // from class: fuw
            public final /* synthetic */ guw c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                guw guwVar = this.c;
                switch (b3) {
                    case 0:
                        return ta20.W(guwVar.a);
                    default:
                        return ta20.W(guwVar.b);
                }
            }
        });
    }

    @Override // defpackage.auw
    public final boolean a() {
        return this.e;
    }

    @Override // defpackage.auw
    public final maz b() {
        return this.f;
    }

    @Override // defpackage.auw
    public final x9z c() {
        return this.c;
    }

    @Override // defpackage.auw
    public final String d() {
        return (String) this.g.getValue();
    }

    @Override // defpackage.auw
    public final byte[] e() {
        return this.a;
    }

    @Override // defpackage.auw
    public final String f() {
        return (String) this.h.getValue();
    }

    @Override // defpackage.auw
    public final boolean isValid() {
        return this.d;
    }
}
