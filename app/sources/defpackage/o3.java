package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o3 extends al6 {
    public final /* synthetic */ byte u = 1;
    public final /* synthetic */ jah v;
    public final /* synthetic */ String w;
    public final Object x;

    public o3(jah jahVar, String str) {
        super((byte) 6);
        this.v = jahVar;
        this.w = str;
        this.x = jahVar.b.b;
    }

    @Override // defpackage.al6, defpackage.taa
    public void E(int i) {
        switch (this.u) {
            case 1:
                e610 e610Var = f610.c;
                c1(Integer.toUnsignedString(i));
                break;
            default:
                super.E(i);
                break;
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public void G(String str) {
        switch (this.u) {
            case 0:
                str.getClass();
                this.v.P(new v9h(str, false, (emv) this.x), this.w);
                break;
            default:
                super.G(str);
                break;
        }
    }

    @Override // defpackage.taa
    public final xzo c() {
        switch (this.u) {
            case 0:
                return this.v.b.b;
            default:
                return (xzo) this.x;
        }
    }

    public void c1(String str) {
        str.getClass();
        this.v.P(new v9h(str, false, null), this.w);
    }

    @Override // defpackage.al6, defpackage.taa
    public void h(byte b) {
        switch (this.u) {
            case 1:
                u510 u510Var = v510.c;
                c1(String.valueOf(b & 255));
                break;
            default:
                super.h(b);
                break;
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public void r(long j) {
        switch (this.u) {
            case 1:
                k610 k610Var = l610.c;
                c1(Long.toUnsignedString(j));
                break;
            default:
                super.r(j);
                break;
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public void w(short s) {
        switch (this.u) {
            case 1:
                t610 t610Var = u610.c;
                c1(String.valueOf(s & 65535));
                break;
            default:
                super.w(s);
                break;
        }
    }

    public o3(jah jahVar, String str, emv emvVar) {
        super((byte) 6);
        this.v = jahVar;
        this.w = str;
        this.x = emvVar;
    }
}
