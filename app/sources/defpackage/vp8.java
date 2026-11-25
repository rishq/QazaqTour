package defpackage;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Log;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vp8 implements ImageDecoder.OnHeaderDecodedListener {
    public final mif a = mif.a();
    public final int b;
    public final int c;
    public final mh8 d;
    public final ap9 e;
    public final boolean f;
    public final r0r g;

    public vp8(int i, int i2, bbo bboVar) {
        this.b = i;
        this.c = i2;
        this.d = (mh8) bboVar.c(dp9.f);
        this.e = (ap9) bboVar.c(ap9.g);
        xao xaoVar = dp9.i;
        this.f = bboVar.c(xaoVar) != null && ((Boolean) bboVar.c(xaoVar)).booleanValue();
        this.g = (r0r) bboVar.c(dp9.g);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        mif mifVar = this.a;
        int width = this.b;
        int height = this.c;
        if (mifVar.b(width, height, this.f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.d == mh8.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new up8());
        Size size = imageInfo.getSize();
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(size.getHeight() * fB);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fB);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        r0r r0rVar = this.g;
        if (r0rVar != null) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((r0rVar == r0r.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
        }
    }
}
