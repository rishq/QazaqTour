package defpackage;

import androidx.media3.decoder.DecoderException;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pu8 extends fcw implements xnx {
    public final kox n;

    public pu8(kox koxVar) {
        super(new znx[2], new ac4[2]);
        int i = this.g;
        ai8[] ai8VarArr = this.e;
        ln1.F(i == ai8VarArr.length);
        for (ai8 ai8Var : ai8VarArr) {
            ai8Var.i(1024);
        }
        this.n = koxVar;
    }

    @Override // defpackage.fcw
    public final ai8 f() {
        return new znx(1);
    }

    @Override // defpackage.fcw
    public final bi8 g() {
        return new ac4(this);
    }

    @Override // defpackage.fcw
    public final DecoderException h(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    @Override // defpackage.fcw
    public final DecoderException i(ai8 ai8Var, bi8 bi8Var, boolean z) {
        znx znxVar = (znx) ai8Var;
        ac4 ac4Var = (ac4) bi8Var;
        try {
            ByteBuffer byteBuffer = znxVar.f;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            int iLimit = byteBuffer.limit();
            kox koxVar = this.n;
            if (z) {
                koxVar.reset();
            }
            wnx wnxVarR = koxVar.r(bArrArray, 0, iLimit);
            long j = znxVar.h;
            long j2 = znxVar.k;
            ac4Var.d = j;
            ac4Var.f = wnxVarR;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            ac4Var.g = j;
            ac4Var.e = false;
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    @Override // defpackage.xnx
    public final void a(long j) {
    }
}
