package defpackage;

import android.content.Context;
import android.graphics.Point;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import androidx.media3.decoder.DecoderException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qc3 extends fcw {
    public final Context n;
    public final int o;

    public qc3(Context context) {
        super(new ai8[1], new pc3[1]);
        this.n = context;
        this.o = -1;
    }

    @Override // defpackage.fcw
    public final bi8 g() {
        return new pc3(this);
    }

    @Override // defpackage.fcw
    public final DecoderException i(ai8 ai8Var, bi8 bi8Var, boolean z) {
        pc3 pc3Var = (pc3) bi8Var;
        ByteBuffer byteBuffer = ai8Var.f;
        byteBuffer.getClass();
        ln1.F(byteBuffer.hasArray());
        ln1.w(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.o;
            if (iMax == -1) {
                Context context = this.n;
                if (context != null) {
                    Point pointW = va20.w(context);
                    int i = pointW.x;
                    int i2 = pointW.y;
                    a aVar = ai8Var.d;
                    if (aVar != null) {
                        int i3 = aVar.R;
                        if (i3 != -1) {
                            i *= i3;
                        }
                        int i4 = aVar.S;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                    }
                    iMax = (Math.max(i, i2) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            pc3Var.f = hvo.w(byteBuffer.array(), byteBuffer.remaining(), iMax);
            pc3Var.d = ai8Var.h;
            return null;
        } catch (ParserException e) {
            return new ImageDecoderException("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new ImageDecoderException(e2);
        }
    }
}
