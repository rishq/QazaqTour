package defpackage;

import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class q78 extends ut3 {
    public final DataInputStream c;
    public int d;
    public final xzo e;
    public int f;

    public q78(DataInputStream dataInputStream, int i, xzo xzoVar) {
        xzoVar.getClass();
        this.c = dataInputStream;
        this.d = i;
        this.e = xzoVar;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final String B() throws IOException {
        String utf = this.c.readUTF();
        utf.getClass();
        return utf;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final int C(emv emvVar) {
        emvVar.getClass();
        return this.c.readInt();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final boolean D() {
        return v();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final byte F() {
        return this.c.readByte();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final zk5 b(emv emvVar) {
        emvVar.getClass();
        return new q78(this.c, emvVar.e(), this.e);
    }

    @Override // defpackage.zk5
    public final xzo c() {
        return this.e;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final int k() {
        return this.c.readInt();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final long o() {
        return this.c.readLong();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final short p() {
        return this.c.readShort();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final float q() {
        return this.c.readFloat();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final double s() {
        return this.c.readDouble();
    }

    @Override // defpackage.zk5
    public final int u(emv emvVar) throws IOException {
        emvVar.getClass();
        int i = this.c.readInt();
        this.d = i;
        return i;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final boolean v() {
        return this.c.readByte() != 0;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final char w() {
        return this.c.readChar();
    }

    @Override // defpackage.zk5
    public final int y(emv emvVar) {
        emvVar.getClass();
        int i = this.f;
        if (i == this.d) {
            return -1;
        }
        this.f = i + 1;
        return i;
    }
}
