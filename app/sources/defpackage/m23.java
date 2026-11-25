package defpackage;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m23 implements nd2 {
    public ld2 b;
    public ld2 c;
    public ld2 d;
    public ld2 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public m23() {
        ByteBuffer byteBuffer = nd2.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        ld2 ld2Var = ld2.e;
        this.d = ld2Var;
        this.e = ld2Var;
        this.b = ld2Var;
        this.c = ld2Var;
    }

    public ld2 a(ld2 ld2Var) throws AudioProcessor$UnhandledAudioFormatException {
        if (ld2Var.c == 2) {
            return ld2Var.a == -1 ? ld2.e : ld2Var;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(ld2Var);
    }

    @Override // defpackage.nd2
    public boolean b() {
        return this.h && this.g == nd2.a;
    }

    @Override // defpackage.nd2
    public ByteBuffer c() {
        ByteBuffer byteBuffer = this.g;
        this.g = nd2.a;
        return byteBuffer;
    }

    @Override // defpackage.nd2
    public final void d(md2 md2Var) {
        this.g = nd2.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        i();
    }

    @Override // defpackage.nd2
    public final ld2 f(ld2 ld2Var) {
        this.d = ld2Var;
        this.e = a(ld2Var);
        return isActive() ? this.e : ld2.e;
    }

    @Override // defpackage.nd2
    public final void g() {
        this.h = true;
        j();
    }

    @Override // defpackage.nd2
    public boolean isActive() {
        return this.e != ld2.e;
    }

    public final ByteBuffer l(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.nd2
    public final void reset() {
        ByteBuffer byteBuffer = nd2.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        ld2 ld2Var = ld2.e;
        this.d = ld2Var;
        this.e = ld2Var;
        this.b = ld2Var;
        this.c = ld2Var;
        k();
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }
}
