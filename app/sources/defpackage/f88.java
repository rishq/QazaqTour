package defpackage;

import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class f88 extends al6 {
    public final DataOutputStream u;
    public final xzo v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f88(DataOutputStream dataOutputStream, xzo xzoVar) {
        super((byte) 6);
        xzoVar.getClass();
        this.u = dataOutputStream;
        this.v = xzoVar;
    }

    @Override // defpackage.taa
    public final void A() throws IOException {
        x(true);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void E(int i) throws IOException {
        this.u.writeInt(i);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void G(String str) throws IOException {
        str.getClass();
        this.u.writeUTF(str);
    }

    @Override // defpackage.taa
    public final xzo c() {
        return this.v;
    }

    @Override // defpackage.al6, defpackage.taa
    public final void f(double d) throws IOException {
        this.u.writeDouble(d);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void h(byte b) throws IOException {
        this.u.writeByte(b);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void n(emv emvVar, int i) throws IOException {
        emvVar.getClass();
        this.u.writeInt(i);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void r(long j) throws IOException {
        this.u.writeLong(j);
    }

    @Override // defpackage.taa
    public final bl5 t(emv emvVar, int i) throws IOException {
        emvVar.getClass();
        E(i);
        return this;
    }

    @Override // defpackage.al6, defpackage.taa
    public final void u() throws IOException {
        x(false);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void w(short s) throws IOException {
        this.u.writeShort(s);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void x(boolean z) throws IOException {
        this.u.writeByte(z ? 1 : 0);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void y(float f) throws IOException {
        this.u.writeFloat(f);
    }

    @Override // defpackage.al6, defpackage.taa
    public final void z(char c) throws IOException {
        this.u.writeChar(c);
    }
}
